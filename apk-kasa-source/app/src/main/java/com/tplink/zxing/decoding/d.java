package com.tplink.zxing.decoding;

import android.os.Handler;
import android.os.Looper;
import com.tplink.zxing.activity.CaptureFragment;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: DecodeThread.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureFragment f72047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f72048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f72049c = new CountDownLatch(1);

    d(CaptureFragment captureFragment) {
        this.f72047a = captureFragment;
    }

    Handler a() {
        try {
            this.f72049c.await();
        } catch (InterruptedException unused) {
        }
        return this.f72048b;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f72048b = new c(this.f72047a);
        this.f72049c.countDown();
        Looper.loop();
    }
}
