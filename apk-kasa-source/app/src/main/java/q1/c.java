package q1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import android.util.Log;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.w;

/* JADX INFO: compiled from: PreLollipopNetworkObservingStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements p1.a {

    /* JADX INFO: compiled from: PreLollipopNetworkObservingStrategy.java */
    class a implements s<o1.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f86869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IntentFilter f86870b;

        /* JADX INFO: renamed from: q1.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PreLollipopNetworkObservingStrategy.java */
        class C0686a extends BroadcastReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r f86872a;

            C0686a(r rVar) {
                this.f86872a = rVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                this.f86872a.onNext(o1.a.d(context));
            }
        }

        /* JADX INFO: compiled from: PreLollipopNetworkObservingStrategy.java */
        class b implements df0.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ BroadcastReceiver f86874a;

            b(BroadcastReceiver broadcastReceiver) {
                this.f86874a = broadcastReceiver;
            }

            @Override // df0.a
            public void run() {
                a aVar = a.this;
                c.this.e(aVar.f86869a, this.f86874a);
            }
        }

        a(Context context, IntentFilter intentFilter) {
            this.f86869a = context;
            this.f86870b = intentFilter;
        }

        @Override // ze0.s
        public void subscribe(r<o1.a> rVar) throws Exception {
            C0686a c0686a = new C0686a(rVar);
            this.f86869a.registerReceiver(c0686a, this.f86870b);
            rVar.setDisposable(c.this.c(new b(c0686a)));
        }
    }

    /* JADX INFO: compiled from: PreLollipopNetworkObservingStrategy.java */
    class b implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ df0.a f86876a;

        /* JADX INFO: compiled from: PreLollipopNetworkObservingStrategy.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ w.c f86878a;

            a(w.c cVar) {
                this.f86878a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    b.this.f86876a.run();
                } catch (Exception e11) {
                    c.this.d("Could not unregister receiver in UI Thread", e11);
                }
                this.f86878a.dispose();
            }
        }

        b(df0.a aVar) {
            this.f86876a = aVar;
        }

        @Override // df0.a
        public void run() throws Exception {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                this.f86876a.run();
            } else {
                w.c cVarB = bf0.a.a().b();
                cVarB.b(new a(cVarB));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io.reactivex.disposables.b c(df0.a aVar) {
        return io.reactivex.disposables.c.c(new b(aVar));
    }

    @Override // p1.a
    public q<o1.a> a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        return q.o(new a(context, intentFilter)).p(o1.a.c());
    }

    public void d(String str, Exception exc) {
        Log.e("ReactiveNetwork", str, exc);
    }

    protected void e(Context context, BroadcastReceiver broadcastReceiver) {
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (Exception e11) {
            d("receiver was already unregistered", e11);
        }
    }
}
