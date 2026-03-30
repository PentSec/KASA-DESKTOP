package com.tplink.iot.devices.trv.view.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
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
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.devices.trv.view.chart.TemperatureRecordChart;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.p;
import pf0.j;
import ur.c;
import yf0.l;

/* JADX INFO: compiled from: TemperatureRecordChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010I\u001a\u00020H\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J\u0012\b\b\u0002\u0010L\u001a\u00020\u000e¢\u0006\u0004\bM\u0010NJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\f\u0010\f\u001a\u00020\u0002*\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0014J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\u001c\u0010\u0019\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u0006\u0010\u0018\u001a\u00020\u0017J\u001a\u0010\u001c\u001a\u00020\u00022\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dR\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R\u0014\u0010*\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010+\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010.\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0014\u00101\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010!R\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010-R\u0014\u00105\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u0010!R\u0016\u00108\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010!R\u0014\u0010<\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b;\u0010!R\u0014\u0010@\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0018\u0010B\u001a\u00020\u0005*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010AR\u0019\u0010G\u001a\n D*\u0004\u0018\u00010C0C8F¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006O"}, d2 = {"Lcom/tplink/iot/devices/trv/view/chart/TemperatureRecordChart;", "Lcom/github/mikephil/charting/charts/LineChart;", "Lpf0/j;", "e", "", "", "yValues", "h", "Lcom/github/mikephil/charting/data/LineDataSet;", "dataSet", "setupDataSetStyle", "Lcom/github/mikephil/charting/components/LimitLine;", "c", "onFinishInflate", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Lcom/github/mikephil/charting/data/BarEntry;", "values", "", "playAnim", "g", "Lkotlin/Function1;", "action", "setOnDrawHighlightLineListener", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "setTemperatureUnit", "a", "F", "mMaxHeight", "b", "Lyf0/l;", "mOnDrawHighlightLineListener", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mDotPaint", "d", "mHighlightCirclePaint", "mHighlightCircleFillPaint", "f", "I", "mZeroLineColor", "mChartLineColor", "i", "mChartLineWidth", "k", "mTextColor", "o", "mTextSize", "p", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "q", "mCelsiusZero", "r", "mFahrenheitZero", "", "getMTempUnitStr", "()Ljava/lang/String;", "mTempUnitStr", "(I)F", "dp", "Lcom/github/mikephil/charting/components/YAxis;", "kotlin.jvm.PlatformType", "getYAxis", "()Lcom/github/mikephil/charting/components/YAxis;", "yAxis", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperatureRecordChart extends LineChart {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mMaxHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l<? super Float, j> mOnDrawHighlightLineListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Paint mDotPaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightCirclePaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightCircleFillPaint;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int mZeroLineColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mChartLineColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final float mChartLineWidth;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int mTextColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final float mTextSize;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final float mCelsiusZero;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final float mFahrenheitZero;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f41700s;

    /* JADX INFO: compiled from: TemperatureRecordChart.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001c\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/devices/trv/view/chart/TemperatureRecordChart$a;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "a", "Ljava/util/Calendar;", "zeroClockTime", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Calendar zeroClockTime;

        public a() {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            this.zeroClockTime = calendar;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.zeroClockTime.getTime());
            int i11 = (int) value;
            calendar.add(12, i11 * 30);
            String str = new SimpleDateFormat(i11 == 48 ? "k:mm" : "H:mm", Locale.getDefault()).format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "SimpleDateFormat(pattern…()).format(calendar.time)");
            return str;
        }
    }

    /* JADX INFO: compiled from: TemperatureRecordChart.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/trv/view/chart/TemperatureRecordChart$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ValueFormatter {
        b() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            p pVar = p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT + TemperatureRecordChart.this.getMTempUnitStr(), Arrays.copyOf(new Object[]{Integer.valueOf((int) value)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureRecordChart(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void c(LimitLine limitLine) {
        limitLine.setXOffset(d(2));
        limitLine.setTextColor(this.mTextColor);
        limitLine.setTextSize(this.mTextSize);
        limitLine.setLineWidth(this.mChartLineWidth);
        limitLine.setLineColor(this.mChartLineColor);
    }

    private final float d(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final void e() {
        this.mLegend.setEnabled(false);
        this.mDescription.setEnabled(false);
        setDragEnabled(true);
        setScaleEnabled(false);
        setNoDataText("");
        setMinOffset(20.0f);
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
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum(48.0f);
        xAxis.setLabelCount(7, true);
        xAxis.setValueFormatter(new a());
        YAxis yAxis = getYAxis();
        yAxis.setDrawGridLines(false);
        yAxis.setDrawLabels(true);
        yAxis.setLabelCount(1, true);
        yAxis.setAxisLineColor(this.mChartLineColor);
        yAxis.setAxisLineWidth(this.mChartLineWidth);
        yAxis.setTextColor(-1);
        yAxis.setTextSize(this.mTextSize);
        yAxis.setDrawLimitLinesBehindData(true);
        yAxis.setValueFormatter(new b());
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        kotlin.jvm.internal.j.g(mViewPortHandler, "mViewPortHandler");
        YAxis yAxis2 = getYAxis();
        kotlin.jvm.internal.j.g(yAxis2, "yAxis");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        kotlin.jvm.internal.j.g(mLeftAxisTransformer, "mLeftAxisTransformer");
        this.mAxisRendererLeft = new c(mViewPortHandler, yAxis2, mLeftAxisTransformer);
        YAxis yAxis3 = this.mAxisRight;
        yAxis3.setDrawGridLines(false);
        yAxis3.setDrawLabels(false);
        yAxis3.setAxisLineColor(this.mChartLineColor);
        yAxis3.setAxisLineWidth(this.mChartLineWidth);
        ChartAnimator mAnimator = this.mAnimator;
        kotlin.jvm.internal.j.g(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
        kotlin.jvm.internal.j.g(mViewPortHandler2, "mViewPortHandler");
        this.mRenderer = new ur.b(this, mAnimator, mViewPortHandler2);
        setExtraBottomOffset(8.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(TemperatureRecordChart this$0, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return this$0.getYAxis().getAxisMinimum();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMTempUnitStr() {
        return this.mTempUnit.getUnitText();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void h(java.util.List<java.lang.Float> r7) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.trv.view.chart.TemperatureRecordChart.h(java.util.List):void");
    }

    private final void setupDataSetStyle(LineDataSet lineDataSet) {
        lineDataSet.setHighlightEnabled(true);
        lineDataSet.setLineWidth(2.4f);
        lineDataSet.setColor(-15021057);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setDrawFilled(true);
        lineDataSet.setFillFormatter(new IFillFormatter() { // from class: ur.a
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                return TemperatureRecordChart.f(this.f90956a, iLineDataSet, lineDataProvider);
            }
        });
        lineDataSet.setFillDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{2098908159, 1756159}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(List<? extends BarEntry> values, boolean z11) {
        kotlin.jvm.internal.j.h(values, "values");
        List<? extends BarEntry> list = values;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((BarEntry) it.next()).getY()));
        }
        h(arrayList);
        T t11 = this.mData;
        if (t11 == 0 || ((LineData) t11).getDataSetCount() <= 0) {
            LineDataSet lineDataSet = new LineDataSet(values, "Temperature");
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
            if (highlighted == null || (highlight = highlighted[0]) == null || highlight.getDrawX() > getContentRect().right || highlight.getDrawX() < getContentRect().left) {
                return;
            }
            canvas.drawCircle(highlight.getDrawX(), getContentRect().top, 12.0f, this.mDotPaint);
            canvas.drawCircle(highlight.getDrawX(), getContentRect().bottom - 10.0f, 12.0f, this.mHighlightCircleFillPaint);
            canvas.drawCircle(highlight.getDrawX(), getContentRect().bottom - 10.0f, 16.0f, this.mHighlightCirclePaint);
            l<? super Float, j> lVar = this.mOnDrawHighlightLineListener;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(highlight.getDrawX()));
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        e();
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(getMeasuredWidth(), Math.min(getMeasuredHeight(), (int) this.mMaxHeight));
    }

    public final void setOnDrawHighlightLineListener(l<? super Float, j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        this.mOnDrawHighlightLineListener = action;
    }

    public final void setTemperatureUnit(EnumTemperatureUnit unit) {
        kotlin.jvm.internal.j.h(unit, "unit");
        this.mTempUnit = unit;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureRecordChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemperatureRecordChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f41700s = new LinkedHashMap();
        this.mMaxHeight = d(400);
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
        this.mZeroLineColor = -10167041;
        this.mChartLineColor = -1644825;
        this.mChartLineWidth = 1.4f;
        this.mTextColor = -5789268;
        this.mTextSize = 13.0f;
        this.mTempUnit = EnumTemperatureUnit.CELSIUS;
        this.mFahrenheitZero = 32.0f;
    }

    public /* synthetic */ TemperatureRecordChart(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
