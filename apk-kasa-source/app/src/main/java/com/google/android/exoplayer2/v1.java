package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: WakeLockManager.java */
/* JADX INFO: loaded from: classes.dex */
final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final PowerManager f6724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private PowerManager.WakeLock f6725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6727d;

    public v1(Context context) {
        this.f6724a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    private void c() {
        PowerManager.WakeLock wakeLock = this.f6725b;
        if (wakeLock == null) {
            return;
        }
        if (this.f6726c && this.f6727d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean enabled) {
        if (enabled && this.f6725b == null) {
            PowerManager powerManager = this.f6724a;
            if (powerManager == null) {
                com.google.android.exoplayer2.util.s.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f6725b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f6726c = enabled;
        c();
    }

    public void b(boolean stayAwake) {
        this.f6727d = stayAwake;
        c();
    }
}
