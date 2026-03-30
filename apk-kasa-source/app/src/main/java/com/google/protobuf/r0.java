package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0172a;
import com.google.protobuf.h0;

/* JADX INFO: compiled from: SingleFieldBuilderV3.java */
/* JADX INFO: loaded from: classes2.dex */
public class r0<MType extends a, BType extends a.AbstractC0172a, IType extends h0> implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.b f9133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BType f9134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MType f9135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9136d;

    public r0(MType mtype, a.b bVar, boolean z11) {
        this.f9135c = (MType) w.a(mtype);
        this.f9133a = bVar;
        this.f9136d = z11;
    }

    private void f() {
        a.b bVar;
        if (this.f9134b != null) {
            this.f9135c = null;
        }
        if (!this.f9136d || (bVar = this.f9133a) == null) {
            return;
        }
        bVar.a();
        this.f9136d = false;
    }

    @Override // com.google.protobuf.a.b
    public void a() {
        f();
    }

    public MType b() {
        this.f9136d = true;
        return (MType) d();
    }

    public BType c() {
        if (this.f9134b == null) {
            BType btype = (BType) this.f9135c.newBuilderForType(this);
            this.f9134b = btype;
            btype.x(this.f9135c);
            this.f9134b.s();
        }
        return this.f9134b;
    }

    public MType d() {
        if (this.f9135c == null) {
            this.f9135c = (MType) this.f9134b.b();
        }
        return this.f9135c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.r0<MType, BType, IType> e(MType r3) {
        /*
            r2 = this;
            BType extends com.google.protobuf.a$a r0 = r2.f9134b
            if (r0 != 0) goto Lf
            MType extends com.google.protobuf.a r0 = r2.f9135c
            com.google.protobuf.e0 r1 = r0.getDefaultInstanceForType()
            if (r0 != r1) goto Lf
            r2.f9135c = r3
            goto L16
        Lf:
            com.google.protobuf.a$a r0 = r2.c()
            r0.x(r3)
        L16:
            r2.f()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.r0.e(com.google.protobuf.a):com.google.protobuf.r0");
    }

    public r0<MType, BType, IType> g(MType mtype) {
        this.f9135c = (MType) w.a(mtype);
        BType btype = this.f9134b;
        if (btype != null) {
            btype.r();
            this.f9134b = null;
        }
        f();
        return this;
    }
}
