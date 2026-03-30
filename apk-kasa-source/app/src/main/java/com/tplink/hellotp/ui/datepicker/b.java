package com.tplink.hellotp.ui.datepicker;

import java.util.Date;
import jn.c;

/* JADX INFO: compiled from: DatePickerItemViewModelImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Date f22465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22467c;

    public b(Date date, boolean z11, boolean z12) {
        this.f22465a = date;
        this.f22466b = z11;
        this.f22467c = z12;
    }

    public Date a() {
        return this.f22465a;
    }

    public boolean b() {
        return this.f22467c;
    }

    public boolean c() {
        return this.f22466b;
    }

    public void d(boolean z11) {
        this.f22466b = z11;
    }
}
