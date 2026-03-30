package com.tplink.hellotp.ui.slidingmenu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.ui.slidingmenu.SlidingMenu;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CustomViewBehind extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CustomViewAbove f22791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f22792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f22793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22796g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22797i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22798k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f22799o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22800p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f22801q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f22802r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22803s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f22804v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22805w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Bitmap f22806x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f22807y;

    public CustomViewBehind(Context context) {
        this(context, null);
    }

    private int getSelectorTop() {
        return this.f22807y.getTop() + ((this.f22807y.getHeight() - this.f22806x.getHeight()) / 2);
    }

    public void a(View view, Canvas canvas, float f11) {
        int left;
        int right;
        int behindWidth;
        if (this.f22798k) {
            int right2 = 0;
            this.f22799o.setColor(Color.argb((int) (this.f22804v * 255.0f * Math.abs(1.0f - f11)), 0, 0, 0));
            int i11 = this.f22797i;
            if (i11 == 0) {
                right2 = view.getLeft() - getBehindWidth();
                left = view.getLeft();
            } else {
                if (i11 == 1) {
                    right2 = view.getRight();
                    right = view.getRight();
                    behindWidth = getBehindWidth();
                } else if (i11 == 2) {
                    canvas.drawRect(view.getLeft() - getBehindWidth(), 0.0f, view.getLeft(), getHeight(), this.f22799o);
                    right2 = view.getRight();
                    right = view.getRight();
                    behindWidth = getBehindWidth();
                } else {
                    left = 0;
                }
                left = right + behindWidth;
            }
            canvas.drawRect(right2, 0.0f, left, getHeight(), this.f22799o);
        }
    }

    public void b(View view, Canvas canvas, float f11) {
        View view2;
        if (this.f22805w && this.f22806x != null && (view2 = this.f22807y) != null && ((String) view2.getTag(i.selected_view)).equals("CustomViewBehindSelectedView")) {
            canvas.save();
            int width = (int) (this.f22806x.getWidth() * f11);
            int i11 = this.f22797i;
            if (i11 == 0) {
                int left = view.getLeft();
                int i12 = left - width;
                canvas.clipRect(i12, 0, left, getHeight());
                canvas.drawBitmap(this.f22806x, i12, getSelectorTop(), (Paint) null);
            } else if (i11 == 1) {
                int right = view.getRight();
                canvas.clipRect(right, 0, width + right, getHeight());
                canvas.drawBitmap(this.f22806x, r7 - r5.getWidth(), getSelectorTop(), (Paint) null);
            }
            canvas.restore();
        }
    }

    public void c(View view, Canvas canvas) {
        int right;
        int left;
        int i11;
        if (this.f22801q == null || this.f22803s <= 0) {
            return;
        }
        int i12 = this.f22797i;
        if (i12 != 0) {
            if (i12 == 1) {
                right = view.getRight();
            } else if (i12 == 2) {
                if (this.f22802r != null) {
                    int right2 = view.getRight();
                    this.f22802r.setBounds(right2, 0, this.f22803s + right2, getHeight());
                    this.f22802r.draw(canvas);
                }
                left = view.getLeft();
                i11 = this.f22803s;
            } else {
                right = 0;
            }
            this.f22801q.setBounds(right, 0, this.f22803s + right, getHeight());
            this.f22801q.draw(canvas);
        }
        left = view.getLeft();
        i11 = this.f22803s;
        right = left - i11;
        this.f22801q.setBounds(right, 0, this.f22803s + right, getHeight());
        this.f22801q.draw(canvas);
    }

    public int d(View view) {
        int i11 = this.f22797i;
        if (i11 == 0 || i11 == 2) {
            return view.getLeft() - getBehindWidth();
        }
        if (i11 == 1) {
            return view.getLeft();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public int e(View view) {
        int i11 = this.f22797i;
        if (i11 == 0) {
            return view.getLeft();
        }
        if (i11 == 1 || i11 == 2) {
            return view.getLeft() + getBehindWidth();
        }
        return 0;
    }

    public int f(View view, int i11) {
        int i12 = this.f22797i;
        if (i12 == 0) {
            if (i11 == 0) {
                return view.getLeft() - getBehindWidth();
            }
            if (i11 == 2) {
                return view.getLeft();
            }
        } else if (i12 == 1) {
            if (i11 == 0) {
                return view.getLeft();
            }
            if (i11 == 2) {
                return view.getLeft() + getBehindWidth();
            }
        } else if (i12 == 2) {
            if (i11 == 0) {
                return view.getLeft() - getBehindWidth();
            }
            if (i11 == 2) {
                return view.getLeft() + getBehindWidth();
            }
        }
        return view.getLeft();
    }

    public int g(int i11) {
        if (i11 > 1) {
            i11 = 2;
        } else if (i11 < 1) {
            i11 = 0;
        }
        int i12 = this.f22797i;
        if (i12 == 0 && i11 > 1) {
            return 0;
        }
        if (i12 != 1 || i11 >= 1) {
            return i11;
        }
        return 2;
    }

    public int getBehindWidth() {
        return this.f22792c.getWidth();
    }

    public View getContent() {
        return this.f22792c;
    }

    public int getMarginThreshold() {
        return this.f22794e;
    }

    public int getMode() {
        return this.f22797i;
    }

    public float getScrollScale() {
        return this.f22800p;
    }

    public View getSecondaryContent() {
        return this.f22793d;
    }

    public boolean h(View view, int i11) {
        int left = view.getLeft();
        int right = view.getRight();
        int i12 = this.f22797i;
        if (i12 == 0) {
            return i11 >= left && i11 <= this.f22794e + left;
        }
        if (i12 == 1) {
            return i11 <= right && i11 >= right - this.f22794e;
        }
        if (i12 == 2) {
            return (i11 >= left && i11 <= this.f22794e + left) || (i11 <= right && i11 >= right - this.f22794e);
        }
        return false;
    }

    public boolean i(float f11) {
        int i11 = this.f22797i;
        return i11 == 0 ? f11 > 0.0f : i11 == 1 ? f11 < 0.0f : i11 == 2;
    }

    public boolean j(float f11) {
        int i11 = this.f22797i;
        return i11 == 0 ? f11 < 0.0f : i11 == 1 ? f11 > 0.0f : i11 == 2;
    }

    public boolean k(View view, int i11, float f11) {
        int i12 = this.f22790a;
        return i12 != 0 ? i12 == 1 : l(view, i11, f11);
    }

    public boolean l(View view, int i11, float f11) {
        int i12 = this.f22797i;
        return (i12 == 0 || (i12 == 2 && i11 == 0)) ? f11 >= ((float) view.getLeft()) : (i12 == 1 || (i12 == 2 && i11 == 2)) && f11 <= ((float) view.getRight());
    }

    public void m(View view, int i11, int i12) {
        int i13 = this.f22797i;
        if (i13 == 0) {
            i = i11 >= view.getLeft() ? 4 : 0;
            scrollTo((int) ((i11 + getBehindWidth()) * this.f22800p), i12);
        } else if (i13 == 1) {
            i = i11 <= view.getLeft() ? 4 : 0;
            scrollTo((int) ((getBehindWidth() - getWidth()) + ((i11 - getBehindWidth()) * this.f22800p)), i12);
        } else if (i13 == 2) {
            this.f22792c.setVisibility(i11 >= view.getLeft() ? 4 : 0);
            this.f22793d.setVisibility(i11 <= view.getLeft() ? 4 : 0);
            i = i11 == 0 ? 4 : 0;
            if (i11 <= view.getLeft()) {
                scrollTo((int) ((i11 + getBehindWidth()) * this.f22800p), i12);
            } else {
                scrollTo((int) ((getBehindWidth() - getWidth()) + ((i11 - getBehindWidth()) * this.f22800p)), i12);
            }
        }
        if (i == 4) {
            Log.v("CustomViewBehind", "behind INVISIBLE");
        }
        setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.f22796g;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        this.f22792c.layout(0, 0, i15 - this.f22795f, i16);
        View view = this.f22793d;
        if (view != null) {
            view.layout(0, 0, i15 - this.f22795f, i16);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int defaultSize = View.getDefaultSize(0, i11);
        int defaultSize2 = View.getDefaultSize(0, i12);
        setMeasuredDimension(defaultSize, defaultSize2);
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, 0, defaultSize - this.f22795f);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, 0, defaultSize2);
        this.f22792c.measure(childMeasureSpec, childMeasureSpec2);
        View view = this.f22793d;
        if (view != null) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.f22796g;
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        super.scrollTo(i11, i12);
    }

    public void setChildrenEnabled(boolean z11) {
        this.f22796g = z11;
    }

    public void setContent(View view) {
        View view2 = this.f22792c;
        if (view2 != null) {
            removeView(view2);
        }
        this.f22792c = view;
        addView(view);
    }

    public void setCustomViewAbove(CustomViewAbove customViewAbove) {
        this.f22791b = customViewAbove;
    }

    public void setFadeDegree(float f11) {
        if (f11 > 1.0f || f11 < 0.0f) {
            throw new IllegalStateException("The BehindFadeDegree must be between 0.0f and 1.0f");
        }
        this.f22804v = f11;
    }

    public void setFadeEnabled(boolean z11) {
        this.f22798k = z11;
    }

    public void setMarginThreshold(int i11) {
        this.f22794e = i11;
    }

    public void setMode(int i11) {
        if (i11 == 0 || i11 == 1) {
            View view = this.f22792c;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f22793d;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        }
        this.f22797i = i11;
    }

    public void setScrollScale(float f11) {
        this.f22800p = f11;
    }

    public void setSecondaryContent(View view) {
        View view2 = this.f22793d;
        if (view2 != null) {
            removeView(view2);
        }
        this.f22793d = view;
        addView(view);
    }

    public void setSecondaryShadowDrawable(Drawable drawable) {
        this.f22802r = drawable;
        invalidate();
    }

    public void setSelectedView(View view) {
        View view2 = this.f22807y;
        if (view2 != null) {
            view2.setTag(i.selected_view, null);
            this.f22807y = null;
        }
        if (view == null || view.getParent() == null) {
            return;
        }
        this.f22807y = view;
        view.setTag(i.selected_view, "CustomViewBehindSelectedView");
        invalidate();
    }

    public void setSelectorBitmap(Bitmap bitmap) {
        this.f22806x = bitmap;
        refreshDrawableState();
    }

    public void setSelectorEnabled(boolean z11) {
        this.f22805w = z11;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.f22801q = drawable;
        invalidate();
    }

    public void setShadowWidth(int i11) {
        this.f22803s = i11;
        invalidate();
    }

    public void setTouchMode(int i11) {
        this.f22790a = i11;
    }

    public void setWidthOffset(int i11) {
        this.f22795f = i11;
        requestLayout();
    }

    public CustomViewBehind(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22790a = 0;
        this.f22799o = new Paint();
        this.f22805w = true;
        this.f22794e = (int) TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
    }

    public void setCanvasTransformer(SlidingMenu.c cVar) {
    }
}
