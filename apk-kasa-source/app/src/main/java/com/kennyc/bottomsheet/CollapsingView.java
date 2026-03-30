package com.kennyc.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import h5.f;

/* JADX INFO: loaded from: classes2.dex */
public class CollapsingView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewDragHelper f9718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f9721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9722e;

    interface b {
        void a();
    }

    private class c extends ViewDragHelper.Callback {
        private c() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i11, int i12) {
            if (i11 > 0) {
                return i11;
            }
            return 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return CollapsingView.this.getMeasuredHeight();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i11, int i12, int i13, int i14) {
            super.onViewPositionChanged(view, i11, i12, i13, i14);
            if (i12 < CollapsingView.this.f9720c || CollapsingView.this.f9721d == null) {
                return;
            }
            CollapsingView.this.f9721d.a();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f11, float f12) {
            super.onViewReleased(view, f11, f12);
            if (f12 >= 800.0f || view.getTop() >= CollapsingView.this.f9719b) {
                CollapsingView.this.f9718a.settleCapturedViewAt(view.getLeft(), CollapsingView.this.f9720c);
            } else {
                CollapsingView.this.f9718a.settleCapturedViewAt(view.getLeft(), 0);
            }
            CollapsingView.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i11) {
            GridView gridView;
            if (!CollapsingView.this.f9722e) {
                return false;
            }
            if ((view instanceof LinearLayout) && view.getId() == f.container && (gridView = (GridView) view.findViewById(f.grid)) != null) {
                return !gridView.canScrollVertically(-1);
            }
            return true;
        }
    }

    public CollapsingView(Context context) {
        super(context);
        this.f9722e = true;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f9718a.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void f(boolean z11) {
        this.f9722e = z11;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9718a = ViewDragHelper.create(this, 0.8f, new c());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f9718a.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f9720c = i12;
        this.f9719b = i12 / 2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f9718a.processTouchEvent(motionEvent);
        return true;
    }

    public void setCollapseListener(b bVar) {
        this.f9721d = bVar;
    }

    public CollapsingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9722e = true;
    }

    public CollapsingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f9722e = true;
    }
}
