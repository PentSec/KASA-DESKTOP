package y20;

import com.tplink.libtpmediastatistics.SSLClient;
import u20.a8;

/* JADX INFO: compiled from: LocalTransportParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class z extends a8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f93028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f93030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f93031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f93032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f93033f;

    public z(String str, int i11, String str2, String str3, String str4, String str5) {
        this.f93028a = str;
        this.f93029b = i11;
        this.f93030c = str2;
        this.f93031d = str3;
        this.f93032e = str4;
        this.f93033f = str5;
    }

    public String a() {
        return this.f93032e;
    }

    public String b() {
        return this.f93033f;
    }

    public String c() {
        return this.f93031d;
    }

    public String d() {
        return SSLClient.HTTPS_PREFIX + this.f93028a + SSLClient.COLON + this.f93029b;
    }

    public void e(String str) {
        this.f93031d = str;
    }
}
