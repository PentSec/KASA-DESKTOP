package a30;

import com.google.gson.j;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: CommonUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static DateFormat f90a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f91b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f92c;

    public static <T> List<T> a(com.google.gson.e eVar) {
        return JsonUtils.c(eVar);
    }

    public static String b(j jVar, String str) {
        if (jVar != null && jVar.v(str)) {
            return jVar.s(str).j();
        }
        return null;
    }

    public static void c(String str, String str2) {
        f91b = str;
        f92c = str2;
    }

    public static Date d(String str) throws ParseException {
        return f90a.parse(str);
    }
}
