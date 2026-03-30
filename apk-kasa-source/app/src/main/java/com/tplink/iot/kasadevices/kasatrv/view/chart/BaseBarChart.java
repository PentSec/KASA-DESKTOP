package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationManagerCompat;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.google.firebase.messaging.Constants;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import es.n;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BaseBarChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010=\u001a\u00020<\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010@\u001a\u00020\u000b¢\u0006\u0004\bA\u0010BJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\n\u001a\u00020\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0007j\b\u0012\u0004\u0012\u00020\u0004`\bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0014J(\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0007j\b\u0012\u0004\u0012\u00020\u0004`\b2\u0006\u0010\u0013\u001a\u00020\u000eH\u0004JI\u0010\u001a\u001a\u00020\u00022\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0007j\b\u0012\u0004\u0012\u00020\u0004`\b2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0007j\b\u0012\u0004\u0012\u00020\u0004`\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001cH\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0002H\u0004R\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010.\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00105\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00106\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u00107\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0014\u00109\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u00108R\u0014\u0010:\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010)R\u0014\u0010;\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u00108¨\u0006C"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/BaseBarChart;", "Lcom/github/mikephil/charting/charts/BarChart;", "Lpf0/j;", "i", "", "maxHeatingTime", "d", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "list", "g", "", "getXAxisLabelCount", "value", "", "e", "f", "onFinishInflate", "dataList", Constants.ScionAnalytics.PARAM_LABEL, "Lcom/github/mikephil/charting/data/BarDataSet;", "c", "highestList", "lowestList", "", "isCelsius", "h", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;)V", "", "getSundayIndexList", "()[Ljava/lang/Integer;", "j", "", "a", "J", "getLocalTimeInMillis", "()J", "setLocalTimeInMillis", "(J)V", "localTimeInMillis", "b", "I", "getDataSize", "()I", "setDataSize", "(I)V", "dataSize", "Ljava/util/TimeZone;", "Ljava/util/TimeZone;", AbstractSmartDevice.getTimeZone, "()Ljava/util/TimeZone;", AbstractSmartDevice.setTimeZone, "(Ljava/util/TimeZone;)V", "timeZone", "monthLabelCount", "mChartLineColor", "F", "mChartLineWidth", "mTextColor", "mTextSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BaseBarChart extends BarChart {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long localTimeInMillis;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int dataSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TimeZone timeZone;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int monthLabelCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mChartLineColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float mChartLineWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mTextColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final float mTextSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f43670k;

    /* JADX INFO: compiled from: BaseBarChart.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/BaseBarChart$a", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ValueFormatter {
        a() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            return BaseBarChart.this.getDataSize() == 12 ? BaseBarChart.this.f(value) : BaseBarChart.this.e(value);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseBarChart(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final float d(float maxHeatingTime) {
        int i11;
        double dCeil;
        if (maxHeatingTime <= 0.0f) {
            return 0.0f;
        }
        if (maxHeatingTime < 10.0f) {
            return (float) Math.ceil(maxHeatingTime);
        }
        if (maxHeatingTime < 100.0f) {
            i11 = 10;
            dCeil = Math.ceil(maxHeatingTime / 10);
        } else {
            i11 = 100;
            dCeil = Math.ceil(maxHeatingTime / 100);
        }
        return (float) (dCeil * ((double) i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e(float value) {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis);
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (((long) ((((int) value) - 30) * 24 * 3600)) * 1000));
        return String.valueOf(calendar.get(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f(float value) {
        int i11 = (((Calendar.getInstance(this.timeZone).get(2) + 1) + ((int) value)) - 11) % 12;
        if (i11 <= 0) {
            i11 += 12;
        }
        return String.valueOf(i11);
    }

    private final float g(ArrayList<Float> list) {
        float fFloatValue = 1000.0f;
        for (Float num : list) {
            if (Math.abs(num.floatValue() - NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) > 0.001f) {
                j.g(num, "num");
                if (num.floatValue() < fFloatValue) {
                    fFloatValue = num.floatValue();
                }
            }
        }
        return fFloatValue;
    }

    private final int getXAxisLabelCount() {
        if (this.dataSize == 12) {
            return 12;
        }
        return this.monthLabelCount;
    }

    private final void i() {
        setDescription(null);
        this.mLegend = null;
        setDragEnabled(true);
        setExtraBottomOffset(16.0f);
        setScaleEnabled(false);
        setNoDataText("");
        Matrix matrixTouch = this.mViewPortHandler.getMatrixTouch();
        j.g(matrixTouch, "mViewPortHandler.matrixTouch");
        setOnTouchListener((ChartTouchListener) new com.tplink.iot.devices.ths.view.chart.h(this, matrixTouch, 3.0f));
        setHighlighter(new fs.a(this));
        setDrawBorders(false);
        getAxisRight().setEnabled(false);
        YAxis axisLeft = getAxisLeft();
        axisLeft.setDrawAxisLine(false);
        axisLeft.setLabelCount(3, true);
        axisLeft.setGridColor(this.mChartLineColor);
        axisLeft.setGridLineWidth(this.mChartLineWidth);
        axisLeft.enableGridDashedLine(n.d(3), n.d(3), 0.0f);
        axisLeft.setTextColor(this.mTextColor);
        axisLeft.setTextSize(this.mTextSize);
        axisLeft.setDrawLimitLinesBehindData(true);
        XAxis xAxis = getXAxis();
        getXAxis().setDrawAxisLine(false);
        getXAxis().setDrawLabels(true);
        xAxis.setGridColor(this.mChartLineColor);
        xAxis.setGridLineWidth(this.mChartLineWidth);
        xAxis.enableGridDashedLine(n.d(3), n.d(3), 0.0f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextColor(this.mTextColor);
        xAxis.setTextSize(this.mTextSize);
    }

    protected final BarDataSet c(ArrayList<Float> dataList, String label) {
        j.h(dataList, "dataList");
        j.h(label, "label");
        int size = dataList.size();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            Float f11 = dataList.get(i11);
            j.g(f11, "dataList[i]");
            arrayList.add(new BarEntry(i11, f11.floatValue()));
        }
        return new BarDataSet(arrayList, label);
    }

    public final int getDataSize() {
        return this.dataSize;
    }

    public final long getLocalTimeInMillis() {
        return this.localTimeInMillis;
    }

    protected final Integer[] getSundayIndexList() {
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

    public final TimeZone getTimeZone() {
        return this.timeZone;
    }

    protected final void h(ArrayList<Float> highestList, ArrayList<Float> lowestList, Boolean isCelsius) {
        j.h(highestList, "highestList");
        j.h(lowestList, "lowestList");
        float fFloor = 0.0f;
        if (j.c(highestList, lowestList)) {
            YAxis axisLeft = getAxisLeft();
            axisLeft.setAxisMinimum(0.0f);
            axisLeft.setAxisMaximum(24.0f);
            if (highestList.size() == 12) {
                Float maxHeatingTime = (Float) Collections.max(highestList);
                j.g(maxHeatingTime, "maxHeatingTime");
                if (maxHeatingTime.floatValue() > 0.0f) {
                    getAxisLeft().mAxisMaximum = d(maxHeatingTime.floatValue());
                }
            }
        } else if (isCelsius == null) {
            float fG = g(lowestList);
            Float f11 = (Float) Collections.max(highestList);
            YAxis axisLeft2 = getAxisLeft();
            if (!(fG == 0.0f)) {
                float f12 = 10;
                fFloor = ((int) (fG * f12)) % 100 == 0 ? fG - 10.0f : f12 * ((float) Math.floor(fG / 10.0f));
            }
            axisLeft2.setAxisMinimum(fFloor);
            float fFloatValue = 100.0f;
            if (!j.b(f11, 100.0f)) {
                float f13 = 10;
                fFloatValue = ((int) (f11.floatValue() * f13)) % 100 == 0 ? f11.floatValue() + 10.0f : ((float) Math.ceil(f11.floatValue() / 10.0f)) * f13;
            }
            axisLeft2.setAxisMaximum(fFloatValue);
        } else if (j.c(isCelsius, Boolean.TRUE)) {
            float fG2 = g(lowestList);
            Float f14 = (Float) Collections.max(highestList);
            YAxis axisLeft3 = getAxisLeft();
            float f15 = 10;
            axisLeft3.setAxisMinimum(((int) (fG2 * f15)) % 100 == 0 ? fG2 - 10.0f : ((float) Math.floor(fG2 / 10.0f)) * f15);
            axisLeft3.setAxisMaximum(((int) (f14.floatValue() * f15)) % 100 == 0 ? f14.floatValue() + 10.0f : ((float) Math.ceil(r7 / 10.0f)) * f15);
        } else if (j.c(isCelsius, Boolean.FALSE)) {
            float fB = rr.a.b(g(lowestList));
            Object objMax = Collections.max(highestList);
            j.g(objMax, "max(highestList)");
            float fB2 = rr.a.b(((Number) objMax).floatValue());
            YAxis axisLeft4 = getAxisLeft();
            float fA = rr.a.a(fB);
            float fA2 = rr.a.a(fB2);
            float f16 = 10;
            axisLeft4.setAxisMinimum(((int) (fA * f16)) % 100 == 0 ? fA - 10.0f : ((float) Math.floor(fA / 10.0f)) * f16);
            axisLeft4.setAxisMaximum(((int) (fA2 * f16)) % 100 == 0 ? fA2 + 10.0f : ((float) Math.ceil(fA2 / 10.0f)) * f16);
        }
        XAxis xAxis = this.mXAxis;
        xAxis.setAxisMinimum(-0.5f);
        xAxis.setAxisMaximum(this.dataSize - 0.5f);
        xAxis.setLabelCount(getXAxisLabelCount(), true);
    }

    protected final void j() {
        this.mXAxis.setValueFormatter(new a());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        i();
    }

    public final void setDataSize(int i11) {
        this.dataSize = i11;
    }

    public final void setLocalTimeInMillis(long j11) {
        this.localTimeInMillis = j11;
    }

    public final void setTimeZone(TimeZone timeZone) {
        j.h(timeZone, "<set-?>");
        this.timeZone = timeZone;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBarChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43670k = new LinkedHashMap();
        TimeZone timeZone = TimeZone.getDefault();
        j.g(timeZone, "getDefault()");
        this.timeZone = timeZone;
        this.mChartLineColor = 1025320233;
        this.mChartLineWidth = 0.75f;
        this.mTextColor = 1713186089;
        this.mTextSize = 12.0f;
    }

    public /* synthetic */ BaseBarChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
