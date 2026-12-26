const API = 'http://localhost:8080/api';
let selected = [];
let katalog = null;

function trenutniToken() {
    let kandidat = JSON.parse(localStorage.getItem('kandidat') || 'null');
    let admin = JSON.parse(localStorage.getItem('admin') || 'null');
    return (kandidat && kandidat.token) || (admin && admin.token) || null;
}

async function req(url, opt = {}) {
    let headers = { 'Content-Type': 'application/json', ...(opt.headers || {}) };
    let token = trenutniToken();
    if (token) {
        headers['Authorization'] = 'Bearer ' + token;
    }

    let r = await fetch(url, { ...opt, headers });
    let text = await r.text();
    let data = null;
    if (text) {
        try {
            data = JSON.parse(text);
        } catch (e) {
            data = null;
        }
    }

    if (!r.ok) {
        throw new Error((data && data.message) || 'Greška');
    }
    return data;
}

async function preuzmiUplatnicu(prijavaId) {
    let token = trenutniToken();
    let r = await fetch(API + '/prijave/' + prijavaId + '/uplatnica', {
        headers: token ? { 'Authorization': 'Bearer ' + token } : {}
    });
    if (!r.ok) {
        alert('Greška prilikom preuzimanja uplatnice');
        return;
    }
    let blob = await r.blob();
    let url = window.URL.createObjectURL(blob);
    let a = document.createElement('a');
    a.href = url;
    a.download = 'uplatnica-' + prijavaId + '.pdf';
    document.body.appendChild(a);
    a.click();
    a.remove();
    window.URL.revokeObjectURL(url);
}

async function loadPublicTermini() {
    let ts = await req(API + '/termini/raspolozivi');
    document.getElementById('termini').innerHTML = ts.map(t => `
        <div class="col-md-4 mb-3">
            <div class="card h-100">
                <div class="card-body">
                    <h5>${t.vrstaIspita}</h5>
                    <p>${t.datum} ${t.vremePocetka}</p>
                    <p>${t.adresa}</p>
                </div>
            </div>
        </div>
    `).join('');
}

function roleEl() {
    return document.getElementById('role');
}

async function login() {
    try {
        let role = roleEl().value;
        let u = username.value;
        let p = password.value;
        let tip = role === 'kandidat' ? 'KANDIDAT' : 'ADMINISTRATOR';

        let x = await req(
            API + '/korisnici/prijava?korisnickoIme=' + encodeURIComponent(u) +
            '&lozinka=' + encodeURIComponent(p) + '&tipKorisnika=' + tip,
            { method: 'POST' }
        );

        localStorage.setItem(role, JSON.stringify(x));
        location.href = role === 'kandidat' ? '/kandidat' : '/admin';
    } catch (e) {
        msg.innerText = e.message;
    }
}

async function registerUser() {
    try {
        let x = {
            ime: ime.value,
            prezime: prezime.value,
            email: email.value,
            korisnickoIme: korisnickoIme.value,
            lozinka: lozinka.value
        };
        await req(API + '/korisnici/registracija', { method: 'POST', body: JSON.stringify(x) });
        location.href = '/login';
    } catch (e) {
        msg.innerText = e.message;
    }
}

function logout(k) {
    localStorage.removeItem(k);
    location.href = '/';
}

async function candidatePage() {
    let k = JSON.parse(localStorage.getItem('kandidat'));
    if (!k) {
        location.href = '/login';
        return;
    }

    welcome.innerText = 'Dobrodošli, ' + k.ime + ' ' + k.prezime;

    try {
        let ts = await req(API + '/termini/raspolozivi');
        katalog = await req(API + '/katalozi/vazeci');

        termini.innerHTML = ts.length ? ts.map(t => `
            <div class="col-md-4 mb-3">
                <div class="card">
                    <div class="card-body">
                        <input type="checkbox" onchange="toggle(${t.terminId},'${t.vrstaIspita}',this.checked)">
                        <b>${t.vrstaIspita}</b>
                        <p>${t.datum} ${t.vremePocetka}</p>
                        <p>${t.adresa}</p>
                        <p class="text-muted mb-0">Cena: ${cenaZaVrstu(t.vrstaIspita)} RSD</p>
                    </div>
                </div>
            </div>
        `).join('') : '<p>Trenutno nema dostupnih termina.</p>';

        await loadMyApplications();
    } catch (e) {
        termini.innerHTML = `<p class="text-danger">Greška prilikom učitavanja termina: ${e.message}</p>`;
    }
}

