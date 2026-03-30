package l0;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import l0.a;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements l0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f81659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a.InterfaceC0592a f81660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f81661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f81662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f81663e = new a();

    /* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context context, Intent intent) {
            c cVar = c.this;
            boolean z11 = cVar.f81661c;
            cVar.f81661c = cVar.a(context);
            if (z11 != c.this.f81661c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + c.this.f81661c);
                }
                c cVar2 = c.this;
                cVar2.f81660b.a(cVar2.f81661c);
            }
        }
    }

    c(@NonNull Context context, @NonNull a.InterfaceC0592a interfaceC0592a) {
        this.f81659a = context.getApplicationContext();
        this.f81660b = interfaceC0592a;
    }

    private void c() {
        if (this.f81662d) {
            return;
        }
        this.f81661c = a(this.f81659a);
        try {
            this.f81659a.registerReceiver(this.f81663e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f81662d = true;
        } catch (SecurityException e11) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e11);
            }
        }
    }

    private void f() {
        if (this.f81662d) {
            this.f81659a.unregisterReceiver(this.f81663e);
            this.f81662d = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    boolean a(@NonNull Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) r0.i.d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e11) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e11);
            }
            return true;
        }
    }

    @Override // l0.f
    public void onStart() {
        c();
    }

    @Override // l0.f
    public void onStop() {
        f();
    }

    @Override // l0.f
    public void onDestroy() {
    }
}
