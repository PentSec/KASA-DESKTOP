package l30;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: MemoryCookieStore.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f81710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j30.a f81711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, Cookie> f81712c = new ConcurrentHashMap<>();

    public c(j30.a aVar) {
        this.f81711b = aVar;
    }

    private void f(Cookie cookie) {
        if (cookie == null || TextUtils.equals(cookie.name(), "TP_SESSIONID") || (TextUtils.isEmpty(cookie.name()) && cookie.name().contains("SESSIONID"))) {
            this.f81711b.g();
            l();
        }
    }

    private String g(Cookie cookie) {
        if (cookie == null) {
            return "";
        }
        return cookie.name() + cookie.domain();
    }

    private boolean i(Cookie cookie) {
        return cookie == null || cookie.expiresAt() < System.currentTimeMillis();
    }

    private boolean j(Cookie cookie) {
        if (cookie == null) {
            return false;
        }
        String strG = g(cookie);
        if (!this.f81712c.containsKey(strG)) {
            return false;
        }
        this.f81712c.remove(strG);
        f(cookie);
        return true;
    }

    @Override // l30.b
    public void a() {
        this.f81711b.g();
        k();
    }

    @Override // l30.b
    public List<Cookie> b(HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList();
        for (Cookie cookie : this.f81712c.values()) {
            if (i(cookie)) {
                j(cookie);
            } else {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    @Override // l30.b
    public boolean c() {
        return this.f81711b.f();
    }

    @Override // l30.b
    public void d(HttpUrl httpUrl, List<Cookie> list) {
        for (Cookie cookie : list) {
            if (!i(cookie)) {
                e(httpUrl, cookie);
            }
        }
    }

    public void e(HttpUrl httpUrl, Cookie cookie) {
        if (cookie == null) {
            return;
        }
        this.f81712c.put(g(cookie), cookie);
    }

    public String h() {
        return this.f81710a;
    }

    public boolean k() {
        this.f81712c.clear();
        return true;
    }

    public void l() {
        this.f81710a = null;
    }

    public void m(String str) {
        this.f81710a = str;
    }
}
