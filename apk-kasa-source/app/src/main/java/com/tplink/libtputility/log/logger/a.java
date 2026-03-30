package com.tplink.libtputility.log.logger;

import rb0.r;
import v6.g;

/* JADX INFO: compiled from: BgThreadLogger.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f71372a;

    private a() {
    }

    public static a G() {
        if (f71372a == null) {
            synchronized (a.class) {
                if (f71372a == null) {
                    f71372a = new a();
                }
            }
        }
        return f71372a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J(String str, String str2) {
        g.g(str).b(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K(String str, Object obj) {
        g.g(str).b(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(String str) {
        g.c(str, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N(String str, String str2) {
        g.g(str).g(str2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O(String str, Throwable th2, String str2, Object[] objArr) {
        g.g(str).c(th2, str2, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(String str) {
        g.e(str, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(String str, String str2) {
        g.g(str).e(str2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S(String str, String str2) {
        g.g(str).a(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T(String str, String str2) {
        g.g(str).i(str2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U(String str) {
        g.h(str, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V(String str, String str2) {
        g.g(str).j(str2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W(String str, String str2) {
        g.g(str).d(str2, new Object[0]);
    }

    private void X(Runnable runnable) {
        BgThreadLogManager.b().c().execute(runnable);
    }

    @Override // rb0.r
    public void a(final String str) {
        X(new Runnable() { // from class: rb0.d
            @Override // java.lang.Runnable
            public final void run() {
                v6.g.f(str);
            }
        });
    }

    @Override // rb0.r
    public void b(final Object obj) {
        X(new Runnable() { // from class: rb0.g
            @Override // java.lang.Runnable
            public final void run() {
                v6.g.b(obj);
            }
        });
    }

    @Override // rb0.r
    public void c(final Throwable th2, String str, final Object... objArr) {
        final String strA = BgThreadLogManager.a(str);
        X(new Runnable() { // from class: rb0.b
            @Override // java.lang.Runnable
            public final void run() {
                v6.g.d(th2, strA, objArr);
            }
        });
    }

    @Override // rb0.r
    public void d(final String str, String str2) {
        final String strA = BgThreadLogManager.a(str2);
        X(new Runnable() { // from class: rb0.e
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.N(str, strA);
            }
        });
    }

    @Override // rb0.r
    public void e(final String str, String str2) {
        final String strA = BgThreadLogManager.a(str2);
        X(new Runnable() { // from class: rb0.f
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.W(str, strA);
            }
        });
    }

    @Override // rb0.r
    public void f(final String str, String str2) {
        final String strA = BgThreadLogManager.a(str2);
        X(new Runnable() { // from class: rb0.a
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.J(str, strA);
            }
        });
    }

    @Override // rb0.r
    public void g(String str) {
        final String strA = BgThreadLogManager.a(str);
        X(new Runnable() { // from class: rb0.h
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.P(strA);
            }
        });
    }

    @Override // rb0.r
    public void h(final String str, String str2) {
        final String strA = BgThreadLogManager.a(str2);
        X(new Runnable() { // from class: rb0.c
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.Q(str, strA);
            }
        });
    }

    @Override // rb0.r
    public void i(final String str, final String str2) {
        X(new Runnable() { // from class: rb0.k
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.S(str, str2);
            }
        });
    }

    @Override // rb0.r
    public void j(final String str, String str2) {
        final String strA = BgThreadLogManager.a(str2);
        X(new Runnable() { // from class: rb0.j
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.V(str, strA);
            }
        });
    }

    @Override // rb0.r
    public void k(final String str, String str2) {
        final String strA = BgThreadLogManager.a(str2);
        X(new Runnable() { // from class: rb0.p
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.T(str, strA);
            }
        });
    }

    @Override // rb0.r
    public void l(String str) {
        final String strA = BgThreadLogManager.a(str);
        X(new Runnable() { // from class: rb0.m
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.U(strA);
            }
        });
    }

    @Override // rb0.r
    public void m(String str) {
        final String strA = BgThreadLogManager.a(str);
        X(new Runnable() { // from class: rb0.l
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.L(strA);
            }
        });
    }

    @Override // rb0.r
    public void n(String str) {
        final String strA = BgThreadLogManager.a(str);
        X(new Runnable() { // from class: rb0.n
            @Override // java.lang.Runnable
            public final void run() {
                v6.g.b(strA);
            }
        });
    }

    @Override // rb0.r
    public void o(final String str, final Throwable th2, String str2, final Object... objArr) {
        final String strA = BgThreadLogManager.a(str2);
        X(new Runnable() { // from class: rb0.o
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.O(str, th2, strA, objArr);
            }
        });
    }

    @Override // rb0.r
    public void p(final String str, final Object obj) {
        X(new Runnable() { // from class: rb0.i
            @Override // java.lang.Runnable
            public final void run() {
                com.tplink.libtputility.log.logger.a.K(str, obj);
            }
        });
    }
}
