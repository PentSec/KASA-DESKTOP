package q1;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.NonNull;
import io.reactivex.BackpressureStrategy;
import io.reactivex.subjects.PublishSubject;
import ze0.q;

/* JADX INFO: compiled from: MarshmallowNetworkObservingStrategy.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(23)
public class b implements p1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f86860a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BroadcastReceiver f86862c = b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.reactivex.subjects.c<o1.a> f86861b = PublishSubject.x1().v1();

    /* JADX INFO: compiled from: MarshmallowNetworkObservingStrategy.java */
    class a implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConnectivityManager f86863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f86864b;

        a(ConnectivityManager connectivityManager, Context context) {
            this.f86863a = connectivityManager;
            this.f86864b = context;
        }

        @Override // df0.a
        public void run() {
            b.this.h(this.f86863a);
            b.this.i(this.f86864b);
        }
    }

    /* JADX INFO: renamed from: q1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MarshmallowNetworkObservingStrategy.java */
    class C0685b extends BroadcastReceiver {
        C0685b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (b.this.d(context)) {
                b.this.f(o1.a.c());
            } else {
                b.this.f(o1.a.d(context));
            }
        }
    }

    /* JADX INFO: compiled from: MarshmallowNetworkObservingStrategy.java */
    class c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f86867a;

        c(Context context) {
            this.f86867a = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            b.this.f(o1.a.d(this.f86867a));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            b.this.f(o1.a.d(this.f86867a));
        }
    }

    @Override // p1.a
    public q<o1.a> a(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.f86860a = c(context);
        g(context);
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addCapability(13).build(), this.f86860a);
        return this.f86861b.h1(BackpressureStrategy.LATEST).h(new a(connectivityManager, context)).G(o1.a.d(context)).f().L();
    }

    @NonNull
    protected BroadcastReceiver b() {
        return new C0685b();
    }

    protected ConnectivityManager.NetworkCallback c(Context context) {
        return new c(context);
    }

    protected boolean d(Context context) {
        String packageName = context.getPackageName();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager.isDeviceIdleMode() && !powerManager.isIgnoringBatteryOptimizations(packageName);
    }

    public void e(String str, Exception exc) {
        Log.e("ReactiveNetwork", str, exc);
    }

    protected void f(o1.a aVar) {
        this.f86861b.onNext(aVar);
    }

    protected void g(Context context) {
        context.registerReceiver(this.f86862c, new IntentFilter("android.os.action.DEVICE_IDLE_MODE_CHANGED"));
    }

    protected void h(ConnectivityManager connectivityManager) {
        try {
            connectivityManager.unregisterNetworkCallback(this.f86860a);
        } catch (Exception e11) {
            e("could not unregister network callback", e11);
        }
    }

    protected void i(Context context) {
        try {
            context.unregisterReceiver(this.f86862c);
        } catch (Exception e11) {
            e("could not unregister receiver", e11);
        }
    }
}
