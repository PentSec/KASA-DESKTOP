package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4356c;

    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    private final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0074b f4357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f4358b;

        public a(Handler eventHandler, InterfaceC0074b listener) {
            this.f4358b = eventHandler;
            this.f4357a = listener;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f4358b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f4356c) {
                this.f4357a.C();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    public interface InterfaceC0074b {
        void C();
    }

    public b(Context context, Handler eventHandler, InterfaceC0074b listener) {
        this.f4354a = context.getApplicationContext();
        this.f4355b = new a(eventHandler, listener);
    }

    public void b(boolean enabled) {
        if (enabled && !this.f4356c) {
            this.f4354a.registerReceiver(this.f4355b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f4356c = true;
        } else {
            if (enabled || !this.f4356c) {
                return;
            }
            this.f4354a.unregisterReceiver(this.f4355b);
            this.f4356c = false;
        }
    }
}
