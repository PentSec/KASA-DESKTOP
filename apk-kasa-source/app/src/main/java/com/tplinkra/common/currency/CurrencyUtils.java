package com.tplinkra.common.currency;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.money.Currency;
import java.text.DecimalFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class CurrencyUtils {
    public static Double a(Double d11) {
        return Double.valueOf(new DecimalFormat("#.00").format(d11));
    }

    public static String b(Double d11, Currency currency) {
        return currency + SSLClient.WHITE_SPACE + Double.valueOf(new DecimalFormat("#.00").format(d11));
    }

    public static String c(Long l11, Currency currency) {
        return currency + SSLClient.WHITE_SPACE + a(Double.valueOf(Double.valueOf(l11.longValue()).doubleValue() / 100.0d));
    }

    public static String getSymbol() {
        return java.util.Currency.getInstance(Locale.getDefault()).getSymbol(Locale.getDefault());
    }
}
