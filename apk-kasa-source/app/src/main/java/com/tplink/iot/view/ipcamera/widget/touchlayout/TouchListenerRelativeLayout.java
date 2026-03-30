package com.tplink.iot.view.ipcamera.widget.touchlayout;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class TouchListenerRelativeLayout extends RelativeLayout implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f55273d = ViewConfiguration.getDoubleTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f55274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GestureDetector f55275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f55276c;

    public interface a {
        void M(MotionEvent motionEvent);

        void Xa(MotionEvent motionEvent);

        void onSingleTapUp(MotionEvent motionEvent);
    }

    private static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TouchListenerRelativeLayout f55277a;

        b(TouchListenerRelativeLayout touchListenerRelativeLayout) {
            this.f55277a = (TouchListenerRelativeLayout) new WeakReference(touchListenerRelativeLayout).get();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MotionEvent motionEvent;
            super.handleMessage(message);
            if (this.f55277a == null || message.what != 1 || (motionEvent = (MotionEvent) message.getData().getParcelable(NotificationCompat.CATEGORY_EVENT)) == null) {
                return;
            }
            this.f55277a.c(motionEvent);
        }
    }

    public TouchListenerRelativeLayout(Context context) {
        super(context);
        b(context);
    }

    private void b(Context context) {
        setClickable(true);
        this.f55276c = new b(this);
        GestureDetector gestureDetector = new GestureDetector(context, this);
        this.f55275b = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(MotionEvent motionEvent) {
        a aVar = this.f55274a;
        if (aVar != null) {
            aVar.Xa(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f55275b.onTouchEvent(motionEvent);
        this.f55276c.removeMessages(1);
        if (motionEvent.getAction() == 1) {
            Message messageObtainMessage = this.f55276c.obtainMessage(1);
            Bundle bundle = new Bundle();
            bundle.putParcelable(NotificationCompat.CATEGORY_EVENT, motionEvent);
            messageObtainMessage.setData(bundle);
            this.f55276c.sendMessageDelayed(messageObtainMessage, f55273d);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        a aVar = this.f55274a;
        if (aVar == null) {
            return true;
        }
        aVar.M(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        a aVar = this.f55274a;
        if (aVar == null) {
            return true;
        }
        aVar.onSingleTapUp(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public void setListener(a aVar) {
        this.f55274a = aVar;
    }

    public TouchListenerRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public TouchListenerRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b(context);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }
}
