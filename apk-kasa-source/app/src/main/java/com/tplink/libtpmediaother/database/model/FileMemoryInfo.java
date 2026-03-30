package com.tplink.libtpmediaother.database.model;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class FileMemoryInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f69946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f69947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f69948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f69949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f69950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f69951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f69952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f69953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f69954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f69955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f69956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f69957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f69958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f69959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f69960o;

    public enum FileCategory {
        CATEGORY_PHOTO(-1),
        RECORD_VIDEO(0),
        CATEGORY_CLOUD_VIDEO(1),
        CATEGORY_SUMMARY_VIDEO(2);

        private final int value;

        FileCategory(int i11) {
            this.value = i11;
        }

        @Nullable
        public static FileCategory fromValue(int i11) {
            if (i11 == -1) {
                return CATEGORY_PHOTO;
            }
            if (i11 == 0) {
                return RECORD_VIDEO;
            }
            if (i11 == 1) {
                return CATEGORY_CLOUD_VIDEO;
            }
            if (i11 != 2) {
                return null;
            }
            return CATEGORY_SUMMARY_VIDEO;
        }

        public int value() {
            return this.value;
        }
    }

    public FileMemoryInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z11, boolean z12, String str9, int i11, int i12, String str10, int i13) {
        this.f69946a = str;
        this.f69947b = str2;
        this.f69948c = str3;
        this.f69949d = str4;
        this.f69950e = str5;
        this.f69951f = str6;
        this.f69952g = str7;
        this.f69953h = str8;
        this.f69954i = z11;
        this.f69955j = z12;
        this.f69956k = str9;
        this.f69957l = i11;
        this.f69958m = i12;
        this.f69959n = str10;
        this.f69960o = i13;
    }

    public void A(String str) {
        this.f69950e = str;
    }

    public void B(String str) {
        this.f69956k = str;
    }

    public void C(String str) {
        this.f69946a = str;
    }

    public void D(int i11) {
        this.f69957l = i11;
    }

    public void E(String str) {
        this.f69959n = str;
    }

    public String a() {
        return this.f69952g;
    }

    public String b() {
        return this.f69947b;
    }

    public String c() {
        return this.f69949d;
    }

    public String d() {
        return this.f69948c;
    }

    public String e() {
        return this.f69953h;
    }

    public int f() {
        return this.f69958m;
    }

    public int g() {
        return this.f69960o;
    }

    public boolean h() {
        return this.f69955j;
    }

    public boolean i() {
        return this.f69954i;
    }

    public String j() {
        return this.f69951f;
    }

    public String k() {
        return this.f69950e;
    }

    public String l() {
        return this.f69956k;
    }

    public String m() {
        return this.f69946a;
    }

    public int n() {
        return this.f69957l;
    }

    public String o() {
        return this.f69959n;
    }

    public void p(String str) {
        this.f69952g = str;
    }

    public void q(String str) {
        this.f69947b = str;
    }

    public void r(String str) {
        this.f69949d = str;
    }

    public void s(String str) {
        this.f69948c = str;
    }

    public void t(String str) {
        this.f69953h = str;
    }

    public void u(int i11) {
        this.f69958m = i11;
    }

    public void v(FileCategory fileCategory) {
        this.f69958m = fileCategory.value;
    }

    public void w(int i11) {
        this.f69960o = i11;
    }

    public void x(boolean z11) {
        this.f69955j = z11;
    }

    public void y(boolean z11) {
        this.f69954i = z11;
    }

    public void z(String str) {
        this.f69951f = str;
    }

    public FileMemoryInfo() {
    }
}
