package com.example.pollai.produzione;

import com.example.pollai.pollaio.Pollaio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ProduzioneService {
    @Autowired
    private ProduzioneDAO produzioneDAO;

    public DatiProduzione createProduzione(Pollaio pollaio){
        DatiProduzione produzione = new DatiProduzione();
        produzione.setPollaio(pollaio);
        pollaio.setProduzione(produzione);
        return produzioneDAO.save(produzione);
    }

    public DatiProduzione aggiornaUovaGiorno(int uova, DatiProduzione produzione, LocalDate date){
        produzione.aggiungiUova(date, uova);
        return produzioneDAO.save(produzione);
    }

    public int getProduzionePeriodo(LocalDate date, DatiProduzione produzione){
        return produzioneDAO.sumUovaAfterDate(produzione.getId(), date);
    }

}
