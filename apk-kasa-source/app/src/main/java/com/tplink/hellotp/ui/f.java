package com.tplink.hellotp.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CompositeOnTouchListener.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<View.OnTouchListener> f22564a = new ArrayList();

    public void a(View.OnTouchListener onTouchListener) {
        this.f22564a.remove(onTouchListener);
        this.f22564a.add(onTouchListener);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Iterator<View.OnTouchListener> it = this.f22564a.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (it.next().onTouch(view, motionEvent)) {
                z11 = true;
            }
        }
        return z11;
    }
}
