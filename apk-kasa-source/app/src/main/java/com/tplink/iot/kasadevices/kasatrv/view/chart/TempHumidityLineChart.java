package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.tplink.libbaseui.base.utils.y;
import es.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempHumidityLineChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\u00020\u0001:\u0001%B'\b\u0007\u0012\u0006\u00107\u001a\u000206\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u0010:\u001a\u00020\u0011¢\u0006\u0004\b;\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0005H\u0002JB\u0010\u0013\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\b\u0010\u0019\u001a\u00020\u0002H\u0014J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0014J\u0006\u0010\u001d\u001a\u00020\u0002J\u0006\u0010\u001e\u001a\u00020\u0002J\"\u0010!\u001a\u00020\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0014\u0010#\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020$8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0014\u0010,\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u0014\u0010-\u001a\u00020$8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u0019\u00105\u001a\n 2*\u0004\u0018\u000101018F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006>"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChart;", "Lcom/github/mikephil/charting/charts/LineChart;", "Lpf0/j;", "i", "", "Lcom/github/mikephil/charting/data/BarEntry;", "tempList", "", Constants.ScionAnalytics.PARAM_LABEL, "", "Lcom/github/mikephil/charting/data/LineDataSet;", "f", "barEntry", "", "e", "list", "tempEntryList", "", FirebaseAnalytics.Param.INDEX, "c", "dataSet", "entry", "g", "l", "j", "onFinishInflate", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "m", "d", "insideTempList", "targetTempList", "n", "humidityList", "o", "", "a", "F", "mMaxHeight", "b", "I", "mChartLineColor", "mChartLineWidth", "mTextColor", "mTextSize", "Ljava/util/List;", "insideLineDataSets", "targetLineDataSets", "Lcom/github/mikephil/charting/components/YAxis;", "kotlin.jvm.PlatformType", "getYAxis", "()Lcom/github/mikephil/charting/components/YAxis;", "yAxis", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityLineChart extends LineChart {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mMaxHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int mChartLineColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float mChartLineWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mTextColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float mTextSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<LineDataSet> insideLineDataSets;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<LineDataSet> targetLineDataSets;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f43726i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChart(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void c(List<LineDataSet> list, List<BarEntry> list2, List<? extends BarEntry> list3, String str, int i11) {
        int iMax = Math.max(0, i11 - 1);
        int iHashCode = str.hashCode();
        if (iHashCode == -193451536) {
            if (str.equals("insideTemp")) {
                LineDataSet lineDataSet = new LineDataSet(list2, "insideTemp");
                j(lineDataSet, list3.get(iMax));
                list.add(lineDataSet);
                return;
            }
            return;
        }
        if (iHashCode == 486603013) {
            if (str.equals("targetTemp")) {
                LineDataSet lineDataSet2 = new LineDataSet(list2, "targetTemp");
                l(lineDataSet2, list3.get(iMax));
                list.add(lineDataSet2);
                return;
            }
            return;
        }
        if (iHashCode == 548027571 && str.equals("humidity")) {
            LineDataSet lineDataSet3 = new LineDataSet(list2, "humidity");
            g(lineDataSet3, list3.get(iMax));
            list.add(lineDataSet3);
        }
    }

    private final boolean e(BarEntry barEntry) {
        return barEntry.getY() == -1000.0f;
    }

    private final List<LineDataSet> f(List<? extends BarEntry> tempList, String label) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = arrayList2;
        int i11 = 0;
        boolean z11 = true;
        for (Object obj : tempList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            BarEntry barEntry = (BarEntry) obj;
            boolean zE = e(barEntry);
            if (i11 == 0) {
                arrayList3.add(barEntry);
            } else {
                if (z11 != zE) {
                    if (!arrayList3.isEmpty()) {
                        c(arrayList, arrayList3, tempList, label, i11);
                    }
                    arrayList3 = new ArrayList();
                    z11 = zE;
                }
                arrayList3.add(barEntry);
                zE = z11;
            }
            ArrayList arrayList4 = arrayList3;
            if (i11 == r.k(tempList) && (!arrayList4.isEmpty())) {
                c(arrayList, arrayList4, tempList, label, i11);
            }
            i11 = i12;
            arrayList3 = arrayList4;
            z11 = zE;
        }
        return arrayList;
    }

    private final void g(LineDataSet lineDataSet, BarEntry barEntry) {
        lineDataSet.setHighlightEnabled(true);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        lineDataSet.setFillFormatter(new IFillFormatter() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.d
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                return TempHumidityLineChart.h(this.f43768a, iLineDataSet, lineDataProvider);
            }
        });
        if (e(barEntry)) {
            lineDataSet.setColor(0);
            lineDataSet.setHighlightEnabled(false);
            lineDataSet.setDrawFilled(false);
        } else {
            lineDataSet.setDrawFilled(true);
            lineDataSet.setColor(-16724812);
            lineDataSet.setFillDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-2147431244, 52404}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(TempHumidityLineChart this$0, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        j.h(this$0, "this$0");
        return this$0.getYAxis().getAxisMinimum();
    }

    private final void i() {
        this.mLegend.setEnabled(false);
        this.mDescription.setEnabled(false);
        setDragEnabled(true);
        setScaleEnabled(false);
        setNoDataText("");
        setExtraBottomOffset(16.0f);
        if (y.u(getContext())) {
            setExtraLeftOffset(24.0f);
            setExtraRightOffset(24.0f);
        } else {
            setExtraLeftOffset(30.0f);
            setExtraRightOffset(30.0f);
        }
        XAxis xAxis = this.mXAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGridColor(this.mChartLineColor);
        xAxis.setGridLineWidth(this.mChartLineWidth);
        xAxis.enableGridDashedLine(n.d(3), n.d(3), 0.0f);
        xAxis.setDrawAxisLine(false);
        xAxis.setSpaceMin(0.0f);
        xAxis.setSpaceMax(0.0f);
        xAxis.setTextColor(this.mTextColor);
        xAxis.setTextSize(this.mTextSize);
        YAxis yAxis = getYAxis();
        yAxis.setDrawGridLines(true);
        yAxis.setGridColor(this.mChartLineColor);
        yAxis.setGridLineWidth(this.mChartLineWidth);
        yAxis.enableGridDashedLine(n.d(3), n.d(3), 0.0f);
        yAxis.setDrawAxisLine(false);
        yAxis.setDrawLabels(true);
        yAxis.setLabelCount(3, true);
        yAxis.setTextColor(this.mTextColor);
        yAxis.setTextSize(this.mTextSize);
        this.mAxisRight.setEnabled(false);
        ChartAnimator mAnimator = this.mAnimator;
        j.g(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        j.g(mViewPortHandler, "mViewPortHandler");
        this.mRenderer = new fs.c(this, mAnimator, mViewPortHandler);
        setHighlighter(new f(this));
        Matrix matrixTouch = this.mViewPortHandler.getMatrixTouch();
        j.g(matrixTouch, "mViewPortHandler.matrixTouch");
        setOnTouchListener((ChartTouchListener) new com.tplink.iot.devices.ths.view.chart.h(this, matrixTouch, 3.0f));
    }

    private final void j(LineDataSet lineDataSet, BarEntry barEntry) {
        lineDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        lineDataSet.setHighlightEnabled(true);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setColor(-21988);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setFillFormatter(new IFillFormatter() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.c
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                return TempHumidityLineChart.k(this.f43767a, iLineDataSet, lineDataProvider);
            }
        });
        if (e(barEntry)) {
            lineDataSet.setHighlightEnabled(false);
            lineDataSet.setColor(0);
            lineDataSet.setDrawFilled(false);
        } else {
            lineDataSet.setDrawFilled(true);
            lineDataSet.setColor(-26051);
            lineDataSet.setFillDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-2130728420, 16768282}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(TempHumidityLineChart this$0, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        j.h(this$0, "this$0");
        return this$0.getYAxis().getAxisMinimum();
    }

    private final void l(LineDataSet lineDataSet, BarEntry barEntry) {
        lineDataSet.setHighlightEnabled(!e(barEntry));
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setDrawFilled(false);
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.enableDashedLine(n.d(6), n.d(6), 0.0f);
        lineDataSet.setVisible(false);
        lineDataSet.setColor(e(barEntry) ? 0 : -16724812);
    }

    public final void d() {
        Iterator<T> it = this.targetLineDataSets.iterator();
        while (it.hasNext()) {
            ((LineDataSet) it.next()).setVisible(false);
        }
        invalidate();
    }

    public final YAxis getYAxis() {
        return this.mAxisLeft;
    }

    public final void m() {
        for (LineDataSet lineDataSet : this.targetLineDataSets) {
            if (lineDataSet.getColor() != 0) {
                lineDataSet.setVisible(true);
            }
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(List<? extends BarEntry> insideTempList, List<? extends BarEntry> targetTempList) {
        j.h(insideTempList, "insideTempList");
        j.h(targetTempList, "targetTempList");
        setData(new LineData());
        List<LineDataSet> listF = f(insideTempList, "insideTemp");
        this.insideLineDataSets = listF;
        List<LineDataSet> list = listF;
        boolean z11 = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((LineDataSet) it.next()).isHighlightEnabled()) {
                        z11 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        for (LineDataSet lineDataSet : this.insideLineDataSets) {
            if (lineDataSet.isHighlightEnabled() || z11) {
                ((LineData) getData()).addDataSet(lineDataSet);
            }
        }
        List<LineDataSet> listF2 = f(targetTempList, "targetTemp");
        this.targetLineDataSets = listF2;
        Iterator<LineDataSet> it2 = listF2.iterator();
        while (it2.hasNext()) {
            ((LineData) getData()).addDataSet(it2.next());
        }
        ((LineData) getData()).setDrawValues(false);
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(List<? extends BarEntry> humidityList) {
        j.h(humidityList, "humidityList");
        setData(new LineData());
        List<LineDataSet> listF = f(humidityList, "humidity");
        List<LineDataSet> list = listF;
        boolean z11 = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((LineDataSet) it.next()).isHighlightEnabled()) {
                        z11 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        for (LineDataSet lineDataSet : listF) {
            if (lineDataSet.isHighlightEnabled() || z11) {
                ((LineData) getData()).addDataSet(lineDataSet);
            }
        }
        ((LineData) getData()).setDrawValues(false);
        invalidate();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        i();
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(getMeasuredWidth(), Math.min(getMeasuredHeight(), (int) this.mMaxHeight));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43726i = new LinkedHashMap();
        this.mMaxHeight = n.d(400);
        this.mChartLineColor = 1025320233;
        this.mChartLineWidth = 0.75f;
        this.mTextColor = 1713186089;
        this.mTextSize = 12.0f;
        this.insideLineDataSets = new ArrayList();
        this.targetLineDataSets = new ArrayList();
    }

    public /* synthetic */ TempHumidityLineChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
