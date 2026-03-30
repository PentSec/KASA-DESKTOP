package com.tplink.iot.view.quicksetup.base;

import android.view.View;

/* JADX INFO: compiled from: OnMultiClickListener.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f55531a;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f55531a >= 200) {
            this.f55531a = jCurrentTimeMillis;
            a(view);
        }
    }
}
