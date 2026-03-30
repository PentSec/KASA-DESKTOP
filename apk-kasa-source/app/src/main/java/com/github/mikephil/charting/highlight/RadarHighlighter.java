package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.data.RadarData;
import com.github.mikephil.charting.interfaces.datasets.IRadarDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RadarHighlighter extends PieRadarHighlighter<RadarChart> {
    public RadarHighlighter(RadarChart radarChart) {
        super(radarChart);
    }

    @Override // com.github.mikephil.charting.highlight.PieRadarHighlighter
    protected Highlight getClosestHighlight(int i11, float f11, float f12) {
        List<Highlight> highlightsAtIndex = getHighlightsAtIndex(i11);
        float fDistanceToCenter = ((RadarChart) this.mChart).distanceToCenter(f11, f12) / ((RadarChart) this.mChart).getFactor();
        Highlight highlight = null;
        float f13 = Float.MAX_VALUE;
        for (int i12 = 0; i12 < highlightsAtIndex.size(); i12++) {
            Highlight highlight2 = highlightsAtIndex.get(i12);
            float fAbs = Math.abs(highlight2.getY() - fDistanceToCenter);
            if (fAbs < f13) {
                highlight = highlight2;
                f13 = fAbs;
            }
        }
        return highlight;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    protected List<Highlight> getHighlightsAtIndex(int i11) {
        int i12 = i11;
        this.mHighlightBuffer.clear();
        float phaseX = ((RadarChart) this.mChart).getAnimator().getPhaseX();
        float phaseY = ((RadarChart) this.mChart).getAnimator().getPhaseY();
        float sliceAngle = ((RadarChart) this.mChart).getSliceAngle();
        float factor = ((RadarChart) this.mChart).getFactor();
        MPPointF mPPointF = MPPointF.getInstance(0.0f, 0.0f);
        int i13 = 0;
        while (i13 < ((RadarData) ((RadarChart) this.mChart).getData()).getDataSetCount()) {
            IRadarDataSet dataSetByIndex = ((RadarData) ((RadarChart) this.mChart).getData()).getDataSetByIndex(i13);
            ?? entryForIndex = dataSetByIndex.getEntryForIndex(i12);
            float f11 = i12;
            Utils.getPosition(((RadarChart) this.mChart).getCenterOffsets(), (entryForIndex.getY() - ((RadarChart) this.mChart).getYChartMin()) * factor * phaseY, (sliceAngle * f11 * phaseX) + ((RadarChart) this.mChart).getRotationAngle(), mPPointF);
            this.mHighlightBuffer.add(new Highlight(f11, entryForIndex.getY(), mPPointF.f3854x, mPPointF.f3855y, i13, dataSetByIndex.getAxisDependency()));
            i13++;
            i12 = i11;
        }
        return this.mHighlightBuffer;
    }
}
