package com.tplink.libtpcontrols.wheelpickerview;

import android.os.Handler;
import android.os.Message;
import com.tplink.libtpcontrols.wheelpickerview.LoopView;

/* JADX INFO: compiled from: MessageHandler.java */
/* JADX INFO: loaded from: classes6.dex */
final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final LoopView f69550a;

    c(LoopView loopView) {
        this.f69550a = loopView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == 1000) {
            this.f69550a.invalidate();
        } else if (i11 == 2000) {
            this.f69550a.h(LoopView.ACTION.FLING);
        } else {
            if (i11 != 3000) {
                return;
            }
            this.f69550a.e();
        }
    }
}
