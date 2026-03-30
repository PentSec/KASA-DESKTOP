package com.tplink.iot.view.iotplug.energymonitor.chart;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PowerLineChartYAxisRendererV2.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0014R$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\""}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/h;", "Lcom/github/mikephil/charting/renderer/YAxisRenderer;", "Landroid/graphics/Canvas;", "c", "", "fixedPosition", "", "positions", "offset", "Lpf0/j;", "drawYLabels", "", "a", "Ljava/lang/Integer;", "getProtectionPower", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "protectionPower", "Landroid/graphics/Paint;", "b", "Landroid/graphics/Paint;", "getRedPaint", "()Landroid/graphics/Paint;", "setRedPaint", "(Landroid/graphics/Paint;)V", "redPaint", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "Lcom/github/mikephil/charting/components/YAxis;", "yAxis", "Lcom/github/mikephil/charting/utils/Transformer;", "trans", "<init>", "(Lcom/github/mikephil/charting/utils/ViewPortHandler;Lcom/github/mikephil/charting/components/YAxis;Lcom/github/mikephil/charting/utils/Transformer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h extends YAxisRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Integer protectionPower;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Paint redPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ViewPortHandler viewPortHandler, YAxis yAxis, Transformer trans) {
        super(viewPortHandler, yAxis, trans);
        j.h(viewPortHandler, "viewPortHandler");
        j.h(yAxis, "yAxis");
        j.h(trans, "trans");
    }

    public final void a(Integer num) {
        this.protectionPower = num;
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer
    protected void drawYLabels(Canvas c11, float f11, float[] positions, float f12) {
        j.h(c11, "c");
        j.h(positions, "positions");
        int i11 = this.mYAxis.isDrawTopYLabelEntryEnabled() ? this.mYAxis.mEntryCount : this.mYAxis.mEntryCount - 1;
        if (this.redPaint == null) {
            Paint paint = new Paint();
            paint.setColor(-54956);
            paint.setTextSize(this.mAxisLabelPaint.getTextSize());
            paint.setTextAlign(this.mAxisLabelPaint.getTextAlign());
            paint.setStyle(this.mAxisLabelPaint.getStyle());
            paint.setFlags(this.mAxisLabelPaint.getFlags());
            this.redPaint = paint;
        }
        float[] fArrM0 = CollectionsKt___CollectionsKt.m0(r.n(Float.valueOf(0.0f), Float.valueOf(0.0f)));
        if (this.protectionPower != null) {
            fArrM0[1] = r4.intValue();
            this.mTrans.pointValuesToPixel(fArrM0);
            String strValueOf = String.valueOf(this.protectionPower);
            float f13 = fArrM0[1] + f12;
            Paint paint2 = this.redPaint;
            j.e(paint2);
            c11.drawText(strValueOf, f11, f13, paint2);
        }
        for (int i12 = !this.mYAxis.isDrawBottomYLabelEntryEnabled() ? 1 : 0; i12 < i11; i12++) {
            String formattedLabel = this.mYAxis.getFormattedLabel(i12);
            int i13 = (i12 * 2) + 1;
            if (Math.abs(fArrM0[1] - positions[i13]) > this.mAxisLabelPaint.getTextSize()) {
                c11.drawText(formattedLabel, f11, positions[i13] + f12, this.mAxisLabelPaint);
            }
        }
    }
}
