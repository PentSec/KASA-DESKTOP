package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineScatterCandleRadarDataSet;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplink.hellotp.util.a0;
import com.tplink.iot.cloud.bean.thing.result.ChartEntryData;
import com.tplink.iot.cloud.bean.thing.result.Temp;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportChartRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0014R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001b¨\u0006)"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/g;", "Lcom/github/mikephil/charting/renderer/LineChartRenderer;", "Landroid/graphics/Canvas;", "c", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "indices", "Lpf0/j;", "drawHighlighted", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/Highlight;)V", "", "x", "y", "Lcom/github/mikephil/charting/interfaces/datasets/ILineScatterCandleRadarDataSet;", "set", "drawHighlightLines", "", "a", "I", "mHighlightLineColor", "b", "mColorGray", "mColorOrange", "d", "mGreen", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "mHighlightLinePaint", "f", "mTargetTempHighlightCirclePaint", "g", "mInsideTempHighlightCirclePaint", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g extends LineChartRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int mHighlightLineColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int mColorGray;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mColorOrange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mGreen;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightLinePaint;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Paint mTargetTempHighlightCirclePaint;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Paint mInsideTempHighlightCirclePaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LineDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        j.h(chart, "chart");
        j.h(animator, "animator");
        j.h(viewPortHandler, "viewPortHandler");
        this.mHighlightLineColor = -14342875;
        this.mColorGray = -4934476;
        this.mColorOrange = -26051;
        this.mGreen = -16724812;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-14342875);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(a0.d(0.5f));
        this.mHighlightLinePaint = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-26051);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(a0.d(2.0f));
        this.mTargetTempHighlightCirclePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(-16724812);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(a0.d(2.0f));
        this.mInsideTempHighlightCirclePaint = paint3;
    }

    @Override // com.github.mikephil.charting.renderer.LineScatterCandleRadarRenderer
    protected void drawHighlightLines(Canvas c11, float f11, float f12, ILineScatterCandleRadarDataSet<?> set) {
        j.h(c11, "c");
        j.h(set, "set");
        c11.drawLine(f11, this.mViewPortHandler.contentTop(), f11, this.mViewPortHandler.contentBottom(), this.mHighlightLinePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas c11, Highlight[] indices) {
        j.h(c11, "c");
        j.h(indices, "indices");
        LineData lineData = this.mChart.getLineData();
        for (Highlight highlight : indices) {
            ILineDataSet iLineDataSet = (ILineDataSet) lineData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iLineDataSet != null && iLineDataSet.isHighlightEnabled()) {
                ?? entryForXValue = iLineDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(entryForXValue, iLineDataSet)) {
                    Object data = entryForXValue.getData();
                    j.f(data, "null cannot be cast to non-null type com.tplink.iot.cloud.bean.thing.result.ChartEntryData");
                    ChartEntryData chartEntryData = (ChartEntryData) data;
                    MPPointD pixelForValues = this.mChart.getTransformer(iLineDataSet.getAxisDependency()).getPixelForValues(entryForXValue.getX(), entryForXValue.getY() * this.mAnimator.getPhaseY());
                    float f11 = (float) pixelForValues.f3852x;
                    float f12 = (float) pixelForValues.f3853y;
                    highlight.setDraw(f11, f12);
                    MPPointD pixelForValues2 = this.mChart.getTransformer(iLineDataSet.getAxisDependency()).getPixelForValues(entryForXValue.getX(), chartEntryData.getInsideTemp() * this.mAnimator.getPhaseY());
                    MPPointD pixelForValues3 = this.mChart.getTransformer(iLineDataSet.getAxisDependency()).getPixelForValues(entryForXValue.getX(), chartEntryData.getTargetTemp() * this.mAnimator.getPhaseY());
                    float f13 = (float) pixelForValues2.f3853y;
                    float f14 = (float) pixelForValues3.f3853y;
                    float fD = a0.d(4.0f);
                    if (chartEntryData.getDeviceState().contains(Temp.DEVICE_NO_DATA)) {
                        this.mTargetTempHighlightCirclePaint.setColor(this.mColorGray);
                        this.mInsideTempHighlightCirclePaint.setColor(this.mColorGray);
                        c11.drawCircle(f11, f13, fD, this.mInsideTempHighlightCirclePaint);
                    } else if (chartEntryData.getDeviceState().contains(EnumTRVState.TRV_FROST_PROTECTION)) {
                        this.mTargetTempHighlightCirclePaint.setColor(this.mColorGray);
                        this.mInsideTempHighlightCirclePaint.setColor(this.mGreen);
                        c11.drawCircle(f11, f14, fD, this.mTargetTempHighlightCirclePaint);
                        c11.drawCircle(f11, f13, fD, this.mInsideTempHighlightCirclePaint);
                    } else {
                        this.mTargetTempHighlightCirclePaint.setColor(this.mColorOrange);
                        this.mInsideTempHighlightCirclePaint.setColor(this.mGreen);
                        c11.drawCircle(f11, f14, fD, this.mTargetTempHighlightCirclePaint);
                        c11.drawCircle(f11, f13, fD, this.mInsideTempHighlightCirclePaint);
                    }
                    drawHighlightLines(c11, f11, f12, iLineDataSet);
                }
            }
        }
    }
}
