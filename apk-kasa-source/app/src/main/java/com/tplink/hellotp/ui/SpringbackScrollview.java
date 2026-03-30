package com.tplink.hellotp.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes3.dex */
public class SpringbackScrollview extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f22174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f22176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22177d;

    public SpringbackScrollview(Context context) {
        super(context);
        this.f22176c = new Rect();
        this.f22177d = true;
    }

    public void a() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.f22174a.getTop(), this.f22176c.top);
        translateAnimation.setDuration(200L);
        this.f22174a.startAnimation(translateAnimation);
        View view = this.f22174a;
        Rect rect = this.f22176c;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
        this.f22176c.setEmpty();
    }

    public void b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f22175b = motionEvent.getY();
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
        float f11 = this.f22175b;
        float y11 = motionEvent.getY();
        int i11 = (int) (f11 - y11);
        this.f22175b = y11;
        if (d()) {
            if (this.f22176c.isEmpty()) {
                this.f22176c.set(this.f22174a.getLeft(), this.f22174a.getTop(), this.f22174a.getRight(), this.f22174a.getBottom());
                return;
            }
            int top = this.f22174a.getTop() - i11;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) this.f22174a.getContext().getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            if (Math.abs(top) > ((double) displayMetrics.heightPixels) / 7.0d) {
                return;
            }
            View view = this.f22174a;
            view.layout(view.getLeft(), top, this.f22174a.getRight(), this.f22174a.getBottom() - i11);
        }
    }

    public boolean c() {
        return !this.f22176c.isEmpty();
    }

    public boolean d() {
        int measuredHeight = this.f22174a.getMeasuredHeight() - getHeight();
        int scrollY = getScrollY();
        return scrollY == 0 || scrollY == measuredHeight;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (getChildCount() > 0) {
            this.f22174a = getChildAt(0);
        }
        super.onFinishInflate();
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f22177d) {
            return false;
        }
        if (this.f22174a == null) {
            return super.onTouchEvent(motionEvent);
        }
        b(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollable(boolean z11) {
        this.f22177d = z11;
    }

    public SpringbackScrollview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22176c = new Rect();
        this.f22177d = true;
    }
}
