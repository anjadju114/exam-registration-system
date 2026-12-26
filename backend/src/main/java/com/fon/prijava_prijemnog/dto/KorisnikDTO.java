package com.fon.prijava_prijemnog.dto;

import com.fon.prijava_prijemnog.enums.TipKorisnika;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class KorisnikDTO {

    private Integer korisnikId;

    @NotBlank(message = "Ime je obavezno")
    @Size(max = 50, message = "Ime moze imati najvise 50 karaktera")
    private String ime;

    @NotBlank(message = "Prezime je obavezno")
    @Size(max = 50, message = "Prezime moze imati najvise 50 karaktera")
    private String prezime;

    @NotBlank(message = "Email je obavezan")
    @Email(message = "Email nije u ispravnom formatu")
    @Size(max = 100, message = "Email moze imati najvise 100 karaktera")
    private String email;

    @NotBlank(message = "Korisnicko ime je obavezno")
    @Size(min = 3, max = 50, message = "Korisnicko ime mora imati izmedju 3 i 50 karaktera")
    private String korisnickoIme;

    @NotBlank(message = "Lozinka je obavezna")
    @Size(min = 4, max = 255, message = "Lozinka mora imati najmanje 4 karaktera")
    private String lozinka;

    private TipKorisnika tipKorisnika;

    private String token;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Integer getKorisnikId() {
        return korisnikId;
    }

    public void setKorisnikId(Integer korisnikId) {
        this.korisnikId = korisnikId;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public TipKorisnika getTipKorisnika() {
        return tipKorisnika;
    }

    public void setTipKorisnika(TipKorisnika tipKorisnika) {
        this.tipKorisnika = tipKorisnika;
    }

}
