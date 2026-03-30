package com.tplink.iot.devices.ths.view.chart;

import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;

/* JADX INFO: compiled from: TempHumidityBarChartXAxisRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/g;", "Lcom/github/mikephil/charting/renderer/XAxisRenderer;", "", "sundayIndex", "Lpf0/j;", "a", "", "min", "max", "computeAxisValues", "[I", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "Lcom/github/mikephil/charting/components/XAxis;", "xAxis", "Lcom/github/mikephil/charting/utils/Transformer;", "transformer", "<init>", "(Lcom/github/mikephil/charting/utils/ViewPortHandler;Lcom/github/mikephil/charting/components/XAxis;Lcom/github/mikephil/charting/utils/Transformer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g extends XAxisRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int[] sundayIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
        kotlin.jvm.internal.j.h(viewPortHandler, "viewPortHandler");
        kotlin.jvm.internal.j.h(xAxis, "xAxis");
        kotlin.jvm.internal.j.h(transformer, "transformer");
    }

    public final void a(int[] iArr) {
        this.sundayIndex = iArr;
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    protected void computeAxisValues(float f11, float f12) {
        int labelCount = this.mXAxis.getLabelCount();
        AxisBase axisBase = this.mAxis;
        if (axisBase.mEntries.length <= labelCount) {
            axisBase.mEntries = new float[labelCount];
            int[] iArr = this.sundayIndex;
            int i11 = 0;
            if (iArr != null) {
                kotlin.jvm.internal.j.e(iArr);
                int length = iArr.length;
                while (i11 < length) {
                    float[] fArr = this.mXAxis.mEntries;
                    kotlin.jvm.internal.j.e(this.sundayIndex);
                    fArr[i11] = r2[i11];
                    i11++;
                }
            } else {
                while (i11 < 12) {
                    this.mXAxis.mEntries[i11] = i11;
                    i11++;
                }
            }
        }
        this.mXAxis.mEntryCount = labelCount;
    }
}
