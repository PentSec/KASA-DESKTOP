package com.tplink.iot.devices.ths.view.chart;

import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.highlight.ChartHighlighter;
import com.github.mikephil.charting.highlight.Highlight;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: THSChartHighlighter.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends ChartHighlighter<TempHumidityBaseChart> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Highlight> f41491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Highlight> f41492b;

    public a(TempHumidityBaseChart tempHumidityBaseChart) {
        super(tempHumidityBaseChart);
        this.f41491a = new ArrayList();
        this.f41492b = new ArrayList();
    }

    public List<Highlight> a() {
        return this.f41491a;
    }

    public void b() {
        this.f41491a.clear();
        for (Highlight highlight : this.f41492b) {
            this.f41491a.add(new Highlight(highlight.getX(), highlight.getY(), highlight.getXPx(), highlight.getYPx(), highlight.getDataSetIndex(), highlight.getAxis()));
        }
    }

    public void c() {
        this.f41492b.clear();
        for (Highlight highlight : this.f41491a) {
            this.f41492b.add(new Highlight(highlight.getX(), highlight.getY(), highlight.getXPx(), highlight.getYPx(), highlight.getDataSetIndex(), highlight.getAxis()));
        }
    }

    @Override // com.github.mikephil.charting.highlight.ChartHighlighter
    public Highlight getClosestHighlightByPixel(List<Highlight> list, float f11, float f12, YAxis.AxisDependency axisDependency, float f13) {
        Highlight highlight = null;
        for (int i11 = 0; i11 < list.size(); i11++) {
            Highlight highlight2 = list.get(i11);
            if (axisDependency == null || highlight2.getAxis() == axisDependency) {
                float distance = getDistance(f11, f12, highlight2.getXPx(), highlight2.getYPx());
                if (distance < f13 && highlight2.getYPx() != -1000.0f) {
                    highlight = highlight2;
                    f13 = distance;
                }
            }
        }
        return highlight;
    }

    @Override // com.github.mikephil.charting.highlight.ChartHighlighter
    protected Highlight getHighlightForX(float f11, float f12, float f13) {
        this.f41491a = getHighlightsAtXValue(f11, f12, f13);
        return super.getHighlightForX(f11, f12, f13);
    }
}
