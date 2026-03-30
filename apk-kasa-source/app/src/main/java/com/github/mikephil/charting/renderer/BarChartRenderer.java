package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.highlight.Range;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BarChartRenderer extends BarLineScatterCandleBubbleRenderer {
    protected Paint mBarBorderPaint;
    protected BarBuffer[] mBarBuffers;
    protected RectF mBarRect;
    private RectF mBarShadowRectBuffer;
    protected BarDataProvider mChart;
    protected Paint mShadowPaint;

    public BarChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(chartAnimator, viewPortHandler);
        this.mBarRect = new RectF();
        this.mBarShadowRectBuffer = new RectF();
        this.mChart = barDataProvider;
        Paint paint = new Paint(1);
        this.mHighlightPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mHighlightPaint.setColor(Color.rgb(0, 0, 0));
        this.mHighlightPaint.setAlpha(120);
        Paint paint2 = new Paint(1);
        this.mShadowPaint = paint2;
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.mBarBorderPaint = paint3;
        paint3.setStyle(Paint.Style.STROKE);
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas canvas) {
        BarData barData = this.mChart.getBarData();
        for (int i11 = 0; i11 < barData.getDataSetCount(); i11++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i11);
            if (iBarDataSet.isVisible()) {
                drawDataSet(canvas, iBarDataSet, i11);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void drawDataSet(Canvas canvas, IBarDataSet iBarDataSet, int i11) {
        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
        this.mBarBorderPaint.setColor(iBarDataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(iBarDataSet.getBarBorderWidth()));
        boolean z11 = iBarDataSet.getBarBorderWidth() > 0.0f;
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        if (this.mChart.isDrawBarShadowEnabled()) {
            this.mShadowPaint.setColor(iBarDataSet.getBarShadowColor());
            float barWidth = this.mChart.getBarData().getBarWidth() / 2.0f;
            int iMin = Math.min((int) Math.ceil(iBarDataSet.getEntryCount() * phaseX), iBarDataSet.getEntryCount());
            for (int i12 = 0; i12 < iMin; i12++) {
                float x11 = ((BarEntry) iBarDataSet.getEntryForIndex(i12)).getX();
                RectF rectF = this.mBarShadowRectBuffer;
                rectF.left = x11 - barWidth;
                rectF.right = x11 + barWidth;
                transformer.rectValueToPixel(rectF);
                if (this.mViewPortHandler.isInBoundsLeft(this.mBarShadowRectBuffer.right)) {
                    if (!this.mViewPortHandler.isInBoundsRight(this.mBarShadowRectBuffer.left)) {
                        break;
                    }
                    this.mBarShadowRectBuffer.top = this.mViewPortHandler.contentTop();
                    this.mBarShadowRectBuffer.bottom = this.mViewPortHandler.contentBottom();
                    canvas.drawRect(this.mBarShadowRectBuffer, this.mShadowPaint);
                }
            }
        }
        BarBuffer barBuffer = this.mBarBuffers[i11];
        barBuffer.setPhases(phaseX, phaseY);
        barBuffer.setDataSet(i11);
        barBuffer.setInverted(this.mChart.isInverted(iBarDataSet.getAxisDependency()));
        barBuffer.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer.feed(iBarDataSet);
        transformer.pointValuesToPixel(barBuffer.buffer);
        boolean z12 = iBarDataSet.getColors().size() == 1;
        if (z12) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        }
        for (int i13 = 0; i13 < barBuffer.size(); i13 += 4) {
            int i14 = i13 + 2;
            if (this.mViewPortHandler.isInBoundsLeft(barBuffer.buffer[i14])) {
                if (!this.mViewPortHandler.isInBoundsRight(barBuffer.buffer[i13])) {
                    return;
                }
                if (!z12) {
                    this.mRenderPaint.setColor(iBarDataSet.getColor(i13 / 4));
                }
                if (iBarDataSet.getGradientColor() != null) {
                    GradientColor gradientColor = iBarDataSet.getGradientColor();
                    Paint paint = this.mRenderPaint;
                    float[] fArr = barBuffer.buffer;
                    float f11 = fArr[i13];
                    paint.setShader(new LinearGradient(f11, fArr[i13 + 3], f11, fArr[i13 + 1], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
                }
                if (iBarDataSet.getGradientColors() != null) {
                    Paint paint2 = this.mRenderPaint;
                    float[] fArr2 = barBuffer.buffer;
                    float f12 = fArr2[i13];
                    float f13 = fArr2[i13 + 3];
                    float f14 = fArr2[i13 + 1];
                    int i15 = i13 / 4;
                    paint2.setShader(new LinearGradient(f12, f13, f12, f14, iBarDataSet.getGradientColor(i15).getStartColor(), iBarDataSet.getGradientColor(i15).getEndColor(), Shader.TileMode.MIRROR));
                }
                float[] fArr3 = barBuffer.buffer;
                int i16 = i13 + 1;
                int i17 = i13 + 3;
                canvas.drawRect(fArr3[i13], fArr3[i16], fArr3[i14], fArr3[i17], this.mRenderPaint);
                if (z11) {
                    float[] fArr4 = barBuffer.buffer;
                    canvas.drawRect(fArr4[i13], fArr4[i16], fArr4[i14], fArr4[i17], this.mBarBorderPaint);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        float y11;
        float f11;
        float f12;
        float f13;
        BarData barData = this.mChart.getBarData();
        for (Highlight highlight : highlightArr) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iBarDataSet != null && iBarDataSet.isHighlightEnabled()) {
                BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(barEntry, iBarDataSet)) {
                    Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
                    this.mHighlightPaint.setColor(iBarDataSet.getHighLightColor());
                    this.mHighlightPaint.setAlpha(iBarDataSet.getHighLightAlpha());
                    if (!(highlight.getStackIndex() >= 0 && barEntry.isStacked())) {
                        y11 = barEntry.getY();
                        f11 = 0.0f;
                    } else if (this.mChart.isHighlightFullBarEnabled()) {
                        y11 = barEntry.getPositiveSum();
                        f11 = -barEntry.getNegativeSum();
                    } else {
                        Range range = barEntry.getRanges()[highlight.getStackIndex()];
                        f13 = range.from;
                        f12 = range.f3848to;
                        prepareBarHighlight(barEntry.getX(), f13, f12, barData.getBarWidth() / 2.0f, transformer);
                        setHighlightDrawPos(highlight, this.mBarRect);
                        canvas.drawRect(this.mBarRect, this.mHighlightPaint);
                    }
                    f12 = f11;
                    f13 = y11;
                    prepareBarHighlight(barEntry.getX(), f13, f12, barData.getBarWidth() / 2.0f, transformer);
                    setHighlightDrawPos(highlight, this.mBarRect);
                    canvas.drawRect(this.mBarRect, this.mHighlightPaint);
                }
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawValue(Canvas canvas, String str, float f11, float f12, int i11) {
        this.mValuePaint.setColor(i11);
        canvas.drawText(str, f11, f12, this.mValuePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawValues(Canvas canvas) {
        List list;
        MPPointF mPPointF;
        int i11;
        float f11;
        boolean z11;
        float[] fArr;
        Transformer transformer;
        int i12;
        float f12;
        int i13;
        BarEntry barEntry;
        float[] fArr2;
        float f13;
        float f14;
        float f15;
        BarEntry barEntry2;
        float f16;
        boolean z12;
        int i14;
        ValueFormatter valueFormatter;
        List list2;
        MPPointF mPPointF2;
        BarEntry barEntry3;
        float f17;
        if (isDrawingValuesAllowed(this.mChart)) {
            List dataSets = this.mChart.getBarData().getDataSets();
            float fConvertDpToPixel = Utils.convertDpToPixel(4.5f);
            boolean zIsDrawValueAboveBarEnabled = this.mChart.isDrawValueAboveBarEnabled();
            int i15 = 0;
            while (i15 < this.mChart.getBarData().getDataSetCount()) {
                IBarDataSet iBarDataSet = (IBarDataSet) dataSets.get(i15);
                if (shouldDrawValues(iBarDataSet)) {
                    applyValueTextStyle(iBarDataSet);
                    boolean zIsInverted = this.mChart.isInverted(iBarDataSet.getAxisDependency());
                    float fCalcTextHeight = Utils.calcTextHeight(this.mValuePaint, "8");
                    float f18 = zIsDrawValueAboveBarEnabled ? -fConvertDpToPixel : fCalcTextHeight + fConvertDpToPixel;
                    float f19 = zIsDrawValueAboveBarEnabled ? fCalcTextHeight + fConvertDpToPixel : -fConvertDpToPixel;
                    if (zIsInverted) {
                        f18 = (-f18) - fCalcTextHeight;
                        f19 = (-f19) - fCalcTextHeight;
                    }
                    float f21 = f18;
                    float f22 = f19;
                    BarBuffer barBuffer = this.mBarBuffers[i15];
                    float phaseY = this.mAnimator.getPhaseY();
                    ValueFormatter valueFormatter2 = iBarDataSet.getValueFormatter();
                    MPPointF mPPointF3 = MPPointF.getInstance(iBarDataSet.getIconsOffset());
                    mPPointF3.f3854x = Utils.convertDpToPixel(mPPointF3.f3854x);
                    mPPointF3.f3855y = Utils.convertDpToPixel(mPPointF3.f3855y);
                    if (iBarDataSet.isStacked()) {
                        list = dataSets;
                        mPPointF = mPPointF3;
                        Transformer transformer2 = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
                        int i16 = 0;
                        int length = 0;
                        while (i16 < iBarDataSet.getEntryCount() * this.mAnimator.getPhaseX()) {
                            BarEntry barEntry4 = (BarEntry) iBarDataSet.getEntryForIndex(i16);
                            float[] yVals = barEntry4.getYVals();
                            float[] fArr3 = barBuffer.buffer;
                            float f23 = (fArr3[length] + fArr3[length + 2]) / 2.0f;
                            int valueTextColor = iBarDataSet.getValueTextColor(i16);
                            if (yVals != null) {
                                BarEntry barEntry5 = barEntry4;
                                i11 = i16;
                                f11 = fConvertDpToPixel;
                                z11 = zIsDrawValueAboveBarEnabled;
                                fArr = yVals;
                                transformer = transformer2;
                                float f24 = f23;
                                int length2 = fArr.length * 2;
                                float[] fArr4 = new float[length2];
                                float f25 = -barEntry5.getNegativeSum();
                                float f26 = 0.0f;
                                int i17 = 0;
                                int i18 = 0;
                                while (i17 < length2) {
                                    float f27 = fArr[i18];
                                    if (f27 == 0.0f && (f26 == 0.0f || f25 == 0.0f)) {
                                        float f28 = f25;
                                        f25 = f27;
                                        f14 = f28;
                                    } else if (f27 >= 0.0f) {
                                        f26 += f27;
                                        f14 = f25;
                                        f25 = f26;
                                    } else {
                                        f14 = f25 - f27;
                                    }
                                    fArr4[i17 + 1] = f25 * phaseY;
                                    i17 += 2;
                                    i18++;
                                    f25 = f14;
                                }
                                transformer.pointValuesToPixel(fArr4);
                                int i19 = 0;
                                while (i19 < length2) {
                                    float f29 = fArr[i19 / 2];
                                    float f31 = fArr4[i19 + 1] + (((f29 > 0.0f ? 1 : (f29 == 0.0f ? 0 : -1)) == 0 && (f25 > 0.0f ? 1 : (f25 == 0.0f ? 0 : -1)) == 0 && (f26 > 0.0f ? 1 : (f26 == 0.0f ? 0 : -1)) > 0) || (f29 > 0.0f ? 1 : (f29 == 0.0f ? 0 : -1)) < 0 ? f22 : f21);
                                    int i21 = i19;
                                    if (!this.mViewPortHandler.isInBoundsRight(f24)) {
                                        break;
                                    }
                                    if (this.mViewPortHandler.isInBoundsY(f31) && this.mViewPortHandler.isInBoundsLeft(f24)) {
                                        if (iBarDataSet.isDrawValuesEnabled()) {
                                            BarEntry barEntry6 = barEntry5;
                                            f13 = f31;
                                            i13 = i21;
                                            barEntry = barEntry6;
                                            fArr2 = fArr4;
                                            i12 = length2;
                                            f12 = f24;
                                            drawValue(canvas, valueFormatter2.getBarStackedLabel(f29, barEntry6), f24, f13, valueTextColor);
                                        } else {
                                            f13 = f31;
                                            i12 = length2;
                                            f12 = f24;
                                            i13 = i21;
                                            barEntry = barEntry5;
                                            fArr2 = fArr4;
                                        }
                                        if (barEntry.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                            Drawable icon = barEntry.getIcon();
                                            Utils.drawImage(canvas, icon, (int) (f12 + mPPointF.f3854x), (int) (f13 + mPPointF.f3855y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                                        }
                                    } else {
                                        i12 = length2;
                                        f12 = f24;
                                        i13 = i21;
                                        barEntry = barEntry5;
                                        fArr2 = fArr4;
                                    }
                                    i19 = i13 + 2;
                                    fArr4 = fArr2;
                                    barEntry5 = barEntry;
                                    length2 = i12;
                                    f24 = f12;
                                }
                            } else {
                                if (!this.mViewPortHandler.isInBoundsRight(f23)) {
                                    break;
                                }
                                int i22 = length + 1;
                                if (this.mViewPortHandler.isInBoundsY(barBuffer.buffer[i22]) && this.mViewPortHandler.isInBoundsLeft(f23)) {
                                    if (iBarDataSet.isDrawValuesEnabled()) {
                                        f15 = f23;
                                        f11 = fConvertDpToPixel;
                                        fArr = yVals;
                                        barEntry2 = barEntry4;
                                        i11 = i16;
                                        z11 = zIsDrawValueAboveBarEnabled;
                                        transformer = transformer2;
                                        drawValue(canvas, valueFormatter2.getBarLabel(barEntry4), f15, barBuffer.buffer[i22] + (barEntry4.getY() >= 0.0f ? f21 : f22), valueTextColor);
                                    } else {
                                        f15 = f23;
                                        i11 = i16;
                                        f11 = fConvertDpToPixel;
                                        z11 = zIsDrawValueAboveBarEnabled;
                                        fArr = yVals;
                                        barEntry2 = barEntry4;
                                        transformer = transformer2;
                                    }
                                    if (barEntry2.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                        Drawable icon2 = barEntry2.getIcon();
                                        Utils.drawImage(canvas, icon2, (int) (mPPointF.f3854x + f15), (int) (barBuffer.buffer[i22] + (barEntry2.getY() >= 0.0f ? f21 : f22) + mPPointF.f3855y), icon2.getIntrinsicWidth(), icon2.getIntrinsicHeight());
                                    }
                                } else {
                                    transformer2 = transformer2;
                                    zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                                    fConvertDpToPixel = fConvertDpToPixel;
                                    i16 = i16;
                                }
                            }
                            length = fArr == null ? length + 4 : length + (fArr.length * 4);
                            i16 = i11 + 1;
                            transformer2 = transformer;
                            zIsDrawValueAboveBarEnabled = z11;
                            fConvertDpToPixel = f11;
                        }
                    } else {
                        int i23 = 0;
                        while (i23 < barBuffer.buffer.length * this.mAnimator.getPhaseX()) {
                            float[] fArr5 = barBuffer.buffer;
                            float f32 = (fArr5[i23] + fArr5[i23 + 2]) / 2.0f;
                            if (!this.mViewPortHandler.isInBoundsRight(f32)) {
                                break;
                            }
                            int i24 = i23 + 1;
                            if (this.mViewPortHandler.isInBoundsY(barBuffer.buffer[i24]) && this.mViewPortHandler.isInBoundsLeft(f32)) {
                                int i25 = i23 / 4;
                                BarEntry barEntry7 = (BarEntry) iBarDataSet.getEntryForIndex(i25);
                                float y11 = barEntry7.getY();
                                if (iBarDataSet.isDrawValuesEnabled()) {
                                    String barLabel = valueFormatter2.getBarLabel(barEntry7);
                                    float[] fArr6 = barBuffer.buffer;
                                    barEntry3 = barEntry7;
                                    f17 = f32;
                                    i14 = i23;
                                    list2 = dataSets;
                                    mPPointF2 = mPPointF3;
                                    float f33 = y11 >= 0.0f ? fArr6[i24] + f21 : fArr6[i23 + 3] + f22;
                                    valueFormatter = valueFormatter2;
                                    drawValue(canvas, barLabel, f17, f33, iBarDataSet.getValueTextColor(i25));
                                } else {
                                    barEntry3 = barEntry7;
                                    f17 = f32;
                                    i14 = i23;
                                    valueFormatter = valueFormatter2;
                                    list2 = dataSets;
                                    mPPointF2 = mPPointF3;
                                }
                                if (barEntry3.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                    Drawable icon3 = barEntry3.getIcon();
                                    Utils.drawImage(canvas, icon3, (int) (f17 + mPPointF2.f3854x), (int) ((y11 >= 0.0f ? barBuffer.buffer[i24] + f21 : barBuffer.buffer[i14 + 3] + f22) + mPPointF2.f3855y), icon3.getIntrinsicWidth(), icon3.getIntrinsicHeight());
                                }
                            } else {
                                i14 = i23;
                                valueFormatter = valueFormatter2;
                                list2 = dataSets;
                                mPPointF2 = mPPointF3;
                            }
                            i23 = i14 + 4;
                            mPPointF3 = mPPointF2;
                            valueFormatter2 = valueFormatter;
                            dataSets = list2;
                        }
                        list = dataSets;
                        mPPointF = mPPointF3;
                    }
                    f16 = fConvertDpToPixel;
                    z12 = zIsDrawValueAboveBarEnabled;
                    MPPointF.recycleInstance(mPPointF);
                } else {
                    list = dataSets;
                    f16 = fConvertDpToPixel;
                    z12 = zIsDrawValueAboveBarEnabled;
                }
                i15++;
                zIsDrawValueAboveBarEnabled = z12;
                dataSets = list;
                fConvertDpToPixel = f16;
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
        BarData barData = this.mChart.getBarData();
        this.mBarBuffers = new BarBuffer[barData.getDataSetCount()];
        for (int i11 = 0; i11 < this.mBarBuffers.length; i11++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i11);
            this.mBarBuffers[i11] = new BarBuffer(iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), barData.getDataSetCount(), iBarDataSet.isStacked());
        }
    }

    protected void prepareBarHighlight(float f11, float f12, float f13, float f14, Transformer transformer) {
        this.mBarRect.set(f11 - f14, f12, f11 + f14, f13);
        transformer.rectToPixelPhase(this.mBarRect, this.mAnimator.getPhaseY());
    }

    protected void setHighlightDrawPos(Highlight highlight, RectF rectF) {
        highlight.setDraw(rectF.centerX(), rectF.top);
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawExtras(Canvas canvas) {
    }
}
