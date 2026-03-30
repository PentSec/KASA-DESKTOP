package p;

import android.content.Context;
import androidx.work.WorkRequest;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: InterceptorServiceImpl.java */
/* JADX INFO: loaded from: classes.dex */
@Route(path = "/arouter/service/interceptor")
public class b implements InterceptorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f86096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f86097b = new Object();

    /* JADX INFO: compiled from: InterceptorServiceImpl.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Postcard f86098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterceptorCallback f86099b;

        a(Postcard postcard, InterceptorCallback interceptorCallback) {
            this.f86098a = postcard;
            this.f86099b = interceptorCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            r.a aVar = new r.a(d.f86115f.size());
            try {
                b.f0(0, aVar, this.f86098a);
                aVar.await(this.f86098a.getTimeout(), TimeUnit.SECONDS);
                if (aVar.getCount() > 0) {
                    this.f86099b.onInterrupt(new HandlerException("The interceptor processing timed out."));
                } else if (this.f86098a.getTag() != null) {
                    this.f86099b.onInterrupt((Throwable) this.f86098a.getTag());
                } else {
                    this.f86099b.onContinue(this.f86098a);
                }
            } catch (Exception e11) {
                this.f86099b.onInterrupt(e11);
            }
        }
    }

    /* JADX INFO: renamed from: p.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InterceptorServiceImpl.java */
    class C0668b implements InterceptorCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.a f86101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f86102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Postcard f86103c;

        C0668b(r.a aVar, int i11, Postcard postcard) {
            this.f86101a = aVar;
            this.f86102b = i11;
            this.f86103c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            this.f86101a.countDown();
            b.f0(this.f86102b + 1, this.f86101a, postcard);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th2) {
            Postcard postcard = this.f86103c;
            if (th2 == null) {
                th2 = new HandlerException("No message.");
            }
            postcard.setTag(th2);
            this.f86101a.a();
        }
    }

    /* JADX INFO: compiled from: InterceptorServiceImpl.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f86104a;

        c(Context context) {
            this.f86104a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s.c.b(d.f86114e)) {
                Iterator<Map.Entry<Integer, Class<? extends IInterceptor>>> it = d.f86114e.entrySet().iterator();
                while (it.hasNext()) {
                    Class<? extends IInterceptor> value = it.next().getValue();
                    try {
                        IInterceptor iInterceptorNewInstance = value.getConstructor(new Class[0]).newInstance(new Object[0]);
                        iInterceptorNewInstance.init(this.f86104a);
                        d.f86115f.add(iInterceptorNewInstance);
                    } catch (Exception e11) {
                        throw new HandlerException("ARouter::ARouter init interceptor error! name = [" + value.getName() + "], reason = [" + e11.getMessage() + "]");
                    }
                }
                boolean unused = b.f86096a = true;
                q.a.f86821c.info(ILogger.defaultTag, "ARouter interceptors init over.");
                synchronized (b.f86097b) {
                    b.f86097b.notifyAll();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f0(int i11, r.a aVar, Postcard postcard) {
        if (i11 < d.f86115f.size()) {
            d.f86115f.get(i11).process(postcard, new C0668b(aVar, i11, postcard));
        }
    }

    private static void j0() {
        synchronized (f86097b) {
            while (!f86096a) {
                try {
                    f86097b.wait(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (InterruptedException e11) {
                    throw new HandlerException("ARouter::Interceptor init cost too much time error! reason = [" + e11.getMessage() + "]");
                }
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.InterceptorService
    public void doInterceptions(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!s.c.b(d.f86114e)) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        j0();
        if (f86096a) {
            p.c.f86107b.execute(new a(postcard, interceptorCallback));
        } else {
            interceptorCallback.onInterrupt(new HandlerException("Interceptors initialization takes too much time."));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        p.c.f86107b.execute(new c(context));
    }
}
