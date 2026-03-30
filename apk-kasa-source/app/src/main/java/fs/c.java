package fs;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineScatterCandleRadarDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplink.hellotp.util.a0;
import es.DetailEntry;
import es.n;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempHumidityLineChartRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0014J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\u001e\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010-\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010&¨\u00066"}, d2 = {"Lfs/c;", "Lcom/github/mikephil/charting/renderer/LineChartRenderer;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "a", "Landroid/graphics/Canvas;", "c", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "indices", "Lpf0/j;", "drawHighlighted", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/Highlight;)V", "", "x", "y", "Lcom/github/mikephil/charting/interfaces/datasets/ILineScatterCandleRadarDataSet;", "set", "drawHighlightLines", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "dataSet", "drawCubicBezier", "", "I", "mColorGreen", "b", "mColorOrange", "mColorGray", "d", "colorRed", "e", "F", "highlightCircleInnerRadius", "f", "highlightCircleOuterWidth", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "mHighlightLinePaint", "h", "whiteCirclePaint", "i", "circleEdgePaint", "j", "pointPaint", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends LineChartRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int mColorGreen;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int mColorOrange;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mColorGray;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int colorRed;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float highlightCircleInnerRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float highlightCircleOuterWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightLinePaint;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Paint whiteCirclePaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint circleEdgePaint;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Paint pointPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LineDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        j.h(chart, "chart");
        j.h(animator, "animator");
        j.h(viewPortHandler, "viewPortHandler");
        this.mColorGreen = -16724812;
        this.mColorOrange = -21988;
        this.mColorGray = 338899763;
        this.colorRed = -54956;
        float fD = n.d(3);
        this.highlightCircleInnerRadius = fD;
        this.highlightCircleOuterWidth = fD * 1.5f;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(338899763);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(a0.d(2.0f));
        this.mHighlightLinePaint = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.FILL);
        this.whiteCirclePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(a0.d(3.0f));
        this.circleEdgePaint = paint3;
        Paint paint4 = new Paint();
        paint4.setStrokeCap(Paint.Cap.SQUARE);
        this.pointPaint = paint4;
    }

    private final boolean a(Entry entry) {
        Object data = entry.getData();
        if (data instanceof DetailEntry) {
            Object data2 = entry.getData();
            j.f(data2, "null cannot be cast to non-null type com.tplink.iot.kasadevices.kasatrv.utils.DetailEntry");
            if (!(((DetailEntry) data2).getTempException() == 0.0f)) {
                return true;
            }
        } else if (data instanceof Float) {
            Object data3 = entry.getData();
            j.f(data3, "null cannot be cast to non-null type kotlin.Float");
            if (!(((Float) data3).floatValue() == 0.0f)) {
                return true;
            }
        } else if (data instanceof Integer) {
            Object data4 = entry.getData();
            j.f(data4, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) data4).intValue() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    protected void drawCubicBezier(ILineDataSet dataSet) {
        int color;
        j.h(dataSet, "dataSet");
        if (!dataSet.isHighlightEnabled() && this.mXBounds.range > 1) {
            super.drawCubicBezier(dataSet);
            return;
        }
        float phaseY = this.mAnimator.getPhaseY();
        Transformer transformer = this.mChart.getTransformer(dataSet.getAxisDependency());
        this.mXBounds.set(this.mChart, dataSet);
        float cubicIntensity = dataSet.getCubicIntensity();
        this.cubicPath.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            int i11 = xBounds.min + 1;
            Entry entryForIndex = dataSet.getEntryForIndex(Math.max(i11 - 2, 0));
            Entry curEntry = dataSet.getEntryForIndex(Math.max(i11 - 1, 0));
            if (curEntry == null) {
                return;
            }
            this.cubicPath.moveTo(curEntry.getX(), curEntry.getY() * phaseY);
            Path path = new Path();
            path.moveTo(curEntry.getX(), curEntry.getY() * phaseY);
            boolean zA = a(curEntry);
            ArrayList arrayList = new ArrayList();
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            int i12 = xBounds2.min;
            int i13 = i12 + 1;
            int i14 = i12 + xBounds2.range;
            if (i13 <= i14) {
                int i15 = -1;
                int i16 = i13;
                boolean z11 = zA;
                Entry entry = curEntry;
                while (true) {
                    if (i15 != i16) {
                        curEntry = dataSet.getEntryForIndex(i16);
                    }
                    int i17 = i16 + 1;
                    int i18 = i17 < dataSet.getEntryCount() ? i17 : i16;
                    Entry nextEntry = dataSet.getEntryForIndex(i18);
                    float x11 = (curEntry.getX() - entryForIndex.getX()) * cubicIntensity;
                    float y11 = (curEntry.getY() - entryForIndex.getY()) * cubicIntensity;
                    float x12 = (nextEntry.getX() - entry.getX()) * cubicIntensity;
                    float y12 = (nextEntry.getY() - entry.getY()) * cubicIntensity;
                    float f11 = cubicIntensity;
                    this.cubicPath.cubicTo(entry.getX() + x11, (entry.getY() + y11) * phaseY, curEntry.getX() - x12, (curEntry.getY() - y12) * phaseY, curEntry.getX(), curEntry.getY() * phaseY);
                    int i19 = i18;
                    int i21 = i16;
                    boolean z12 = z11;
                    Entry entry2 = entry;
                    int i22 = i14;
                    path.cubicTo(entry.getX() + x11, (entry.getY() + y11) * phaseY, curEntry.getX() - x12, (curEntry.getY() - y12) * phaseY, curEntry.getX(), curEntry.getY() * phaseY);
                    j.g(curEntry, "curEntry");
                    boolean zA2 = a(curEntry);
                    j.g(nextEntry, "nextEntry");
                    boolean zA3 = a(nextEntry);
                    if (!z12 && zA2 && zA3) {
                        transformer.pathValueToPixel(path);
                        this.mRenderPaint.setColor(dataSet.getColor());
                        this.mRenderPaint.setStyle(Paint.Style.STROKE);
                        this.mBitmapCanvas.drawPath(path, this.mRenderPaint);
                        path.reset();
                        path.moveTo(curEntry.getX(), curEntry.getY() * phaseY);
                    } else if (z12 && zA2 && !zA3) {
                        transformer.pathValueToPixel(path);
                        this.mRenderPaint.setColor(this.colorRed);
                        this.mRenderPaint.setStyle(Paint.Style.STROKE);
                        this.mBitmapCanvas.drawPath(path, this.mRenderPaint);
                        path.reset();
                        path.moveTo(curEntry.getX(), curEntry.getY() * phaseY);
                    }
                    if (z12 != zA2) {
                        if (zA2 && (!zA3 || i21 == dataSet.getEntryCount())) {
                            arrayList.add(Integer.valueOf(i21));
                        }
                        if (z12 && i21 == 1) {
                            arrayList.add(0);
                        }
                        z11 = zA2;
                    } else {
                        z11 = z12;
                    }
                    if (i21 == i22) {
                        break;
                    }
                    i14 = i22;
                    i16 = i17;
                    i15 = i19;
                    entryForIndex = entry2;
                    cubicIntensity = f11;
                    entry = curEntry;
                    curEntry = nextEntry;
                }
                zA = z11;
            }
            if (!path.isEmpty()) {
                transformer.pathValueToPixel(path);
                this.mRenderPaint.setColor(zA ? this.colorRed : dataSet.getColor());
                this.mRenderPaint.setStyle(Paint.Style.STROKE);
                this.mBitmapCanvas.drawPath(path, this.mRenderPaint);
            }
            BarLineScatterCandleBubbleRenderer.XBounds xBounds3 = this.mXBounds;
            if (xBounds3.range == 1) {
                arrayList.add(Integer.valueOf(xBounds3.max));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Entry entry3 = dataSet.getEntryForIndex(iIntValue);
                Paint paint = this.pointPaint;
                if (dataSet.isHighlightEnabled()) {
                    j.g(entry3, "entry");
                    color = a(entry3) ? this.colorRed : dataSet.getColor();
                } else {
                    color = dataSet.getColor();
                }
                paint.setColor(color);
                float[] fArr = {entry3.getX(), entry3.getY() * phaseY};
                BarLineScatterCandleBubbleRenderer.XBounds xBounds4 = this.mXBounds;
                if (iIntValue == xBounds4.min || iIntValue == xBounds4.max) {
                    this.pointPaint.setStrokeWidth(this.mRenderPaint.getStrokeWidth() * 2);
                } else {
                    this.pointPaint.setStrokeWidth(this.mRenderPaint.getStrokeWidth());
                }
                transformer.pointValuesToPixel(fArr);
                this.mBitmapCanvas.drawPoint(fArr[0], fArr[1], this.pointPaint);
            }
        }
        if (dataSet.isDrawFilledEnabled()) {
            this.cubicFillPath.reset();
            this.cubicFillPath.addPath(this.cubicPath);
            drawCubicFill(this.mBitmapCanvas, dataSet, this.cubicFillPath, transformer, this.mXBounds);
        }
        this.mRenderPaint.setColor(dataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        transformer.pathValueToPixel(this.cubicPath);
        this.mRenderPaint.setPathEffect(null);
    }

    @Override // com.github.mikephil.charting.renderer.LineScatterCandleRadarRenderer
    protected void drawHighlightLines(Canvas c11, float f11, float f12, ILineScatterCandleRadarDataSet<?> set) {
        j.h(c11, "c");
        j.h(set, "set");
        c11.drawLine(f11, this.mViewPortHandler.contentTop(), f11, this.mViewPortHandler.contentBottom(), this.mHighlightLinePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0181  */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer, com.github.mikephil.charting.renderer.DataRenderer, com.github.mikephil.charting.renderer.LineChartRenderer, fs.c] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawHighlighted(android.graphics.Canvas r24, com.github.mikephil.charting.highlight.Highlight[] r25) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fs.c.drawHighlighted(android.graphics.Canvas, com.github.mikephil.charting.highlight.Highlight[]):void");
    }
}
