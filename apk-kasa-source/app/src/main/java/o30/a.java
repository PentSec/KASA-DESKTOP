package o30;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import l30.b;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: KLAPCookieStore.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\u000f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016J\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0019"}, d2 = {"Lo30/a;", "Ll30/b;", "Lokhttp3/Cookie;", "cookie", "", "h", "g", "", "f", "Lokhttp3/HttpUrl;", "httpUrl", "Lpf0/j;", "e", "", "cookies", "d", "", "b", "a", "c", "i", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "<init>", "()V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ConcurrentHashMap<String, Cookie> cookies = new ConcurrentHashMap<>();

    private final String f(Cookie cookie) {
        if (cookie == null) {
            return "";
        }
        return cookie.name() + cookie.domain();
    }

    private final boolean g(Cookie cookie) {
        return cookie == null || cookie.expiresAt() < System.currentTimeMillis();
    }

    private final boolean h(Cookie cookie) {
        if (cookie == null) {
            return false;
        }
        String strF = f(cookie);
        if (!this.cookies.containsKey(strF)) {
            return false;
        }
        this.cookies.remove(strF);
        return true;
    }

    @Override // l30.b
    public void a() {
        i();
    }

    @Override // l30.b
    public List<Cookie> b(HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList();
        Collection<Cookie> collectionValues = this.cookies.values();
        j.g(collectionValues, "cookies.values");
        for (Cookie cookie : collectionValues) {
            if (g(cookie)) {
                h(cookie);
            } else {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    @Override // l30.b
    public boolean c() {
        return true;
    }

    @Override // l30.b
    public void d(HttpUrl httpUrl, List<Cookie> list) {
        if (list != null) {
            for (Cookie cookie : list) {
                if (!g(cookie)) {
                    e(httpUrl, cookie);
                }
            }
        }
    }

    public void e(HttpUrl httpUrl, Cookie cookie) {
        if (cookie == null) {
            return;
        }
        this.cookies.put(f(cookie), cookie);
    }

    public boolean i() {
        this.cookies.clear();
        return true;
    }
}
