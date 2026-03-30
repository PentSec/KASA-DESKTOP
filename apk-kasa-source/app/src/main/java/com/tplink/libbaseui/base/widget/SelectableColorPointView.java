package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.light.AbstractLight;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectableColorPointView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006R\u001a\u0010\r\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\nR\u0014\u0010\u0019\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014¨\u0006!"}, d2 = {"Lcom/tplink/libbaseui/base/widget/SelectableColorPointView;", "Lcom/tplink/libbaseui/base/widget/LightingEffectBaseView;", "Landroid/graphics/Canvas;", "canvas", "Lpf0/j;", "c", "", "color", AbstractLight.setColor, "y", "I", "getMDefaultSize", "()I", "mDefaultSize", "", "z", "F", "mOutlineWidth", "Landroid/graphics/Paint;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/graphics/Paint;", "mOutlinePaint", "B", "mSolidColor", "H", "mSolidPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectableColorPointView extends LightingEffectBaseView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Paint mOutlinePaint;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int mSolidColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Paint mSolidPaint;
    public Map<Integer, View> I;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultSize;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final float mOutlineWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectableColorPointView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    @Override // com.tplink.libbaseui.base.widget.LightingEffectBaseView
    public void c(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        float width = getWidth() / 2.0f;
        this.mSolidPaint.setColor(this.mSolidColor);
        canvas.drawCircle(width, getHeight() / 2.0f, (width - getMHaloWidth()) - getMGapWidth(), this.mSolidPaint);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (((getWidth() - this.mOutlineWidth) / 2.0f) - getMHaloWidth()) - getMGapWidth(), this.mOutlinePaint);
    }

    @Override // com.tplink.libbaseui.base.widget.LightingEffectBaseView
    protected int getMDefaultSize() {
        return this.mDefaultSize;
    }

    public final void setColor(@ColorInt int i11) {
        this.mSolidColor = i11;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectableColorPointView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableColorPointView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.I = new LinkedHashMap();
        this.mDefaultSize = (int) e(48);
        float fE = e(2);
        this.mOutlineWidth = fE;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fE);
        paint.setColor(536870912);
        this.mOutlinePaint = paint;
        this.mSolidColor = -1;
        this.mSolidPaint = new Paint(1);
    }

    public /* synthetic */ SelectableColorPointView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
