package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: LottieImageAsset.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Bitmap f2372f;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public h(int i11, int i12, String str, String str2, String str3) {
        this.f2367a = i11;
        this.f2368b = i12;
        this.f2369c = str;
        this.f2370d = str2;
        this.f2371e = str3;
    }

    @Nullable
    public Bitmap a() {
        return this.f2372f;
    }

    public String b() {
        return this.f2370d;
    }

    public int c() {
        return this.f2368b;
    }

    public String d() {
        return this.f2369c;
    }

    public int e() {
        return this.f2367a;
    }

    public void f(@Nullable Bitmap bitmap) {
        this.f2372f = bitmap;
    }
}
