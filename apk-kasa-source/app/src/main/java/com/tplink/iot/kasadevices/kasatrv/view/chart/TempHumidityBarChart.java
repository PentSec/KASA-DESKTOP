package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempHumidityBarChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B'\b\u0007\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0089\u0001\u0010\u0017\u001a\u00020\b2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R<\u0010\u001f\u001a*\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001b0\u0019j\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001b`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006)"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChart;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/BaseBarChart;", "Lcom/github/mikephil/charting/data/BarDataSet;", "dataSet", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "dependency", "", "lineColor", "Lpf0/j;", "k", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "highestList", "lowestList", "highestExceptionList", "lowestExceptionList", "", "timeInMillis", "Ljava/util/TimeZone;", "timeZone", "", "isCelsius", "setTempOrHumidityData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/util/TimeZone;Ljava/lang/Boolean;)V", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "o", "Ljava/util/HashMap;", "exceptionListMap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityBarChart extends BaseBarChart {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f43704r;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, List<Float>> exceptionListMap;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f43706p;

    static {
        f43704r = m.i() ? -16724812 : -13391105;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChart(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void k(BarDataSet barDataSet, YAxis.AxisDependency axisDependency, int i11) {
        barDataSet.setDrawValues(false);
        barDataSet.setColor(i11);
        barDataSet.setHighLightColor(ContextCompat.getColor(getContext(), R.color.common_gray_black_color_transparent_8));
        barDataSet.setAxisDependency(axisDependency);
    }

    public final void setTempOrHumidityData(ArrayList<Float> highestList, ArrayList<Float> lowestList, ArrayList<Float> highestExceptionList, ArrayList<Float> lowestExceptionList, long timeInMillis, TimeZone timeZone, Boolean isCelsius) {
        j.h(highestList, "highestList");
        j.h(lowestList, "lowestList");
        j.h(highestExceptionList, "highestExceptionList");
        j.h(lowestExceptionList, "lowestExceptionList");
        j.h(timeZone, "timeZone");
        setLocalTimeInMillis(timeInMillis);
        setDataSize(highestList.size());
        setTimeZone(timeZone);
        ViewPortHandler viewPortHandler = getViewPortHandler();
        j.g(viewPortHandler, "viewPortHandler");
        XAxis xAxis = getXAxis();
        j.g(xAxis, "xAxis");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        j.g(mLeftAxisTransformer, "mLeftAxisTransformer");
        com.tplink.iot.devices.ths.view.chart.g gVar = new com.tplink.iot.devices.ths.view.chart.g(viewPortHandler, xAxis, mLeftAxisTransformer);
        if (getDataSize() == 31) {
            gVar.a(kotlin.collections.m.L(getSundayIndexList()));
        }
        setXAxisRenderer(gVar);
        BarDataSet barDataSetC = c(highestList, isCelsius == null ? "highestHumidity" : "highestTemperature");
        BarDataSet barDataSetC2 = c(lowestList, isCelsius == null ? "lowestHumidity" : "lowestTemperature");
        HashMap<String, List<Float>> map = this.exceptionListMap;
        String label = barDataSetC.getLabel();
        j.g(label, "highestSet.label");
        map.put(label, highestExceptionList);
        HashMap<String, List<Float>> map2 = this.exceptionListMap;
        String label2 = barDataSetC2.getLabel();
        j.g(label2, "lowestSet.label");
        map2.put(label2, lowestExceptionList);
        h(highestList, lowestList, isCelsius);
        setData(new BarData(barDataSetC, barDataSetC2));
        j();
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        k(barDataSetC, axisDependency, isCelsius == null ? f43704r : -21988);
        k(barDataSetC2, axisDependency, 0);
        highlightValue((Highlight) null, true);
        notifyDataSetChanged();
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43706p = new LinkedHashMap();
        HashMap<String, List<Float>> map = new HashMap<>();
        this.exceptionListMap = map;
        ChartAnimator animator = getAnimator();
        j.g(animator, "animator");
        ViewPortHandler viewPortHandler = getViewPortHandler();
        j.g(viewPortHandler, "viewPortHandler");
        setRenderer(new com.tplink.iot.devices.ths.view.chart.f(this, animator, viewPortHandler, map));
    }

    public /* synthetic */ TempHumidityBarChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
