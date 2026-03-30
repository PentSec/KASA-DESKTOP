package c3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: RequirementsWatcher.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Requirements f1609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f1610c = s0.y();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private b f1611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private d f1613f;

    /* JADX INFO: compiled from: RequirementsWatcher.java */
    private class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            a.this.e();
        }
    }

    /* JADX INFO: compiled from: RequirementsWatcher.java */
    public interface c {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RequirementsWatcher.java */
    @RequiresApi(24)
    final class d extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1616b;

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            if (a.this.f1613f != null) {
                a.this.e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            if (a.this.f1613f != null) {
                a.this.g();
            }
        }

        private void e() {
            a.this.f1610c.post(new Runnable() { // from class: c3.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1619a.c();
                }
            });
        }

        private void f() {
            a.this.f1610c.post(new Runnable() { // from class: c3.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1618a.d();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean blocked) {
            if (blocked) {
                return;
            }
            f();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f1615a && this.f1616b == zHasCapability) {
                if (zHasCapability) {
                    f();
                }
            } else {
                this.f1615a = true;
                this.f1616b = zHasCapability;
                e();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            e();
        }
    }

    public a(Context context, c listener, Requirements requirements) {
        this.f1608a = context.getApplicationContext();
        this.f1609b = requirements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int iB = this.f1609b.b(this.f1608a);
        if (this.f1612e == iB) {
            return;
        }
        this.f1612e = iB;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if ((this.f1612e & 3) == 0) {
            return;
        }
        e();
    }

    @RequiresApi(24)
    private void h() {
        ConnectivityManager connectivityManager = (ConnectivityManager) com.google.android.exoplayer2.util.a.e((ConnectivityManager) this.f1608a.getSystemService("connectivity"));
        d dVar = new d();
        this.f1613f = dVar;
        connectivityManager.registerDefaultNetworkCallback(dVar);
    }

    @RequiresApi(24)
    private void k() {
        ((ConnectivityManager) com.google.android.exoplayer2.util.a.e((ConnectivityManager) this.f1608a.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) com.google.android.exoplayer2.util.a.e(this.f1613f));
        this.f1613f = null;
    }

    public Requirements f() {
        return this.f1609b;
    }

    public int i() {
        this.f1612e = this.f1609b.b(this.f1608a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f1609b.i()) {
            if (s0.f6669a >= 24) {
                h();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f1609b.c()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f1609b.f()) {
            if (s0.f6669a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f1609b.l()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        b bVar = new b();
        this.f1611d = bVar;
        this.f1608a.registerReceiver(bVar, intentFilter, null, this.f1610c);
        return this.f1612e;
    }

    public void j() {
        this.f1608a.unregisterReceiver((BroadcastReceiver) com.google.android.exoplayer2.util.a.e(this.f1611d));
        this.f1611d = null;
        if (s0.f6669a < 24 || this.f1613f == null) {
            return;
        }
        k();
    }
}
