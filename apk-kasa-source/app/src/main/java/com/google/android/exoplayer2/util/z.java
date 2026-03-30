package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: NetworkTypeObserver.java */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static z f6715e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f6716a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<WeakReference<c>> f6717b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f6718c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("networkTypeLock")
    private int f6719d = 0;

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static volatile boolean f6720a;
    }

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    public interface c {
        void a(int networkType);
    }

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iG = z.g(context);
            int i11 = s0.f6669a;
            if (i11 >= 29 && !b.f6720a && iG == 5) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) com.google.android.exoplayer2.util.a.e((TelephonyManager) context.getSystemService("phone"));
                    e eVar = new e();
                    if (i11 < 31) {
                        telephonyManager.listen(eVar, 1);
                    } else {
                        telephonyManager.listen(eVar, 1048576);
                    }
                    telephonyManager.listen(eVar, 0);
                    return;
                } catch (RuntimeException unused) {
                }
            }
            z.this.k(iG);
        }
    }

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    private class e extends PhoneStateListener {
        private e() {
        }

        @Override // android.telephony.PhoneStateListener
        @RequiresApi(31)
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            z.this.k(overrideNetworkType == 3 || overrideNetworkType == 4 ? 10 : 5);
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(@Nullable ServiceState serviceState) {
            String string = serviceState == null ? "" : serviceState.toString();
            z.this.k(string.contains("nrState=CONNECTED") || string.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    private z(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new d(), intentFilter);
    }

    public static synchronized z d(Context context) {
        if (f6715e == null) {
            f6715e = new z(context);
        }
        return f6715e;
    }

    private static int e(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return s0.f6669a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i11 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i11 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(c cVar) {
        cVar.a(f());
    }

    private void j() {
        for (WeakReference<c> weakReference : this.f6717b) {
            if (weakReference.get() == null) {
                this.f6717b.remove(weakReference);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int networkType) {
        synchronized (this.f6718c) {
            if (this.f6719d == networkType) {
                return;
            }
            this.f6719d = networkType;
            for (WeakReference<c> weakReference : this.f6717b) {
                c cVar = weakReference.get();
                if (cVar != null) {
                    cVar.a(networkType);
                } else {
                    this.f6717b.remove(weakReference);
                }
            }
        }
    }

    public int f() {
        int i11;
        synchronized (this.f6718c) {
            i11 = this.f6719d;
        }
        return i11;
    }

    public void i(final c listener) {
        j();
        this.f6717b.add(new WeakReference<>(listener));
        this.f6716a.post(new Runnable() { // from class: com.google.android.exoplayer2.util.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f6713a.h(listener);
            }
        });
    }
}
