package yr;

import android.content.Context;
import android.location.Address;
import com.tplinkra.common.utils.TextUtils;
import java.util.Currency;
import java.util.Locale;

/* JADX INFO: compiled from: PriceUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static String a(Context context) {
        return b(null, context);
    }

    public static String b(Address address, Context context) {
        String countryCode = address != null ? address.getCountryCode() : null;
        if (TextUtils.a(countryCode)) {
            countryCode = ap.a.a(context);
        }
        if (TextUtils.a(countryCode)) {
            countryCode = zd0.b.f();
        }
        return (TextUtils.a(countryCode) || !c(countryCode)) ? "$" : Currency.getInstance(new Locale(Locale.getDefault().getLanguage(), countryCode)).getSymbol();
    }

    private static boolean c(String str) {
        return org.apache.commons.lang.e.c(str) && str.length() == 2;
    }
}
