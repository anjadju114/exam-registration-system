<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="sr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Administrator</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">Administracija</span>
        <button class="btn btn-light" onclick="logout('admin')">Odjava</button>
    </div>
</nav>
<main class="container py-4">
    <div class="row g-4">
        <div class="col-lg-5">
            <div class="card">
                <div class="card-body">
                    <h3>Termin</h3>
                    <input type="hidden" id="terminId">
                    <input id="datum" type="date" class="form-control mb-2">
                    <input id="vremePocetka" type="time" class="form-control mb-2">
                    <select id="vrstaIspita" class="form-select mb-2">
                        <option>MATEMATIKA</option>
                        <option>TEST_OPSTE_INFORMISANOSTI</option>
                    </select>
                    <input id="adresa" class="form-control mb-2" placeholder="Adresa">
                    <button class="btn btn-primary" onclick="saveTermin()">Sačuvaj</button>
                </div>
            </div>
            <h4 class="mt-3">Termini</h4>
            <div id="adminTermini"></div>
        </div>

        <div class="col-lg-7">
            <h3>Prijave</h3>
            <div class="row g-2 mb-3">
                <div class="col-8">
                    <input id="search" class="form-control" placeholder="Pretraga po imenu ili prezimenu" oninput="loadApplications()">
                </div>
                <div class="col-4">
                    <select id="searchStatus" class="form-select" onchange="loadApplications()">
                        <option value="">Svi statusi</option>
                        <option value="NA_CEKANJU">Na čekanju</option>
                        <option value="PRIJAVLJEN">Prijavljen</option>
                        <option value="OTKAZANA">Otkazana</option>
                    </select>
                </div>
            </div>
            <div class="table-responsive">
                <table class="table"><tbody id="adminPrijave"></tbody></table>
            </div>

            <h3 class="mt-4">Kandidati po terminu</h3>
            <div class="input-group mb-3">
                <select id="terminZaPregled" class="form-select"></select>
                <button class="btn btn-primary" onclick="pregledKandidataZaTermin()">Prikaži</button>
            </div>
            <div class="table-responsive">
                <table class="table">
                    <thead><tr><th>Ime i prezime</th><th>Email</th><th>Cena</th><th>Status</th></tr></thead>
                    <tbody id="kandidatiZaTermin"></tbody>
                </table>
            </div>

            <h3 class="mt-4">Trenutno važeći cenovnik</h3>
            <div id="cenovnik"></div>

            <div id="sviCenovnici" class="mb-3"></div>

            <div class="card mt-3">
                <div class="card-body">
                    <h5>Novi cenovnik</h5>
                    <input id="noviKatalogNaziv" class="form-control mb-2" placeholder="Naziv cenovnika (opciono)">
                    <label class="form-label small mb-0">Važi od</label>
                    <input id="noviKatalogDatumOd" type="date" class="form-control mb-2" required>
                    <label class="form-label small mb-0">Važi do</label>
                    <input id="noviKatalogDatumDo" type="date" class="form-control mb-2" required>
                    <div class="input-group mb-2">
                        <span class="input-group-text">MATEMATIKA</span>
                        <input class="form-control novaCena" data-vrsta="MATEMATIKA" type="number" placeholder="Cena">
                    </div>
                    <div class="input-group mb-2">
                        <span class="input-group-text">TEST_OPSTE_INFORMISANOSTI</span>
                        <input class="form-control novaCena" data-vrsta="TEST_OPSTE_INFORMISANOSTI" type="number" placeholder="Cena">
                    </div>
                    <button class="btn btn-primary" onclick="createKatalog()">Sačuvaj novi cenovnik</button>
                </div>
            </div>

            <h3 class="mt-4">Kandidati</h3>
            <input id="kandidatSearch" class="form-control mb-3" placeholder="Pretraga kandidata (ime ili prezime)" oninput="searchKandidati()">
            <div class="table-responsive">
                <table class="table">
                    <thead><tr><th>Ime i prezime</th><th>Email</th><th>Korisničko ime</th></tr></thead>
                    <tbody id="kandidatiList"></tbody>
                </table>
            </div>
        </div>
    </div>
</main>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
<script>adminPage();</script>
</body>
</html>
