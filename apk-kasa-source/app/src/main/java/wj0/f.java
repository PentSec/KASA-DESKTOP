package wj0;

import gk0.h;
import gk0.i;
import gk0.k;

/* JADX INFO: loaded from: classes8.dex */
public class f extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f92188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gk0.b f92190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f92191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gk0.a f92192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f92193g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f92194i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gk0.a f92195k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i[] f92196o;

    public f(int i11, int i12, gk0.b bVar, i iVar, h hVar, h hVar2, gk0.a aVar) {
        super(true, null);
        this.f92189c = i12;
        this.f92188b = i11;
        this.f92190d = bVar;
        this.f92191e = iVar;
        this.f92192f = aVar;
        this.f92193g = hVar;
        this.f92194i = hVar2;
        this.f92195k = gk0.c.a(bVar, iVar);
        this.f92196o = new k(bVar, iVar).c();
    }

    public gk0.b b() {
        return this.f92190d;
    }

    public i c() {
        return this.f92191e;
    }

    public gk0.a d() {
        return this.f92195k;
    }

    public int e() {
        return this.f92189c;
    }

    public int f() {
        return this.f92188b;
    }

    public h g() {
        return this.f92193g;
    }

    public h h() {
        return this.f92194i;
    }

    public i[] i() {
        return this.f92196o;
    }

    public gk0.a j() {
        return this.f92192f;
    }
}
