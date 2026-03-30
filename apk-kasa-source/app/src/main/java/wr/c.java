package wr;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: OnTouchListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f92258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f92259b;

    /* JADX INFO: compiled from: OnTouchListener.java */
    public interface a {
        boolean b(int i11, View view, MotionEvent motionEvent);
    }

    public c(a aVar, int i11) {
        this.f92258a = aVar;
        this.f92259b = i11;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f92258a.b(this.f92259b, view, motionEvent);
    }
}
