package le0;

import com.tplink.tmp.enumerate.EnumTMPTransportType;

/* JADX INFO: compiled from: TMPBLEClientParams.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f81828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f81829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f81830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f81831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f81832j;

    public b(String str, String str2, String str3, String str4, int i11) {
        this(str, str2, str3, str4, i11, -1);
    }

    @Override // le0.c
    public ne0.b f() {
        return (this.f81828f == null || this.f81829g == null || this.f81830h == null || this.f81831i == null || this.f81832j < 20) ? new ne0.b(-1012) : new ne0.b();
    }

    public String l() {
        return this.f81828f;
    }

    public int m() {
        return this.f81832j;
    }

    public String n() {
        return this.f81830h;
    }

    public String o() {
        return this.f81829g;
    }

    public String p() {
        return this.f81831i;
    }

    public void q(String str) {
        this.f81828f = str;
    }

    public b(String str, String str2, String str3, String str4, int i11, int i12) {
        this.f81828f = str;
        this.f81829g = str2;
        this.f81830h = str3;
        this.f81831i = str4;
        this.f81832j = i11;
        k(EnumTMPTransportType.TRANSPORT_TYPE_BLE);
        h(i12);
    }
}
