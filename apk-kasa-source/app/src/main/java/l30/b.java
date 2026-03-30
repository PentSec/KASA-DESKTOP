package l30;

import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: CookieStore.java */
/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void a();

    List<Cookie> b(HttpUrl httpUrl);

    boolean c();

    void d(HttpUrl httpUrl, List<Cookie> list);
}
