package com.tplink.libbaseui.base.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightingEffectBaseView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010R\u001a\u00020Q\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010S\u0012\b\b\u0002\u0010U\u001a\u00020\u0002¢\u0006\u0004\bV\u0010WJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0015J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fJ\u0006\u0010\u001c\u001a\u00020\u000fJ\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fR\u001a\u0010\"\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010)\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0016\u00101\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010$R\u0018\u00104\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u00103R\"\u00107\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b5\u0010&\"\u0004\b6\u0010(R\u0016\u00109\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010.R\u0016\u0010C\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010$R\u0016\u0010E\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010$R\u0018\u0010G\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00103R\u0016\u0010I\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00108R\u001b\u0010L\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010<\u001a\u0004\bK\u0010>R\u0014\u0010N\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010.R\u0018\u0010P\u001a\u00020\u0015*\u00020\u00028DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b0\u0010O¨\u0006X"}, d2 = {"Lcom/tplink/libbaseui/base/widget/LightingEffectBaseView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "measureSpec", "f", "Lpf0/j;", "g", "i", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "c", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setEnabled", "selected", "setSelected", "playAnim", "", "hw", "setHaloWidth", "gw", "setGapWidth", "edit", "setInEdit", "getInEdit", "d", "a", "I", "getMDefaultSize", "()I", "mDefaultSize", "b", "F", "getMHaloWidth", "()F", "setMHaloWidth", "(F)V", "mHaloWidth", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mHaloArcRectF", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mHaloPaint", "e", "mHaloRingAngle", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "mHaloRingAnimator", "getMGapWidth", "setMGapWidth", "mGapWidth", "Z", "mInEdit", "Landroid/graphics/Bitmap;", "k", "Lpf0/f;", "getMEditIcon", "()Landroid/graphics/Bitmap;", "mEditIcon", "o", "mEditIconPaint", "p", "mEditIconMaxScale", "q", "mEditIconScale", "r", "mEditIconScaleAnimator", "s", "mShowCenterEdit", "v", "getMCenterEditIcon", "mCenterEditIcon", "w", "mCenterEditIconPaint", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class LightingEffectBaseView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float mHaloWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private RectF mHaloArcRectF;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Paint mHaloPaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float mHaloRingAngle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator mHaloRingAnimator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float mGapWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mInEdit;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mEditIcon;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Paint mEditIconPaint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float mEditIconMaxScale;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float mEditIconScale;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator mEditIconScaleAnimator;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mShowCenterEdit;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCenterEditIcon;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Paint mCenterEditIconPaint;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f64624x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectBaseView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final int f(int measureSpec) {
        int mDefaultSize = getMDefaultSize();
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? mDefaultSize : size : getMDefaultSize() : Math.min(getMDefaultSize(), size);
    }

    private final void g() {
        ValueAnimator valueAnimator = this.mEditIconScaleAnimator;
        float f11 = valueAnimator != null && valueAnimator.isRunning() ? this.mEditIconScale : this.mInEdit ? 0.0f : this.mEditIconMaxScale;
        float f12 = this.mInEdit ? this.mEditIconMaxScale : 0.0f;
        ValueAnimator valueAnimator2 = this.mEditIconScaleAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.mEditIconScaleAnimator == null) {
            ValueAnimator valueAnimator3 = new ValueAnimator();
            valueAnimator3.setDuration(300L);
            valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libbaseui.base.widget.o
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    LightingEffectBaseView.h(this.f65205a, valueAnimator4);
                }
            });
            this.mEditIconScaleAnimator = valueAnimator3;
        }
        ValueAnimator valueAnimator4 = this.mEditIconScaleAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.setInterpolator(this.mInEdit ? new OvershootInterpolator() : new AnticipateInterpolator());
            valueAnimator4.setFloatValues(f11, f12);
            valueAnimator4.start();
        }
    }

    private final Bitmap getMCenterEditIcon() {
        Object value = this.mCenterEditIcon.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mCenterEditIcon>(...)");
        return (Bitmap) value;
    }

    private final Bitmap getMEditIcon() {
        Object value = this.mEditIcon.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mEditIcon>(...)");
        return (Bitmap) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(LightingEffectBaseView this$0, ValueAnimator it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mEditIconScale = ((Float) animatedValue).floatValue();
        this$0.postInvalidateOnAnimation();
    }

    private final void i() {
        ValueAnimator valueAnimator = this.mHaloRingAnimator;
        float f11 = valueAnimator != null && valueAnimator.isRunning() ? this.mHaloRingAngle : isSelected() ? 0.0f : 360.0f;
        float f12 = isSelected() ? 360.0f : 0.0f;
        ValueAnimator valueAnimator2 = this.mHaloRingAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.mHaloRingAnimator == null) {
            ValueAnimator valueAnimator3 = new ValueAnimator();
            valueAnimator3.setDuration(300L);
            valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libbaseui.base.widget.n
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    LightingEffectBaseView.j(this.f65204a, valueAnimator4);
                }
            });
            this.mHaloRingAnimator = valueAnimator3;
        }
        ValueAnimator valueAnimator4 = this.mHaloRingAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.setFloatValues(f11, f12);
            valueAnimator4.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(LightingEffectBaseView this$0, ValueAnimator it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mHaloRingAngle = ((Float) animatedValue).floatValue();
        this$0.postInvalidateOnAnimation();
    }

    public static /* synthetic */ void setInEdit$default(LightingEffectBaseView lightingEffectBaseView, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInEdit");
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        lightingEffectBaseView.setInEdit(z11, z12);
    }

    public abstract void c(Canvas canvas);

    public final void d(boolean z11) {
        if (this.mShowCenterEdit != z11) {
            this.mShowCenterEdit = z11;
            invalidate();
        }
    }

    protected final float e(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: getInEdit, reason: from getter */
    public final boolean getMInEdit() {
        return this.mInEdit;
    }

    protected int getMDefaultSize() {
        return this.mDefaultSize;
    }

    protected final float getMGapWidth() {
        return this.mGapWidth;
    }

    protected final float getMHaloWidth() {
        return this.mHaloWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r14) {
        /*
            r13 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.j.h(r14, r0)
            boolean r0 = r13.isSelected()
            r1 = 1
            r2 = 0
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 != 0) goto L1e
            android.animation.ValueAnimator r0 = r13.mHaloRingAnimator
            if (r0 == 0) goto L1b
            boolean r0 = r0.isRunning()
            if (r0 != r1) goto L1b
            r0 = r1
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto L3f
        L1e:
            float r0 = r13.mHaloWidth
            float r0 = r0 / r3
            android.graphics.RectF r4 = r13.mHaloArcRectF
            int r5 = r13.getWidth()
            float r5 = (float) r5
            float r5 = r5 - r0
            int r6 = r13.getHeight()
            float r6 = (float) r6
            float r6 = r6 - r0
            r4.set(r0, r0, r5, r6)
            android.graphics.RectF r8 = r13.mHaloArcRectF
            r9 = -1028390912(0xffffffffc2b40000, float:-90.0)
            float r10 = r13.mHaloRingAngle
            r11 = 0
            android.graphics.Paint r12 = r13.mHaloPaint
            r7 = r14
            r7.drawArc(r8, r9, r10, r11, r12)
        L3f:
            r13.c(r14)
            boolean r0 = r13.mInEdit
            if (r0 != 0) goto L54
            android.animation.ValueAnimator r0 = r13.mEditIconScaleAnimator
            if (r0 == 0) goto L51
            boolean r0 = r0.isRunning()
            if (r0 != r1) goto L51
            goto L52
        L51:
            r1 = r2
        L52:
            if (r1 == 0) goto L9b
        L54:
            r14.save()
            float r0 = r13.mHaloWidth
            float r1 = r13.mGapWidth
            float r0 = r0 + r1
            r1 = 1090519040(0x41000000, float:8.0)
            float r0 = r0 - r1
            float r1 = r13.mEditIconScale
            int r2 = r13.getWidth()
            float r2 = (float) r2
            float r2 = r2 - r0
            android.graphics.Bitmap r4 = r13.getMEditIcon()
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 / r3
            float r2 = r2 - r4
            android.graphics.Bitmap r4 = r13.getMEditIcon()
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 / r3
            float r4 = r4 + r0
            r14.scale(r1, r1, r2, r4)
            android.graphics.Bitmap r1 = r13.getMEditIcon()
            int r2 = r13.getWidth()
            android.graphics.Bitmap r4 = r13.getMEditIcon()
            int r4 = r4.getWidth()
            int r2 = r2 - r4
            float r2 = (float) r2
            float r2 = r2 - r0
            android.graphics.Paint r4 = r13.mEditIconPaint
            r14.drawBitmap(r1, r2, r0, r4)
            r14.restore()
        L9b:
            boolean r0 = r13.mShowCenterEdit
            if (r0 == 0) goto Lc6
            int r0 = r13.getWidth()
            android.graphics.Bitmap r1 = r13.getMCenterEditIcon()
            int r1 = r1.getWidth()
            int r0 = r0 - r1
            float r0 = (float) r0
            float r0 = r0 / r3
            int r1 = r13.getHeight()
            android.graphics.Bitmap r2 = r13.getMCenterEditIcon()
            int r2 = r2.getHeight()
            int r1 = r1 - r2
            float r1 = (float) r1
            float r1 = r1 / r3
            android.graphics.Bitmap r2 = r13.getMCenterEditIcon()
            android.graphics.Paint r3 = r13.mCenterEditIconPaint
            r14.drawBitmap(r2, r0, r1, r3)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.LightingEffectBaseView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(f(i11), f(i12));
        setMeasuredDimension(iMin, iMin);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        setAlpha(z11 ? 1.0f : 0.4f);
    }

    public final void setGapWidth(float f11) {
        this.mGapWidth = f11;
        invalidate();
    }

    public final void setHaloWidth(float f11) {
        this.mHaloWidth = f11;
        this.mHaloPaint.setStrokeWidth(f11);
        invalidate();
    }

    public final void setInEdit(boolean z11, boolean z12) {
        if (this.mInEdit != z11) {
            this.mInEdit = z11;
            if (z12) {
                g();
            } else {
                this.mEditIconScale = z11 ? this.mEditIconMaxScale : 0.0f;
                invalidate();
            }
        }
    }

    protected final void setMGapWidth(float f11) {
        this.mGapWidth = f11;
    }

    protected final void setMHaloWidth(float f11) {
        this.mHaloWidth = f11;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean z11) {
        if (isSelected() != z11) {
            super.setSelected(z11);
            this.mHaloRingAngle = isSelected() ? 360.0f : 0.0f;
            invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectBaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectBaseView(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f64624x = new LinkedHashMap();
        this.mDefaultSize = (int) e(76);
        this.mHaloWidth = e(4);
        this.mHaloArcRectF = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-14955521);
        paint.setStrokeWidth(this.mHaloWidth);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.mHaloPaint = paint;
        this.mGapWidth = e(6);
        this.mEditIcon = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libbaseui.base.widget.LightingEffectBaseView$mEditIcon$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(context.getResources(), rz.h.icon_edit_solid);
            }
        });
        this.mEditIconPaint = new Paint(3);
        this.mEditIconMaxScale = 1.1f;
        this.mCenterEditIcon = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libbaseui.base.widget.LightingEffectBaseView$mCenterEditIcon$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(context.getResources(), rz.h.ic_edit);
            }
        });
        this.mCenterEditIconPaint = new Paint(3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.LightingEffectBaseView);
        int i12 = rz.k.LightingEffectBaseView_halo_width;
        this.mHaloWidth = typedArrayObtainStyledAttributes.getDimension(i12, this.mHaloWidth);
        this.mGapWidth = typedArrayObtainStyledAttributes.getDimension(i12, this.mGapWidth);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStrokeWidth(this.mHaloWidth);
    }

    public final void setSelected(boolean z11, boolean z12) {
        if (z11 != isSelected()) {
            super.setSelected(z11);
            if (z12) {
                i();
            } else {
                this.mHaloRingAngle = isSelected() ? 360.0f : 0.0f;
                invalidate();
            }
        }
    }

    public /* synthetic */ LightingEffectBaseView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