function cenaZaVrstu(vrsta) {
    let s = (katalog?.stavkeDTO || []).find(x => x.vrstaIspita === vrsta);
    return s ? Number(s.cena) : 0;
}

function toggle(id, vrsta, on) {
    selected = on ? [...selected, { id, vrsta }] : selected.filter(x => x.id !== id);
    let sum = selected.reduce((acc, s) => acc + cenaZaVrstu(s.vrsta), 0);
    ukupnaCena.innerText = sum;
}

async function createApplication() {
    let k = JSON.parse(localStorage.getItem('kandidat'));
    try {
        await req(API + '/prijave', {
            method: 'POST',
            body: JSON.stringify({ korisnikId: k.korisnikId, terminIds: selected.map(s => s.id) })
        });
        selected = [];
        location.reload();
    } catch (e) {
        alert(e.message);
    }
}

async function cancelApp(id) {
    await req(API + '/prijave/' + id + '/otkazi', { method: 'PUT' });
    loadMyApplications();
}

async function adminPage() {
    if (!localStorage.getItem('admin')) {
        location.href = '/login';
        return;
    }
    loadAdminTermini();
    loadApplications();
    loadPrices();
    loadAllKatalozi();
    searchKandidati();
}

async function loadAdminTermini() {
    let ts = await req(API + '/termini');

    adminTermini.innerHTML = ts.map(t => `
        <div class="border p-2 mb-2">
            ${t.datum} ${t.vrstaIspita}
            <button class="btn btn-sm btn-warning ms-2" onclick='editTermin(${JSON.stringify(t)})'>Izmeni</button>
            <button class="btn btn-sm btn-danger" onclick="deleteTermin(${t.terminId})">Obriši</button>
        </div>
    `).join('');

    let sel = document.getElementById('terminZaPregled');
    if (sel) {
        sel.innerHTML = ts.length
            ? ts.map(t => `<option value="${t.terminId}">${t.datum} ${t.vremePocetka} - ${t.vrstaIspita} (${t.adresa})</option>`).join('')
            : '<option value="">Nema termina</option>';
    }
}

async function pregledKandidataZaTermin() {
    let id = document.getElementById('terminZaPregled').value;
    if (!id) {
        kandidatiZaTermin.innerHTML = '<tr><td colspan="4">Nema izabranog termina.</td></tr>';
        return;
    }

    try {
        let ps = await req(API + '/prijave/termin/' + id);
        kandidatiZaTermin.innerHTML = ps.length ? ps.map(p => `
            <tr>
                <td>${p.korisnikDTO?.ime || ''} ${p.korisnikDTO?.prezime || ''}</td>
                <td>${p.korisnikDTO?.email || ''}</td>
                <td>${p.ukupnaCena}</td>
                <td>${p.status}</td>
            </tr>
        `).join('') : '<tr><td colspan="4">Za ovaj termin jos nema prijava.</td></tr>';
    } catch (e) {
        kandidatiZaTermin.innerHTML = `<tr><td colspan="4" class="text-danger">Greška: ${e.message}</td></tr>`;
    }
}

function editTermin(t) {
    terminId.value = t.terminId;
    datum.value = t.datum;
    vremePocetka.value = t.vremePocetka;
    vrstaIspita.value = t.vrstaIspita;
    adresa.value = t.adresa;
}

