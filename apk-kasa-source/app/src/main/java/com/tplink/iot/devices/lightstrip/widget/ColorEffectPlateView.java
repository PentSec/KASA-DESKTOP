package com.tplink.iot.devices.lightstrip.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libbaseui.base.widget.LightingEffectBaseView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorEffectPlateView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0014\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/ColorEffectPlateView;", "Lcom/tplink/libbaseui/base/widget/LightingEffectBaseView;", "Lpf0/j;", "l", "Landroid/graphics/Canvas;", "canvas", "c", "", "", "colors", "k", "", "y", "F", "mOutlineWidth", "Landroid/graphics/RectF;", "z", "Landroid/graphics/RectF;", "mPlateRect", "Landroid/graphics/Paint;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/graphics/Paint;", "mPlatePaint", "B", "mOutlinePaint", "", "H", "Ljava/util/List;", "mColorList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorEffectPlateView extends LightingEffectBaseView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Paint mPlatePaint;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Paint mOutlinePaint;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final List<Integer> mColorList;
    public Map<Integer, View> I;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final float mOutlineWidth;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final RectF mPlateRect;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorEffectPlateView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void l() {
        float mHaloWidth = getMHaloWidth() + getMGapWidth();
        this.mPlateRect.set(mHaloWidth, mHaloWidth, getWidth() - mHaloWidth, getHeight() - mHaloWidth);
    }

    @Override // com.tplink.libbaseui.base.widget.LightingEffectBaseView
    public void c(Canvas canvas) {
        j.h(canvas, "canvas");
        l();
        if (!this.mColorList.isEmpty()) {
            float size = 360.0f / this.mColorList.size();
            int size2 = this.mColorList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.mPlatePaint.setColor(this.mColorList.get(i11).intValue());
                canvas.drawArc(this.mPlateRect, (i11 * size) - 90.0f, size, true, this.mPlatePaint);
            }
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (((getWidth() - this.mOutlineWidth) / 2.0f) - getMHaloWidth()) - getMGapWidth(), this.mOutlinePaint);
    }

    public final void k(List<Integer> colors) {
        j.h(colors, "colors");
        this.mColorList.clear();
        List<Integer> list = colors;
        if (!list.isEmpty()) {
            this.mColorList.addAll(list);
        } else {
            this.mColorList.add(-1);
        }
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorEffectPlateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorEffectPlateView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.I = new LinkedHashMap();
        float fE = e(2);
        this.mOutlineWidth = fE;
        this.mPlateRect = new RectF();
        this.mPlatePaint = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fE);
        paint.setColor(536870912);
        this.mOutlinePaint = paint;
        this.mColorList = new ArrayList();
    }

    public /* synthetic */ ColorEffectPlateView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
