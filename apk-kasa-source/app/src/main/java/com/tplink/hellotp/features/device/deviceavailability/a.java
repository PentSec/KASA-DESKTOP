package com.tplink.hellotp.features.device.deviceavailability;

import android.view.MotionEvent;
import android.view.View;
import u7.i;

/* JADX INFO: compiled from: AddDeviceItemViewDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f14721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f14722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnTouchListener f14723c = new ViewOnTouchListenerC0268a();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AddDeviceItemViewDelegate.java */
    class ViewOnTouchListenerC0268a implements View.OnTouchListener {
        ViewOnTouchListenerC0268a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                a.this.c(true);
            } else {
                if (action != 3 && action != 4 && action != 1) {
                    return zOnTouchEvent;
                }
                a.this.c(false);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: AddDeviceItemViewDelegate.java */
    public interface b {
        void setPressedState(boolean z11);
    }

    public a(b bVar, View view) {
        this.f14721a = bVar;
        this.f14722b = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z11) {
        this.f14721a.setPressedState(z11);
    }

    public void b() {
        this.f14722b.findViewById(i.root_view).setOnTouchListener(this.f14723c);
    }
}
