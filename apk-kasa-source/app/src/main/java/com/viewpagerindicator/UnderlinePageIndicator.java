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
public class UnderlinePageIndicator extends View implements PageIndicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f73807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f73808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f73810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager f73812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f73813g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f73814i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f73815k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f73816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f73817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f73818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f73819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f73820s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f73821v;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73822a;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f73822a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f73822a = parcel.readInt();
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (UnderlinePageIndicator.this.f73808b) {
                int iMax = Math.max(UnderlinePageIndicator.this.f73807a.getAlpha() - UnderlinePageIndicator.this.f73811e, 0);
                UnderlinePageIndicator.this.f73807a.setAlpha(iMax);
                UnderlinePageIndicator.this.invalidate();
                if (iMax > 0) {
                    UnderlinePageIndicator.this.postDelayed(this, 30L);
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (UnderlinePageIndicator.this.f73808b) {
                UnderlinePageIndicator underlinePageIndicator = UnderlinePageIndicator.this;
                underlinePageIndicator.post(underlinePageIndicator.f73821v);
            }
        }
    }

    public UnderlinePageIndicator(Context context) {
        this(context, null);
    }

    public int getFadeDelay() {
        return this.f73809c;
    }

    public int getFadeLength() {
        return this.f73810d;
    }

    public boolean getFades() {
        return this.f73808b;
    }

    public int getSelectedColor() {
        return this.f73807a.getColor();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int count;
        super.onDraw(canvas);
        ViewPager viewPager = this.f73812f;
        if (viewPager == null || (count = viewPager.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.f73815k >= count) {
            setCurrentItem(count - 1);
            return;
        }
        float width = ((getWidth() - r1) - getPaddingRight()) / (count * 1.0f);
        float paddingLeft = getPaddingLeft() + ((this.f73815k + this.f73816o) * width);
        canvas.drawRect(paddingLeft, getPaddingTop(), paddingLeft + width, getHeight() - getPaddingBottom(), this.f73807a);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
        this.f73814i = i11;
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73813g;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
        this.f73815k = i11;
        this.f73816o = f11;
        if (this.f73808b) {
            if (i12 > 0) {
                removeCallbacks(this.f73821v);
                this.f73807a.setAlpha(255);
            } else if (this.f73814i != 1) {
                postDelayed(this.f73821v, this.f73809c);
            }
        }
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73813g;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i11, f11, i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        if (this.f73814i == 0) {
            this.f73815k = i11;
            this.f73816o = 0.0f;
            invalidate();
            this.f73821v.run();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73813g;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i11);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f73815k = savedState.f73822a;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f73822a = this.f73815k;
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
        throw new UnsupportedOperationException("Method not decompiled: com.viewpagerindicator.UnderlinePageIndicator.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentItem(int i11) {
        ViewPager viewPager = this.f73812f;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i11);
        this.f73815k = i11;
        invalidate();
    }

    public void setFadeDelay(int i11) {
        this.f73809c = i11;
    }

    public void setFadeLength(int i11) {
        this.f73810d = i11;
        this.f73811e = 255 / (i11 / 30);
    }

    public void setFades(boolean z11) {
        if (z11 != this.f73808b) {
            this.f73808b = z11;
            if (z11) {
                post(this.f73821v);
                return;
            }
            removeCallbacks(this.f73821v);
            this.f73807a.setAlpha(255);
            invalidate();
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f73813g = onPageChangeListener;
    }

    public void setSelectedColor(int i11) {
        this.f73807a.setColor(i11);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f73812f;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f73812f = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
        post(new b());
    }

    public UnderlinePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.vpiUnderlinePageIndicatorStyle);
    }

    public UnderlinePageIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f73807a = new Paint(1);
        this.f73818q = -1.0f;
        this.f73819r = -1;
        this.f73821v = new a();
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        boolean z11 = resources.getBoolean(d.default_underline_indicator_fades);
        int integer = resources.getInteger(g.default_underline_indicator_fade_delay);
        int integer2 = resources.getInteger(g.default_underline_indicator_fade_length);
        int color = resources.getColor(e.default_underline_indicator_selected_color);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.UnderlinePageIndicator, i11, 0);
        setFades(typedArrayObtainStyledAttributes.getBoolean(h.UnderlinePageIndicator_fades, z11));
        setSelectedColor(typedArrayObtainStyledAttributes.getColor(h.UnderlinePageIndicator_selectedColor, color));
        setFadeDelay(typedArrayObtainStyledAttributes.getInteger(h.UnderlinePageIndicator_fadeDelay, integer));
        setFadeLength(typedArrayObtainStyledAttributes.getInteger(h.UnderlinePageIndicator_fadeLength, integer2));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(h.UnderlinePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f73817p = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    public void setViewPager(ViewPager viewPager, int i11) {
        setViewPager(viewPager);
        setCurrentItem(i11);
    }
}
