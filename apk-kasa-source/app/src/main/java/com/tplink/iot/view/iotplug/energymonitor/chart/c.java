package com.tplink.iot.view.iotplug.energymonitor.chart;

import android.graphics.Canvas;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnergyBarChartXAxisRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014J$\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/c;", "Lcom/github/mikephil/charting/renderer/XAxisRenderer;", "", "dataNumber", "Lpf0/j;", "a", "", "min", "max", "computeAxisValues", "Landroid/graphics/Canvas;", "c", "pos", "Lcom/github/mikephil/charting/utils/MPPointF;", "anchor", "drawLabels", "", "[F", "labelIndex", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "Lcom/github/mikephil/charting/components/XAxis;", "xAxis", "Lcom/github/mikephil/charting/utils/Transformer;", "transformer", "<init>", "(Lcom/github/mikephil/charting/utils/ViewPortHandler;Lcom/github/mikephil/charting/components/XAxis;Lcom/github/mikephil/charting/utils/Transformer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends XAxisRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float[] labelIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
        j.h(viewPortHandler, "viewPortHandler");
        j.h(xAxis, "xAxis");
        j.h(transformer, "transformer");
    }

    public final void a(int i11) {
        if (i11 == 12) {
            this.labelIndex = m.K(new Float[]{Float.valueOf(0.0f), Float.valueOf(3.0f), Float.valueOf(7.0f), Float.valueOf(11.0f)});
        }
        switch (i11) {
            case 28:
                this.labelIndex = m.K(new Float[]{Float.valueOf(0.0f), Float.valueOf(7.0f), Float.valueOf(14.0f), Float.valueOf(21.0f), Float.valueOf(27.0f)});
                break;
            case 29:
                this.labelIndex = m.K(new Float[]{Float.valueOf(0.0f), Float.valueOf(7.0f), Float.valueOf(14.0f), Float.valueOf(21.0f), Float.valueOf(28.0f)});
                break;
            case 30:
                this.labelIndex = m.K(new Float[]{Float.valueOf(0.0f), Float.valueOf(7.0f), Float.valueOf(14.0f), Float.valueOf(22.0f), Float.valueOf(29.0f)});
                break;
            case 31:
                this.labelIndex = m.K(new Float[]{Float.valueOf(0.0f), Float.valueOf(7.0f), Float.valueOf(15.0f), Float.valueOf(23.0f), Float.valueOf(30.0f)});
                break;
        }
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    protected void computeAxisValues(float f11, float f12) {
        if (this.labelIndex == null) {
            super.computeAxisValues(f11, f12);
            return;
        }
        int labelCount = this.mXAxis.getLabelCount();
        this.mAxis.mEntries = new float[labelCount];
        float[] fArr = this.labelIndex;
        j.e(fArr);
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            float[] fArr2 = this.mXAxis.mEntries;
            float[] fArr3 = this.labelIndex;
            j.e(fArr3);
            fArr2[i11] = fArr3[i11];
        }
        this.mXAxis.mEntryCount = labelCount;
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer
    protected void drawLabels(Canvas canvas, float f11, MPPointF mPPointF) {
        float f12;
        float labelRotationAngle = this.mXAxis.getLabelRotationAngle();
        boolean zIsCenterAxisLabelsEnabled = this.mXAxis.isCenterAxisLabelsEnabled();
        int i11 = this.mXAxis.mEntryCount * 2;
        float[] fArr = new float[i11];
        for (int i12 = 0; i12 < i11; i12 += 2) {
            if (zIsCenterAxisLabelsEnabled) {
                fArr[i12] = this.mXAxis.mCenteredEntries[i12 / 2];
            } else {
                fArr[i12] = this.mXAxis.mEntries[i12 / 2];
            }
        }
        this.mTrans.pointValuesToPixel(fArr);
        for (int i13 = 0; i13 < i11; i13 += 2) {
            float chartWidth = fArr[i13];
            if (this.mViewPortHandler.isInBoundsX(chartWidth)) {
                ValueFormatter valueFormatter = this.mXAxis.getValueFormatter();
                XAxis xAxis = this.mXAxis;
                int i14 = i13 / 2;
                String axisLabel = valueFormatter.getAxisLabel(xAxis.mEntries[i14], xAxis);
                if (this.mXAxis.isAvoidFirstLastClippingEnabled()) {
                    int i15 = this.mXAxis.mEntryCount;
                    if (i14 == i15 - 1 && i15 > 1) {
                        float fCalcTextWidth = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel);
                        float f13 = 2;
                        if (fCalcTextWidth > this.mViewPortHandler.offsetRight() * f13 && chartWidth + fCalcTextWidth > this.mViewPortHandler.getChartWidth()) {
                            chartWidth = this.mViewPortHandler.getChartWidth() - (fCalcTextWidth / f13);
                        }
                    } else if (i13 == 0) {
                        float fCalcTextWidth2 = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel) / 2;
                        if (chartWidth - fCalcTextWidth2 < 0.0f) {
                            f12 = fCalcTextWidth2;
                        }
                        drawLabel(canvas, axisLabel, f12, f11, mPPointF, labelRotationAngle);
                    }
                    f12 = chartWidth;
                    drawLabel(canvas, axisLabel, f12, f11, mPPointF, labelRotationAngle);
                } else {
                    f12 = chartWidth;
                    drawLabel(canvas, axisLabel, f12, f11, mPPointF, labelRotationAngle);
                }
            }
        }
    }
}
