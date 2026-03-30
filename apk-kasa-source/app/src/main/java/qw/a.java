package qw;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: OnDoubleClickListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87304a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87305b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f87306c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f87307d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87308e = 800;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC0693a f87309f;

    /* JADX INFO: renamed from: qw.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OnDoubleClickListener.java */
    public interface InterfaceC0693a {
        void K2(View view);
    }

    public a(InterfaceC0693a interfaceC0693a) {
        this.f87309f = interfaceC0693a;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int i11 = this.f87305b + 1;
            this.f87305b = i11;
            if (1 == i11) {
                this.f87306c = System.currentTimeMillis();
            } else if (2 == i11) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f87307d = jCurrentTimeMillis;
                if (jCurrentTimeMillis - this.f87306c < 800) {
                    InterfaceC0693a interfaceC0693a = this.f87309f;
                    if (interfaceC0693a != null) {
                        interfaceC0693a.K2(view);
                    }
                    this.f87305b = 0;
                    this.f87306c = 0L;
                } else {
                    this.f87306c = jCurrentTimeMillis;
                    this.f87305b = 1;
                }
                this.f87307d = 0L;
            }
        }
        return true;
    }
}
