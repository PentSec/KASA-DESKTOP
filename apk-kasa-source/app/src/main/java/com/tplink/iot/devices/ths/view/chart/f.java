package com.tplink.iot.devices.ths.view.chart;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.BarChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplink.libbaseui.base.core.m;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.t;

/* JADX INFO: compiled from: TempHumidityBarChartRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\u0006\u0010\u001b\u001a\u00020\u0017\u0012.\u0010#\u001a*\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001cj\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e` ¢\u0006\u0004\b=\u0010>J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR<\u0010#\u001a*\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001cj\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e` 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0017\u00107\u001a\u0002008\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109¨\u0006?"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/f;", "Lcom/github/mikephil/charting/renderer/BarChartRenderer;", "Landroid/graphics/Canvas;", "c", "Lpf0/j;", "a", "drawData", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "indices", "drawHighlighted", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/Highlight;)V", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "getChart", "()Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "b", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "getAnimator", "()Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "getViewPortHandler", "()Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "Ljava/util/HashMap;", "", "", "", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "exceptionListMap", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "e", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "highestSet", "f", "lowestSet", "", "g", "I", "highestSetIndex", "h", "lowestSetIndex", "Landroid/graphics/Paint;", "i", "Landroid/graphics/Paint;", "mHighlightLinePaint", "j", "getExceptionPathPaint", "()Landroid/graphics/Paint;", "exceptionPathPaint", "k", "F", "mBarRoundRectRadius", "l", "mBarHalfWidth", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;Ljava/util/HashMap;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f extends BarChartRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final BarDataProvider chart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ChartAnimator animator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ViewPortHandler viewPortHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, List<Float>> exceptionListMap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private IBarDataSet highestSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private IBarDataSet lowestSet;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int highestSetIndex;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int lowestSetIndex;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightLinePaint;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Paint exceptionPathPaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final float mBarRoundRectRadius;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float mBarHalfWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(BarDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler, HashMap<String, List<Float>> exceptionListMap) {
        super(chart, animator, viewPortHandler);
        kotlin.jvm.internal.j.h(chart, "chart");
        kotlin.jvm.internal.j.h(animator, "animator");
        kotlin.jvm.internal.j.h(viewPortHandler, "viewPortHandler");
        kotlin.jvm.internal.j.h(exceptionListMap, "exceptionListMap");
        this.chart = chart;
        this.animator = animator;
        this.viewPortHandler = viewPortHandler;
        this.exceptionListMap = exceptionListMap;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(338899763);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(4.0f);
        this.mHighlightLinePaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-54956);
        paint2.setFlags(1);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        this.exceptionPathPaint = paint2;
        this.mBarRoundRectRadius = Utils.convertDpToPixel(m.i() ? 1.5f : 3.0f);
        this.mBarHalfWidth = Utils.convertDpToPixel(m.i() ? 2.0f : 4.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a(Canvas canvas) {
        BarDataProvider barDataProvider = this.mChart;
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        Transformer transformer = barDataProvider.getTransformer(axisDependency);
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        BarBuffer[] barBufferArr = this.mBarBuffers;
        BarBuffer barBuffer = barBufferArr[this.highestSetIndex];
        BarBuffer barBuffer2 = barBufferArr[this.lowestSetIndex];
        barBuffer.setPhases(phaseX, phaseY);
        barBuffer.setDataSet(this.highestSetIndex);
        barBuffer.setInverted(this.mChart.isInverted(axisDependency));
        barBuffer.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer.feed(this.highestSet);
        barBuffer2.setPhases(phaseX, phaseY);
        barBuffer2.setDataSet(this.lowestSetIndex);
        barBuffer2.setInverted(this.mChart.isInverted(axisDependency));
        barBuffer2.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer2.feed(this.lowestSet);
        transformer.pointValuesToPixel(barBuffer.buffer);
        transformer.pointValuesToPixel(barBuffer2.buffer);
        Paint paint = this.mRenderPaint;
        IBarDataSet iBarDataSet = this.highestSet;
        kotlin.jvm.internal.j.e(iBarDataSet);
        paint.setColor(iBarDataSet.getColor());
        HashMap<String, List<Float>> map = this.exceptionListMap;
        IBarDataSet iBarDataSet2 = this.highestSet;
        kotlin.jvm.internal.j.e(iBarDataSet2);
        List<Float> list = map.get(iBarDataSet2.getLabel());
        HashMap<String, List<Float>> map2 = this.exceptionListMap;
        IBarDataSet iBarDataSet3 = this.lowestSet;
        kotlin.jvm.internal.j.e(iBarDataSet3);
        List<Float> list2 = map2.get(iBarDataSet3.getLabel());
        int i11 = 0;
        while (i11 < barBuffer.size()) {
            int i12 = i11 + 2;
            if (!this.mViewPortHandler.isInBoundsLeft(barBuffer.buffer[i12])) {
                i11 += 4;
            } else {
                if (!this.mViewPortHandler.isInBoundsRight(barBuffer.buffer[i11])) {
                    return;
                }
                float[] fArr = barBuffer.buffer;
                float f11 = (fArr[i11] + fArr[i12]) / 2;
                float f12 = this.mBarHalfWidth;
                float f13 = f11 - f12;
                int i13 = i11 + 1;
                float f14 = fArr[i13];
                float f15 = f11 + f12;
                float f16 = barBuffer2.buffer[i13];
                float f17 = this.mBarRoundRectRadius;
                int i14 = i11;
                canvas.drawRoundRect(f13, f14, f15, f16, f17, f17, this.mRenderPaint);
                float[] fArrK = kotlin.collections.m.K(new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f)});
                float[] fArrK2 = kotlin.collections.m.K(new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f)});
                if (list != null) {
                    int i15 = i14 / 4;
                    if (!(list.get(i15).floatValue() == 0.0f)) {
                        IBarDataSet iBarDataSet4 = this.highestSet;
                        kotlin.jvm.internal.j.e(iBarDataSet4);
                        fArrK[1] = ((BarEntry) iBarDataSet4.getEntryForIndex(i15)).getY() - list.get(i15).floatValue();
                    }
                }
                if (list2 != null) {
                    int i16 = i14 / 4;
                    if (!(list2.get(i16).floatValue() == 0.0f)) {
                        IBarDataSet iBarDataSet5 = this.lowestSet;
                        kotlin.jvm.internal.j.e(iBarDataSet5);
                        fArrK2[1] = ((BarEntry) iBarDataSet5.getEntryForIndex(i16)).getY() - list2.get(i16).floatValue();
                    }
                }
                if (!(fArrK[1] == 0.0f)) {
                    transformer.pointValuesToPixel(fArrK);
                    canvas.save();
                    float f18 = this.mBarHalfWidth;
                    canvas.clipRect(f11 - f18, barBuffer.buffer[i13], f11 + f18, fArrK[1]);
                    float f19 = this.mBarHalfWidth;
                    float f21 = barBuffer2.buffer[i13];
                    float f22 = this.mBarRoundRectRadius;
                    canvas.drawRoundRect(f11 - f19, barBuffer.buffer[i13], f11 + f19, f21, f22, f22, this.exceptionPathPaint);
                    canvas.restore();
                }
                if (!(fArrK2[1] == 0.0f)) {
                    transformer.pointValuesToPixel(fArrK2);
                    canvas.save();
                    float f23 = this.mBarHalfWidth;
                    canvas.clipRect(f11 - f23, fArrK2[1], f11 + f23, barBuffer2.buffer[i13]);
                    float f24 = this.mBarHalfWidth;
                    float f25 = barBuffer2.buffer[i13];
                    float f26 = this.mBarRoundRectRadius;
                    canvas.drawRoundRect(f11 - f24, barBuffer.buffer[i13], f11 + f24, f25, f26, f26, this.exceptionPathPaint);
                    canvas.restore();
                }
                i11 = i14 + 4;
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas c11) {
        kotlin.jvm.internal.j.h(c11, "c");
        BarData barData = this.mChart.getBarData();
        int dataSetCount = barData.getDataSetCount();
        for (int i11 = 0; i11 < dataSetCount; i11++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i11);
            String label = iBarDataSet.getLabel();
            kotlin.jvm.internal.j.g(label, "set.label");
            if (t.C(label, "highest", false, 2, null)) {
                this.highestSet = iBarDataSet;
                this.highestSetIndex = i11;
            } else {
                String label2 = iBarDataSet.getLabel();
                kotlin.jvm.internal.j.g(label2, "set.label");
                if (t.C(label2, "lowest", false, 2, null)) {
                    this.lowestSet = iBarDataSet;
                    this.lowestSetIndex = i11;
                }
            }
        }
        a(c11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas c11, Highlight[] indices) {
        kotlin.jvm.internal.j.h(c11, "c");
        kotlin.jvm.internal.j.h(indices, "indices");
        if (this.highestSet == null || this.lowestSet == null) {
            return;
        }
        if (!(indices.length == 0)) {
            BarData barData = this.mChart.getBarData();
            Highlight highlight = indices[0];
            IBarDataSet iBarDataSet = this.highestSet;
            kotlin.jvm.internal.j.e(iBarDataSet);
            BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
            IBarDataSet iBarDataSet2 = this.lowestSet;
            kotlin.jvm.internal.j.e(iBarDataSet2);
            BarEntry barEntry2 = (BarEntry) iBarDataSet2.getEntryForXValue(highlight.getX(), highlight.getY());
            Transformer transformer = this.mChart.getTransformer(YAxis.AxisDependency.LEFT);
            prepareBarHighlight(barEntry.getX(), barEntry.getY(), 0.0f, barData.getBarWidth() / 2.0f, transformer);
            RectF rectF = new RectF(this.mBarRect);
            setHighlightDrawPos(highlight, this.mBarRect);
            prepareBarHighlight(barEntry2.getX(), barEntry2.getY(), 0.0f, barData.getBarWidth() / 2.0f, transformer);
            RectF rectF2 = new RectF(this.mBarRect);
            c11.drawLine(this.mBarRect.centerX(), rectF.top, this.mBarRect.centerX(), 0.0f, this.mHighlightLinePaint);
            c11.drawLine(this.mBarRect.centerX(), rectF2.top, this.mBarRect.centerX(), rectF2.bottom, this.mHighlightLinePaint);
        }
    }
}
