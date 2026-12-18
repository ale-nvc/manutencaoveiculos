package com.ifpa.manutencaoveiculos.service;

import com.ifpa.manutencaoveiculos.model.ItemManutencao;
import com.ifpa.manutencaoveiculos.model.ServicoPeca;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class PreventivaService {

    public void preencherPrevisoes(ItemManutencao item, ServicoPeca servico, int kmAtualManutencao, String dataRealizacao) {
        if (servico.getIntervaloKmPadrao() != null && servico.getIntervaloKmPadrao() > 0) {
            item.setProximaKmPrevista(kmAtualManutencao + servico.getIntervaloKmPadrao());
        } else {
            item.setProximaKmPrevista(null);
        }

        if (servico.getIntervaloMesesPadrao() != null && servico.getIntervaloMesesPadrao() > 0) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                Date base = sdf.parse(dataRealizacao);
                Calendar cal = Calendar.getInstance();
                if (base != null) {
                    cal.setTime(base);
                    cal.add(Calendar.MONTH, servico.getIntervaloMesesPadrao());
                    item.setProximaDataPrevista(sdf.format(cal.getTime()));
                }
            } catch (Exception e) {
                item.setProximaDataPrevista(null);
            }
        } else {
            item.setProximaDataPrevista(null);
        }
    }
}