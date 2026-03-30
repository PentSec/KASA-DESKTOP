package q1;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.util.Log;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: LollipopNetworkObservingStrategy.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class a implements p1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f86851a;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LollipopNetworkObservingStrategy.java */
    class C0684a implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConnectivityManager f86852a;

        C0684a(ConnectivityManager connectivityManager) {
            this.f86852a = connectivityManager;
        }

        @Override // df0.a
        public void run() {
            a.this.h(this.f86852a);
        }
    }

    /* JADX INFO: compiled from: LollipopNetworkObservingStrategy.java */
    class b implements s<o1.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f86854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConnectivityManager f86855b;

        b(Context context, ConnectivityManager connectivityManager) {
            this.f86854a = context;
            this.f86855b = connectivityManager;
        }

        @Override // ze0.s
        public void subscribe(r<o1.a> rVar) throws Exception {
            a aVar = a.this;
            aVar.f86851a = aVar.f(rVar, this.f86854a);
            this.f86855b.registerNetworkCallback(new NetworkRequest.Builder().build(), a.this.f86851a);
        }
    }

    /* JADX INFO: compiled from: LollipopNetworkObservingStrategy.java */
    class c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f86857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f86858b;

        c(r rVar, Context context) {
            this.f86857a = rVar;
            this.f86858b = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            this.f86857a.onNext(o1.a.d(this.f86858b));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            this.f86857a.onNext(o1.a.d(this.f86858b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConnectivityManager.NetworkCallback f(r<o1.a> rVar, Context context) {
        return new c(rVar, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(ConnectivityManager connectivityManager) {
        try {
            connectivityManager.unregisterNetworkCallback(this.f86851a);
        } catch (Exception e11) {
            g("could not unregister network callback", e11);
        }
    }

    @Override // p1.a
    public q<o1.a> a(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return q.o(new b(context, connectivityManager)).C(new C0684a(connectivityManager)).K0(o1.a.d(context)).y();
    }

    public void g(String str, Exception exc) {
        Log.e("ReactiveNetwork", str, exc);
    }
}
