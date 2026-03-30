package fs;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.BarChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import es.n;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HeatingTimeBarChartRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"¨\u0006("}, d2 = {"Lfs/b;", "Lcom/github/mikephil/charting/renderer/BarChartRenderer;", "Landroid/graphics/Canvas;", "c", "Lpf0/j;", "drawData", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "indices", "drawHighlighted", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/Highlight;)V", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "a", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "getChart", "()Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "b", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "getAnimator", "()Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "getViewPortHandler", "()Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "Landroid/graphics/Paint;", "d", "Landroid/graphics/Paint;", "mHighlightLinePaint", "", "e", "F", "mBarRoundRectRadius", "f", "mBarHalfWidth", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends BarChartRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final BarDataProvider chart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ChartAnimator animator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ViewPortHandler viewPortHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightLinePaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float mBarRoundRectRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float mBarHalfWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BarDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        j.h(chart, "chart");
        j.h(animator, "animator");
        j.h(viewPortHandler, "viewPortHandler");
        this.chart = chart;
        this.animator = animator;
        this.viewPortHandler = viewPortHandler;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(338899763);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(4.0f);
        this.mHighlightLinePaint = paint;
        this.mBarRoundRectRadius = n.c(1.5f);
        this.mBarHalfWidth = n.d(2);
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas c11) {
        j.h(c11, "c");
        BarDataProvider barDataProvider = this.mChart;
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        Transformer transformer = barDataProvider.getTransformer(axisDependency);
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        IBarDataSet iBarDataSet = (IBarDataSet) this.mChart.getBarData().getDataSetByIndex(0);
        BarBuffer barBuffer = this.mBarBuffers[0];
        barBuffer.setPhases(phaseX, phaseY);
        barBuffer.setDataSet(0);
        barBuffer.setInverted(this.mChart.isInverted(axisDependency));
        barBuffer.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer.feed(iBarDataSet);
        transformer.pointValuesToPixel(barBuffer.buffer);
        for (int i11 = 0; i11 < barBuffer.size(); i11 += 4) {
            int i12 = i11 + 2;
            if (this.mViewPortHandler.isInBoundsLeft(barBuffer.buffer[i12])) {
                if (!this.mViewPortHandler.isInBoundsRight(barBuffer.buffer[i11])) {
                    return;
                }
                float[] fArr = barBuffer.buffer;
                float f11 = (fArr[i11] + fArr[i12]) / 2;
                float f12 = this.mBarHalfWidth;
                float f13 = f11 - f12;
                float f14 = fArr[i11 + 1];
                float f15 = f11 + f12;
                float f16 = fArr[i11 + 3];
                Path path = new Path();
                path.moveTo(f13, this.mBarRoundRectRadius + f14);
                path.quadTo(f13, f14, this.mBarRoundRectRadius + f13, f14);
                path.lineTo(f15 - this.mBarRoundRectRadius, f14);
                path.quadTo(f15, f14, f15, this.mBarRoundRectRadius + f14);
                path.lineTo(f15, f16);
                path.lineTo(f13, f16);
                path.close();
                this.mRenderPaint.setColor(iBarDataSet.getColor());
                c11.drawPath(path, this.mRenderPaint);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas c11, Highlight[] indices) {
        j.h(c11, "c");
        j.h(indices, "indices");
        if (!(indices.length == 0)) {
            IBarDataSet iBarDataSet = (IBarDataSet) this.mChart.getBarData().getDataSetByIndex(0);
            Highlight highlight = indices[0];
            BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
            prepareBarHighlight(barEntry.getX(), barEntry.getY(), 0.0f, this.mChart.getBarData().getBarWidth() / 2.0f, this.mChart.getTransformer(YAxis.AxisDependency.LEFT));
            RectF rectF = new RectF(this.mBarRect);
            setHighlightDrawPos(highlight, this.mBarRect);
            c11.drawLine(this.mBarRect.centerX(), rectF.top, this.mBarRect.centerX(), 0.0f, this.mHighlightLinePaint);
        }
    }
}
