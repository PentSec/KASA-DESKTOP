package com.tplink.libtpinappmessaging.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;

/* JADX INFO: loaded from: classes6.dex */
public class TPWebView extends WebView implements NestedScrollingChild {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f69762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f69763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NestedScrollingChildHelper f69765e;

    public TPWebView(Context context) {
        super(context);
        this.f69762b = new int[2];
        this.f69763c = new int[2];
        a();
    }

    private void a() {
        this.f69765e = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return this.f69765e.dispatchNestedFling(f11, f12, z11);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return this.f69765e.dispatchNestedPreFling(f11, f12);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return this.f69765e.dispatchNestedPreScroll(i11, i12, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return this.f69765e.dispatchNestedScroll(i11, i12, i13, i14, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.f69765e.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f69765e.isNestedScrollingEnabled();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 0) {
            this.f69764d = 0;
        }
        int y11 = (int) motionEvent.getY();
        motionEvent.offsetLocation(0.0f, this.f69764d);
        if (actionMasked == 0) {
            this.f69761a = y11;
            startNestedScroll(3);
            return super.onTouchEvent(motionEvent);
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int i11 = this.f69761a - y11;
                if (dispatchNestedPreScroll(0, i11, this.f69763c, this.f69762b)) {
                    i11 -= this.f69763c[1];
                    motionEventObtain.offsetLocation(0.0f, this.f69762b[1]);
                    this.f69764d += this.f69762b[1];
                }
                int scrollY = getScrollY();
                this.f69761a = y11 - this.f69762b[1];
                int iMax = Math.max(0, scrollY + i11);
                int i12 = i11 - (iMax - scrollY);
                if (dispatchNestedScroll(0, iMax - i12, 0, i12, this.f69762b)) {
                    int i13 = this.f69761a;
                    int i14 = this.f69762b[1];
                    this.f69761a = i13 - i14;
                    motionEventObtain.offsetLocation(0.0f, i14);
                    this.f69764d += this.f69762b[1];
                }
                if (this.f69763c[1] != 0 || this.f69762b[1] != 0) {
                    return false;
                }
                motionEventObtain.recycle();
                return super.onTouchEvent(motionEventObtain);
            }
            if (actionMasked != 3 && actionMasked != 5) {
                return false;
            }
        }
        stopNestedScroll();
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z11) {
        this.f69765e.setNestedScrollingEnabled(z11);
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i11) throws Exception {
        try {
            super.setOverScrollMode(i11);
        } catch (Exception e11) {
            if (e11.getMessage() == null || !e11.getMessage().toLowerCase().contains("webview")) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i11) {
        return this.f69765e.startNestedScroll(i11);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.f69765e.stopNestedScroll();
    }

    public TPWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69762b = new int[2];
        this.f69763c = new int[2];
        a();
    }

    public TPWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69762b = new int[2];
        this.f69763c = new int[2];
        a();
    }
}
