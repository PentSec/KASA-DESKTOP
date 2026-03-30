package ql;

import com.tplink.hellotp.features.powerstats.CallType;

/* JADX INFO: compiled from: StatsInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f87236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f87237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f87238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f87239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f87240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CallType f87241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f87242g;

    public b(a aVar, CallType callType) {
        this.f87242g = true;
        this.f87236a = aVar.d();
        this.f87237b = aVar.f();
        this.f87238c = aVar.c();
        this.f87239d = aVar.e();
        this.f87240e = aVar.b();
        this.f87241f = callType;
    }

    private double a(double d11) {
        return d11 / 1000.0d;
    }

    private double g(double d11) {
        return this.f87242g ? a(d11) : d11;
    }

    private double h(double d11) {
        return d11 / 60.0d;
    }

    public double b() {
        return this.f87241f == CallType.energy ? g(this.f87240e) : h(this.f87240e);
    }

    public double c() {
        return this.f87241f == CallType.energy ? g(this.f87238c) : h(this.f87238c);
    }

    public double d() {
        return this.f87241f == CallType.energy ? g(this.f87236a) : h(this.f87236a);
    }

    public double e() {
        return this.f87241f == CallType.energy ? g(this.f87239d) : h(this.f87239d);
    }

    public double f() {
        return this.f87241f == CallType.energy ? g(this.f87237b) : h(this.f87237b);
    }

    public b(a aVar, CallType callType, boolean z11) {
        this.f87242g = true;
        this.f87236a = aVar.d();
        this.f87237b = aVar.f();
        this.f87238c = aVar.c();
        this.f87239d = aVar.e();
        this.f87240e = aVar.b();
        this.f87241f = callType;
        this.f87242g = z11;
    }
}
