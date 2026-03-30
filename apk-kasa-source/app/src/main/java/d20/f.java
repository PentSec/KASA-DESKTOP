package d20;

import android.os.Handler;
import android.os.HandlerThread;
import org.ksoap2.serialization.h;

/* JADX INFO: compiled from: SoapManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static f f74298c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerThread f74299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f74300b;

    /* JADX INFO: compiled from: SoapManager.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f74301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f74302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f74303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f74304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f74305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d20.a f74306f;

        a(String str, String str2, h hVar, String str3, String str4, d20.a aVar) {
            this.f74301a = str;
            this.f74302b = str2;
            this.f74303c = hVar;
            this.f74304d = str3;
            this.f74305e = str4;
            this.f74306f = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f74306f.a(b.e(this.f74301a, this.f74302b, this.f74303c, this.f74304d, this.f74305e));
        }
    }

    private f() {
        HandlerThread handlerThread = new HandlerThread("MyHandlerThread");
        this.f74299a = handlerThread;
        handlerThread.start();
        this.f74300b = new Handler(this.f74299a.getLooper());
    }

    public static f a() {
        if (f74298c == null) {
            f74298c = new f();
        }
        return f74298c;
    }

    public void b(d20.a aVar, String str, String str2, h hVar, String str3, String str4) {
        this.f74300b.post(new a(str, str2, hVar, str3, str4, aVar));
    }
}
