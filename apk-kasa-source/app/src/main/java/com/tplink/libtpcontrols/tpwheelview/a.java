package com.tplink.libtpcontrols.tpwheelview;

import com.google.android.exoplayer2.PlaybackException;
import java.util.TimerTask;

/* JADX INFO: compiled from: LoopTimerTask.java */
/* JADX INFO: loaded from: classes6.dex */
final class a extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f69388a = 2.1474836E9f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f69389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LoopView f69390c;

    a(LoopView loopView, float f11) {
        this.f69390c = loopView;
        this.f69389b = f11;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f69388a == 2.1474836E9f) {
            if (Math.abs(this.f69389b) <= 2000.0f) {
                this.f69388a = this.f69389b;
            } else if (this.f69389b > 0.0f) {
                this.f69388a = 2000.0f;
            } else {
                this.f69388a = -2000.0f;
            }
        }
        if (Math.abs(this.f69388a) >= 0.0f && Math.abs(this.f69388a) <= 20.0f) {
            this.f69390c.a();
            this.f69390c.f69377s.sendEmptyMessage(PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            return;
        }
        int i11 = (int) ((this.f69388a * 10.0f) / 1000.0f);
        LoopView loopView = this.f69390c;
        loopView.M -= i11;
        if (!loopView.f69382x) {
            loopView.getClass();
            LoopView loopView2 = this.f69390c;
            float f11 = loopView2.f69386y1 * 2.0f;
            int i12 = loopView2.M;
            int i13 = loopView2.f69366i;
            if (i12 <= ((int) ((-i13) * f11))) {
                this.f69388a = 40.0f;
                loopView2.M = (int) ((-i13) * f11);
            } else {
                int size = loopView2.f69369k.size() - 1;
                LoopView loopView3 = this.f69390c;
                if (i12 >= ((int) ((size - loopView3.f69366i) * f11))) {
                    loopView3.M = (int) (((loopView3.f69369k.size() - 1) - this.f69390c.f69366i) * f11);
                    this.f69388a = -40.0f;
                }
            }
        }
        float f12 = this.f69388a;
        if (f12 < 0.0f) {
            this.f69388a = f12 + 20.0f;
        } else {
            this.f69388a = f12 - 20.0f;
        }
        this.f69390c.f69377s.sendEmptyMessage(1000);
    }
}
