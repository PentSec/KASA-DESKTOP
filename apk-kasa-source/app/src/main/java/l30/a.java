package l30;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: CookieJarImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements CookieJar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f81709a;

    public a(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("cookieStore can not be null.");
        }
        this.f81709a = bVar;
    }

    @Override // okhttp3.CookieJar
    @NonNull
    public synchronized List<Cookie> loadForRequest(@NonNull HttpUrl httpUrl) {
        if (!this.f81709a.c()) {
            return new ArrayList();
        }
        List<Cookie> listB = this.f81709a.b(httpUrl);
        if (listB == null) {
            listB = new ArrayList<>();
        }
        if (listB.isEmpty()) {
            this.f81709a.a();
        }
        return listB;
    }

    @Override // okhttp3.CookieJar
    public synchronized void saveFromResponse(@NonNull HttpUrl httpUrl, @NonNull List<Cookie> list) {
        this.f81709a.d(httpUrl, list);
    }
}