async function saveTermin() {
    let x = {
        datum: datum.value,
        vremePocetka: vremePocetka.value,
        vrstaIspita: vrstaIspita.value,
        adresa: adresa.value
    };
    let id = terminId.value;

    await req(API + '/termini' + (id ? '/' + id : ''), {
        method: id ? 'PUT' : 'POST',
        body: JSON.stringify(x)
    });
    location.reload();
}

async function deleteTermin(id) {
    try {
        await req(API + '/termini/' + id, { method: 'DELETE' });
        loadAdminTermini();
    } catch (e) {
        alert(e.message);
    }
}

async function loadApplications() {
    let q = search.value;
    let status = document.getElementById('searchStatus') ? document.getElementById('searchStatus').value : '';
    let url;
    if (status) {
        url = API + '/prijave/status/' + status;
    } else if (q) {
        url = API + '/prijave/pretraga?keyword=' + encodeURIComponent(q);
    } else {
        url = API + '/prijave';
    }
    try {
        let ps = await req(url);
        if (status && q) {
            let needle = q.toLowerCase();
            ps = ps.filter(p => (p.korisnikDTO?.ime || '').toLowerCase().includes(needle)
                || (p.korisnikDTO?.prezime || '').toLowerCase().includes(needle));
        }
        adminPrijave.innerHTML = ps.length ? ps.map(p => `
            <tr>
                <td>${p.korisnikDTO?.ime || ''} ${p.korisnikDTO?.prezime || ''}</td>
                <td>${p.ukupnaCena}</td>
                <td>${p.status}</td>
                <td>
                    ${p.status === 'NA_CEKANJU' ? `<button class="btn btn-success btn-sm" onclick="paid(${p.prijavaId})">Odobri prijavu</button>` : ''}
                    ${p.status === 'PRIJAVLJEN' ? `<button class="btn btn-outline-secondary btn-sm" onclick="preuzmiUplatnicu(${p.prijavaId})">Uplatnica (PDF)</button>` : ''}
                </td>
            </tr>
        `).join('') : '<tr><td colspan="4">Nema prijava.</td></tr>';
    } catch (e) {
        adminPrijave.innerHTML = `<tr><td colspan="4" class="text-danger">Greška prilikom učitavanja prijava: ${e.message}</td></tr>`;
    }
}


async function loadMyApplications() {
    let k = JSON.parse(localStorage.getItem('kandidat'));
    let ps = await req(API + '/prijave/korisnik/' + k.korisnikId);

    prijave.innerHTML = ps.map(p => `
        <tr>
            <td>${p.prijavaId}</td>
            <td>${p.datumPrijave || ''}</td>
            <td>${p.ukupnaCena}</td>
            <td>${p.status}</td>
            <td>
             ${p.status === 'PRIJAVLJEN' ? `<button class="btn btn-outline-secondary btn-sm" onclick="preuzmiUplatnicu(${p.prijavaId})">Uplatnica (PDF)</button>` : ''}
             ${p.status === 'NA_CEKANJU' ? `<button class="btn btn-danger btn-sm ms-1" onclick="cancelApp(${p.prijavaId})">Otkaži</button>` : ''}
            </td>
        </tr>
    `).join('');
}

async function paid(id) {
    await req(API + '/prijave/' + id + '/evidentiraj-uplatu', { method: 'PUT' });
    loadApplications();
}

async function loadPrices() {
    try {
        katalog = await req(API + '/katalozi/vazeci');
        cenovnik.innerHTML = `<p class="text-muted mb-2">Važeći cenovnik: <b>${katalog.naziv}</b> — važi od ${katalog.datumOd} do ${katalog.datumDo}</p>` + katalog.stavkeDTO.map(s => `
            <div class="input-group mb-2">
                <span class="input-group-text">${s.vrstaIspita}</span>
                <input id="price${s.stavkaKatalogaId}" type="number" value="${s.cena}" class="form-control">
                <button class="btn btn-primary" onclick='savePrice(${s.stavkaKatalogaId})'>Sačuvaj</button>
            </div>
        `).join('');
    } catch (e) {
        cenovnik.innerHTML = `<p class="text-danger">Greška prilikom učitavanja cenovnika: ${e.message}</p>`;
    }
}

