package wj0;

import gk0.h;
import gk0.i;
import gk0.k;

/* JADX INFO: loaded from: classes8.dex */
public class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gk0.b f92180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f92181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f92182g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gk0.a f92183i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i[] f92184k;

    public b(int i11, int i12, gk0.b bVar, i iVar, gk0.a aVar, h hVar, String str) {
        super(true, str);
        this.f92178c = i11;
        this.f92179d = i12;
        this.f92180e = bVar;
        this.f92181f = iVar;
        this.f92183i = aVar;
        this.f92182g = hVar;
        this.f92184k = new k(bVar, iVar).c();
    }

    public gk0.b c() {
        return this.f92180e;
    }

    public i d() {
        return this.f92181f;
    }

    public gk0.a e() {
        return this.f92183i;
    }

    public int f() {
        return this.f92179d;
    }

    public int g() {
        return this.f92178c;
    }

    public h h() {
        return this.f92182g;
    }

    public i[] i() {
        return this.f92184k;
    }

    public b(int i11, int i12, gk0.b bVar, i iVar, h hVar, String str) {
        this(i11, i12, bVar, iVar, gk0.c.a(bVar, iVar), hVar, str);
    }
}
