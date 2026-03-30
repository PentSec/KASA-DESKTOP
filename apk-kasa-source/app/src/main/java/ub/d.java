package ub;

import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: ViewMoreActivityItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements fa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f90702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f90703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f90704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f90705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f90706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f90707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f90708h;

    public DeviceContext a() {
        return this.f90706f;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.f90707g = z11;
    }

    @Override // fa.b
    public boolean c() {
        return this.f90707g;
    }

    @Override // fa.b
    public boolean d() {
        return this.f90708h;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.f90708h = z11;
    }

    @Override // fa.b
    public String f() {
        return this.f90702b;
    }

    @Override // fa.b
    public String g() {
        return this.f90701a;
    }

    @Override // fa.b
    public long getTimestamp() {
        return this.f90703c;
    }

    public String h() {
        return this.f90704d;
    }

    public boolean i() {
        return this.f90705e;
    }

    public void j(DeviceContext deviceContext) {
        this.f90706f = deviceContext;
    }

    public void k(String str) {
        this.f90702b = str;
    }

    public void l(String str) {
        this.f90701a = str;
    }

    public void m(String str) {
        this.f90704d = str;
    }

    public void n(boolean z11) {
        this.f90705e = z11;
    }

    public void o(long j11) {
        this.f90703c = j11;
    }
}
