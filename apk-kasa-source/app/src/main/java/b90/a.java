package b90;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: CookieJarWrapper.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements CookieJar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<b> f1105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1106b;

    public a(@NonNull b bVar, @NonNull String str) {
        this.f1105a = new WeakReference<>(bVar);
        this.f1106b = str;
    }

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(@NonNull HttpUrl httpUrl) {
        b bVar = this.f1105a.get();
        ArrayList arrayList = new ArrayList();
        if (bVar != null) {
            Map<String, String> mapC = bVar.c(this.f1106b);
            String strB = bVar.b(this.f1106b);
            if (mapC != null) {
                for (Map.Entry<String, String> entry : mapC.entrySet()) {
                    arrayList.add(new Cookie.Builder().name(entry.getKey()).value(entry.getValue()).domain(strB).build());
                }
            }
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(@NonNull HttpUrl httpUrl, @NonNull List<Cookie> list) {
        b bVar = this.f1105a.get();
        if (bVar != null) {
            for (Cookie cookie : list) {
                bVar.a(this.f1106b, cookie.name(), cookie.value());
            }
        }
    }
}
