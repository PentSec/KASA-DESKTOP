package com.tplink.iot.devices.ths.view.chart;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.firebase.messaging.Constants;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.video.analytics.model.VideoAnalyticsState;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.v;

/* JADX INFO: compiled from: TempHumidityBaseBarChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001+B'\b\u0007\u0012\u0006\u0010H\u001a\u00020G\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I\u0012\b\b\u0002\u0010K\u001a\u00020\u0006¢\u0006\u0004\bL\u0010MJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J(\u0010\u0011\u001a\u00020\u00022\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002JI\u0010\u0016\u001a\u00020\b2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0019\u001a\u00020\f2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0002J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0006H\u0002J\b\u0010\u001e\u001a\u00020\bH\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\fH\u0002J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\fH\u0002J\b\u0010\"\u001a\u00020\bH\u0014J\u0089\u0001\u0010)\u001a\u00020\b2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b)\u0010*R\"\u00101\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00108\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010@\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00103\u001a\u0004\b>\u00105\"\u0004\b?\u00107R)\u0010F\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0B0A8\u0006¢\u0006\f\n\u0004\b!\u0010C\u001a\u0004\bD\u0010E¨\u0006N"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart;", "Lcom/github/mikephil/charting/charts/BarChart;", "Lcom/github/mikephil/charting/data/BarDataSet;", "dataSet", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "dependency", "", "lineColor", "Lpf0/j;", "i", "h", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "dataList", "", Constants.ScionAnalytics.PARAM_LABEL, "c", "highestList", "lowestList", "", "isCelsius", "g", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;)V", "list", "f", "", "getSundayIndexList", "()[Ljava/lang/Integer;", "getXAxisLabelCount", "j", "value", "d", "e", VideoAnalyticsState.STATE_INIT, "highestExceptionList", "lowestExceptionList", "", "timeInMillis", "Ljava/util/TimeZone;", "timeZone", "setTempOrHumidityData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/util/TimeZone;Ljava/lang/Boolean;)V", "a", "J", "getLocalTimeInMillis", "()J", "setLocalTimeInMillis", "(J)V", "localTimeInMillis", "b", "I", "getDataSize", "()I", "setDataSize", "(I)V", "dataSize", "Ljava/util/TimeZone;", AbstractSmartDevice.getTimeZone, "()Ljava/util/TimeZone;", AbstractSmartDevice.setTimeZone, "(Ljava/util/TimeZone;)V", "getMonthLabelCount", "setMonthLabelCount", "monthLabelCount", "Ljava/util/HashMap;", "", "Ljava/util/HashMap;", "getExceptionListMap", "()Ljava/util/HashMap;", "exceptionListMap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityBaseBarChart extends BarChart {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f41407i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long localTimeInMillis;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int dataSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TimeZone timeZone;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int monthLabelCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, List<Float>> exceptionListMap;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f41413f;

    /* JADX INFO: compiled from: TempHumidityBaseBarChart.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ValueFormatter {
        b() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            return TempHumidityBaseBarChart.this.getDataSize() == 12 ? TempHumidityBaseBarChart.this.e(value) : TempHumidityBaseBarChart.this.d(value);
        }
    }

    static {
        f41407i = m.i() ? -16724812 : -13391105;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBaseBarChart(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final BarDataSet c(ArrayList<Float> dataList, String label) {
        int size = dataList.size();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            Float f11 = dataList.get(i11);
            kotlin.jvm.internal.j.g(f11, "dataList[i]");
            arrayList.add(new BarEntry(i11, f11.floatValue()));
        }
        return new BarDataSet(arrayList, label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(float value) {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis);
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (((long) ((((int) value) - 30) * 24 * 3600)) * 1000));
        return String.valueOf(calendar.get(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e(float value) {
        int i11 = (((Calendar.getInstance(this.timeZone).get(2) + 1) + ((int) value)) - 11) % 12;
        if (i11 <= 0) {
            i11 += 12;
        }
        return String.valueOf(i11);
    }

    private final float f(ArrayList<Float> list) {
        float fFloatValue = 1000.0f;
        for (Float num : list) {
            if (Math.abs(num.floatValue() - NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) > 0.001f) {
                kotlin.jvm.internal.j.g(num, "num");
                if (num.floatValue() < fFloatValue) {
                    fFloatValue = num.floatValue();
                }
            }
        }
        return fFloatValue;
    }

    private final void g(ArrayList<Float> highestList, ArrayList<Float> lowestList, Boolean isCelsius) {
        if (isCelsius == null) {
            float f11 = f(lowestList);
            Float f12 = (Float) Collections.max(highestList);
            YAxis axisLeft = getAxisLeft();
            float fFloor = 0.0f;
            if (!(f11 == 0.0f)) {
                float f13 = 10;
                fFloor = ((int) (f11 * f13)) % 100 == 0 ? f11 - 10.0f : f13 * ((float) Math.floor(f11 / 10.0f));
            }
            axisLeft.setAxisMinimum(fFloor);
            float fFloatValue = 100.0f;
            if (!kotlin.jvm.internal.j.b(f12, 100.0f)) {
                float f14 = 10;
                fFloatValue = ((int) (f12.floatValue() * f14)) % 100 == 0 ? f12.floatValue() + 10.0f : ((float) Math.ceil(f12.floatValue() / 10.0f)) * f14;
            }
            axisLeft.setAxisMaximum(fFloatValue);
        } else if (kotlin.jvm.internal.j.c(isCelsius, Boolean.TRUE)) {
            float f15 = f(lowestList);
            Float f16 = (Float) Collections.max(highestList);
            YAxis axisLeft2 = getAxisLeft();
            float f17 = 10;
            axisLeft2.setAxisMinimum(((int) (f15 * f17)) % 100 == 0 ? f15 - 10.0f : ((float) Math.floor(f15 / 10.0f)) * f17);
            axisLeft2.setAxisMaximum(((int) (f16.floatValue() * f17)) % 100 == 0 ? f16.floatValue() + 10.0f : ((float) Math.ceil(r7 / 10.0f)) * f17);
        } else if (kotlin.jvm.internal.j.c(isCelsius, Boolean.FALSE)) {
            float fB = rr.a.b(f(lowestList));
            Object objMax = Collections.max(highestList);
            kotlin.jvm.internal.j.g(objMax, "max(highestList)");
            float fB2 = rr.a.b(((Number) objMax).floatValue());
            YAxis axisLeft3 = getAxisLeft();
            float fA = rr.a.a(fB);
            float fA2 = rr.a.a(fB2);
            float f18 = 10;
            axisLeft3.setAxisMinimum(((int) (fA * f18)) % 100 == 0 ? fA - 10.0f : ((float) Math.floor(fA / 10.0f)) * f18);
            axisLeft3.setAxisMaximum(((int) (fA2 * f18)) % 100 == 0 ? fA2 + 10.0f : ((float) Math.ceil(fA2 / 10.0f)) * f18);
        }
        XAxis xAxis = this.mXAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setAxisMinimum(-0.5f);
        xAxis.setAxisMaximum(this.dataSize - 0.5f);
        xAxis.setLabelCount(getXAxisLabelCount(), true);
    }

    private final Integer[] getSundayIndexList() {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis + 86400000);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 30; -1 < i11; i11--) {
            calendar.setTimeInMillis(calendar.getTimeInMillis() - 86400000);
            if (calendar.get(7) == 1) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        this.monthLabelCount = arrayList.size();
        v.v(arrayList);
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }

    private final int getXAxisLabelCount() {
        if (this.dataSize == 12) {
            return 12;
        }
        return this.monthLabelCount;
    }

    private final void h() {
        getAxisLeft().setDrawAxisLine(false);
        getAxisLeft().enableGridDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
        getXAxis().enableGridDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
    }

    private final void i(BarDataSet barDataSet, YAxis.AxisDependency axisDependency, int i11) {
        barDataSet.setDrawValues(false);
        barDataSet.setColor(i11);
        barDataSet.setHighLightColor(ContextCompat.getColor(getContext(), R.color.common_gray_black_color_transparent_8));
        barDataSet.setAxisDependency(axisDependency);
    }

    private final void j() {
        this.mXAxis.setValueFormatter(new b());
    }

    public final int getDataSize() {
        return this.dataSize;
    }

    public final HashMap<String, List<Float>> getExceptionListMap() {
        return this.exceptionListMap;
    }

    public final long getLocalTimeInMillis() {
        return this.localTimeInMillis;
    }

    public final int getMonthLabelCount() {
        return this.monthLabelCount;
    }

    public final TimeZone getTimeZone() {
        return this.timeZone;
    }

    @Override // com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    protected void init() {
        super.init();
        setDescription(null);
        this.mLegend = null;
        getAxisRight().setEnabled(false);
        getAxisLeft().setDrawAxisLine(false);
        getAxisLeft().setLabelCount(3, true);
        Matrix matrixTouch = this.mViewPortHandler.getMatrixTouch();
        kotlin.jvm.internal.j.g(matrixTouch, "mViewPortHandler.matrixTouch");
        setOnTouchListener((ChartTouchListener) new h(this, matrixTouch, 3.0f));
        setHighlighter(new e(this));
    }

    public final void setDataSize(int i11) {
        this.dataSize = i11;
    }

    public final void setLocalTimeInMillis(long j11) {
        this.localTimeInMillis = j11;
    }

    public final void setMonthLabelCount(int i11) {
        this.monthLabelCount = i11;
    }

    public final void setTempOrHumidityData(ArrayList<Float> highestList, ArrayList<Float> lowestList, ArrayList<Float> highestExceptionList, ArrayList<Float> lowestExceptionList, long timeInMillis, TimeZone timeZone, Boolean isCelsius) {
        kotlin.jvm.internal.j.h(highestList, "highestList");
        kotlin.jvm.internal.j.h(lowestList, "lowestList");
        kotlin.jvm.internal.j.h(highestExceptionList, "highestExceptionList");
        kotlin.jvm.internal.j.h(lowestExceptionList, "lowestExceptionList");
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.localTimeInMillis = timeInMillis;
        this.dataSize = highestList.size();
        this.timeZone = timeZone;
        ViewPortHandler viewPortHandler = getViewPortHandler();
        kotlin.jvm.internal.j.g(viewPortHandler, "viewPortHandler");
        XAxis xAxis = getXAxis();
        kotlin.jvm.internal.j.g(xAxis, "xAxis");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        kotlin.jvm.internal.j.g(mLeftAxisTransformer, "mLeftAxisTransformer");
        g gVar = new g(viewPortHandler, xAxis, mLeftAxisTransformer);
        if (this.dataSize == 31) {
            gVar.a(kotlin.collections.m.L(getSundayIndexList()));
        }
        setXAxisRenderer(gVar);
        BarDataSet barDataSetC = c(highestList, isCelsius == null ? "highestHumidity" : "highestTemperature");
        BarDataSet barDataSetC2 = c(lowestList, isCelsius == null ? "lowestHumidity" : "lowestTemperature");
        HashMap<String, List<Float>> map = this.exceptionListMap;
        String label = barDataSetC.getLabel();
        kotlin.jvm.internal.j.g(label, "highestSet.label");
        map.put(label, highestExceptionList);
        HashMap<String, List<Float>> map2 = this.exceptionListMap;
        String label2 = barDataSetC2.getLabel();
        kotlin.jvm.internal.j.g(label2, "lowestSet.label");
        map2.put(label2, lowestExceptionList);
        g(highestList, lowestList, isCelsius);
        setData(new BarData(barDataSetC, barDataSetC2));
        j();
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        i(barDataSetC, axisDependency, isCelsius == null ? f41407i : -21988);
        i(barDataSetC2, axisDependency, 0);
        setDrawBorders(false);
        setScaleEnabled(false);
        setDoubleTapToZoomEnabled(false);
        highlightValue((Highlight) null, true);
        h();
        notifyDataSetChanged();
        invalidate();
    }

    public final void setTimeZone(TimeZone timeZone) {
        kotlin.jvm.internal.j.h(timeZone, "<set-?>");
        this.timeZone = timeZone;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBaseBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityBaseBarChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f41413f = new LinkedHashMap();
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        this.timeZone = timeZone;
        HashMap<String, List<Float>> map = new HashMap<>();
        this.exceptionListMap = map;
        ChartAnimator animator = getAnimator();
        kotlin.jvm.internal.j.g(animator, "animator");
        ViewPortHandler viewPortHandler = getViewPortHandler();
        kotlin.jvm.internal.j.g(viewPortHandler, "viewPortHandler");
        setRenderer(new f(this, animator, viewPortHandler, map));
    }

    public /* synthetic */ TempHumidityBaseBarChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
