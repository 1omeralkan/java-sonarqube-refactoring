package com.omeralkan.javasonarquberefactoring;

import org.springframework.stereotype.Service;
import java.math.BigInteger;

@Service
public class IbanDogrulamaServisi {

    private static final int TR_IBAN_LENGTH = 26;
    private static final String TR_PREFIX = "TR";
    private static final BigInteger MOD_97 = BigInteger.valueOf(97);
    private static final int EXPECTED_MOD_RESULT = 1;

    public boolean ibanKontrolEt(String ibanAdresi) {
        if (ibanAdresi == null) {
            return false;
        }

        String temizIban = ibanAdresi.replace(" ", "");
        if (temizIban.length() != TR_IBAN_LENGTH || !temizIban.startsWith(TR_PREFIX)) {
            return false;
        }

        String ilkDort = temizIban.substring(0, 4);
        String kalanKisim = temizIban.substring(4);
        String yeniSiralama = kalanKisim + ilkDort;

        StringBuilder sayisalIbanBuilder = new StringBuilder();
        for (int i = 0; i < yeniSiralama.length(); i++) {
            char karakter = yeniSiralama.charAt(i);

            if (Character.isLetter(karakter)) {
                sayisalIbanBuilder.append(Character.getNumericValue(karakter));
            } else {
                sayisalIbanBuilder.append(karakter);
            }
        }

        BigInteger buyukSayi = new BigInteger(sayisalIbanBuilder.toString());
        BigInteger sonuc = buyukSayi.mod(MOD_97);

        return sonuc.intValue() == EXPECTED_MOD_RESULT;
    }
}