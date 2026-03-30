package vc0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VodStreamConnectionInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f91367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<e> f91368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f91369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f91370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f91371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f91372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f91373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f91374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f91375i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f91376j = 0;

    public void a(e vodStreamConnection) {
        if (this.f91368b == null) {
            this.f91368b = new ArrayList();
        }
        this.f91368b.add(vodStreamConnection);
    }

    public int b() {
        return this.f91369c;
    }

    public int c() {
        return this.f91376j;
    }

    public long d() {
        return this.f91373g;
    }

    public int[] e() {
        return this.f91371e;
    }

    public String f() {
        return this.f91370d;
    }

    public long g() {
        return this.f91372f;
    }

    public d h() {
        return this.f91367a;
    }

    public List<e> i() {
        return this.f91368b;
    }

    public boolean j() {
        return this.f91375i;
    }

    public boolean k() {
        return this.f91374h;
    }

    public void l() {
        this.f91375i = true;
    }

    public void m(int clientId) {
        this.f91369c = clientId;
    }

    public void n(int connectionResult) {
        this.f91376j = connectionResult;
    }

    public void o(long endTime) {
        this.f91373g = endTime;
    }

    public void p(int[] eventType) {
        this.f91371e = eventType;
    }

    public void q(boolean retry) {
        this.f91375i = retry;
    }

    public void r(String scale) {
        this.f91370d = scale;
    }

    public void s(long startTime) {
        this.f91372f = startTime;
    }

    public void t(d streamConnectionCallBack) {
        this.f91367a = streamConnectionCallBack;
    }

    public void u(boolean supportFilter) {
        this.f91374h = supportFilter;
    }
}
