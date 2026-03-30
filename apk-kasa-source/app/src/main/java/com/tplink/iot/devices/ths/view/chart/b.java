package com.tplink.iot.devices.ths.view.chart;

import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* JADX INFO: compiled from: THSChartXAxisRenderer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends XAxisRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f41493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f41494b;

    public b(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
        this.f41493a = null;
        this.f41494b = null;
    }

    public void a(int[] iArr) {
        this.f41494b = iArr;
    }

    public void b(int[] iArr) {
        this.f41493a = iArr;
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    protected void computeAxisValues(float f11, float f12) {
        int labelCount = this.mXAxis.getLabelCount();
        AxisBase axisBase = this.mAxis;
        if (axisBase.mEntries.length <= labelCount) {
            axisBase.mEntries = new float[labelCount];
            int i11 = 0;
            if (this.f41493a != null) {
                while (true) {
                    if (i11 >= this.f41493a.length) {
                        break;
                    }
                    this.mXAxis.mEntries[i11] = r4[i11];
                    i11++;
                }
            } else if (this.f41494b != null) {
                while (true) {
                    if (i11 >= this.f41494b.length) {
                        break;
                    }
                    this.mXAxis.mEntries[i11] = r4[i11];
                    i11++;
                }
            }
        }
        this.mXAxis.mEntryCount = labelCount;
    }
}
