package g80;

import java.util.Locale;

/* JADX INFO: compiled from: TapoLocaleUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class t {
    public static boolean a() {
        Locale locale = Locale.getDefault();
        String country = locale.getCountry();
        return "ru".equalsIgnoreCase(locale.getLanguage()) || "RU".equalsIgnoreCase(country) || "BY".equalsIgnoreCase(country) || "KZ".equalsIgnoreCase(country);
    }

    public static boolean b() {
        Locale locale = Locale.getDefault();
        return "ko".equalsIgnoreCase(locale.getLanguage()) || "KR".equalsIgnoreCase(locale.getCountry());
    }

    public static boolean c() {
        return "RU".equalsIgnoreCase(Locale.getDefault().getCountry()) || ((u10.a.g() == null || u10.a.g().e() == null) ? false : "RU".equalsIgnoreCase(u10.a.g().e().getCountryCode()));
    }

    public static String d() {
        return r10.e.a(Locale.getDefault());
    }

    public static String e(Locale locale) {
        return r10.e.a(locale);
    }
}
