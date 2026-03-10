package com.omeralkan.javasonarquberefactoring;

import org.springframework.stereotype.Service;
import java.math.BigInteger;

@Service
public class IbanDogrulamaServisi {

    public boolean ibanKontrolEt(String ibanAdresi) {
        if (ibanAdresi == null) {
            return false;
        }
        String temizIban = ibanAdresi.replace(" ", "");
        if (temizIban.length() == 26) {
            if (temizIban.startsWith("TR")) {

                String ilkDort = temizIban.substring(0, 4);
                String kalanKisim = temizIban.substring(4);
                String yeniSiralama = kalanKisim + ilkDort;

                String sayisalIban = "";
                for (int i = 0; i < yeniSiralama.length(); i++) {
                    char karakter = yeniSiralama.charAt(i);

                    if (Character.isLetter(karakter)) {
                        int deger = Character.getNumericValue(karakter);
                        sayisalIban = sayisalIban + deger;
                    } else {
                        sayisalIban = sayisalIban + karakter;
                    }
                }
                BigInteger buyukSayi = new BigInteger(sayisalIban);
                BigInteger sonuc = buyukSayi.mod(new BigInteger("97"));

                if (sonuc.intValue() == 1) {
                    return true;
                } else {
                    return false;
                }

            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}