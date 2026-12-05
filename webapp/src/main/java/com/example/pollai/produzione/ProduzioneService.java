package com.example.pollai.produzione;

import com.example.pollai.pollaio.Pollaio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ProduzioneService {
    @Autowired
    private ProduzioneDAO produzioneDAO;

    public DatiProduzione createProduzione(final Pollaio pollaio){
        final DatiProduzione produzione = new DatiProduzione();
        produzione.setPollaio(pollaio);
        pollaio.setProduzione(produzione);
        return produzioneDAO.save(produzione);
    }

    public DatiProduzione aggiornaUovaGiorno(final int uova, final DatiProduzione produzione, final LocalDate date){
        produzione.aggiungiUova(date, uova);
        return produzioneDAO.save(produzione);
    }

    public int getProduzionePeriodo(final LocalDate date, final DatiProduzione produzione){
        return produzioneDAO.sumUovaAfterDate(produzione.getId(), date);
    }

}
