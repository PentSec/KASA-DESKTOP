package com.tplink.hellotp.features.activitycenterold.list.index;

import com.tplink.hellotp.features.activitycenterold.list.index.SectionedNotificationListAdapter;
import java.util.Date;

/* JADX INFO: compiled from: DateIndexItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Date f11834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11840g = true;

    public a(Date date, int i11, int i12, boolean z11, boolean z12) {
        this.f11834a = date;
        this.f11835b = i11;
        this.f11836c = i12;
        this.f11838e = z11;
        this.f11839f = z12;
    }

    public static a a(SectionedNotificationListAdapter.a aVar) {
        return new a(aVar.d(), aVar.a(), aVar.b(), aVar.e(), true);
    }

    public static a b(Date date, boolean z11) {
        return new a(date, 0, 0, false, z11);
    }

    public Date c() {
        return this.f11834a;
    }

    public int d() {
        return this.f11836c;
    }

    public boolean e() {
        return this.f11840g;
    }

    public boolean f() {
        return this.f11839f;
    }

    public boolean g() {
        return this.f11837d;
    }

    public void h(boolean z11) {
        this.f11840g = z11;
    }

    public void i(boolean z11) {
        this.f11837d = z11;
    }
}
