package com.tplink.net;

/* JADX INFO: loaded from: classes6.dex */
public class ControlResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NetErrorType f71579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f71582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f71583e;

    public enum NetErrorType {
        CONNFAIL("connection error"),
        SYSERROR("system error"),
        CONNOK("connection ok"),
        UNKNOWNERROR("unknown error");

        private final String msg;

        NetErrorType(String str) {
            this.msg = str;
        }

        public String getMsg() {
            return this.msg;
        }
    }

    public ControlResult() {
        j(NetErrorType.UNKNOWNERROR);
        this.f71583e = false;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ControlResult clone() {
        ControlResult controlResult = new ControlResult();
        controlResult.j(e());
        controlResult.g(b());
        controlResult.k(f());
        controlResult.h(c());
        controlResult.i(d());
        return controlResult;
    }

    public Object b() {
        return this.f71582d;
    }

    public int c() {
        return this.f71580b;
    }

    public String d() {
        return this.f71581c;
    }

    public NetErrorType e() {
        return this.f71579a;
    }

    public boolean f() {
        return this.f71583e;
    }

    public void g(Object obj) {
        this.f71582d = obj;
    }

    public void h(int i11) {
        this.f71580b = i11;
    }

    public void i(String str) {
        this.f71581c = str;
    }

    public void j(NetErrorType netErrorType) {
        this.f71579a = netErrorType;
    }

    public void k(boolean z11) {
        this.f71583e = z11;
    }
}
