package com.tplink.libtpmux.tsmux;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: InfoPmt.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f70094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f70095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f70096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f70097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<b> f70098e = new ArrayList();

    public int a() {
        return this.f70095b;
    }

    public int b() {
        return this.f70094a;
    }

    public List<b> c() {
        return this.f70098e;
    }

    public int d() {
        return this.f70096c;
    }

    public int e() {
        return this.f70097d;
    }

    public void f(int count) {
        this.f70095b = count;
    }

    public void g(int PID) {
        this.f70094a = PID;
    }

    public void h(int pesQuantity) {
        this.f70096c = pesQuantity;
    }

    public void i(int programNumber) {
        this.f70097d = programNumber;
    }
}
