package c90;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: RobotHttpsTransportParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class o extends y80.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1858e;

    public o(String str, String str2, int i11, String str3, String str4) {
        this.f1854a = str;
        this.f1855b = str2;
        this.f1856c = i11;
        this.f1857d = str3;
        this.f1858e = str4;
    }

    public String a() {
        return this.f1854a;
    }

    public String b() {
        return this.f1858e;
    }

    public String c() {
        return SSLClient.HTTPS_PREFIX + this.f1855b + SSLClient.COLON + this.f1856c;
    }

    public String d() {
        return this.f1857d;
    }
}
