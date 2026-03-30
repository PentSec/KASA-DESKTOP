package com.tplink.iot.devices.ths.view.chart;

import android.graphics.Matrix;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.listener.BarLineChartTouchListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: TempHumidityChartTouchListener.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014R\u001b\u0010\r\u001a\u0006\u0012\u0002\b\u00030\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/h;", "Lcom/github/mikephil/charting/listener/BarLineChartTouchListener;", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Landroid/view/MotionEvent;", "e", "Lpf0/j;", "performHighlight", "Lcom/github/mikephil/charting/charts/BarLineChartBase;", "a", "Lcom/github/mikephil/charting/charts/BarLineChartBase;", "getChart", "()Lcom/github/mikephil/charting/charts/BarLineChartBase;", "chart", "Landroid/graphics/Matrix;", "b", "Landroid/graphics/Matrix;", "getMMatrix", "()Landroid/graphics/Matrix;", "mMatrix", "", "c", "F", "getDragTriggerDistance", "()F", "dragTriggerDistance", "<init>", "(Lcom/github/mikephil/charting/charts/BarLineChartBase;Landroid/graphics/Matrix;F)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h extends BarLineChartTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final BarLineChartBase<?> chart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Matrix mMatrix;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float dragTriggerDistance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BarLineChartBase<?> chart, Matrix mMatrix, float f11) {
        super(chart, mMatrix, f11);
        kotlin.jvm.internal.j.h(chart, "chart");
        kotlin.jvm.internal.j.h(mMatrix, "mMatrix");
        this.chart = chart;
        this.mMatrix = mMatrix;
        this.dragTriggerDistance = f11;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    @Override // com.github.mikephil.charting.listener.ChartTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void performHighlight(com.github.mikephil.charting.highlight.Highlight r3, android.view.MotionEvent r4) {
        /*
            r2 = this;
            r4 = 1
            if (r3 == 0) goto L29
            com.github.mikephil.charting.highlight.Highlight r0 = r2.mLastHighlighted
            boolean r0 = r3.equalTo(r0)
            if (r0 != 0) goto L29
            com.github.mikephil.charting.highlight.Highlight r0 = r2.mLastHighlighted
            if (r0 == 0) goto L21
            float r0 = r0.getX()
            float r1 = r3.getX()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1d
            r0 = r4
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L21
            goto L29
        L21:
            T extends com.github.mikephil.charting.charts.Chart<?> r0 = r2.mChart
            com.github.mikephil.charting.charts.BarLineChartBase r0 = (com.github.mikephil.charting.charts.BarLineChartBase) r0
            r0.highlightValue(r3, r4)
            goto L32
        L29:
            T extends com.github.mikephil.charting.charts.Chart<?> r3 = r2.mChart
            com.github.mikephil.charting.charts.BarLineChartBase r3 = (com.github.mikephil.charting.charts.BarLineChartBase) r3
            r0 = 0
            r3.highlightValue(r0, r4)
            r3 = r0
        L32:
            r2.mLastHighlighted = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.chart.h.performHighlight(com.github.mikephil.charting.highlight.Highlight, android.view.MotionEvent):void");
    }
}
