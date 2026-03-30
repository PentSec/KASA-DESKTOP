package i40;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f77805a = Arrays.asList("ar_SA", "bg_BG", "cs_CZ", "da_DK", "de_DE", "el_GR", "en_US", "es_ES", "es_MX", "fi_FI", "fr_FR", "he_IL", "hu_HU", "it_IT", "ja_JP", "ko_KR", "ms_MY", "nb_NO", "nl_NL", "pl_PL", "pt_BR", "pt_PT", "ro_RO", "ru_RU", "sk_SK", "sv_SE", "th_TH", "tr_TR", "uk_UA", "vi_VN", "zh_TW");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f77806b = Arrays.asList("en_US", "da_DK", "de_DE", "ru_RU", "fr_FR", "zh_TW", "fi_FI", "ko_KR", "nl_NL", "nb_NO", "pt_BR", "pt_PT", "ja_JP", "sv_SE", "es_ES", "it_IT");

    public static String a(Locale locale) {
        if (locale == null) {
            return "en_US";
        }
        String str = locale.getLanguage() + "_" + locale.getCountry();
        String language = locale.getLanguage();
        List<String> list = f77805a;
        int iIndexOf = list.indexOf(str);
        if (iIndexOf >= 0 && iIndexOf < list.size()) {
            return list.get(iIndexOf);
        }
        if (language == null) {
            return "en_US";
        }
        for (String str2 : list) {
            String strSubstring = str2.substring(0, 2);
            if ("pt".equalsIgnoreCase(language)) {
                return "pt_PT";
            }
            if ("es".equalsIgnoreCase(language)) {
                return "es_ES";
            }
            if (strSubstring.equalsIgnoreCase(language)) {
                return str2;
            }
        }
        return "en_US";
    }
}
