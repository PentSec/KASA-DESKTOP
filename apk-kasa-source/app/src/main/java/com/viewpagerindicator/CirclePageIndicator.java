package com.viewpagerindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes7.dex */
public class CirclePageIndicator extends View implements PageIndicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f73735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f73736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f73737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f73738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewPager f73739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f73740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f73741g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f73742i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f73743k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f73744o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f73745p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f73746q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f73747r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f73748s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f73749v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f73750w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f73751x;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73752a;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f73752a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f73752a = parcel.readInt();
        }
    }

    public CirclePageIndicator(Context context) {
        this(context, null);
    }

    private int a(int i11) {
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824 || (viewPager = this.f73739e) == null) {
            return size;
        }
        int count = viewPager.getAdapter().getCount();
        float paddingLeft = getPaddingLeft() + getPaddingRight();
        float f11 = this.f73735a;
        int i12 = (int) (paddingLeft + (count * 2 * f11) + ((count - 1) * f11) + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i12, size) : i12;
    }

    private int b(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.f73735a * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    public int getFillColor() {
        return this.f73738d.getColor();
    }

    public int getOrientation() {
        return this.f73745p;
    }

    public int getPageColor() {
        return this.f73736b.getColor();
    }

    public float getRadius() {
        return this.f73735a;
    }

    public int getStrokeColor() {
        return this.f73737c.getColor();
    }

    public float getStrokeWidth() {
        return this.f73737c.getStrokeWidth();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int count;
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        float f11;
        float f12;
        super.onDraw(canvas);
        ViewPager viewPager = this.f73739e;
        if (viewPager == null || (count = viewPager.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.f73741g >= count) {
            setCurrentItem(count - 1);
            return;
        }
        if (this.f73745p == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        float strokeWidth = this.f73735a;
        float f13 = 3.0f * strokeWidth;
        float f14 = paddingLeft + strokeWidth;
        float f15 = paddingTop + strokeWidth;
        if (this.f73746q) {
            f15 += (((height - paddingTop) - paddingBottom) / 2.0f) - ((count * f13) / 2.0f);
        }
        if (this.f73737c.getStrokeWidth() > 0.0f) {
            strokeWidth -= this.f73737c.getStrokeWidth() / 2.0f;
        }
        for (int i11 = 0; i11 < count; i11++) {
            float f16 = (i11 * f13) + f15;
            if (this.f73745p == 0) {
                f12 = f14;
            } else {
                f12 = f16;
                f16 = f14;
            }
            if (this.f73736b.getAlpha() > 0) {
                canvas.drawCircle(f16, f12, strokeWidth, this.f73736b);
            }
            float f17 = this.f73735a;
            if (strokeWidth != f17) {
                canvas.drawCircle(f16, f12, f17, this.f73737c);
            }
        }
        boolean z11 = this.f73747r;
        float f18 = (z11 ? this.f73742i : this.f73741g) * f13;
        if (!z11) {
            f18 += this.f73743k * f13;
        }
        if (this.f73745p == 0) {
            float f19 = f15 + f18;
            f11 = f14;
            f14 = f19;
        } else {
            f11 = f15 + f18;
        }
        canvas.drawCircle(f14, f11, this.f73735a, this.f73738d);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f73745p == 0) {
            setMeasuredDimension(a(i11), b(i12));
        } else {
            setMeasuredDimension(b(i11), a(i12));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
        this.f73744o = i11;
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73740f;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
        this.f73741g = i11;
        this.f73743k = f11;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73740f;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i11, f11, i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        if (this.f73747r || this.f73744o == 0) {
            this.f73741g = i11;
            this.f73742i = i11;
            invalidate();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73740f;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i11);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i11 = savedState.f73752a;
        this.f73741g = i11;
        this.f73742i = i11;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f73752a = this.f73741g;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viewpagerindicator.CirclePageIndicator.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCentered(boolean z11) {
        this.f73746q = z11;
        invalidate();
    }

    public void setCurrentItem(int i11) {
        ViewPager viewPager = this.f73739e;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i11);
        this.f73741g = i11;
        invalidate();
    }

    public void setFillColor(int i11) {
        this.f73738d.setColor(i11);
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f73740f = onPageChangeListener;
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
        }
        this.f73745p = i11;
        requestLayout();
    }

    public void setPageColor(int i11) {
        this.f73736b.setColor(i11);
        invalidate();
    }

    public void setRadius(float f11) {
        this.f73735a = f11;
        invalidate();
    }

    public void setSnap(boolean z11) {
        this.f73747r = z11;
        invalidate();
    }

    public void setStrokeColor(int i11) {
        this.f73737c.setColor(i11);
        invalidate();
    }

    public void setStrokeWidth(float f11) {
        this.f73737c.setStrokeWidth(f11);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f73739e;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f73739e = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.vpiCirclePageIndicatorStyle);
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint(1);
        this.f73736b = paint;
        Paint paint2 = new Paint(1);
        this.f73737c = paint2;
        Paint paint3 = new Paint(1);
        this.f73738d = paint3;
        this.f73749v = -1.0f;
        this.f73750w = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(e.default_circle_indicator_page_color);
        int color2 = resources.getColor(e.default_circle_indicator_fill_color);
        int integer = resources.getInteger(g.default_circle_indicator_orientation);
        int color3 = resources.getColor(e.default_circle_indicator_stroke_color);
        float dimension = resources.getDimension(f.default_circle_indicator_stroke_width);
        float dimension2 = resources.getDimension(f.default_circle_indicator_radius);
        boolean z11 = resources.getBoolean(d.default_circle_indicator_centered);
        boolean z12 = resources.getBoolean(d.default_circle_indicator_snap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.CirclePageIndicator, i11, 0);
        this.f73746q = typedArrayObtainStyledAttributes.getBoolean(h.CirclePageIndicator_centered, z11);
        this.f73745p = typedArrayObtainStyledAttributes.getInt(h.CirclePageIndicator_android_orientation, integer);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(h.CirclePageIndicator_pageColor, color));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(h.CirclePageIndicator_strokeColor, color3));
        paint2.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(h.CirclePageIndicator_strokeWidth, dimension));
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(h.CirclePageIndicator_fillColor, color2));
        this.f73735a = typedArrayObtainStyledAttributes.getDimension(h.CirclePageIndicator_radius, dimension2);
        this.f73747r = typedArrayObtainStyledAttributes.getBoolean(h.CirclePageIndicator_snap, z12);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(h.CirclePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f73748s = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    public void setViewPager(ViewPager viewPager, int i11) {
        setViewPager(viewPager);
        setCurrentItem(i11);
    }
}
