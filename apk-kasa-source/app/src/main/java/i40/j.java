package i40;

import android.content.Context;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: TPASharedPreferences.java */
/* JADX INFO: loaded from: classes6.dex */
public class j extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j f77809c;

    private j(Context context, String str) {
        super(context, str);
    }

    private String i() {
        return b("server_url_map", "");
    }

    public static j j(Context context) {
        if (f77809c == null) {
            synchronized (j.class) {
                if (f77809c == null) {
                    f77809c = new j(context, "tpa_sp");
                }
            }
        }
        return f77809c;
    }

    private void q(String str) {
        d("server_url_map", str);
    }

    public String e() {
        return b("account_id", "");
    }

    public long f() {
        return a("aes_generate_time", -1L);
    }

    public String g() {
        return b("app_version", "");
    }

    public String h(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Gson gson = new Gson();
        String strI = i();
        if (!strI.isEmpty() && (str2 = (String) ((LinkedHashMap) gson.l(strI, linkedHashMap.getClass())).get(str)) != null && !str2.isEmpty()) {
            String[] strArrSplit = str2.split("\\|");
            return (strArrSplit.length != 2 || strArrSplit[1].isEmpty() || h.h(strArrSplit[1], h.f(), 1)) ? "" : strArrSplit[0];
        }
        return "";
    }

    public String k() {
        return b("os_version", "");
    }

    public String l() {
        return b("uuid", "");
    }

    public void m(String str) {
        d("account_id", str);
    }

    public void n(long j11) {
        c("aes_generate_time", j11);
    }

    public void o(String str) {
        d("app_version", str);
    }

    public void p(String str, String str2) {
        String str3 = str2 + "|" + h.f();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Gson gson = new Gson();
        String strI = i();
        if (!strI.isEmpty()) {
            linkedHashMap = (LinkedHashMap) gson.l(strI, linkedHashMap.getClass());
            if (linkedHashMap.size() > 2) {
                linkedHashMap.remove(((Map.Entry) linkedHashMap.entrySet().iterator().next()).getKey());
            }
        }
        linkedHashMap.put(str, str3);
        q(gson.u(linkedHashMap));
    }

    public void r(String str) {
        d("os_version", str);
    }

    public void s(String str) {
        d("uuid", str);
    }
}
