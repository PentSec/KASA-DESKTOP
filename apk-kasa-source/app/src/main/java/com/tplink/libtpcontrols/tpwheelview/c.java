package com.tplink.libtpcontrols.tpwheelview;

import java.util.TimerTask;

/* JADX INFO: compiled from: MTimer.java */
/* JADX INFO: loaded from: classes6.dex */
final class c extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f69392a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f69393b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f69394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final LoopView f69395d;

    c(LoopView loopView, int i11) {
        this.f69395d = loopView;
        this.f69394c = i11;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f69392a == Integer.MAX_VALUE) {
            this.f69395d.getClass();
            float f11 = this.f69395d.f69386y1 * 2.0f;
            int i11 = (int) ((this.f69394c + f11) % f11);
            this.f69394c = i11;
            if (i11 > f11 / 2.0f) {
                this.f69392a = (int) (f11 - i11);
            } else {
                this.f69392a = -i11;
            }
        }
        int i12 = this.f69392a;
        int i13 = (int) (i12 * 0.1f);
        this.f69393b = i13;
        if (i13 == 0) {
            if (i12 < 0) {
                this.f69393b = -1;
            } else {
                this.f69393b = 1;
            }
        }
        if (Math.abs(i12) <= 0) {
            this.f69395d.a();
            this.f69395d.f69377s.sendEmptyMessage(3000);
        } else {
            LoopView loopView = this.f69395d;
            loopView.M += this.f69393b;
            loopView.f69377s.sendEmptyMessage(1000);
            this.f69392a -= this.f69393b;
        }
    }
}
