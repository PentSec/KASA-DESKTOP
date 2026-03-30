package com.tplink.iot.view.iotplug.energymonitor.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.y;
import com.tplinkra.video.analytics.model.VideoAnalyticsState;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Formatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: EnergyBarChart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\u000b¢\u0006\u0004\b9\u0010:J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\bH\u0014J$\u0010\u0011\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\u001a\u0010\u0017\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0015J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000bR\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u001e\u00100\u001a\n .*\u0004\u0018\u00010-0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010/R\u0016\u00103\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u0006;"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/EnergyBarChart;", "Lcom/github/mikephil/charting/charts/BarChart;", "", "value", "", "e", "d", "f", "Lpf0/j;", VideoAnalyticsState.STATE_INIT, "", "", "energyDataList", "Ljava/util/TimeZone;", "timeZone", "", "timestamp", "g", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Lkotlin/Function1;", "action", "setOnDrawHighlightLineListener", "count", "setXAxisLabelCount", "Ljava/text/SimpleDateFormat;", "a", "Lpf0/f;", "getDayShortSdfm", "()Ljava/text/SimpleDateFormat;", "dayShortSdfm", "b", "Lyf0/l;", "mOnDrawHighlightLineListener", "c", "Ljava/lang/Integer;", "xAxisLabelCount", "Lcom/github/mikephil/charting/highlight/Highlight;", "Lcom/github/mikephil/charting/highlight/Highlight;", "mHighlight", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mDotPaint", "mDotPaintKasaStyle", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "Ljava/util/Calendar;", "mCalendar", "i", "J", "mStartTimestamp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyBarChart extends BarChart {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f dayShortSdfm;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l<? super Float, j> mOnDrawHighlightLineListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Integer xAxisLabelCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Highlight mHighlight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Paint mDotPaint;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Paint mDotPaintKasaStyle;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Calendar mCalendar;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long mStartTimestamp;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f51432k;

    /* JADX INFO: compiled from: EnergyBarChart.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/chart/EnergyBarChart$a", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<Integer> f51433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EnergyBarChart f51434b;

        a(List<Integer> list, EnergyBarChart energyBarChart) {
            this.f51433a = list;
            this.f51434b = energyBarChart;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            int size = this.f51433a.size();
            return size != 12 ? size != 24 ? this.f51434b.e(value) : this.f51434b.d(value) : this.f51434b.f(value);
        }
    }

    /* JADX INFO: compiled from: EnergyBarChart.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/chart/EnergyBarChart$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ValueFormatter {
        b() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            if (value == 0.0f) {
                p pVar = p.f81172a;
                String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{0}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                return str;
            }
            p pVar2 = p.f81172a;
            String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(value)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            return StringsKt__StringsKt.G0(str2, '0');
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyBarChart(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(float value) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        int i11 = (int) value;
        if (i11 != 0) {
            calendar.setTimeInMillis(calendar.getTimeInMillis() + (((long) ((i11 + 1) * 3600)) * 1000));
            String str = getDayShortSdfm().format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "dayShortSdfm.format(calendar.time)");
            return str;
        }
        if (y.u(getContext())) {
            return "00:00";
        }
        String str2 = getDayShortSdfm().format(calendar.getTime());
        kotlin.jvm.internal.j.g(str2, "dayShortSdfm.format(calendar.time)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e(float value) {
        this.mCalendar.setTimeInMillis(this.mStartTimestamp * ((long) 1000));
        this.mCalendar.add(5, (int) value);
        String str = new SimpleDateFormat("MM/dd").format(this.mCalendar.getTime());
        kotlin.jvm.internal.j.g(str, "SimpleDateFormat(\"MM/dd\").format(mCalendar.time)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f(float value) {
        Formatter formatter = new Formatter().format(TimeModel.NUMBER_FORMAT, Integer.valueOf(((int) value) + 1));
        String string = formatter.toString();
        kotlin.jvm.internal.j.g(string, "fmt.toString()");
        formatter.close();
        return string;
    }

    private final SimpleDateFormat getDayShortSdfm() {
        return (SimpleDateFormat) this.dayShortSdfm.getValue();
    }

    public final void g(List<Integer> energyDataList, TimeZone timeZone, long j11) {
        int iIntValue;
        kotlin.jvm.internal.j.h(energyDataList, "energyDataList");
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.mCalendar = Calendar.getInstance(timeZone);
        this.mStartTimestamp = j11;
        ArrayList arrayList = new ArrayList();
        int size = energyDataList.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new BarEntry(i11, energyDataList.get(i11).floatValue() / 1000.0f));
        }
        if (m.i()) {
            BarDataSet barDataSet = new BarDataSet(arrayList, "energy");
            barDataSet.setGradientColor(-16724812, -16724812);
            barDataSet.setHighLightColor(-26051);
            barDataSet.setHighLightAlpha(255);
            barDataSet.setDrawValues(false);
            j jVar = j.f86523a;
            setData(new BarData(barDataSet));
        } else {
            BarDataSet barDataSet2 = new BarDataSet(arrayList, "energy");
            barDataSet2.setGradientColor(-10691841, -13391105);
            barDataSet2.setHighLightColor(-13155590);
            barDataSet2.setDrawValues(false);
            j jVar2 = j.f86523a;
            setData(new BarData(barDataSet2));
        }
        XAxis xAxis = this.mXAxis;
        if (energyDataList.size() == 12) {
            iIntValue = 4;
        } else {
            Integer num = this.xAxisLabelCount;
            iIntValue = num != null ? num.intValue() : 5;
        }
        xAxis.setLabelCount(iIntValue, true);
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        kotlin.jvm.internal.j.f(xAxisRenderer, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.chart.EnergyBarChartXAxisRenderer");
        ((c) xAxisRenderer).a(energyDataList.size());
        this.mXAxis.setValueFormatter(new a(energyDataList, this));
        Integer num2 = (Integer) CollectionsKt___CollectionsKt.X(energyDataList);
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        YAxis axisLeft = getAxisLeft();
        axisLeft.setLabelCount(4, true);
        axisLeft.setAxisMinimum(0.0f);
        axisLeft.setAxisMaximum(((iIntValue2 / 3) * 0.003f) + 0.003f);
        axisLeft.setValueFormatter(new b());
        setScaleEnabled(false);
        setDoubleTapToZoomEnabled(false);
        notifyDataSetChanged();
        invalidate();
    }

    @Override // com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    protected void init() {
        super.init();
        setDescription(null);
        this.mLegend = null;
        setDragEnabled(true);
        XAxis xAxis = getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setAvoidFirstLastClipping(true);
        xAxis.setTextSize(12.0f);
        setExtraBottomOffset(5.0f);
        ViewPortHandler viewPortHandler = getViewPortHandler();
        kotlin.jvm.internal.j.g(viewPortHandler, "viewPortHandler");
        XAxis xAxis2 = getXAxis();
        kotlin.jvm.internal.j.g(xAxis2, "xAxis");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        kotlin.jvm.internal.j.g(mLeftAxisTransformer, "mLeftAxisTransformer");
        setXAxisRenderer(new c(viewPortHandler, xAxis2, mLeftAxisTransformer));
        ChartAnimator animator = getAnimator();
        kotlin.jvm.internal.j.g(animator, "animator");
        ViewPortHandler viewPortHandler2 = getViewPortHandler();
        kotlin.jvm.internal.j.g(viewPortHandler2, "viewPortHandler");
        setRenderer(new com.tplink.iot.view.iotplug.energymonitor.chart.b(this, animator, viewPortHandler2));
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        kotlin.jvm.internal.j.g(mViewPortHandler, "mViewPortHandler");
        YAxis mAxisLeft = this.mAxisLeft;
        kotlin.jvm.internal.j.g(mAxisLeft, "mAxisLeft");
        Transformer mLeftAxisTransformer2 = this.mLeftAxisTransformer;
        kotlin.jvm.internal.j.g(mLeftAxisTransformer2, "mLeftAxisTransformer");
        this.mAxisRendererLeft = new d(mViewPortHandler, mAxisLeft, mLeftAxisTransformer2);
        ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
        kotlin.jvm.internal.j.g(mViewPortHandler2, "mViewPortHandler");
        YAxis mAxisRight = this.mAxisRight;
        kotlin.jvm.internal.j.g(mAxisRight, "mAxisRight");
        Transformer mRightAxisTransformer = this.mRightAxisTransformer;
        kotlin.jvm.internal.j.g(mRightAxisTransformer, "mRightAxisTransformer");
        this.mAxisRendererRight = new d(mViewPortHandler2, mAxisRight, mRightAxisTransformer);
        YAxis axisLeft = getAxisLeft();
        axisLeft.setTextSize(12.0f);
        axisLeft.enableGridDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
        axisLeft.enableAxisLineDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawLabels(false);
        axisRight.setDrawGridLines(false);
        axisRight.enableAxisLineDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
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
            if (m.i()) {
                canvas.drawCircle(highlight.getDrawX(), getContentRect().top, 12.0f, this.mDotPaintKasaStyle);
            } else {
                canvas.drawCircle(highlight.getDrawX(), getContentRect().top, 12.0f, this.mDotPaint);
            }
            l<? super Float, j> lVar = this.mOnDrawHighlightLineListener;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(highlight.getDrawX()));
            }
        }
    }

    public final void setOnDrawHighlightLineListener(l<? super Float, j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        this.mOnDrawHighlightLineListener = action;
    }

    public final void setXAxisLabelCount(int i11) {
        this.xAxisLabelCount = Integer.valueOf(i11);
        this.mXAxis.setLabelCount(i11, true);
        notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnergyBarChart(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f51432k = new LinkedHashMap();
        this.dayShortSdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.chart.EnergyBarChart$dayShortSdfm$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                SimpleDateFormat simpleDateFormat = y.u(context) ? new SimpleDateFormat("kk:mm") : new SimpleDateFormat("hh:mm a");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
                return simpleDateFormat;
            }
        });
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-13155590);
        paint.setStyle(Paint.Style.FILL);
        this.mDotPaint = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-26051);
        paint2.setStyle(Paint.Style.FILL);
        this.mDotPaintKasaStyle = paint2;
        this.mCalendar = Calendar.getInstance();
    }

    public /* synthetic */ EnergyBarChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
