package j30;

import com.tplink.libtdp.bean.common.EnumEncryptType;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: IoTHTTPTransportParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends h30.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f79832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f79834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f79835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f79836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f79837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private EnumEncryptType f79839h;

    public c(String str, int i11, String str2, String str3, String str4, String str5, int i12, EnumEncryptType enumEncryptType) {
        this.f79832a = str;
        this.f79833b = i11;
        this.f79834c = str2;
        this.f79835d = str3;
        this.f79836e = str4;
        this.f79837f = str5;
        this.f79838g = i12;
        this.f79839h = enumEncryptType;
    }

    public String a() {
        return this.f79837f;
    }

    public String b() {
        return this.f79836e;
    }

    public EnumEncryptType c() {
        return this.f79839h;
    }

    public int d() {
        return this.f79838g;
    }

    public String e() {
        return this.f79835d;
    }

    public String f() {
        return SSLClient.HTTP_PREFIX + this.f79832a + SSLClient.COLON + this.f79833b;
    }

    public String g() {
        return this.f79834c;
    }
}
