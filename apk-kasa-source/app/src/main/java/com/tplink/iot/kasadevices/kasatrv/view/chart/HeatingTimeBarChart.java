package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplinkra.video.analytics.model.VideoAnalyticsState;
import es.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HeatingTimeBarChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB'\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0014J.\u0010\u0010\u001a\u00020\u00052\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChart;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/BaseBarChart;", "Ljava/util/ArrayList;", "", "heatingList", "Lpf0/j;", "k", "Lcom/github/mikephil/charting/data/BarDataSet;", "dataSet", "setDataSetStyle", VideoAnalyticsState.STATE_INIT, "Lkotlin/collections/ArrayList;", "", "timeInMillis", "Ljava/util/TimeZone;", "timeZone", "setHeatingTimeData", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HeatingTimeBarChart extends BaseBarChart {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f43696o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeatingTimeBarChart(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void k(ArrayList<Float> arrayList) {
        if (CollectionsKt___CollectionsKt.Z(arrayList) == -1000.0f) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((Number) obj).floatValue() == -1000.0f)) {
                arrayList2.add(obj);
            }
        }
        LimitLine limitLine = new LimitLine((float) CollectionsKt___CollectionsKt.G(arrayList2));
        limitLine.setLineWidth(1.0f);
        limitLine.setLineColor(-13976577);
        limitLine.enableDashedLine(n.d(2), n.d(2), 0.0f);
        YAxis axisLeft = getAxisLeft();
        axisLeft.removeAllLimitLines();
        axisLeft.addLimitLine(limitLine);
    }

    private final void setDataSetStyle(BarDataSet barDataSet) {
        barDataSet.setColor(-13976577);
        barDataSet.setDrawValues(false);
        barDataSet.setDrawIcons(false);
    }

    @Override // com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    protected void init() {
        super.init();
        ChartAnimator animator = getAnimator();
        j.g(animator, "animator");
        ViewPortHandler viewPortHandler = getViewPortHandler();
        j.g(viewPortHandler, "viewPortHandler");
        setRenderer(new fs.b(this, animator, viewPortHandler));
    }

    public final void setHeatingTimeData(ArrayList<Float> heatingList, long j11, TimeZone timeZone) {
        j.h(heatingList, "heatingList");
        j.h(timeZone, "timeZone");
        setLocalTimeInMillis(j11);
        setDataSize(heatingList.size());
        setTimeZone(timeZone);
        ViewPortHandler viewPortHandler = getViewPortHandler();
        j.g(viewPortHandler, "viewPortHandler");
        XAxis xAxis = getXAxis();
        j.g(xAxis, "xAxis");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        j.g(mLeftAxisTransformer, "mLeftAxisTransformer");
        com.tplink.iot.devices.ths.view.chart.g gVar = new com.tplink.iot.devices.ths.view.chart.g(viewPortHandler, xAxis, mLeftAxisTransformer);
        if (getDataSize() == 31) {
            gVar.a(m.L(getSundayIndexList()));
        }
        setXAxisRenderer(gVar);
        BarDataSet barDataSetC = c(heatingList, "HeatingTime");
        h(heatingList, heatingList, null);
        k(heatingList);
        setData(new BarData(barDataSetC));
        j();
        setDataSetStyle(barDataSetC);
        highlightValue((Highlight) null, true);
        notifyDataSetChanged();
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeatingTimeBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeatingTimeBarChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43696o = new LinkedHashMap();
    }

    public /* synthetic */ HeatingTimeBarChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
