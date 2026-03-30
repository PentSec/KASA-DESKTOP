package d0;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements y.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f74128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final URL f74129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f74130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private String f74131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private URL f74132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private volatile byte[] f74133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f74134h;

    public g(URL url) {
        this(url, h.f74136b);
    }

    private byte[] d() {
        if (this.f74133g == null) {
            this.f74133g = c().getBytes(y.b.f92954a);
        }
        return this.f74133g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f74131e)) {
            String string = this.f74130d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) r0.i.d(this.f74129c)).toString();
            }
            this.f74131e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f74131e;
    }

    private URL g() throws MalformedURLException {
        if (this.f74132f == null) {
            this.f74132f = new URL(f());
        }
        return this.f74132f;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f74130d;
        return str != null ? str : ((URL) r0.i.d(this.f74129c)).toString();
    }

    public Map<String, String> e() {
        return this.f74128b.a();
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f74128b.equals(gVar.f74128b);
    }

    public URL h() throws MalformedURLException {
        return g();
    }

    @Override // y.b
    public int hashCode() {
        if (this.f74134h == 0) {
            int iHashCode = c().hashCode();
            this.f74134h = iHashCode;
            this.f74134h = (iHashCode * 31) + this.f74128b.hashCode();
        }
        return this.f74134h;
    }

    public String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.f74136b);
    }

    public g(URL url, h hVar) {
        this.f74129c = (URL) r0.i.d(url);
        this.f74130d = null;
        this.f74128b = (h) r0.i.d(hVar);
    }

    public g(String str, h hVar) {
        this.f74129c = null;
        this.f74130d = r0.i.b(str);
        this.f74128b = (h) r0.i.d(hVar);
    }
}
