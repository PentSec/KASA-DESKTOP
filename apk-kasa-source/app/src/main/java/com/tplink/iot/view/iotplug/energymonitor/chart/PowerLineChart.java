package com.tplink.iot.view.iotplug.energymonitor.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: PowerLineChart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102B\u0019\b\u0016\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00104\u001a\u000203¢\u0006\u0004\b1\u00105B!\b\u0016\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u00020 ¢\u0006\u0004\b1\u00107J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u001c\u0010\u0013\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011J\u001a\u0010\u0016\u001a\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0014R$\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010!R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010!R\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010$R\u0019\u0010.\u001a\n +*\u0004\u0018\u00010*0*8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00069"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChart;", "Lcom/github/mikephil/charting/charts/LineChart;", "Lpf0/j;", "b", "Lcom/github/mikephil/charting/data/LineDataSet;", "dataSet", "setupDataSetStyle", "onFinishInflate", "Landroid/graphics/Canvas;", "canvas", "onDraw", "", "maxY", "e", "", "Lcom/github/mikephil/charting/data/BarEntry;", "values", "", "playAnim", "d", "Lkotlin/Function1;", "action", "setOnDrawHighlightLineListener", "a", "Lyf0/l;", "mOnDrawHighlightLineListener", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mDotPaint", "c", "mHighlightCirclePaint", "mHighlightCircleFillPaint", "", "I", "mChartLineColor", "f", "F", "mChartLineWidth", "g", "mTextColor", "i", "mTextSize", "Lcom/github/mikephil/charting/components/YAxis;", "kotlin.jvm.PlatformType", "getYAxis", "()Lcom/github/mikephil/charting/components/YAxis;", "yAxis", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerLineChart extends LineChart {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private l<? super Float, j> mOnDrawHighlightLineListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Paint mDotPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightCirclePaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightCircleFillPaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mChartLineColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float mChartLineWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mTextColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final float mTextSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f51444k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerLineChart(Context context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.f51444k = new LinkedHashMap();
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-13155590);
        paint.setStyle(Paint.Style.FILL);
        this.mDotPaint = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-15021057);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(8.0f);
        this.mHighlightCirclePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.FILL);
        this.mHighlightCircleFillPaint = paint3;
        this.mChartLineColor = -2631463;
        this.mChartLineWidth = 1.4f;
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
        xAxis.setGridColor(this.mChartLineColor);
        xAxis.setGridLineWidth(1.0f);
        xAxis.enableGridDashedLine(16.0f, 12.0f, 0.0f);
        xAxis.setAxisLineColor(this.mChartLineColor);
        xAxis.setAxisLineWidth(this.mChartLineWidth);
        xAxis.setSpaceMin(0.0f);
        xAxis.setSpaceMax(0.0f);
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
        this.mRenderer = new f(this, animator, viewPortHandler);
        setExtraBottomOffset(8.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(PowerLineChart this$0, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return this$0.getYAxis().getAxisMinimum();
    }

    private final void setupDataSetStyle(LineDataSet lineDataSet) {
        lineDataSet.setHighlightEnabled(true);
        lineDataSet.setLineWidth(2.4f);
        lineDataSet.setColor(-15021057);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setDrawFilled(true);
        lineDataSet.setFillFormatter(new IFillFormatter() { // from class: com.tplink.iot.view.iotplug.energymonitor.chart.e
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                return PowerLineChart.c(this.f51490a, iLineDataSet, lineDataProvider);
            }
        });
        lineDataSet.setFillDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{2098908159, 1756159}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(List<? extends BarEntry> values, boolean z11) {
        Object obj;
        kotlin.jvm.internal.j.h(values, "values");
        if (values.isEmpty()) {
            return;
        }
        Iterator<T> it = values.iterator();
        if (it.hasNext()) {
            Object next = it.next();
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
            obj = next;
        } else {
            obj = null;
        }
        BarEntry barEntry = (BarEntry) obj;
        float y13 = barEntry != null ? barEntry.getY() : 0.0f;
        if (y13 == 0.0f) {
            y13 = 1.0f;
        }
        e(y13);
        T t11 = this.mData;
        if (t11 == 0 || ((LineData) t11).getDataSetCount() <= 0) {
            LineDataSet lineDataSet = new LineDataSet(values, "Energy Per Day");
            setupDataSetStyle(lineDataSet);
            LineData lineData = new LineData((List<ILineDataSet>) q.d(lineDataSet));
            lineData.setDrawValues(false);
            setData(lineData);
        } else {
            T dataSetByIndex = ((LineData) this.mData).getDataSetByIndex(0);
            kotlin.jvm.internal.j.f(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
            ((LineDataSet) dataSetByIndex).setValues(values);
            ((LineData) this.mData).notifyDataChanged();
            notifyDataSetChanged();
        }
        if (z11) {
            animateXY(800, 800);
        }
        invalidate();
    }

    public final void e(float f11) {
        YAxis yAxis = getYAxis();
        yAxis.setAxisMaximum(f11);
        yAxis.removeAllLimitLines();
        LimitLine limitLine = new LimitLine(f11, "");
        limitLine.enableDashedLine(16.0f, 12.0f, 0.0f);
        limitLine.setLineWidth(this.mChartLineWidth);
        limitLine.setLineColor(this.mChartLineColor);
        yAxis.addLimitLine(limitLine);
    }

    public final YAxis getYAxis() {
        return this.mAxisLeft;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onDraw(Canvas canvas) {
        Highlight highlight;
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        Highlight[] highlighted = getHighlighted();
        if (highlighted != null) {
            if (!(!(highlighted.length == 0))) {
                highlighted = null;
            }
            if (highlighted == null || (highlight = highlighted[0]) == null) {
                return;
            }
            if (highlight.getDrawX() <= getContentRect().right + 0.5f && highlight.getDrawX() >= getContentRect().left - 0.5f) {
                canvas.drawCircle(highlight.getDrawX(), getContentRect().top, 12.0f, this.mDotPaint);
                canvas.drawCircle(highlight.getDrawX(), highlight.getDrawY(), 12.0f, this.mHighlightCircleFillPaint);
                canvas.drawCircle(highlight.getDrawX(), highlight.getDrawY(), 16.0f, this.mHighlightCirclePaint);
                l<? super Float, j> lVar = this.mOnDrawHighlightLineListener;
                if (lVar != null) {
                    lVar.invoke(Float.valueOf(highlight.getDrawX()));
                }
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
    public PowerLineChart(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(attrs, "attrs");
        this.f51444k = new LinkedHashMap();
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-13155590);
        paint.setStyle(Paint.Style.FILL);
        this.mDotPaint = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-15021057);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(8.0f);
        this.mHighlightCirclePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.FILL);
        this.mHighlightCircleFillPaint = paint3;
        this.mChartLineColor = -2631463;
        this.mChartLineWidth = 1.4f;
        this.mTextColor = -5789268;
        this.mTextSize = 10.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerLineChart(Context context, AttributeSet attrs, int i11) {
        super(context, attrs, i11);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(attrs, "attrs");
        this.f51444k = new LinkedHashMap();
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-13155590);
        paint.setStyle(Paint.Style.FILL);
        this.mDotPaint = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-15021057);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(8.0f);
        this.mHighlightCirclePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.FILL);
        this.mHighlightCircleFillPaint = paint3;
        this.mChartLineColor = -2631463;
        this.mChartLineWidth = 1.4f;
        this.mTextColor = -5789268;
        this.mTextSize = 10.0f;
    }
}
