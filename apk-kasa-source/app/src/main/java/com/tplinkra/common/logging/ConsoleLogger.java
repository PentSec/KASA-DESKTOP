package com.tplinkra.common.logging;

import org.joda.time.DateTime;
import qb0.a;

/* JADX INFO: loaded from: classes7.dex */
public class ConsoleLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72430a;

    public ConsoleLogger(String str) {
        this.f72430a = str;
    }

    public static ConsoleLogger c(String str) {
        return new ConsoleLogger(str);
    }

    private String d() {
        return "(" + this.f72430a + ") ";
    }

    private String e() {
        return "[" + new DateTime().toString() + "] " + d();
    }

    public void a(String str) {
        a.f(this.f72430a, e() + str);
    }

    public void b(String str, Throwable th2) {
        a.g(this.f72430a, th2, e() + str, new Object[0]);
    }

    public void f(String str) {
        a.k(this.f72430a, e() + str);
    }

    public void g(String str, Object... objArr) {
        a.k(this.f72430a, e() + String.format(str, objArr));
    }
}
