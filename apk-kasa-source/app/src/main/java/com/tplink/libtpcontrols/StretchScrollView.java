package com.tplink.libtpcontrols;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes6.dex */
public class StretchScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f68162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f68167f;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (1 == message.what && StretchScrollView.this.f68165d != 0 && StretchScrollView.this.f68164c) {
                StretchScrollView.this.f68165d -= StretchScrollView.this.f68166e;
                if ((StretchScrollView.this.f68166e < 0 && StretchScrollView.this.f68165d > 0) || (StretchScrollView.this.f68166e > 0 && StretchScrollView.this.f68165d < 0)) {
                    StretchScrollView.this.f68165d = 0;
                }
                StretchScrollView.this.f68162a.scrollTo(0, StretchScrollView.this.f68165d);
                sendEmptyMessageDelayed(1, 20L);
            }
        }
    }

    public StretchScrollView(Context context) {
        super(context);
        this.f68164c = false;
        this.f68165d = 0;
        this.f68166e = 0;
        this.f68167f = new a();
        g();
    }

    private void f(MotionEvent motionEvent) {
        int scrollY;
        int action = motionEvent.getAction();
        if (action == 1) {
            int scrollY2 = this.f68162a.getScrollY();
            this.f68165d = scrollY2;
            if (scrollY2 != 0) {
                this.f68164c = true;
                this.f68166e = (int) (scrollY2 / 10.0f);
                this.f68167f.sendEmptyMessage(1);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float y11 = motionEvent.getY();
        int i11 = (int) (this.f68163b - y11);
        this.f68163b = y11;
        if (!h() || (scrollY = this.f68162a.getScrollY()) >= 400 || scrollY <= -400) {
            return;
        }
        this.f68162a.scrollBy(0, (int) (i11 * 0.4f));
        this.f68164c = false;
    }

    private void g() {
        setOverScrollMode(2);
    }

    private boolean h() {
        int measuredHeight = this.f68162a.getMeasuredHeight() - getHeight();
        int scrollY = getScrollY();
        return scrollY == 0 || scrollY == measuredHeight;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.f68162a = getChildAt(0);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f68163b = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f68162a != null) {
            f(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public StretchScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68164c = false;
        this.f68165d = 0;
        this.f68166e = 0;
        this.f68167f = new a();
        g();
    }

    public StretchScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68164c = false;
        this.f68165d = 0;
        this.f68166e = 0;
        this.f68167f = new a();
        g();
    }
}
