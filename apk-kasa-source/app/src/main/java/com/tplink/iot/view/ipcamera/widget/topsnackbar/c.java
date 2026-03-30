package com.tplink.iot.view.ipcamera.widget.topsnackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: classes5.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f55261e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f55262a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f55263b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0394c f55264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0394c f55265d;

    /* JADX INFO: compiled from: SnackbarManager.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            c.this.f((C0394c) message.obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    interface b {
        String content();

        void dismiss(int i11);

        View getParentView();

        void show();
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.widget.topsnackbar.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SnackbarManager.java */
    private static class C0394c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<b> f55267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f55268b;

        C0394c(int i11, b bVar) {
            this.f55267a = new WeakReference<>(bVar);
            this.f55268b = i11;
        }

        boolean d(b bVar) {
            return bVar != null && this.f55267a.get() == bVar;
        }
    }

    private c() {
    }

    private boolean b(C0394c c0394c, int i11) {
        b bVar = (b) c0394c.f55267a.get();
        if (bVar == null) {
            return false;
        }
        this.f55263b.removeCallbacksAndMessages(c0394c);
        bVar.dismiss(i11);
        return true;
    }

    static c e() {
        if (f55261e == null) {
            f55261e = new c();
        }
        return f55261e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(C0394c c0394c) {
        synchronized (this.f55262a) {
            if (this.f55264c == c0394c || this.f55265d == c0394c) {
                b(c0394c, 2);
            }
        }
    }

    private boolean g(b bVar) {
        C0394c c0394c = this.f55264c;
        if (c0394c == null) {
            return false;
        }
        b bVar2 = (b) c0394c.f55267a.get();
        if (bVar == null && bVar2 == null) {
            return true;
        }
        if (bVar != null && bVar2 != null) {
            String strContent = bVar.content();
            String strContent2 = bVar2.content();
            if (strContent == null && strContent2 == null) {
                return true;
            }
            if (strContent != null && strContent2 != null) {
                return strContent.equals(strContent2);
            }
        }
        return false;
    }

    private boolean i(b bVar) {
        C0394c c0394c = this.f55264c;
        return c0394c != null && c0394c.d(bVar);
    }

    private boolean j(b bVar) {
        C0394c c0394c = this.f55265d;
        return c0394c != null && c0394c.d(bVar);
    }

    private boolean k(b bVar) {
        C0394c c0394c = this.f55264c;
        if (c0394c == null) {
            return false;
        }
        b bVar2 = (b) c0394c.f55267a.get();
        if (bVar == null && bVar2 == null) {
            return true;
        }
        return (bVar == null || bVar2 == null || bVar.getParentView() != bVar2.getParentView()) ? false : true;
    }

    private void o(C0394c c0394c) {
        if (c0394c.f55268b == -2) {
            return;
        }
        int i11 = c0394c.f55268b > 0 ? c0394c.f55268b : c0394c.f55268b == -1 ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 2750;
        this.f55263b.removeCallbacksAndMessages(c0394c);
        Handler handler = this.f55263b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0394c), i11);
    }

    private void q() {
        C0394c c0394c = this.f55265d;
        if (c0394c != null) {
            this.f55264c = c0394c;
            this.f55265d = null;
            b bVar = (b) c0394c.f55267a.get();
            if (bVar != null) {
                bVar.show();
            } else {
                this.f55264c = null;
            }
        }
    }

    public void c(b bVar) {
        synchronized (this.f55262a) {
            if (i(bVar)) {
                this.f55263b.removeCallbacksAndMessages(this.f55264c);
            }
        }
    }

    public void d(b bVar, int i11) {
        synchronized (this.f55262a) {
            if (i(bVar)) {
                b(this.f55264c, i11);
            } else if (j(bVar)) {
                b(this.f55265d, i11);
            }
        }
    }

    public boolean h(b bVar) {
        boolean z11;
        synchronized (this.f55262a) {
            z11 = i(bVar) || j(bVar);
        }
        return z11;
    }

    public void l(b bVar) {
        synchronized (this.f55262a) {
            if (i(bVar)) {
                this.f55264c = null;
                if (this.f55265d != null) {
                    q();
                }
            }
        }
    }

    public void m(b bVar) {
        synchronized (this.f55262a) {
            if (i(bVar)) {
                o(this.f55264c);
            }
        }
    }

    public void n(b bVar) {
        synchronized (this.f55262a) {
            if (i(bVar)) {
                o(this.f55264c);
            }
        }
    }

    public void p(int i11, b bVar) {
        synchronized (this.f55262a) {
            if (!i(bVar) && (!g(bVar) || !k(bVar))) {
                if (j(bVar)) {
                    this.f55265d.f55268b = i11;
                } else {
                    this.f55265d = new C0394c(i11, bVar);
                }
                C0394c c0394c = this.f55264c;
                if (c0394c == null || !b(c0394c, 4)) {
                    this.f55264c = null;
                    q();
                }
                return;
            }
            this.f55264c.f55268b = i11;
            this.f55263b.removeCallbacksAndMessages(this.f55264c);
            o(this.f55264c);
        }
    }
}
