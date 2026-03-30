package com.viewpagerindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class TitlePageIndicator extends View implements PageIndicator {
    private float A;
    private float B;
    private float H;
    private int I;
    private float L;
    private int M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager f73786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f73787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f73789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f73791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f73792g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f73793i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f73794k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Path f73795o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Rect f73796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f73797q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private IndicatorStyle f73798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LinePosition f73799s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Paint f73800v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f73801w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f73802x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f73803y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f73804z;

    public enum IndicatorStyle {
        None(0),
        Triangle(1),
        Underline(2);

        public final int value;

        IndicatorStyle(int i11) {
            this.value = i11;
        }

        public static IndicatorStyle fromValue(int i11) {
            for (IndicatorStyle indicatorStyle : values()) {
                if (indicatorStyle.value == i11) {
                    return indicatorStyle;
                }
            }
            return null;
        }
    }

    public enum LinePosition {
        Bottom(0),
        Top(1);

        public final int value;

        LinePosition(int i11) {
            this.value = i11;
        }

        public static LinePosition fromValue(int i11) {
            for (LinePosition linePosition : values()) {
                if (linePosition.value == i11) {
                    return linePosition;
                }
            }
            return null;
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73805a;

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
            parcel.writeInt(this.f73805a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f73805a = parcel.readInt();
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f73806a;

        static {
            int[] iArr = new int[IndicatorStyle.values().length];
            f73806a = iArr;
            try {
                iArr[IndicatorStyle.Triangle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73806a[IndicatorStyle.Underline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface b {
    }

    public TitlePageIndicator(Context context) {
        this(context, null);
    }

    private Rect a(int i11, Paint paint) {
        Rect rect = new Rect();
        CharSequence charSequenceE = e(i11);
        rect.right = (int) paint.measureText(charSequenceE, 0, charSequenceE.length());
        rect.bottom = (int) (paint.descent() - paint.ascent());
        return rect;
    }

    private ArrayList<Rect> b(Paint paint) {
        ArrayList<Rect> arrayList = new ArrayList<>();
        int count = this.f73786a.getAdapter().getCount();
        int width = getWidth();
        int i11 = width / 2;
        for (int i12 = 0; i12 < count; i12++) {
            Rect rectA = a(i12, paint);
            int i13 = rectA.right - rectA.left;
            int i14 = rectA.bottom - rectA.top;
            int i15 = (int) ((i11 - (i13 / 2.0f)) + (((i12 - this.f73788c) - this.f73789d) * width));
            rectA.left = i15;
            rectA.right = i15 + i13;
            rectA.top = 0;
            rectA.bottom = i14;
            arrayList.add(rectA);
        }
        return arrayList;
    }

    private void c(Rect rect, float f11, int i11) {
        float f12 = this.B;
        rect.left = (int) (i11 + f12);
        rect.right = (int) (f12 + f11);
    }

    private void d(Rect rect, float f11, int i11) {
        int i12 = (int) (i11 - this.B);
        rect.right = i12;
        rect.left = (int) (i12 - f11);
    }

    private CharSequence e(int i11) {
        CharSequence pageTitle = this.f73786a.getAdapter().getPageTitle(i11);
        return pageTitle == null ? "" : pageTitle;
    }

    public float getClipPadding() {
        return this.B;
    }

    public int getFooterColor() {
        return this.f73797q.getColor();
    }

    public float getFooterIndicatorHeight() {
        return this.f73801w;
    }

    public float getFooterIndicatorPadding() {
        return this.f73803y;
    }

    public IndicatorStyle getFooterIndicatorStyle() {
        return this.f73798r;
    }

    public float getFooterLineHeight() {
        return this.H;
    }

    public LinePosition getLinePosition() {
        return this.f73799s;
    }

    public int getSelectedColor() {
        return this.f73794k;
    }

    public int getTextColor() {
        return this.f73793i;
    }

    public float getTextSize() {
        return this.f73791f.getTextSize();
    }

    public float getTitlePadding() {
        return this.f73804z;
    }

    public float getTopPadding() {
        return this.A;
    }

    public Typeface getTypeface() {
        return this.f73791f.getTypeface();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int count;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f11;
        int i17;
        ViewPager viewPager;
        super.onDraw(canvas);
        ViewPager viewPager2 = this.f73786a;
        if (viewPager2 == null || (count = viewPager2.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.f73788c == -1 && (viewPager = this.f73786a) != null) {
            this.f73788c = viewPager.getCurrentItem();
        }
        ArrayList<Rect> arrayListB = b(this.f73791f);
        int size = arrayListB.size();
        if (this.f73788c >= size) {
            setCurrentItem(size - 1);
            return;
        }
        int i18 = count - 1;
        float width = getWidth() / 2.0f;
        int left = getLeft();
        float f12 = left + this.B;
        int width2 = getWidth();
        int height = getHeight();
        int i19 = left + width2;
        float f13 = i19 - this.B;
        int i21 = this.f73788c;
        float f14 = this.f73789d;
        if (f14 <= 0.5d) {
            i11 = i21;
        } else {
            i11 = i21 + 1;
            f14 = 1.0f - f14;
        }
        boolean z11 = f14 <= 0.25f;
        boolean z12 = f14 <= 0.05f;
        float f15 = (0.25f - f14) / 0.25f;
        Rect rect = arrayListB.get(i21);
        int i22 = rect.right;
        int i23 = rect.left;
        float f16 = i22 - i23;
        if (i23 < f12) {
            c(rect, f16, left);
        }
        if (rect.right > f13) {
            d(rect, f16, i19);
        }
        int i24 = this.f73788c;
        if (i24 > 0) {
            int i25 = i24 - 1;
            while (i25 >= 0) {
                Rect rect2 = arrayListB.get(i25);
                int i26 = rect2.left;
                int i27 = width2;
                if (i26 < f12) {
                    int i28 = rect2.right - i26;
                    c(rect2, i28, left);
                    Rect rect3 = arrayListB.get(i25 + 1);
                    f11 = f12;
                    float f17 = rect2.right;
                    float f18 = this.f73804z;
                    i17 = size;
                    if (f17 + f18 > rect3.left) {
                        int i29 = (int) ((r12 - i28) - f18);
                        rect2.left = i29;
                        rect2.right = i29 + i28;
                    }
                } else {
                    f11 = f12;
                    i17 = size;
                }
                i25--;
                width2 = i27;
                f12 = f11;
                size = i17;
            }
        }
        int i31 = width2;
        int i32 = size;
        int i33 = this.f73788c;
        if (i33 < i18) {
            for (int i34 = i33 + 1; i34 < count; i34++) {
                Rect rect4 = arrayListB.get(i34);
                int i35 = rect4.right;
                if (i35 > f13) {
                    int i36 = i35 - rect4.left;
                    d(rect4, i36, i19);
                    Rect rect5 = arrayListB.get(i34 - 1);
                    float f19 = rect4.left;
                    float f21 = this.f73804z;
                    float f22 = f19 - f21;
                    int i37 = rect5.right;
                    if (f22 < i37) {
                        int i38 = (int) (i37 + f21);
                        rect4.left = i38;
                        rect4.right = i38 + i36;
                    }
                }
            }
        }
        int i39 = this.f73793i >>> 24;
        int i41 = 0;
        while (i41 < count) {
            Rect rect6 = arrayListB.get(i41);
            int i42 = rect6.left;
            if ((i42 <= left || i42 >= i19) && ((i13 = rect6.right) <= left || i13 >= i19)) {
                i14 = i19;
                i15 = i39;
                i16 = i31;
            } else {
                boolean z13 = i41 == i11;
                CharSequence charSequenceE = e(i41);
                this.f73791f.setFakeBoldText(z13 && z12 && this.f73792g);
                this.f73791f.setColor(this.f73793i);
                if (z13 && z11) {
                    this.f73791f.setAlpha(i39 - ((int) (i39 * f15)));
                }
                if (i41 < i32 - 1) {
                    Rect rect7 = arrayListB.get(i41 + 1);
                    int i43 = rect6.right;
                    float f23 = this.f73804z;
                    if (i43 + f23 > rect7.left) {
                        int i44 = i43 - rect6.left;
                        int i45 = (int) ((r1 - i44) - f23);
                        rect6.left = i45;
                        rect6.right = i45 + i44;
                    }
                }
                i14 = i19;
                i15 = i39;
                i16 = i31;
                canvas.drawText(charSequenceE, 0, charSequenceE.length(), rect6.left, rect6.bottom + this.A, this.f73791f);
                if (z13 && z11) {
                    this.f73791f.setColor(this.f73794k);
                    this.f73791f.setAlpha((int) ((this.f73794k >>> 24) * f15));
                    canvas.drawText(charSequenceE, 0, charSequenceE.length(), rect6.left, rect6.bottom + this.A, this.f73791f);
                }
            }
            i41++;
            i31 = i16;
            i19 = i14;
            i39 = i15;
        }
        int i46 = i31;
        float f24 = this.H;
        float f25 = this.f73801w;
        if (this.f73799s == LinePosition.Top) {
            f24 = -f24;
            f25 = -f25;
            i12 = 0;
        } else {
            i12 = height;
        }
        this.f73795o.reset();
        float f26 = i12;
        float f27 = f26 - (f24 / 2.0f);
        this.f73795o.moveTo(0.0f, f27);
        this.f73795o.lineTo(i46, f27);
        this.f73795o.close();
        canvas.drawPath(this.f73795o, this.f73797q);
        float f28 = f26 - f24;
        int i47 = a.f73806a[this.f73798r.ordinal()];
        if (i47 == 1) {
            this.f73795o.reset();
            this.f73795o.moveTo(width, f28 - f25);
            this.f73795o.lineTo(width + f25, f28);
            this.f73795o.lineTo(width - f25, f28);
            this.f73795o.close();
            canvas.drawPath(this.f73795o, this.f73800v);
            return;
        }
        if (i47 == 2 && z11 && i11 < i32) {
            float f29 = arrayListB.get(i11).right;
            float f31 = this.f73802x;
            float f32 = f29 + f31;
            float f33 = r1.left - f31;
            float f34 = f28 - f25;
            this.f73795o.reset();
            this.f73795o.moveTo(f33, f28);
            this.f73795o.lineTo(f32, f28);
            this.f73795o.lineTo(f32, f34);
            this.f73795o.lineTo(f33, f34);
            this.f73795o.close();
            this.f73800v.setAlpha((int) (f15 * 255.0f));
            canvas.drawPath(this.f73795o, this.f73800v);
            this.f73800v.setAlpha(255);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        float size;
        int size2 = View.MeasureSpec.getSize(i11);
        if (View.MeasureSpec.getMode(i12) == 1073741824) {
            size = View.MeasureSpec.getSize(i12);
        } else {
            this.f73796p.setEmpty();
            this.f73796p.bottom = (int) (this.f73791f.descent() - this.f73791f.ascent());
            Rect rect = this.f73796p;
            size = (rect.bottom - rect.top) + this.H + this.f73803y + this.A;
            if (this.f73798r != IndicatorStyle.None) {
                size += this.f73801w;
            }
        }
        setMeasuredDimension(size2, (int) size);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
        this.f73790e = i11;
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73787b;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
        this.f73788c = i11;
        this.f73789d = f11;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73787b;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i11, f11, i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        if (this.f73790e == 0) {
            this.f73788c = i11;
            invalidate();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73787b;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i11);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f73788c = savedState.f73805a;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f73805a = this.f73788c;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viewpagerindicator.TitlePageIndicator.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setClipPadding(float f11) {
        this.B = f11;
        invalidate();
    }

    public void setCurrentItem(int i11) {
        ViewPager viewPager = this.f73786a;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i11);
        this.f73788c = i11;
        invalidate();
    }

    public void setFooterColor(int i11) {
        this.f73797q.setColor(i11);
        this.f73800v.setColor(i11);
        invalidate();
    }

    public void setFooterIndicatorHeight(float f11) {
        this.f73801w = f11;
        invalidate();
    }

    public void setFooterIndicatorPadding(float f11) {
        this.f73803y = f11;
        invalidate();
    }

    public void setFooterIndicatorStyle(IndicatorStyle indicatorStyle) {
        this.f73798r = indicatorStyle;
        invalidate();
    }

    public void setFooterLineHeight(float f11) {
        this.H = f11;
        this.f73797q.setStrokeWidth(f11);
        invalidate();
    }

    public void setLinePosition(LinePosition linePosition) {
        this.f73799s = linePosition;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f73787b = onPageChangeListener;
    }

    public void setSelectedBold(boolean z11) {
        this.f73792g = z11;
        invalidate();
    }

    public void setSelectedColor(int i11) {
        this.f73794k = i11;
        invalidate();
    }

    public void setTextColor(int i11) {
        this.f73791f.setColor(i11);
        this.f73793i = i11;
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f73791f.setTextSize(f11);
        invalidate();
    }

    public void setTitlePadding(float f11) {
        this.f73804z = f11;
        invalidate();
    }

    public void setTopPadding(float f11) {
        this.A = f11;
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        this.f73791f.setTypeface(typeface);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f73786a;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f73786a = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }

    public TitlePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.vpiTitlePageIndicatorStyle);
    }

    public TitlePageIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f73788c = -1;
        Paint paint = new Paint();
        this.f73791f = paint;
        this.f73795o = new Path();
        this.f73796p = new Rect();
        Paint paint2 = new Paint();
        this.f73797q = paint2;
        Paint paint3 = new Paint();
        this.f73800v = paint3;
        this.L = -1.0f;
        this.M = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(e.default_title_indicator_footer_color);
        float dimension = resources.getDimension(f.default_title_indicator_footer_line_height);
        int integer = resources.getInteger(g.default_title_indicator_footer_indicator_style);
        float dimension2 = resources.getDimension(f.default_title_indicator_footer_indicator_height);
        float dimension3 = resources.getDimension(f.default_title_indicator_footer_indicator_underline_padding);
        float dimension4 = resources.getDimension(f.default_title_indicator_footer_padding);
        int integer2 = resources.getInteger(g.default_title_indicator_line_position);
        int color2 = resources.getColor(e.default_title_indicator_selected_color);
        boolean z11 = resources.getBoolean(d.default_title_indicator_selected_bold);
        int color3 = resources.getColor(e.default_title_indicator_text_color);
        float dimension5 = resources.getDimension(f.default_title_indicator_text_size);
        float dimension6 = resources.getDimension(f.default_title_indicator_title_padding);
        float dimension7 = resources.getDimension(f.default_title_indicator_clip_padding);
        float dimension8 = resources.getDimension(f.default_title_indicator_top_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.TitlePageIndicator, i11, 0);
        this.H = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_footerLineHeight, dimension);
        this.f73798r = IndicatorStyle.fromValue(typedArrayObtainStyledAttributes.getInteger(h.TitlePageIndicator_footerIndicatorStyle, integer));
        this.f73801w = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_footerIndicatorHeight, dimension2);
        this.f73802x = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_footerIndicatorUnderlinePadding, dimension3);
        this.f73803y = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_footerPadding, dimension4);
        this.f73799s = LinePosition.fromValue(typedArrayObtainStyledAttributes.getInteger(h.TitlePageIndicator_linePosition, integer2));
        this.A = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_topPadding, dimension8);
        this.f73804z = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_titlePadding, dimension6);
        this.B = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_clipPadding, dimension7);
        this.f73794k = typedArrayObtainStyledAttributes.getColor(h.TitlePageIndicator_selectedColor, color2);
        this.f73793i = typedArrayObtainStyledAttributes.getColor(h.TitlePageIndicator_android_textColor, color3);
        this.f73792g = typedArrayObtainStyledAttributes.getBoolean(h.TitlePageIndicator_selectedBold, z11);
        float dimension9 = typedArrayObtainStyledAttributes.getDimension(h.TitlePageIndicator_android_textSize, dimension5);
        int color4 = typedArrayObtainStyledAttributes.getColor(h.TitlePageIndicator_footerColor, color);
        paint.setTextSize(dimension9);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setStrokeWidth(this.H);
        paint2.setColor(color4);
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setColor(color4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(h.TitlePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.I = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    public void setViewPager(ViewPager viewPager, int i11) {
        setViewPager(viewPager);
        setCurrentItem(i11);
    }

    public void setOnCenterItemClickListener(b bVar) {
    }
}
