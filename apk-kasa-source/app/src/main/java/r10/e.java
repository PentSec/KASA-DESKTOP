package r10;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: TapoLocaleHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f87439a = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f87440b = Arrays.asList("ar_SA", "bg_BG", "cs_CZ", "da_DK", "de_DE", "el_GR", "en_US", "es_ES", "es_MX", "fi_FI", "fr_FR", "he_IL", "hu_HU", "id_ID", "it_IT", "ja_JP", "kk_KZ", "ko_KR", "lv_LV", "ms_MY", "nb_NO", "nl_NL", "pl_PL", "pt_BR", "pt_PT", "ro_RO", "ru_RU", "sk_SK", "sv_SE", "th_TH", "tr_TR", "uk_UA", "vi_VN", "zh_CN", "zh_TW");

    public static String a(Locale locale) {
        String str = "en_US";
        if (locale == null) {
            return "en_US";
        }
        String str2 = locale.getLanguage() + "_" + locale.getCountry();
        String language = locale.getLanguage();
        qb0.a.d(f87439a, "matchCloudEmailLocale, formatLocale = " + str2);
        List<String> list = f87440b;
        int iIndexOf = list.indexOf(str2);
        if (iIndexOf >= 0 && iIndexOf < list.size()) {
            str = list.get(iIndexOf);
        } else if ("in".equalsIgnoreCase(language)) {
            str = "id_ID";
        } else if (language != null) {
            Iterator<String> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                String strSubstring = next.substring(0, 2);
                if ("pt".equalsIgnoreCase(language)) {
                    str = "pt_PT";
                    break;
                }
                if ("es".equalsIgnoreCase(language)) {
                    str = "es_ES";
                    break;
                }
                if (strSubstring.equalsIgnoreCase(language)) {
                    str = next;
                    break;
                }
            }
        }
        qb0.a.d(f87439a, "matchCloudEmailLocale, after match, targetLocale = " + str);
        return str;
    }
}
