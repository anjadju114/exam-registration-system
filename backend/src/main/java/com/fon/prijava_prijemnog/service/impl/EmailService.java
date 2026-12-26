package com.fon.prijava_prijemnog.service.impl;

import com.fon.prijava_prijemnog.dto.PrijavaDTO;
import com.fon.prijava_prijemnog.dto.StavkaPrijaveDTO;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Value;

@Service
public class EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    @Autowired
    private UplatnicaPdfService uplatnicaPdfService;

    @Value("${spring.mail.username:}")
    private String posiljalac;

    public void posaljiUplatnicu(PrijavaDTO prijava) {
        if (mailSender == null) return;
        if (prijava.getKorisnikDTO() == null) return;

        String emailKandidata = prijava.getKorisnikDTO().getEmail();
        if (emailKandidata == null || emailKandidata.isEmpty()) return;

        try {
            MimeMessage poruka = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(poruka, true, "UTF-8");

            helper.setFrom(posiljalac);
            helper.setTo(emailKandidata);
            helper.setSubject("Potvrda prijave za probni prijemni ispit - prijava br. " + prijava.getPrijavaId());

            String imeKandidata = prijava.getKorisnikDTO().getIme() + " " + prijava.getKorisnikDTO().getPrezime();
            String datumPrijave = prijava.getDatumPrijave().format(DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm"));

            StringBuilder sb = new StringBuilder();
            sb.append("<div style='font-family: Arial, sans-serif; color: #333;"+ " max-width: 600px; padding: 20px;'>");

            sb.append("<p>Postovani/a <strong>").append(imeKandidata).append("</strong>,</p>");
            sb.append("<p>Uspesno ste se prijavili za probni prijemni ispit. U nastavku su detalji Vase prijave:</p>");

            sb.append("<table style='width: 100%; margin-bottom: 20px;'>");
            sb.append("<tr><td><strong>Broj prijave:</strong></td><td>").append(prijava.getPrijavaId()).append("</td></tr>");
            sb.append("<tr><td><strong>Datum prijave:</strong></td><td>").append(datumPrijave).append("</td></tr>");
            sb.append("<tr><td><strong>Ukupan iznos za uplatu:</strong></td><td>").append(prijava.getUkupnaCena()).append(" RSD</td></tr>");
            sb.append("</table>");
            sb.append("</div>");
            
            sb.append("Ovaj mejl je generisan automatski.<br>");
            sb.append("<strong>Fakultet organizacionih nauka</strong>");
            sb.append("</p></div>");

            helper.setText(sb.toString(), true);

            byte[] pdf = uplatnicaPdfService.generisiUplatnicu(prijava);
            helper.addAttachment("uplatnica-" + prijava.getPrijavaId() + ".pdf", new ByteArrayResource(pdf));

            mailSender.send(poruka);
            System.out.println("Potvrda prijave sa uplatnicom poslata na " + emailKandidata);

        } catch (Exception e) {
            System.err.println("Greska prilikom slanja uplatnice: " + e.getMessage());
        }
    }
}
