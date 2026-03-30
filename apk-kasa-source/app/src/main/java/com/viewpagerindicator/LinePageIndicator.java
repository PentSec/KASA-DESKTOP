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
public class LinePageIndicator extends View implements PageIndicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f73760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f73761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewPager f73762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f73763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f73765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f73766g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f73767i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f73768k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f73769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f73770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f73771q;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73772a;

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
            parcel.writeInt(this.f73772a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f73772a = parcel.readInt();
        }
    }

    public LinePageIndicator(Context context) {
        this(context, null);
    }

    private int a(int i11) {
        float fMin;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            fMin = size;
        } else {
            float strokeWidth = this.f73761b.getStrokeWidth() + getPaddingTop() + getPaddingBottom();
            fMin = mode == Integer.MIN_VALUE ? Math.min(strokeWidth, size) : strokeWidth;
        }
        return (int) Math.ceil(fMin);
    }

    private int b(int i11) {
        float paddingLeft;
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824 || (viewPager = this.f73762c) == null) {
            paddingLeft = size;
        } else {
            paddingLeft = getPaddingLeft() + getPaddingRight() + (viewPager.getAdapter().getCount() * this.f73766g) + ((r1 - 1) * this.f73767i);
            if (mode == Integer.MIN_VALUE) {
                paddingLeft = Math.min(paddingLeft, size);
            }
        }
        return (int) Math.ceil(paddingLeft);
    }

    public float getGapWidth() {
        return this.f73767i;
    }

    public float getLineWidth() {
        return this.f73766g;
    }

    public int getSelectedColor() {
        return this.f73761b.getColor();
    }

    public float getStrokeWidth() {
        return this.f73761b.getStrokeWidth();
    }

    public int getUnselectedColor() {
        return this.f73760a.getColor();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int count;
        super.onDraw(canvas);
        ViewPager viewPager = this.f73762c;
        if (viewPager == null || (count = viewPager.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.f73764e >= count) {
            setCurrentItem(count - 1);
            return;
        }
        float f11 = this.f73766g;
        float f12 = this.f73767i;
        float f13 = f11 + f12;
        float f14 = (count * f13) - f12;
        float paddingTop = getPaddingTop();
        float paddingLeft = getPaddingLeft();
        float paddingRight = getPaddingRight();
        float height = paddingTop + (((getHeight() - paddingTop) - getPaddingBottom()) / 2.0f);
        if (this.f73765f) {
            paddingLeft += (((getWidth() - paddingLeft) - paddingRight) / 2.0f) - (f14 / 2.0f);
        }
        int i11 = 0;
        while (i11 < count) {
            float f15 = paddingLeft + (i11 * f13);
            canvas.drawLine(f15, height, f15 + this.f73766g, height, i11 == this.f73764e ? this.f73761b : this.f73760a);
            i11++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(b(i11), a(i12));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73763d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73763d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i11, f11, i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        this.f73764e = i11;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73763d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i11);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f73764e = savedState.f73772a;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f73772a = this.f73764e;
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
        throw new UnsupportedOperationException("Method not decompiled: com.viewpagerindicator.LinePageIndicator.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCentered(boolean z11) {
        this.f73765f = z11;
        invalidate();
    }

    public void setCurrentItem(int i11) {
        ViewPager viewPager = this.f73762c;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i11);
        this.f73764e = i11;
        invalidate();
    }

    public void setGapWidth(float f11) {
        this.f73767i = f11;
        invalidate();
    }

    public void setLineWidth(float f11) {
        this.f73766g = f11;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f73763d = onPageChangeListener;
    }

    public void setSelectedColor(int i11) {
        this.f73761b.setColor(i11);
        invalidate();
    }

    public void setStrokeWidth(float f11) {
        this.f73761b.setStrokeWidth(f11);
        this.f73760a.setStrokeWidth(f11);
        invalidate();
    }

    public void setUnselectedColor(int i11) {
        this.f73760a.setColor(i11);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f73762c;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f73762c = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }

    public LinePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.vpiLinePageIndicatorStyle);
    }

    public LinePageIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint(1);
        this.f73760a = paint;
        Paint paint2 = new Paint(1);
        this.f73761b = paint2;
        this.f73769o = -1.0f;
        this.f73770p = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(e.default_line_indicator_selected_color);
        int color2 = resources.getColor(e.default_line_indicator_unselected_color);
        float dimension = resources.getDimension(f.default_line_indicator_line_width);
        float dimension2 = resources.getDimension(f.default_line_indicator_gap_width);
        float dimension3 = resources.getDimension(f.default_line_indicator_stroke_width);
        boolean z11 = resources.getBoolean(d.default_line_indicator_centered);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.LinePageIndicator, i11, 0);
        this.f73765f = typedArrayObtainStyledAttributes.getBoolean(h.LinePageIndicator_centered, z11);
        this.f73766g = typedArrayObtainStyledAttributes.getDimension(h.LinePageIndicator_lineWidth, dimension);
        this.f73767i = typedArrayObtainStyledAttributes.getDimension(h.LinePageIndicator_gapWidth, dimension2);
        setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(h.LinePageIndicator_strokeWidth, dimension3));
        paint.setColor(typedArrayObtainStyledAttributes.getColor(h.LinePageIndicator_unselectedColor, color2));
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(h.LinePageIndicator_selectedColor, color));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(h.LinePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f73768k = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    public void setViewPager(ViewPager viewPager, int i11) {
        setViewPager(viewPager);
        setCurrentItem(i11);
    }
}
