package com.tplink.libtpcontrols.wheelpickerview;

/* JADX INFO: compiled from: SmoothScrollTimerTask.java */
/* JADX INFO: loaded from: classes6.dex */
final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f69551a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f69552b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f69553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final LoopView f69554d;

    d(LoopView loopView, int i11) {
        this.f69554d = loopView;
        this.f69553c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f69551a == Integer.MAX_VALUE) {
            this.f69551a = this.f69553c;
        }
        int i11 = this.f69551a;
        int i12 = (int) (i11 * 0.1f);
        this.f69552b = i12;
        if (i12 == 0) {
            if (i11 < 0) {
                this.f69552b = -1;
            } else {
                this.f69552b = 1;
            }
        }
        if (Math.abs(i11) <= 0) {
            this.f69554d.a();
            this.f69554d.f69523c.sendEmptyMessage(3000);
        } else {
            LoopView loopView = this.f69554d;
            loopView.A += this.f69552b;
            loopView.f69523c.sendEmptyMessage(1000);
            this.f69551a -= this.f69552b;
        }
    }
}
