package com.tplink.iot.devices.ths.view.chart;

import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.highlight.ChartHighlighter;
import com.github.mikephil.charting.highlight.Highlight;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: TempHumidityBarChartHighlighter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\f\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/e;", "Lcom/github/mikephil/charting/highlight/ChartHighlighter;", "Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart;", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "closestValues", "", "x", "y", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "axis", "minSelectionDistance", "getClosestHighlightByPixel", "barChart", "<init>", "(Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends ChartHighlighter<TempHumidityBaseBarChart> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TempHumidityBaseBarChart barChart) {
        super(barChart);
        kotlin.jvm.internal.j.h(barChart, "barChart");
    }

    @Override // com.github.mikephil.charting.highlight.ChartHighlighter
    public Highlight getClosestHighlightByPixel(List<Highlight> closestValues, float x11, float y11, YAxis.AxisDependency axis, float minSelectionDistance) {
        kotlin.jvm.internal.j.h(closestValues, "closestValues");
        int size = closestValues.size();
        Highlight highlight = null;
        for (int i11 = 0; i11 < size; i11++) {
            Highlight highlight2 = closestValues.get(i11);
            if (axis == null || highlight2.getAxis() == axis) {
                float distance = getDistance(x11, y11, highlight2.getXPx(), highlight2.getYPx());
                if (distance < minSelectionDistance) {
                    if (!(highlight2.getY() == -1000.0f)) {
                        highlight = highlight2;
                        minSelectionDistance = distance;
                    }
                }
            }
        }
        return highlight;
    }
}
