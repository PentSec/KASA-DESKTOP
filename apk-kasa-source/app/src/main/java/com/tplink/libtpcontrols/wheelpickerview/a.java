package com.tplink.libtpcontrols.wheelpickerview;

import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: compiled from: InertiaTimerTask.java */
/* JADX INFO: loaded from: classes6.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f69546a = 2.1474836E9f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f69547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LoopView f69548c;

    a(LoopView loopView, float f11) {
        this.f69548c = loopView;
        this.f69547b = f11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f69546a == 2.1474836E9f) {
            if (Math.abs(this.f69547b) <= 2000.0f) {
                this.f69546a = this.f69547b;
            } else if (this.f69547b > 0.0f) {
                this.f69546a = 2000.0f;
            } else {
                this.f69546a = -2000.0f;
            }
        }
        if (Math.abs(this.f69546a) >= 0.0f && Math.abs(this.f69546a) <= 20.0f) {
            this.f69548c.a();
            this.f69548c.f69523c.sendEmptyMessage(PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            return;
        }
        int i11 = (int) ((this.f69546a * 10.0f) / 1000.0f);
        LoopView loopView = this.f69548c;
        int i12 = loopView.A - i11;
        loopView.A = i12;
        if (!loopView.f69541x) {
            float f11 = loopView.f69540w * loopView.f69535q;
            int i13 = loopView.B;
            if (i12 <= ((int) ((-i13) * f11))) {
                this.f69546a = 40.0f;
                loopView.A = (int) ((-i13) * f11);
            } else {
                int size = loopView.f69531o.size() - 1;
                LoopView loopView2 = this.f69548c;
                if (i12 >= ((int) ((size - loopView2.B) * f11))) {
                    loopView2.A = (int) (((loopView2.f69531o.size() - 1) - this.f69548c.B) * f11);
                    this.f69546a = -40.0f;
                }
            }
        }
        float f12 = this.f69546a;
        if (f12 < 0.0f) {
            this.f69546a = f12 + 20.0f;
        } else {
            this.f69546a = f12 - 20.0f;
        }
        this.f69548c.f69523c.sendEmptyMessage(1000);
    }
}
