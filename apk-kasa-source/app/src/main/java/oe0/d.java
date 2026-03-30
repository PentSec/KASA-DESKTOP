package oe0;

import com.tplink.tpble.EnumBLEStatus;

/* JADX INFO: compiled from: BLEClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f84100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f84101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f84102c;

    public d(j jVar, b bVar) {
        this.f84100a = jVar;
        this.f84101b = bVar;
    }

    public void a() {
        this.f84100a = null;
        this.f84101b = null;
        g gVar = this.f84102c;
        if (gVar != null) {
            gVar.z();
            this.f84102c = null;
        }
    }

    @Override // oe0.b
    public void b(h hVar, EnumBLEStatus enumBLEStatus) {
        b bVar = this.f84101b;
        if (bVar != null) {
            bVar.b(hVar, enumBLEStatus);
        }
    }

    public ze0.q<h> c() {
        g gVar = new g(this.f84100a, this);
        this.f84102c = gVar;
        return ze0.q.h0(gVar).P(new df0.l() { // from class: oe0.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((g) obj).y();
            }
        }).o0(jf0.a.c());
    }

    public void d() {
        g gVar = this.f84102c;
        if (gVar != null) {
            gVar.G();
        }
    }

    @Override // oe0.b
    public void e(byte[] bArr) {
        b bVar = this.f84101b;
        if (bVar != null) {
            bVar.e(bArr);
        }
    }

    public ze0.q<h> f(byte[] bArr) {
        g gVar = this.f84102c;
        if (gVar == null) {
            return ze0.q.h0(new h(14));
        }
        gVar.K(bArr);
        return ze0.q.h0(new h(0));
    }
}
