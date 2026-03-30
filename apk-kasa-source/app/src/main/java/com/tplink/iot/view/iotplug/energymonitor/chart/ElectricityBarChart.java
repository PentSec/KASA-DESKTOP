package com.tplink.iot.view.iotplug.energymonitor.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.listener.BarLineChartTouchListener;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: ElectricityBarChart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 52\u00020\u0001:\u0001\u0011B\u0011\b\u0016\u0012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/B\u0019\b\u0016\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b.\u00102B!\b\u0016\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u00020\u001a¢\u0006\u0004\b.\u00104J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014J\u001c\u0010\u0010\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0002J\u001a\u0010\u0014\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0012R$\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010 \u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0019\u0010+\u001a\n (*\u0004\u0018\u00010'0'8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u00066"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/ElectricityBarChart;", "Lcom/github/mikephil/charting/charts/BarChart;", "Lpf0/j;", "b", "", "maxY", "d", "onFinishInflate", "Landroid/graphics/Canvas;", "canvas", "onDraw", "", "Lcom/github/mikephil/charting/data/BarEntry;", "values", "", "playAnim", "c", "a", "Lkotlin/Function1;", "action", "setOnDrawHighlightLineListener", "Lyf0/l;", "mOnDrawHighlightLineListener", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mDotPaint", "", "I", "mChartLineColor", "F", "mChartLineWidth", "e", "mTextColor", "f", "mTextSize", "Lcom/github/mikephil/charting/highlight/Highlight;", "g", "Lcom/github/mikephil/charting/highlight/Highlight;", "mHighlight", "Lcom/github/mikephil/charting/components/YAxis;", "kotlin.jvm.PlatformType", "getYAxis", "()Lcom/github/mikephil/charting/components/YAxis;", "yAxis", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ElectricityBarChart extends BarChart {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private l<? super Float, j> mOnDrawHighlightLineListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Paint mDotPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mChartLineColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float mChartLineWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mTextColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float mTextSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Highlight mHighlight;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f51423i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElectricityBarChart(Context context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.f51423i = new LinkedHashMap();
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-13155590);
        paint.setStyle(Paint.Style.FILL);
        this.mDotPaint = paint;
        this.mChartLineColor = -2631463;
        this.mChartLineWidth = 1.6f;
        this.mTextColor = -5789268;
        this.mTextSize = 10.0f;
    }

    private final void b() {
        this.mLegend.setEnabled(false);
        this.mDescription.setEnabled(false);
        setDragEnabled(true);
        setScaleEnabled(false);
        setNoDataText("");
        XAxis xAxis = this.mXAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setAxisLineColor(this.mChartLineColor);
        xAxis.setAxisLineWidth(this.mChartLineWidth);
        xAxis.setSpaceMin(0.6f);
        xAxis.setSpaceMax(0.6f);
        xAxis.setTextColor(this.mTextColor);
        xAxis.setTextSize(this.mTextSize);
        YAxis yAxis = getYAxis();
        yAxis.setDrawGridLines(false);
        yAxis.setDrawLabels(true);
        yAxis.setAxisMinimum(0.0f);
        yAxis.setLabelCount(1, true);
        yAxis.setAxisLineColor(this.mChartLineColor);
        yAxis.setAxisLineWidth(this.mChartLineWidth);
        yAxis.setTextColor(this.mTextColor);
        yAxis.setTextSize(this.mTextSize);
        YAxis yAxis2 = this.mAxisRight;
        yAxis2.setDrawGridLines(false);
        yAxis2.setDrawLabels(false);
        yAxis2.setAxisLineColor(this.mChartLineColor);
        yAxis2.setAxisLineWidth(this.mChartLineWidth);
        ChartAnimator animator = getAnimator();
        kotlin.jvm.internal.j.g(animator, "animator");
        ViewPortHandler viewPortHandler = getViewPortHandler();
        kotlin.jvm.internal.j.g(viewPortHandler, "viewPortHandler");
        this.mRenderer = new a(this, animator, viewPortHandler);
        setExtraBottomOffset(8.0f);
    }

    private final void d(float f11) {
        YAxis yAxis = getYAxis();
        yAxis.setAxisMaximum(f11);
        yAxis.removeAllLimitLines();
        LimitLine limitLine = new LimitLine(f11, "");
        limitLine.enableDashedLine(16.0f, 12.0f, 0.0f);
        limitLine.setLineWidth(this.mChartLineWidth);
        limitLine.setLineColor(this.mChartLineColor);
        yAxis.addLimitLine(limitLine);
    }

    public final void a() {
        Highlight highlight = this.mHighlight;
        if (highlight != null) {
            Log.d("EnergyMonitorBarChart", "moveViewToHighlight: (" + highlight.getX() + ", " + highlight.getY() + ')');
            if (highlight.getDrawX() < getContentRect().left || highlight.getDrawX() > getContentRect().right) {
                ChartTouchListener chartTouchListener = this.mChartTouchListener;
                BarLineChartTouchListener barLineChartTouchListener = chartTouchListener instanceof BarLineChartTouchListener ? (BarLineChartTouchListener) chartTouchListener : null;
                if (barLineChartTouchListener != null) {
                    barLineChartTouchListener.stopDeceleration();
                }
                centerViewToAnimated(highlight.getX(), highlight.getY(), YAxis.AxisDependency.LEFT, 400L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(List<? extends BarEntry> values, boolean z11) {
        Object next;
        kotlin.jvm.internal.j.h(values, "values");
        if (values.isEmpty()) {
            return;
        }
        Iterator<T> it = values.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float y11 = ((BarEntry) next).getY();
                do {
                    Object next2 = it.next();
                    float y12 = ((BarEntry) next2).getY();
                    if (Float.compare(y11, y12) < 0) {
                        next = next2;
                        y11 = y12;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        BarEntry barEntry = (BarEntry) next;
        float y13 = barEntry != null ? barEntry.getY() : 0.0f;
        if (y13 == 0.0f) {
            y13 = 1.0f;
        }
        d(y13);
        T t11 = this.mData;
        if (t11 == 0 || ((BarData) t11).getDataSetCount() <= 0) {
            BarDataSet barDataSet = new BarDataSet(values, "Energy Per Day");
            barDataSet.setHighlightEnabled(true);
            barDataSet.setGradientColor(-10691841, -13391105);
            BarData barData = new BarData((List<IBarDataSet>) q.d(barDataSet));
            barData.setDrawValues(false);
            barData.setBarWidth(0.55f);
            setData(barData);
        } else {
            T dataSetByIndex = ((BarData) this.mData).getDataSetByIndex(0);
            kotlin.jvm.internal.j.f(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.BarDataSet");
            ((BarDataSet) dataSetByIndex).setValues(values);
            notifyDataSetChanged();
        }
        setVisibleXRangeMinimum(7.0f);
        setVisibleXRangeMaximum(7.0f);
        if (z11) {
            animateXY(800, 800);
        }
        invalidate();
        ChartTouchListener chartTouchListener = this.mChartTouchListener;
        BarLineChartTouchListener barLineChartTouchListener = chartTouchListener instanceof BarLineChartTouchListener ? (BarLineChartTouchListener) chartTouchListener : null;
        if (barLineChartTouchListener != null) {
            barLineChartTouchListener.stopDeceleration();
        }
        moveViewToX(-1.0f);
    }

    public final YAxis getYAxis() {
        return this.mAxisLeft;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onDraw(Canvas canvas) {
        Highlight highlight;
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        this.mHighlight = null;
        Highlight[] highlightArr = this.mIndicesToHighlight;
        if (highlightArr != null) {
            Highlight[] highlightArr2 = (highlightArr.length == 0) ^ true ? highlightArr : null;
            if (highlightArr2 == null || (highlight = highlightArr2[0]) == null) {
                return;
            }
            this.mHighlight = highlight;
            if (highlight.getDrawX() > getContentRect().right || highlight.getDrawX() < getContentRect().left) {
                return;
            }
            canvas.drawCircle(highlight.getDrawX(), getContentRect().top, 12.0f, this.mDotPaint);
            l<? super Float, j> lVar = this.mOnDrawHighlightLineListener;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(highlight.getDrawX()));
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        b();
    }

    public final void setOnDrawHighlightLineListener(l<? super Float, j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        this.mOnDrawHighlightLineListener = action;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElectricityBarChart(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(attrs, "attrs");
        this.f51423i = new LinkedHashMap();
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-13155590);
        paint.setStyle(Paint.Style.FILL);
        this.mDotPaint = paint;
        this.mChartLineColor = -2631463;
        this.mChartLineWidth = 1.6f;
        this.mTextColor = -5789268;
        this.mTextSize = 10.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElectricityBarChart(Context context, AttributeSet attrs, int i11) {
        super(context, attrs, i11);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(attrs, "attrs");
        this.f51423i = new LinkedHashMap();
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-13155590);
        paint.setStyle(Paint.Style.FILL);
        this.mDotPaint = paint;
        this.mChartLineColor = -2631463;
        this.mChartLineWidth = 1.6f;
        this.mTextColor = -5789268;
        this.mTextSize = 10.0f;
    }
}
