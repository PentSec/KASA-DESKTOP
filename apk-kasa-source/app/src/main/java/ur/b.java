package ur;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import androidx.core.internal.view.SupportMenu;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineScatterCandleRadarDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TemperatureRecordChartRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0014J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0014R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006*"}, d2 = {"Lur/b;", "Lcom/github/mikephil/charting/renderer/LineChartRenderer;", "Landroid/graphics/Canvas;", "c", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "indices", "Lpf0/j;", "drawHighlighted", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/Highlight;)V", "", "x", "y", "Lcom/github/mikephil/charting/interfaces/datasets/ILineScatterCandleRadarDataSet;", "set", "drawHighlightLines", "canvas", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "dataSet", "drawDataSet", "a", "F", "mRectHeight", "", "b", "I", "mColorRed", "mColorOrange", "d", "mColorGray", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "mHighlightLinePaint", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends LineChartRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mRectHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int mColorRed;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mColorOrange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mColorGray;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightLinePaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(LineDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        j.h(chart, "chart");
        j.h(animator, "animator");
        j.h(viewPortHandler, "viewPortHandler");
        this.mRectHeight = 20.0f;
        this.mColorRed = -1761662636;
        this.mColorOrange = -1761629696;
        this.mColorGray = 808661811;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-15021057);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(4.0f);
        paint.setPathEffect(new DashPathEffect(new float[]{12.0f, 10.0f}, 0.0f));
        this.mHighlightLinePaint = paint;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    protected void drawDataSet(Canvas canvas, ILineDataSet dataSet) {
        BarLineScatterCandleBubbleRenderer.XBounds xBounds;
        int i11;
        int i12;
        j.h(canvas, "canvas");
        j.h(dataSet, "dataSet");
        super.drawDataSet(canvas, dataSet);
        if (dataSet.getEntryCount() < 1) {
            return;
        }
        Transformer transformer = this.mChart.getTransformer(dataSet.getAxisDependency());
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        this.mRenderPaint.setColor(SupportMenu.CATEGORY_MASK);
        this.mXBounds.set(this.mChart, dataSet);
        float[] fArr = new float[4];
        float f11 = this.mChart.getContentRect().bottom;
        if (dataSet.getEntryForIndex(this.mXBounds.min) == 0 || i11 > (i12 = xBounds.range + (i11 = (xBounds = this.mXBounds).min))) {
            return;
        }
        int i13 = i11;
        while (true) {
            T entryForIndex = dataSet.getEntryForIndex(i13 == 0 ? 0 : i13 - 1);
            ?? entryForIndex2 = dataSet.getEntryForIndex(i13);
            if (entryForIndex != 0 && entryForIndex2 != 0) {
                fArr[0] = entryForIndex2.getX();
                fArr[1] = entryForIndex2.getY();
                fArr[2] = entryForIndex2.getX() + 1.0f;
                fArr[3] = entryForIndex2.getY();
                transformer.pointValuesToPixel(fArr);
                Paint paint = this.mRenderPaint;
                Object data = entryForIndex2.getData();
                Integer num = data instanceof Integer ? (Integer) data : null;
                paint.setColor((num != null && num.intValue() == 1) ? this.mColorOrange : (num != null && num.intValue() == 2) ? this.mColorRed : this.mColorGray);
                canvas.drawRect(fArr[0], f11 - this.mRectHeight, fArr[2], f11, this.mRenderPaint);
            }
            if (i13 == i12) {
                return;
            } else {
                i13++;
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.LineScatterCandleRadarRenderer
    protected void drawHighlightLines(Canvas c11, float f11, float f12, ILineScatterCandleRadarDataSet<?> set) {
        j.h(c11, "c");
        j.h(set, "set");
        c11.drawLine(f11, this.mViewPortHandler.contentTop(), f11, this.mViewPortHandler.contentBottom(), this.mHighlightLinePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas c11, Highlight[] indices) {
        j.h(c11, "c");
        j.h(indices, "indices");
        LineData lineData = this.mChart.getLineData();
        for (Highlight highlight : indices) {
            ILineDataSet iLineDataSet = (ILineDataSet) lineData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iLineDataSet != null && iLineDataSet.isHighlightEnabled()) {
                ?? entryForXValue = iLineDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(entryForXValue, iLineDataSet)) {
                    MPPointD pixelForValues = this.mChart.getTransformer(iLineDataSet.getAxisDependency()).getPixelForValues(entryForXValue.getX(), entryForXValue.getY() * this.mAnimator.getPhaseY());
                    highlight.setDraw((float) pixelForValues.f3852x, (float) pixelForValues.f3853y);
                    drawHighlightLines(c11, (float) pixelForValues.f3852x, (float) pixelForValues.f3853y, iLineDataSet);
                }
            }
        }
    }
}
