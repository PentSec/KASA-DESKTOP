package com.tplink.iot.kasadevices.kasatrv.view.chart;

import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.ChartHighlighter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.utils.MPPointD;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TempReportChartHighlighter.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends ChartHighlighter {
    public f(BarLineScatterCandleBubbleDataProvider barLineScatterCandleBubbleDataProvider) {
        super(barLineScatterCandleBubbleDataProvider);
    }

    @Override // com.github.mikephil.charting.highlight.ChartHighlighter
    protected List<Highlight> buildHighlights(IDataSet iDataSet, int i11, float f11, DataSet.Rounding rounding) {
        ArrayList arrayList = new ArrayList();
        float xMin = iDataSet.getXMin();
        float xMax = iDataSet.getXMax();
        if (f11 < xMin || f11 > xMax) {
            return arrayList;
        }
        List<Entry> entriesForXValue = iDataSet.getEntriesForXValue(Math.round(f11));
        try {
            if (iDataSet.getLabel().contains("windowOpen")) {
                entriesForXValue.add(iDataSet.getEntryForIndex(0));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (entriesForXValue.size() == 0) {
            return arrayList;
        }
        for (Entry entry : entriesForXValue) {
            MPPointD pixelForValues = this.mChart.getTransformer(iDataSet.getAxisDependency()).getPixelForValues(entry.getX(), entry.getY());
            arrayList.add(new Highlight(entry.getX(), entry.getY(), (float) pixelForValues.f3852x, (float) pixelForValues.f3853y, i11, iDataSet.getAxisDependency()));
        }
        return arrayList;
    }

    @Override // com.github.mikephil.charting.highlight.ChartHighlighter
    protected float getDistance(float f11, float f12, float f13, float f14) {
        return Math.abs(f11 - f13);
    }
}
