package com.mchange.v2.c3p0.impl;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: C3P0Defaults.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f9867a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f9868b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f9869c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f9870d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f9871e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f9872f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f9873g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f9874h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f9875i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map f9876j = Collections.emptyMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set f9877k;

    static {
        Method[] methods = d.class.getMethods();
        HashSet hashSet = new HashSet();
        for (Method method : methods) {
            if (Modifier.isStatic(method.getModifiers()) && method.getParameterTypes().length == 0) {
                hashSet.add(method.getName());
            }
        }
        f9877k = Collections.unmodifiableSet(hashSet);
    }

    public static int A() {
        return 15;
    }

    public static int B() {
        return 0;
    }

    public static int C() {
        return 0;
    }

    public static int D() {
        return 3;
    }

    public static int E() {
        return 3;
    }

    public static String F() {
        return f9872f;
    }

    public static String G() {
        return f9871e;
    }

    public static String H() {
        return f9873g;
    }

    public static boolean I() {
        return false;
    }

    public static int J() {
        return 0;
    }

    public static int K() {
        return 0;
    }

    public static boolean L() {
        return false;
    }

    public static boolean M() {
        return false;
    }

    public static int N() {
        return 0;
    }

    public static boolean O() {
        return false;
    }

    public static int a() {
        return 3;
    }

    public static int b() {
        return 30;
    }

    public static int c() {
        return 1000;
    }

    public static boolean d() {
        return false;
    }

    public static String e() {
        return f9867a;
    }

    public static boolean f() {
        return false;
    }

    public static int g() {
        return 0;
    }

    public static String h() {
        return f9868b;
    }

    public static String i() {
        return "com.mchange.v2.c3p0.impl.DefaultConnectionTester";
    }

    public static String j() {
        return "caller";
    }

    public static String k() {
        return f9875i;
    }

    public static boolean l() {
        return false;
    }

    public static String m() {
        return f9869c;
    }

    public static String n() {
        return f9874h;
    }

    public static boolean o() {
        return false;
    }

    public static boolean p() {
        return false;
    }

    public static boolean q() {
        return false;
    }

    public static Set r(Object obj) {
        return f9877k;
    }

    public static int s() {
        return 0;
    }

    public static int t() {
        return 3;
    }

    public static boolean u(String str) {
        return f9877k.contains(str);
    }

    public static String v() {
        return f9870d;
    }

    public static int w() {
        return 0;
    }

    public static int x() {
        return 0;
    }

    public static int y() {
        return 0;
    }

    public static int z() {
        return 0;
    }
}
