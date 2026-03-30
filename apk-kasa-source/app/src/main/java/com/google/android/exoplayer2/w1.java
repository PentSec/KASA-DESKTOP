package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.annotation.Nullable;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: compiled from: WifiLockManager.java */
/* JADX INFO: loaded from: classes.dex */
final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final WifiManager f6845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private WifiManager.WifiLock f6846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6848d;

    public w1(Context context) {
        this.f6845a = (WifiManager) context.getApplicationContext().getSystemService(ResetParams.WIFI);
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f6846b;
        if (wifiLock == null) {
            return;
        }
        if (this.f6847c && this.f6848d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean enabled) {
        if (enabled && this.f6846b == null) {
            WifiManager wifiManager = this.f6845a;
            if (wifiManager == null) {
                com.google.android.exoplayer2.util.s.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f6846b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f6847c = enabled;
        c();
    }

    public void b(boolean stayAwake) {
        this.f6848d = stayAwake;
        c();
    }
}
