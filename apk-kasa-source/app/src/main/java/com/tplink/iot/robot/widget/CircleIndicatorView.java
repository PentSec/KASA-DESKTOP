package com.tplink.iot.robot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CircleIndicatorView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010?\u001a\u00020\r¢\u0006\u0004\b@\u0010AJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0014J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u000e\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018J\u000e\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\rR,\u0010%\u001a\f\u0012\b\u0012\u00060\u001eR\u00020\u00000\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010'R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010'R\u0016\u00107\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010'R$\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/tplink/iot/robot/widget/CircleIndicatorView;", "Landroid/view/View;", "Lpf0/j;", "e", "", "xDis", "yDis", "d", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "c", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "setUpWithViewPager", "count", "setCount", "", "Lcom/tplink/iot/robot/widget/CircleIndicatorView$a;", "a", "Ljava/util/List;", "getMIndicators", "()Ljava/util/List;", "setMIndicators", "(Ljava/util/List;)V", "mIndicators", "b", "I", "mCount", "mRadius", "mSelectedRadius", "mStrokeWidth", "f", "mSpace", "g", "mSelectPosition", "Landroid/graphics/Paint;", "i", "Landroid/graphics/Paint;", "mCirclePaint", "k", "mSelectColor", "o", "mDotNormalColor", "Lkotlin/Function1;", "p", "Lyf0/l;", "mOnIndicatorClickListener", "q", "Landroidx/viewpager2/widget/ViewPager2;", "mViewPager", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CircleIndicatorView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<a> mIndicators;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mRadius;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mSelectedRadius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mStrokeWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mSpace;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mSelectPosition;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint mCirclePaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mSelectColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mDotNormalColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private yf0.l<? super Integer, pf0.j> mOnIndicatorClickListener;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ViewPager2 mViewPager;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f48910r;

    /* JADX INFO: compiled from: CircleIndicatorView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/widget/CircleIndicatorView$a;", "", "", "a", "F", "()F", "c", "(F)V", "cx", "b", "d", "cy", "<init>", "(Lcom/tplink/iot/robot/widget/CircleIndicatorView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private float cx;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private float cy;

        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getCx() {
            return this.cx;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getCy() {
            return this.cy;
        }

        public final void c(float f11) {
            this.cx = f11;
        }

        public final void d(float f11) {
            this.cy = f11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleIndicatorView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.CircleIndicatorView);
        this.mRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, wb0.a.a(context, 6.0f));
        this.mSelectedRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, wb0.a.a(context, 6.0f));
        this.mStrokeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, wb0.a.a(context, 2.0f));
        this.mSpace = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, wb0.a.a(context, 5.0f));
        this.mDotNormalColor = typedArrayObtainStyledAttributes.getColor(1, ViewCompat.MEASURED_STATE_MASK);
        this.mSelectColor = typedArrayObtainStyledAttributes.getColor(3, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void d(float f11, float f12) {
        int size = this.mIndicators.size();
        int i11 = 0;
        while (i11 < size) {
            a aVar = this.mIndicators.get(i11);
            int i12 = i11 == this.mSelectPosition ? this.mSelectedRadius : this.mRadius;
            if (f11 >= aVar.getCx() - (this.mStrokeWidth + i12)) {
                float f13 = i12;
                if (f11 < aVar.getCx() + f13 + this.mStrokeWidth && f12 >= aVar.getCy() - (i12 + this.mStrokeWidth) && f12 < aVar.getCy() + f13 + this.mStrokeWidth) {
                    if (n00.a.d(getContext())) {
                        ViewPager2 viewPager2 = this.mViewPager;
                        if (viewPager2 != null) {
                            viewPager2.setCurrentItem((this.mCount - 1) - i11, false);
                        }
                    } else {
                        ViewPager2 viewPager22 = this.mViewPager;
                        if (viewPager22 != null) {
                            viewPager22.setCurrentItem(i11, false);
                        }
                    }
                    yf0.l<? super Integer, pf0.j> lVar = this.mOnIndicatorClickListener;
                    if (lVar != null) {
                        lVar.invoke(Integer.valueOf(i11));
                    }
                }
            }
            i11++;
        }
    }

    private final void e() {
        float f11;
        this.mIndicators.clear();
        int i11 = this.mCount;
        float f12 = 0.0f;
        int i12 = 0;
        while (i12 < i11) {
            a aVar = new a();
            int i13 = i12 == this.mSelectPosition ? this.mSelectedRadius : this.mRadius;
            if (i12 == 0) {
                f12 = i13;
                f11 = this.mStrokeWidth;
            } else {
                f11 = ((i13 + this.mStrokeWidth) * 2) + this.mSpace;
            }
            f12 += f11;
            aVar.c(f12);
            aVar.d(getMeasuredHeight() / 2.0f);
            this.mIndicators.add(aVar);
            i12++;
        }
    }

    public final List<a> getMIndicators() {
        return this.mIndicators;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        int size = this.mIndicators.size();
        for (int i11 = 0; i11 < size; i11++) {
            a aVar = this.mIndicators.get(i11);
            float cx2 = aVar.getCx();
            float cy2 = aVar.getCy();
            if (this.mSelectPosition == i11) {
                this.mCirclePaint.setStyle(Paint.Style.STROKE);
                this.mCirclePaint.setColor(this.mSelectColor);
                canvas.drawCircle(cx2, cy2, this.mSelectedRadius, this.mCirclePaint);
            } else {
                this.mCirclePaint.setColor(this.mDotNormalColor);
                this.mCirclePaint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(cx2, cy2, this.mRadius, this.mCirclePaint);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int i13 = this.mRadius;
        int i14 = this.mStrokeWidth;
        int i15 = this.mCount;
        int i16 = ((i13 + i14) * 2 * (i15 - 1)) + (this.mSpace * (i15 - 1));
        int i17 = this.mSelectedRadius;
        int i18 = i16 + ((i14 + i17) * 2);
        if (i12 < i17 * 2) {
            setMeasuredDimension(i18, i17 * 2);
        } else {
            setMeasuredDimension(i18, i12);
        }
        e();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            d(event.getX(), event.getY());
        }
        return super.onTouchEvent(event);
    }

    public final void setCount(int i11) {
        this.mCount = i11;
        requestLayout();
    }

    public final void setMIndicators(List<a> list) {
        kotlin.jvm.internal.j.h(list, "<set-?>");
        this.mIndicators = list;
    }

    public final void setUpWithViewPager(ViewPager2 viewPager) {
        kotlin.jvm.internal.j.h(viewPager, "viewPager");
        this.mViewPager = viewPager;
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.robot.widget.CircleIndicatorView.setUpWithViewPager.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                super.onPageSelected(i11);
                if (n00.a.d(CircleIndicatorView.this.getContext())) {
                    CircleIndicatorView.this.mSelectPosition = (r0.mCount - 1) - i11;
                } else {
                    CircleIndicatorView.this.mSelectPosition = i11;
                }
                CircleIndicatorView.this.invalidate();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleIndicatorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f48910r = new LinkedHashMap();
        this.mIndicators = new ArrayList();
        Paint paint = new Paint();
        this.mCirclePaint = paint;
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(this.mDotNormalColor);
        paint.setStrokeWidth(this.mStrokeWidth);
        kotlin.jvm.internal.j.e(attributeSet);
        c(context, attributeSet);
    }

    public /* synthetic */ CircleIndicatorView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
