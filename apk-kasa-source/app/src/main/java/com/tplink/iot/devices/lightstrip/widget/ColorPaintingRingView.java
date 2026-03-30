package com.tplink.iot.devices.lightstrip.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libbaseui.base.widget.LightingEffectBaseView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPaintingRingView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010%\u001a\u00020$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\f¢\u0006\u0004\b)\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\"\u0010\u000f\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR&\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006+"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/ColorPaintingRingView;", "Lcom/tplink/libbaseui/base/widget/LightingEffectBaseView;", "Lpf0/j;", "l", "Landroid/graphics/Canvas;", "canvas", "c", "", "width", "setRingWidth", "getRingWidth", "", "", "colors", "parts", "k", "y", "F", "mRingWidth", "z", "mOutlineWidth", "Landroid/graphics/RectF;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/graphics/RectF;", "mRingRect", "Landroid/graphics/Paint;", "B", "Landroid/graphics/Paint;", "mRingPaint", "H", "mOutlinePaint", "", "Lkotlin/Pair;", "I", "Ljava/util/List;", "mColorFractionList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingRingView extends LightingEffectBaseView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final RectF mRingRect;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Paint mRingPaint;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Paint mOutlinePaint;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final List<Pair<Integer, Float>> mColorFractionList;
    public Map<Integer, View> L;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private float mRingWidth;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final float mOutlineWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorPaintingRingView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void l() {
        float mHaloWidth = (this.mRingWidth / 2.0f) + getMHaloWidth() + getMGapWidth();
        this.mRingRect.set(mHaloWidth, mHaloWidth, getWidth() - mHaloWidth, getHeight() - mHaloWidth);
    }

    @Override // com.tplink.libbaseui.base.widget.LightingEffectBaseView
    public void c(Canvas canvas) {
        j.h(canvas, "canvas");
        l();
        this.mRingPaint.setStrokeWidth(this.mRingWidth);
        float f11 = -90.0f;
        for (Pair<Integer, Float> pair : this.mColorFractionList) {
            float fFloatValue = pair.getSecond().floatValue() * 360.0f;
            RectF rectF = this.mRingRect;
            Paint paint = this.mRingPaint;
            paint.setColor(pair.getFirst().intValue());
            pf0.j jVar = pf0.j.f86523a;
            canvas.drawArc(rectF, f11, fFloatValue, false, paint);
            f11 += fFloatValue;
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (((getWidth() - this.mOutlineWidth) / 2.0f) - getMHaloWidth()) - getMGapWidth(), this.mOutlinePaint);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((((getWidth() + this.mOutlineWidth) / 2.0f) - getMHaloWidth()) - getMGapWidth()) - this.mRingWidth, this.mOutlinePaint);
    }

    /* JADX INFO: renamed from: getRingWidth, reason: from getter */
    public final float getMRingWidth() {
        return this.mRingWidth;
    }

    public final void k(List<Integer> colors, List<Integer> parts) {
        j.h(colors, "colors");
        j.h(parts, "parts");
        if (colors.isEmpty() || parts.isEmpty()) {
            return;
        }
        this.mColorFractionList.clear();
        int iMin = Math.min(colors.size(), parts.size());
        Iterator<T> it = parts.subList(0, iMin).iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Integer.valueOf(((Number) next).intValue() + ((Number) it.next()).intValue());
        }
        int iIntValue = ((Number) next).intValue();
        for (int i11 = 0; i11 < iMin; i11++) {
            this.mColorFractionList.add(new Pair<>(colors.get(i11), Float.valueOf(parts.get(i11).floatValue() / iIntValue)));
        }
        invalidate();
    }

    public final void setRingWidth(float f11) {
        this.mRingWidth = f11;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorPaintingRingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPaintingRingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.L = new LinkedHashMap();
        this.mRingWidth = e(10);
        float fE = e(2);
        this.mOutlineWidth = fE;
        this.mRingRect = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.mRingWidth);
        paint.setStrokeCap(Paint.Cap.BUTT);
        this.mRingPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fE);
        paint2.setColor(369098752);
        this.mOutlinePaint = paint2;
        this.mColorFractionList = new ArrayList();
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ColorPaintingRingView);
        this.mRingWidth = typedArrayObtainStyledAttributes.getDimension(0, this.mRingWidth);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ ColorPaintingRingView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