async function savePrice(stavkaId) {
    let stavka = katalog.stavkeDTO.find(s => s.stavkaKatalogaId === stavkaId);
    stavka.cena = Number(document.getElementById('price' + stavkaId).value);
    try {
        await req(API + '/katalozi/' + katalog.katalogId, { method: 'PUT', body: JSON.stringify(katalog) });
        loadPrices();
    } catch (e) {
        alert(e.message);
    }
}

async function loadAllKatalozi() {
    try {
        let ks = await req(API + '/katalozi');
        ks.sort((a, b) => (b.datumOd || '').localeCompare(a.datumOd || ''));
        sviCenovnici.innerHTML = ks.length ? ks.map(k => `
            <div class="border rounded p-2 mb-2 d-flex justify-content-between align-items-center">
                <div>
                    <b>${k.naziv}</b><br>
                    <small class="text-muted">važi od ${k.datumOd} do ${k.datumDo}</small><br>
                    <small>${(k.stavkeDTO || []).map(s => `${s.vrstaIspita}: ${s.cena}`).join(' | ')}</small>
                </div>
                <button class="btn btn-sm btn-danger" onclick="deleteKatalog(${k.katalogId})">Obriši</button>
            </div>
        `).join('') : '<p class="text-muted">Nema definisanih cenovnika.</p>';
    } catch (e) {
        sviCenovnici.innerHTML = `<p class="text-danger">Greška prilikom učitavanja cenovnika: ${e.message}</p>`;
    }
}

async function deleteKatalog(id) {
    if (!confirm('Da li ste sigurni da želite da obrišete ovaj cenovnik?')) {
        return;
    }
    try {
        await req(API + '/katalozi/' + id, { method: 'DELETE' });
        loadPrices();
        loadAllKatalozi();
    } catch (e) {
        alert(e.message);
    }
}

async function createKatalog() {
    let datumOd = noviKatalogDatumOd.value;
    let datumDo = noviKatalogDatumDo.value;
    if (!datumOd) {
        alert('Unesite datum od kada cenovnik važi.');
        return;
    }
    if (!datumDo) {
        alert('Unesite datum do kada cenovnik važi.');
        return;
    }
    if (datumDo < datumOd) {
        alert('Datum do ne može biti pre datuma od.');
        return;
    }

    let stavke = Array.from(document.querySelectorAll('.novaCena')).map(el => ({
        vrstaIspita: el.dataset.vrsta,
        cena: Number(el.value || 0)
    }));

    let dto = {
        naziv: noviKatalogNaziv.value || ('Cenovnik od ' + datumOd),
        datumOd: datumOd,
        datumDo: datumDo,
        stavkeDTO: stavke
    };

    try {
        await req(API + '/katalozi', { method: 'POST', body: JSON.stringify(dto) });
        alert('Novi cenovnik je sačuvan.');
        location.reload();
    } catch (e) {
        alert(e.message);
    }
}

async function searchKandidati() {
    let q = kandidatSearch ? kandidatSearch.value : '';
    try {
        let ks = await req(API + '/korisnici/kandidati/pretraga?keyword=' + encodeURIComponent(q || ''));
        kandidatiList.innerHTML = ks.length ? ks.map(k => `
            <tr>
                <td>${k.ime} ${k.prezime}</td>
                <td>${k.email}</td>
                <td>${k.korisnickoIme}</td>
            </tr>
        `).join('') : '<tr><td colspan="3">Nema rezultata.</td></tr>';
    } catch (e) {
        kandidatiList.innerHTML = `<tr><td colspan="3" class="text-danger">Greška: ${e.message}</td></tr>`;
    }
}

