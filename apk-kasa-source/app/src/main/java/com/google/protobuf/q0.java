package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0172a;
import com.google.protobuf.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RepeatedFieldBuilderV3.java */
/* JADX INFO: loaded from: classes2.dex */
public class q0<MType extends a, BType extends a.AbstractC0172a, IType extends h0> implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.b f9127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<MType> f9128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<r0<MType, BType, IType>> f9130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9131e;

    public q0(List<MType> list, boolean z11, a.b bVar, boolean z12) {
        this.f9128b = list;
        this.f9129c = z11;
        this.f9127a = bVar;
        this.f9131e = z12;
    }

    private void f() {
        if (this.f9129c) {
            return;
        }
        this.f9128b = new ArrayList(this.f9128b);
        this.f9129c = true;
    }

    private MType g(int i11, boolean z11) {
        List<r0<MType, BType, IType>> list = this.f9130d;
        if (list == null) {
            return this.f9128b.get(i11);
        }
        r0<MType, BType, IType> r0Var = list.get(i11);
        return r0Var == null ? this.f9128b.get(i11) : z11 ? (MType) r0Var.b() : (MType) r0Var.d();
    }

    private void j() {
        a.b bVar;
        if (!this.f9131e || (bVar = this.f9127a) == null) {
            return;
        }
        bVar.a();
        this.f9131e = false;
    }

    @Override // com.google.protobuf.a.b
    public void a() {
        j();
    }

    public q0<MType, BType, IType> b(Iterable<? extends MType> iterable) {
        int size;
        Iterator<? extends MType> it = iterable.iterator();
        while (it.hasNext()) {
            w.a(it.next());
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() == 0) {
                return this;
            }
            size = collection.size();
        } else {
            size = -1;
        }
        f();
        if (size >= 0) {
            List<MType> list = this.f9128b;
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        Iterator<? extends MType> it2 = iterable.iterator();
        while (it2.hasNext()) {
            c(it2.next());
        }
        j();
        h();
        return this;
    }

    public q0<MType, BType, IType> c(MType mtype) {
        w.a(mtype);
        f();
        this.f9128b.add(mtype);
        List<r0<MType, BType, IType>> list = this.f9130d;
        if (list != null) {
            list.add(null);
        }
        j();
        h();
        return this;
    }

    public List<MType> d() {
        boolean z11;
        this.f9131e = true;
        boolean z12 = this.f9129c;
        if (!z12 && this.f9130d == null) {
            return this.f9128b;
        }
        if (!z12) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f9128b.size()) {
                    z11 = true;
                    break;
                }
                MType mtype = this.f9128b.get(i11);
                r0<MType, BType, IType> r0Var = this.f9130d.get(i11);
                if (r0Var != null && r0Var.b() != mtype) {
                    z11 = false;
                    break;
                }
                i11++;
            }
            if (z11) {
                return this.f9128b;
            }
        }
        f();
        for (int i12 = 0; i12 < this.f9128b.size(); i12++) {
            this.f9128b.set(i12, (MType) g(i12, true));
        }
        List<MType> listUnmodifiableList = Collections.unmodifiableList(this.f9128b);
        this.f9128b = listUnmodifiableList;
        this.f9129c = false;
        return listUnmodifiableList;
    }

    public void e() {
        this.f9127a = null;
    }

    public boolean i() {
        return this.f9128b.isEmpty();
    }

    private void h() {
    }
}
