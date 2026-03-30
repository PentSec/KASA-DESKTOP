package me0;

import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: SSH2TransportParams.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f82860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f82861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SocketFactory f82862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f82863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f82864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f82865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f82866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f82867i;

    public c(le0.d dVar) {
        this.f82861c = 22;
        this.f82865g = "127.0.0.1";
        this.f82866h = TDPDefine.TDP_SERVER_PORT;
        this.f82867i = -1;
        this.f82860b = dVar.o();
        this.f82863e = dVar.s();
        this.f82864f = dVar.l();
        if (dVar.p() != -1) {
            this.f82861c = dVar.p();
        }
        if (dVar.q() != null) {
            this.f82865g = dVar.q();
        }
        if (dVar.r() != -1) {
            this.f82866h = dVar.r();
        }
        this.f82862d = dVar.m();
        this.f82867i = dVar.n();
    }

    public String c() {
        return this.f82864f;
    }

    public SocketFactory d() {
        return this.f82862d;
    }

    public int e() {
        return this.f82867i;
    }

    public String f() {
        return this.f82860b;
    }

    public int g() {
        return this.f82861c;
    }

    public String h() {
        return this.f82863e;
    }
}
