package a00;

import android.os.Handler;
import android.os.Message;
import java.io.IOException;

/* JADX INFO: compiled from: M3U8InfoManger.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h f76c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c00.c f77a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f78b = new a();

    /* JADX INFO: compiled from: M3U8InfoManger.java */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 1101) {
                h.this.f77a.onError((Throwable) message.obj);
            } else {
                if (i11 != 1102) {
                    return;
                }
                h.this.f77a.b((b00.a) message.obj);
            }
        }
    }

    /* JADX INFO: compiled from: M3U8InfoManger.java */
    class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f80a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f81b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f82c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f83d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f84e;

        b(String str, String str2, String str3, boolean z11, String str4) {
            this.f80a = str;
            this.f81b = str2;
            this.f82c = str3;
            this.f83d = z11;
            this.f84e = str4;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            try {
                h.this.g(d00.a.d(this.f80a, this.f81b, this.f82c, this.f83d, this.f84e));
            } catch (IOException e11) {
                h.this.f(e11);
            }
        }
    }

    private h() {
    }

    public static h d() {
        synchronized (h.class) {
            if (f76c == null) {
                f76c = new h();
            }
        }
        return f76c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Throwable th2) {
        Message messageObtainMessage = this.f78b.obtainMessage();
        messageObtainMessage.obj = th2;
        messageObtainMessage.what = 1101;
        this.f78b.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(b00.a aVar) {
        Message messageObtainMessage = this.f78b.obtainMessage();
        messageObtainMessage.obj = aVar;
        messageObtainMessage.what = 1102;
        this.f78b.sendMessage(messageObtainMessage);
    }

    public synchronized void e(String str, String str2, String str3, boolean z11, String str4, c00.c cVar) {
        this.f77a = cVar;
        cVar.onStart();
        new b(str, str2, str3, z11, str4).start();
    }
}
