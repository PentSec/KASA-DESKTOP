package com.tplink.iot.view.ipcamera.widget.timeaxis;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes5.dex */
public class TimeAxisHorizontalScrollView extends HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f55061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f55064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f55065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f55066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f55067g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f55068i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f55069k;

    public interface a {
    }

    protected interface b {
        void c();

        void d();

        void e(TimeAxisHorizontalScrollView timeAxisHorizontalScrollView, int i11, int i12, int i13, int i14);

        void f();

        void h(float f11);

        void k();
    }

    public TimeAxisHorizontalScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f55061a = null;
        this.f55062b = 0;
        this.f55063c = 0;
        this.f55064d = 1.0f;
        this.f55065e = -1.0f;
        this.f55066f = -1.0f;
        this.f55067g = false;
        this.f55068i = false;
        this.f55069k = true;
    }

    private float a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() < 2) {
            return 0.0f;
        }
        float x11 = motionEvent.getX(0) - motionEvent.getX(1);
        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        return super.canScrollHorizontally(i11) && this.f55062b != 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f55069k) {
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof ViewPager) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
        b bVar = this.f55061a;
        if (bVar == null || this.f55062b == 2) {
            return;
        }
        bVar.e(this, i11, i12, i13, i14);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f55061a != null) {
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                this.f55063c = 0;
                this.f55062b = 0;
                this.f55065e = -1.0f;
                this.f55066f = -1.0f;
            } else if (action == 1) {
                int i11 = this.f55062b;
                if (i11 == 3) {
                    if (this.f55067g) {
                        int i12 = (this.f55065e > 0.0f ? 1 : (this.f55065e == 0.0f ? 0 : -1));
                        this.f55065e = -1.0f;
                    }
                    if (this.f55068i) {
                        int i13 = (this.f55066f > 0.0f ? 1 : (this.f55066f == 0.0f ? 0 : -1));
                        this.f55066f = -1.0f;
                    }
                } else if (i11 != 0) {
                    this.f55061a.c();
                }
                this.f55062b = 0;
            } else if (action == 2) {
                if (this.f55062b == 2) {
                    float fA = a(motionEvent);
                    if (fA > 10.0f) {
                        int i14 = this.f55063c;
                        if (i14 < 2) {
                            this.f55063c = i14 + 1;
                        } else {
                            this.f55063c = 0;
                            this.f55061a.h((float) Math.pow(fA / this.f55064d, 1.0d));
                            this.f55064d = fA;
                        }
                    }
                    return true;
                }
                if (this.f55067g) {
                    if (getScrollX() == 0 && this.f55065e == -1.0f) {
                        this.f55065e = motionEvent.getX();
                    }
                    int i15 = (this.f55065e > 0.0f ? 1 : (this.f55065e == 0.0f ? 0 : -1));
                }
                if (this.f55068i) {
                    ViewGroup viewGroup = (ViewGroup) getChildAt(0);
                    View childAt = null;
                    for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
                        if (viewGroup.getChildAt(i16) instanceof TimeAxisScaleView) {
                            childAt = viewGroup.getChildAt(i16);
                        }
                    }
                    if (childAt != null && getScrollX() + getWidth() == childAt.getRight() && this.f55066f == -1.0f) {
                        this.f55066f = motionEvent.getX();
                    }
                    int i17 = (this.f55066f > 0.0f ? 1 : (this.f55066f == 0.0f ? 0 : -1));
                }
            } else if (action == 5) {
                float fA2 = a(motionEvent);
                this.f55064d = fA2;
                if (fA2 > 10.0f && this.f55062b != 2) {
                    this.f55062b = 2;
                    this.f55061a.f();
                }
            }
        }
        if (this.f55062b == 2) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected boolean overScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        boolean zOverScrollBy = super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
        b bVar = this.f55061a;
        if (bVar != null && zOverScrollBy) {
            if (i11 > 0) {
                bVar.k();
            } else {
                bVar.d();
            }
        }
        return zOverScrollBy;
    }

    public void setCanLoadLeftMore(boolean z11) {
        this.f55067g = z11;
    }

    public void setCanLoadRightMore(boolean z11) {
        this.f55068i = z11;
    }

    public void setInterceptTouch(boolean z11) {
        this.f55069k = z11;
    }

    public void setScrollViewListener(b bVar) {
        this.f55061a = bVar;
    }

    public TimeAxisHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55061a = null;
        this.f55062b = 0;
        this.f55063c = 0;
        this.f55064d = 1.0f;
        this.f55065e = -1.0f;
        this.f55066f = -1.0f;
        this.f55067g = false;
        this.f55068i = false;
        this.f55069k = true;
    }

    public void setOnLoadingMoreListener(a aVar) {
    }

    public TimeAxisHorizontalScrollView(Context context) {
        super(context);
        this.f55061a = null;
        this.f55062b = 0;
        this.f55063c = 0;
        this.f55064d = 1.0f;
        this.f55065e = -1.0f;
        this.f55066f = -1.0f;
        this.f55067g = false;
        this.f55068i = false;
        this.f55069k = true;
    }
}
