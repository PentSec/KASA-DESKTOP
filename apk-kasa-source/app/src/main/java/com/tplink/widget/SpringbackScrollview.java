package com.tplink.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes4.dex */
public class SpringbackScrollview extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f72013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f72014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f72015c;

    public SpringbackScrollview(Context context) {
        super(context);
        this.f72015c = new Rect();
    }

    public void a() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.f72013a.getTop(), this.f72015c.top);
        translateAnimation.setDuration(200L);
        this.f72013a.startAnimation(translateAnimation);
        View view = this.f72013a;
        Rect rect = this.f72015c;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
        this.f72015c.setEmpty();
    }

    public void b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f72014b = motionEvent.getY();
            return;
        }
        if (action == 1) {
            if (c()) {
                a();
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float f11 = this.f72014b;
        float y11 = motionEvent.getY();
        int i11 = (int) (f11 - y11);
        this.f72014b = y11;
        if (d()) {
            if (this.f72015c.isEmpty()) {
                this.f72015c.set(this.f72013a.getLeft(), this.f72013a.getTop(), this.f72013a.getRight(), this.f72013a.getBottom());
                return;
            }
            int top = this.f72013a.getTop() - i11;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) this.f72013a.getContext().getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            if (Math.abs(top) > ((double) displayMetrics.heightPixels) / 2.0d) {
                return;
            }
            View view = this.f72013a;
            view.layout(view.getLeft(), top, this.f72013a.getRight(), this.f72013a.getBottom() - i11);
        }
    }

    public boolean c() {
        return !this.f72015c.isEmpty();
    }

    public boolean d() {
        int measuredHeight = this.f72013a.getMeasuredHeight() - getHeight();
        int scrollY = getScrollY();
        return scrollY == 0 || scrollY == measuredHeight;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (getChildCount() > 0) {
            this.f72013a = getChildAt(0);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f72013a == null) {
            return super.onTouchEvent(motionEvent);
        }
        b(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public SpringbackScrollview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f72015c = new Rect();
    }
}
