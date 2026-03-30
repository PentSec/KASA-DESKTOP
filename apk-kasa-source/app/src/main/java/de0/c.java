package de0;

import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: compiled from: TDPParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f74687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f74688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f74689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f74690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f74691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f74692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f74693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f74694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Class<T> f74695i;

    public c(byte b11, Class<T> cls) {
        this.f74688b = (short) 1;
        this.f74689c = "255.255.255.255";
        this.f74690d = TDPDefine.TDP_SERVER_PORT;
        this.f74691e = 8;
        this.f74692f = 300;
        this.f74693g = TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS;
        this.f74687a = b11;
        this.f74695i = cls;
    }

    public int a() {
        return this.f74691e;
    }

    public int b() {
        return this.f74693g;
    }

    public int c() {
        return this.f74692f;
    }

    public short d() {
        return this.f74688b;
    }

    public String e() {
        return this.f74694h;
    }

    public Class<T> f() {
        return this.f74695i;
    }

    public String g() {
        return this.f74689c;
    }

    public int h() {
        return this.f74690d;
    }

    public byte i() {
        return this.f74687a;
    }

    public void j(String str) {
        this.f74694h = str;
    }

    public c(byte b11, Class<T> cls, String str) {
        this(b11, cls);
        this.f74689c = str;
    }

    public c(byte b11, Class<T> cls, String str, int i11, int i12, int i13) {
        this(b11, cls, str);
        this.f74691e = i11;
        this.f74692f = i12;
        this.f74693g = i13;
    }
}
