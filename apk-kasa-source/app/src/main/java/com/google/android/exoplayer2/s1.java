package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: StreamVolumeManager.java */
/* JADX INFO: loaded from: classes.dex */
final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f5226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f5227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioManager f5228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private c f5229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5232h;

    /* JADX INFO: compiled from: StreamVolumeManager.java */
    public interface b {
        void G(int streamType);

        void M(int streamVolume, boolean streamMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StreamVolumeManager.java */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = s1.this.f5226b;
            final s1 s1Var = s1.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.t1
                @Override // java.lang.Runnable
                public final void run() {
                    s1.b(s1Var);
                }
            });
        }
    }

    public s1(Context context, Handler eventHandler, b listener) {
        Context applicationContext = context.getApplicationContext();
        this.f5225a = applicationContext;
        this.f5226b = eventHandler;
        this.f5227c = listener;
        AudioManager audioManager = (AudioManager) com.google.android.exoplayer2.util.a.i((AudioManager) applicationContext.getSystemService("audio"));
        this.f5228d = audioManager;
        this.f5230f = 3;
        this.f5231g = f(audioManager, 3);
        this.f5232h = e(audioManager, this.f5230f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f5229e = cVar;
        } catch (RuntimeException e11) {
            com.google.android.exoplayer2.util.s.i("StreamVolumeManager", "Error registering stream volume receiver", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(s1 s1Var) {
        s1Var.i();
    }

    private static boolean e(AudioManager audioManager, int streamType) {
        return com.google.android.exoplayer2.util.s0.f6669a >= 23 ? audioManager.isStreamMute(streamType) : f(audioManager, streamType) == 0;
    }

    private static int f(AudioManager audioManager, int streamType) {
        try {
            return audioManager.getStreamVolume(streamType);
        } catch (RuntimeException e11) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Could not retrieve stream volume for stream type ");
            sb2.append(streamType);
            com.google.android.exoplayer2.util.s.i("StreamVolumeManager", sb2.toString(), e11);
            return audioManager.getStreamMaxVolume(streamType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int iF = f(this.f5228d, this.f5230f);
        boolean zE = e(this.f5228d, this.f5230f);
        if (this.f5231g == iF && this.f5232h == zE) {
            return;
        }
        this.f5231g = iF;
        this.f5232h = zE;
        this.f5227c.M(iF, zE);
    }

    public int c() {
        return this.f5228d.getStreamMaxVolume(this.f5230f);
    }

    public int d() {
        if (com.google.android.exoplayer2.util.s0.f6669a >= 28) {
            return this.f5228d.getStreamMinVolume(this.f5230f);
        }
        return 0;
    }

    public void g() {
        c cVar = this.f5229e;
        if (cVar != null) {
            try {
                this.f5225a.unregisterReceiver(cVar);
            } catch (RuntimeException e11) {
                com.google.android.exoplayer2.util.s.i("StreamVolumeManager", "Error unregistering stream volume receiver", e11);
            }
            this.f5229e = null;
        }
    }

    public void h(int streamType) {
        if (this.f5230f == streamType) {
            return;
        }
        this.f5230f = streamType;
        i();
        this.f5227c.G(streamType);
    }
}
