package com.tplink.iot.view.iotplug.energymonitor.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.y;
import com.tplinkra.video.analytics.model.VideoAnalyticsState;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PowerLineChartV2.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001!B'\b\u0007\u0012\u0006\u0010K\u001a\u00020J\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L\u0012\b\b\u0002\u0010N\u001a\u00020\u0014¢\u0006\u0004\bO\u0010PJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0014J\u000e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J,\u0010\u001b\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0014J\u0012\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u000e\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0014R\u001b\u0010%\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u001e\u00103\u001a\n 0*\u0004\u0018\u00010/0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00107R\u0014\u0010:\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010<\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00107R\u0014\u0010>\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00060?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010'R\u001b\u0010I\u001a\u00020E8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\"\u001a\u0004\bG\u0010H¨\u0006Q"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2;", "Lcom/github/mikephil/charting/charts/LineChart;", "Lpf0/j;", "h", "", "value", "", "f", "g", VideoAnalyticsState.STATE_INIT, "Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$a;", "l", "setOnDrawHighlightLineListener", "", "isDraw", "setDrawPowerProtectionIcon", "Landroid/graphics/Canvas;", "canvas", "onDraw", "", "", "powerData", "Ljava/util/TimeZone;", "timeZone", "", "timestamp", "protectionPower", "setData", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "count", "setXAxisLabelCount", "a", "Lpf0/f;", "getLineColor", "()I", "lineColor", "b", "I", "getFillColor", "fillColor", "c", "Ljava/lang/Integer;", "xAxisLabelCount", "d", "dataSize", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "e", "Ljava/util/Calendar;", "tempCalendar", "Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$a;", "mDrawHighlightListener", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mDotPaint", "i", "mDotPaintKasaStyle", "k", "mHighlightCirclePaint", "o", "mHighlightCircleFillPaint", "", "p", "Ljava/util/List;", "weekStr", "q", "mProtectionPower", "Ljava/text/SimpleDateFormat;", "r", "getDaySdfm", "()Ljava/text/SimpleDateFormat;", "daySdfm", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerLineChartV2 extends LineChart {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f lineColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int fillColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Integer xAxisLabelCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int dataSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Calendar tempCalendar;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a mDrawHighlightListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Paint mDotPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint mDotPaintKasaStyle;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightCirclePaint;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightCircleFillPaint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<String> weekStr;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mProtectionPower;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f daySdfm;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f51472s;

    /* JADX INFO: compiled from: PowerLineChartV2.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$a;", "", "", "drawX", "", "inContentRect", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(float f11, boolean z11);
    }

    /* JADX INFO: compiled from: PowerLineChartV2.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ValueFormatter {
        b() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            return PowerLineChartV2.this.f(value);
        }
    }

    /* JADX INFO: compiled from: PowerLineChartV2.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$d", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends ValueFormatter {
        d() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            Object objClone = PowerLineChartV2.this.tempCalendar.clone();
            j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
            Calendar calendar = (Calendar) objClone;
            calendar.setTimeInMillis(calendar.getTimeInMillis() + (((long) (((int) value) - 167)) * 3600 * ((long) 1000)));
            if (calendar.get(11) == 0) {
                return (String) PowerLineChartV2.this.weekStr.get(calendar.get(7) - 1);
            }
            String str = PowerLineChartV2.this.getDaySdfm().format(calendar.getTime());
            j.g(str, "daySdfm.format(calendar.time)");
            return str;
        }
    }

    /* JADX INFO: compiled from: PowerLineChartV2.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$e", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends ValueFormatter {
        e() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            return PowerLineChartV2.this.g(value);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PowerLineChartV2(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f(float value) {
        int i11 = (int) value;
        if (i11 == this.dataSize - 1) {
            String string = getContext().getString(R.string.common_now);
            j.g(string, "context.getString(R.string.common_now)");
            return string;
        }
        Object objClone = this.tempCalendar.clone();
        j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        calendar.add(12, (i11 - 287) * 5);
        String str = getDaySdfm().format(calendar.getTime());
        j.g(str, "{\n                val ca…endar.time)\n            }");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String g(float value) {
        Object objClone = this.tempCalendar.clone();
        j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        int i11 = this.tempCalendar.get(7);
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (((long) (((int) value) - 167)) * 3600 * ((long) 1000)));
        int i12 = calendar.get(7);
        if (i12 != i11 || value <= 100.0f) {
            return this.weekStr.get(i12 - 1);
        }
        String string = getContext().getString(R.string.today);
        j.g(string, "context.getString(R.string.today)");
        return string;
    }

    private final void h() {
        d dVar = new d();
        e eVar = new e();
        getXAxis().setValueFormatter(eVar);
        setOnChartGestureListener(new c(eVar, dVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(ev2);
    }

    public final SimpleDateFormat getDaySdfm() {
        return (SimpleDateFormat) this.daySdfm.getValue();
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final int getLineColor() {
        return ((Number) this.lineColor.getValue()).intValue();
    }

    @Override // com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    protected void init() {
        super.init();
        setDescription(null);
        this.mLegend = null;
        getAxisRight().setEnabled(false);
        setDragEnabled(true);
        XAxis xAxis = getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.enableGridDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
        xAxis.setTextSize(12.0f);
        xAxis.setAvoidFirstLastClipping(true);
        setExtraBottomOffset(5.0f);
        getXAxis().setAvoidFirstLastClipping(true);
        setHighlighter(new g(this));
        ChartAnimator animator = getAnimator();
        j.g(animator, "animator");
        ViewPortHandler viewPortHandler = getViewPortHandler();
        j.g(viewPortHandler, "viewPortHandler");
        setRenderer(new PowerLineChartRendererV2(this, animator, viewPortHandler));
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        j.g(mViewPortHandler, "mViewPortHandler");
        YAxis mAxisLeft = this.mAxisLeft;
        j.g(mAxisLeft, "mAxisLeft");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        j.g(mLeftAxisTransformer, "mLeftAxisTransformer");
        this.mAxisRendererLeft = new h(mViewPortHandler, mAxisLeft, mLeftAxisTransformer);
        ViewPortHandler viewPortHandler2 = getViewPortHandler();
        j.g(viewPortHandler2, "viewPortHandler");
        XAxis xAxis2 = getXAxis();
        j.g(xAxis2, "xAxis");
        Transformer mLeftAxisTransformer2 = this.mLeftAxisTransformer;
        j.g(mLeftAxisTransformer2, "mLeftAxisTransformer");
        setXAxisRenderer(new com.tplink.iot.view.iotplug.energymonitor.chart.c(viewPortHandler2, xAxis2, mLeftAxisTransformer2));
        getAxisLeft().enableGridDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
        getAxisLeft().setDrawAxisLine(false);
        getAxisLeft().setTextSize(12.0f);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onDraw(Canvas canvas) {
        Highlight highlight;
        j.h(canvas, "canvas");
        super.onDraw(canvas);
        Highlight[] highlighted = getHighlighted();
        if (highlighted != null) {
            if (!(!(highlighted.length == 0))) {
                highlighted = null;
            }
            if (highlighted == null || (highlight = highlighted[0]) == null) {
                return;
            }
            boolean z11 = highlight.getDrawX() <= getContentRect().right + 0.5f && highlight.getDrawX() >= getContentRect().left - 0.5f;
            a aVar = this.mDrawHighlightListener;
            if (aVar != null) {
                aVar.a(highlight.getDrawX(), z11);
            }
            if (z11) {
                if (m.i()) {
                    canvas.drawCircle(highlight.getDrawX(), getContentRect().top, 12.0f, this.mDotPaintKasaStyle);
                } else {
                    canvas.drawCircle(highlight.getDrawX(), getContentRect().top, 12.0f, this.mDotPaint);
                }
            }
        }
    }

    public final void setData(List<Integer> powerData, TimeZone timeZone, long j11, int i11) {
        j.h(powerData, "powerData");
        j.h(timeZone, "timeZone");
        if (this.weekStr.isEmpty()) {
            List<String> list = this.weekStr;
            String string = getContext().getString(R.string.week_sun);
            j.g(string, "context.getString(R.string.week_sun)");
            list.add(string);
            String string2 = getContext().getString(R.string.week_mon);
            j.g(string2, "context.getString(R.string.week_mon)");
            list.add(string2);
            String string3 = getContext().getString(R.string.week_tue);
            j.g(string3, "context.getString(R.string.week_tue)");
            list.add(string3);
            String string4 = getContext().getString(R.string.week_wed);
            j.g(string4, "context.getString(R.string.week_wed)");
            list.add(string4);
            String string5 = getContext().getString(R.string.week_thu);
            j.g(string5, "context.getString(R.string.week_thu)");
            list.add(string5);
            String string6 = getContext().getString(R.string.week_fri);
            j.g(string6, "context.getString(R.string.week_fri)");
            list.add(string6);
            String string7 = getContext().getString(R.string.week_sat);
            j.g(string7, "context.getString(R.string.week_sat)");
            list.add(string7);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11 * ((long) 1000));
        this.tempCalendar = calendar;
        getDaySdfm().setTimeZone(timeZone);
        ArrayList arrayList = new ArrayList();
        int size = powerData.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new Entry(i12, powerData.get(i12).intValue()));
        }
        this.dataSize = powerData.size();
        LineDataSet lineDataSet = new LineDataSet(arrayList, "power");
        lineDataSet.setMode(LineDataSet.Mode.LINEAR);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawHorizontalHighlightIndicator(false);
        lineDataSet.setDrawFilled(false);
        lineDataSet.setAxisDependency(YAxis.AxisDependency.LEFT);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setColor(getLineColor());
        lineDataSet.setFillColor(lineDataSet.getFillColor());
        setData(new LineData(lineDataSet));
        if (powerData.size() == 168) {
            XAxis xAxis = this.mXAxis;
            Integer num = this.xAxisLabelCount;
            xAxis.setLabelCount(num != null ? num.intValue() : 7, true);
            h();
        } else {
            XAxis xAxis2 = this.mXAxis;
            Integer num2 = this.xAxisLabelCount;
            xAxis2.setLabelCount(num2 != null ? num2.intValue() : 5, true);
            getXAxis().setValueFormatter(new b());
        }
        this.mProtectionPower = i11;
        DataRenderer dataRenderer = this.mRenderer;
        j.f(dataRenderer, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartRendererV2");
        ((PowerLineChartRendererV2) dataRenderer).k(i11);
        Integer num3 = (Integer) CollectionsKt___CollectionsKt.X(powerData);
        if (1 <= i11 && i11 <= (num3 != null ? num3.intValue() : -1)) {
            YAxisRenderer yAxisRenderer = this.mAxisRendererLeft;
            j.f(yAxisRenderer, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartYAxisRendererV2");
            ((h) yAxisRenderer).a(Integer.valueOf(i11));
        } else {
            YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
            j.f(yAxisRenderer2, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartYAxisRendererV2");
            ((h) yAxisRenderer2).a(null);
        }
        YAxis axisLeft = getAxisLeft();
        axisLeft.setLabelCount(4, true);
        axisLeft.setAxisMinimum(0.0f);
        axisLeft.setAxisMaximum(((r6 / 3) * 3) + 3.0f);
        if (powerData.size() == 168) {
            setVisibleXRangeMinimum(24.0f);
        } else {
            setVisibleXRangeMinimum(12.0f);
        }
        setDoubleTapToZoomEnabled(false);
        setScaleYEnabled(false);
        notifyDataSetChanged();
        invalidate();
    }

    public final void setDrawPowerProtectionIcon(boolean z11) {
        DataRenderer renderer = getRenderer();
        j.f(renderer, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartRendererV2");
        ((PowerLineChartRendererV2) renderer).j(z11);
        invalidate();
    }

    public final void setOnDrawHighlightLineListener(a l11) {
        j.h(l11, "l");
        this.mDrawHighlightListener = l11;
    }

    public final void setXAxisLabelCount(int i11) {
        this.xAxisLabelCount = Integer.valueOf(i11);
        this.mXAxis.setLabelCount(i11, true);
        notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PowerLineChartV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerLineChartV2(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f51472s = new LinkedHashMap();
        this.lineColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2$lineColor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(context, R.color.common_iot_main_blue));
            }
        });
        this.fillColor = -434451457;
        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(0);
        this.tempCalendar = calendar;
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
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(-15021057);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(8.0f);
        this.mHighlightCirclePaint = paint3;
        Paint paint4 = new Paint();
        paint4.setFlags(1);
        paint4.setColor(-1);
        paint4.setStyle(Paint.Style.FILL);
        this.mHighlightCircleFillPaint = paint4;
        this.weekStr = new ArrayList();
        this.daySdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2$daySdfm$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                return y.u(context) ? new SimpleDateFormat("HH:mm") : new SimpleDateFormat("hh:mm a");
            }
        });
    }

    /* JADX INFO: compiled from: PowerLineChartV2.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J,\u0010\u0011\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\"\u0010\u0014\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\"\u0010\u0017\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¨\u0006\u0018"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$c", "Lcom/github/mikephil/charting/listener/OnChartGestureListener;", "Landroid/view/MotionEvent;", "me", "Lcom/github/mikephil/charting/listener/ChartTouchListener$ChartGesture;", "lastPerformedGesture", "Lpf0/j;", "onChartGestureStart", "onChartGestureEnd", "onChartLongPressed", "onChartDoubleTapped", "onChartSingleTapped", "me1", "me2", "", "velocityX", "velocityY", "onChartFling", "scaleX", "scaleY", "onChartScale", "dX", "dY", "onChartTranslate", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements OnChartGestureListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f51475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f51476c;

        c(e eVar, d dVar) {
            this.f51475b = eVar;
            this.f51476c = dVar;
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartScale(MotionEvent motionEvent, float f11, float f12) {
            if (PowerLineChartV2.this.getScaleX() < 1.3f) {
                if (j.c(PowerLineChartV2.this.getXAxis().getValueFormatter(), this.f51475b)) {
                    return;
                }
                PowerLineChartV2.this.getXAxis().setValueFormatter(this.f51475b);
                XAxis xAxis = PowerLineChartV2.this.getXAxis();
                Integer num = PowerLineChartV2.this.xAxisLabelCount;
                xAxis.setLabelCount(num != null ? num.intValue() : 7, true);
                PowerLineChartV2.this.notifyDataSetChanged();
                return;
            }
            if (j.c(PowerLineChartV2.this.getXAxis().getValueFormatter(), this.f51476c)) {
                return;
            }
            PowerLineChartV2.this.getXAxis().setValueFormatter(this.f51476c);
            XAxis xAxis2 = PowerLineChartV2.this.getXAxis();
            Integer num2 = PowerLineChartV2.this.xAxisLabelCount;
            xAxis2.setLabelCount(num2 != null ? num2.intValue() : 5, true);
            PowerLineChartV2.this.notifyDataSetChanged();
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartDoubleTapped(MotionEvent motionEvent) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartGestureEnd(MotionEvent motionEvent, ChartTouchListener.ChartGesture chartGesture) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartGestureStart(MotionEvent motionEvent, ChartTouchListener.ChartGesture chartGesture) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartTranslate(MotionEvent motionEvent, float f11, float f12) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        }
    }

    public /* synthetic */ PowerLineChartV2(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
