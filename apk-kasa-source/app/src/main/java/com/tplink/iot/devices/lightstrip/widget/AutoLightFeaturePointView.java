package com.tplink.iot.devices.lightstrip.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libbaseui.base.widget.LightingEffectBaseView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AutoLightFeaturePointView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\u000b\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u00020\f*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/AutoLightFeaturePointView;", "Lcom/tplink/libbaseui/base/widget/LightingEffectBaseView;", "Landroid/graphics/Canvas;", "canvas", "Lpf0/j;", "c", "", "y", "I", "getMDefaultSize", "()I", "mDefaultSize", "", "z", "F", "mOutlineWidth", "Landroid/graphics/Paint;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/graphics/Paint;", "mOutlinePaint", "B", "mSolidColor", "H", "mSolidPaint", "", "Ljava/lang/String;", "mAutoText", "Landroid/text/TextPaint;", "L", "Landroid/text/TextPaint;", "mTextPaint", "k", "(I)F", "sp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoLightFeaturePointView extends LightingEffectBaseView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Paint mOutlinePaint;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int mSolidColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Paint mSolidPaint;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final String mAutoText;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final TextPaint mTextPaint;
    public Map<Integer, View> M;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultSize;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final float mOutlineWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoLightFeaturePointView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final float k(int i11) {
        return TypedValue.applyDimension(2, i11, getContext().getResources().getDisplayMetrics());
    }

    @Override // com.tplink.libbaseui.base.widget.LightingEffectBaseView
    public void c(Canvas canvas) {
        j.h(canvas, "canvas");
        float width = getWidth() / 2.0f;
        this.mSolidPaint.setColor(this.mSolidColor);
        canvas.drawCircle(width, getHeight() / 2.0f, (width - getMHaloWidth()) - getMGapWidth(), this.mSolidPaint);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (((getWidth() - this.mOutlineWidth) / 2.0f) - getMHaloWidth()) - getMGapWidth(), this.mOutlinePaint);
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        float height = getHeight();
        float f11 = fontMetrics.descent;
        float f12 = fontMetrics.ascent;
        canvas.drawText(this.mAutoText, width, ((height - (f11 - f12)) / 2) - f12, this.mTextPaint);
    }

    @Override // com.tplink.libbaseui.base.widget.LightingEffectBaseView
    protected int getMDefaultSize() {
        return this.mDefaultSize;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoLightFeaturePointView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoLightFeaturePointView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.M = new LinkedHashMap();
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
        this.mAutoText = "Auto";
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(-13220789);
        textPaint.setTextSize(k(12));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.mTextPaint = textPaint;
    }

    public /* synthetic */ AutoLightFeaturePointView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
