package com.tplink.libtpcontrols.tpwheelview;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: MessageHandler.java */
/* JADX INFO: loaded from: classes6.dex */
final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final LoopView f69396a;

    d(LoopView loopView) {
        this.f69396a = loopView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 1000) {
            this.f69396a.invalidate();
        }
        int i11 = message.what;
        if (i11 == 2000) {
            LoopView.l(this.f69396a);
        } else if (i11 == 3000) {
            this.f69396a.g();
        }
        super.handleMessage(message);
    }
}
