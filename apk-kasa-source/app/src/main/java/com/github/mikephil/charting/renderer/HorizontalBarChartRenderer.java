package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.buffer.HorizontalBarBuffer;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.dataprovider.ChartInterface;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HorizontalBarChartRenderer extends BarChartRenderer {
    private RectF mBarShadowRectBuffer;

    public HorizontalBarChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.mBarShadowRectBuffer = new RectF();
        this.mValuePaint.setTextAlign(Paint.Align.LEFT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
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
                rectF.top = x11 - barWidth;
                rectF.bottom = x11 + barWidth;
                transformer.rectValueToPixel(rectF);
                if (this.mViewPortHandler.isInBoundsTop(this.mBarShadowRectBuffer.bottom)) {
                    if (!this.mViewPortHandler.isInBoundsBottom(this.mBarShadowRectBuffer.top)) {
                        break;
                    }
                    this.mBarShadowRectBuffer.left = this.mViewPortHandler.contentLeft();
                    this.mBarShadowRectBuffer.right = this.mViewPortHandler.contentRight();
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
            int i14 = i13 + 3;
            if (!this.mViewPortHandler.isInBoundsTop(barBuffer.buffer[i14])) {
                return;
            }
            int i15 = i13 + 1;
            if (this.mViewPortHandler.isInBoundsBottom(barBuffer.buffer[i15])) {
                if (!z12) {
                    this.mRenderPaint.setColor(iBarDataSet.getColor(i13 / 4));
                }
                float[] fArr = barBuffer.buffer;
                int i16 = i13 + 2;
                canvas.drawRect(fArr[i13], fArr[i15], fArr[i16], fArr[i14], this.mRenderPaint);
                if (z11) {
                    float[] fArr2 = barBuffer.buffer;
                    canvas.drawRect(fArr2[i13], fArr2[i15], fArr2[i16], fArr2[i14], this.mBarBorderPaint);
                }
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawValue(Canvas canvas, String str, float f11, float f12, int i11) {
        this.mValuePaint.setColor(i11);
        canvas.drawText(str, f11, f12, this.mValuePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawValues(Canvas canvas) {
        List list;
        int i11;
        MPPointF mPPointF;
        int i12;
        float f11;
        float[] fArr;
        float f12;
        int i13;
        float[] fArr2;
        float f13;
        float f14;
        BarEntry barEntry;
        int i14;
        List list2;
        int i15;
        float f15;
        MPPointF mPPointF2;
        BarBuffer barBuffer;
        ValueFormatter valueFormatter;
        if (isDrawingValuesAllowed(this.mChart)) {
            List dataSets = this.mChart.getBarData().getDataSets();
            float fConvertDpToPixel = Utils.convertDpToPixel(5.0f);
            boolean zIsDrawValueAboveBarEnabled = this.mChart.isDrawValueAboveBarEnabled();
            int i16 = 0;
            while (i16 < this.mChart.getBarData().getDataSetCount()) {
                IBarDataSet iBarDataSet = (IBarDataSet) dataSets.get(i16);
                if (shouldDrawValues(iBarDataSet)) {
                    boolean zIsInverted = this.mChart.isInverted(iBarDataSet.getAxisDependency());
                    applyValueTextStyle(iBarDataSet);
                    float f16 = 2.0f;
                    float fCalcTextHeight = Utils.calcTextHeight(this.mValuePaint, "10") / 2.0f;
                    ValueFormatter valueFormatter2 = iBarDataSet.getValueFormatter();
                    BarBuffer barBuffer2 = this.mBarBuffers[i16];
                    float phaseY = this.mAnimator.getPhaseY();
                    MPPointF mPPointF3 = MPPointF.getInstance(iBarDataSet.getIconsOffset());
                    mPPointF3.f3854x = Utils.convertDpToPixel(mPPointF3.f3854x);
                    mPPointF3.f3855y = Utils.convertDpToPixel(mPPointF3.f3855y);
                    if (iBarDataSet.isStacked()) {
                        list = dataSets;
                        i11 = i16;
                        mPPointF = mPPointF3;
                        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
                        int i17 = 0;
                        int length = 0;
                        while (i17 < iBarDataSet.getEntryCount() * this.mAnimator.getPhaseX()) {
                            BarEntry barEntry2 = (BarEntry) iBarDataSet.getEntryForIndex(i17);
                            int valueTextColor = iBarDataSet.getValueTextColor(i17);
                            float[] yVals = barEntry2.getYVals();
                            if (yVals == null) {
                                int i18 = length + 1;
                                if (!this.mViewPortHandler.isInBoundsTop(barBuffer2.buffer[i18])) {
                                    break;
                                }
                                if (this.mViewPortHandler.isInBoundsX(barBuffer2.buffer[length]) && this.mViewPortHandler.isInBoundsBottom(barBuffer2.buffer[i18])) {
                                    String barLabel = valueFormatter2.getBarLabel(barEntry2);
                                    float fCalcTextWidth = Utils.calcTextWidth(this.mValuePaint, barLabel);
                                    float f17 = zIsDrawValueAboveBarEnabled ? fConvertDpToPixel : -(fCalcTextWidth + fConvertDpToPixel);
                                    float f18 = zIsDrawValueAboveBarEnabled ? -(fCalcTextWidth + fConvertDpToPixel) : fConvertDpToPixel;
                                    if (zIsInverted) {
                                        f17 = (-f17) - fCalcTextWidth;
                                        f18 = (-f18) - fCalcTextWidth;
                                    }
                                    float f19 = f17;
                                    float f21 = f18;
                                    if (iBarDataSet.isDrawValuesEnabled()) {
                                        float f22 = barBuffer2.buffer[length + 2] + (barEntry2.getY() >= 0.0f ? f19 : f21);
                                        float f23 = barBuffer2.buffer[i18] + fCalcTextHeight;
                                        f11 = fCalcTextHeight;
                                        fArr = yVals;
                                        barEntry = barEntry2;
                                        i12 = i17;
                                        drawValue(canvas, barLabel, f22, f23, valueTextColor);
                                    } else {
                                        i12 = i17;
                                        f11 = fCalcTextHeight;
                                        fArr = yVals;
                                        barEntry = barEntry2;
                                    }
                                    if (barEntry.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                        Drawable icon = barEntry.getIcon();
                                        float f24 = barBuffer2.buffer[length + 2];
                                        if (barEntry.getY() < 0.0f) {
                                            f19 = f21;
                                        }
                                        Utils.drawImage(canvas, icon, (int) (f24 + f19 + mPPointF.f3854x), (int) (barBuffer2.buffer[i18] + mPPointF.f3855y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                                    }
                                }
                            } else {
                                i12 = i17;
                                f11 = fCalcTextHeight;
                                fArr = yVals;
                                int length2 = fArr.length * 2;
                                float[] fArr3 = new float[length2];
                                float f25 = -barEntry2.getNegativeSum();
                                float f26 = 0.0f;
                                int i19 = 0;
                                int i21 = 0;
                                while (i19 < length2) {
                                    float f27 = fArr[i21];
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
                                    fArr3[i19] = f25 * phaseY;
                                    i19 += 2;
                                    i21++;
                                    f25 = f14;
                                }
                                transformer.pointValuesToPixel(fArr3);
                                int i22 = 0;
                                while (i22 < length2) {
                                    float f29 = fArr[i22 / 2];
                                    String barStackedLabel = valueFormatter2.getBarStackedLabel(f29, barEntry2);
                                    float fCalcTextWidth2 = Utils.calcTextWidth(this.mValuePaint, barStackedLabel);
                                    float f31 = zIsDrawValueAboveBarEnabled ? fConvertDpToPixel : -(fCalcTextWidth2 + fConvertDpToPixel);
                                    int i23 = length2;
                                    float f32 = zIsDrawValueAboveBarEnabled ? -(fCalcTextWidth2 + fConvertDpToPixel) : fConvertDpToPixel;
                                    if (zIsInverted) {
                                        f31 = (-f31) - fCalcTextWidth2;
                                        f32 = (-f32) - fCalcTextWidth2;
                                    }
                                    boolean z11 = (f29 == 0.0f && f25 == 0.0f && f26 > 0.0f) || f29 < 0.0f;
                                    float f33 = fArr3[i22];
                                    if (z11) {
                                        f31 = f32;
                                    }
                                    float f34 = f33 + f31;
                                    float[] fArr4 = barBuffer2.buffer;
                                    float f35 = (fArr4[length + 1] + fArr4[length + 3]) / 2.0f;
                                    if (!this.mViewPortHandler.isInBoundsTop(f35)) {
                                        break;
                                    }
                                    if (this.mViewPortHandler.isInBoundsX(f34) && this.mViewPortHandler.isInBoundsBottom(f35)) {
                                        if (iBarDataSet.isDrawValuesEnabled()) {
                                            f12 = f35;
                                            i13 = i22;
                                            fArr2 = fArr3;
                                            f13 = f34;
                                            drawValue(canvas, barStackedLabel, f34, f35 + f11, valueTextColor);
                                        } else {
                                            f12 = f35;
                                            i13 = i22;
                                            fArr2 = fArr3;
                                            f13 = f34;
                                        }
                                        if (barEntry2.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                            Drawable icon2 = barEntry2.getIcon();
                                            Utils.drawImage(canvas, icon2, (int) (f13 + mPPointF.f3854x), (int) (f12 + mPPointF.f3855y), icon2.getIntrinsicWidth(), icon2.getIntrinsicHeight());
                                        }
                                    } else {
                                        i13 = i22;
                                        fArr2 = fArr3;
                                    }
                                    i22 = i13 + 2;
                                    length2 = i23;
                                    fArr3 = fArr2;
                                }
                            }
                            length = fArr == null ? length + 4 : length + (fArr.length * 4);
                            i17 = i12 + 1;
                            fCalcTextHeight = f11;
                        }
                    } else {
                        int i24 = 0;
                        while (i24 < barBuffer2.buffer.length * this.mAnimator.getPhaseX()) {
                            float[] fArr5 = barBuffer2.buffer;
                            int i25 = i24 + 1;
                            float f36 = fArr5[i25];
                            float f37 = (fArr5[i24 + 3] + f36) / f16;
                            if (!this.mViewPortHandler.isInBoundsTop(f36)) {
                                break;
                            }
                            if (this.mViewPortHandler.isInBoundsX(barBuffer2.buffer[i24]) && this.mViewPortHandler.isInBoundsBottom(barBuffer2.buffer[i25])) {
                                BarEntry barEntry3 = (BarEntry) iBarDataSet.getEntryForIndex(i24 / 4);
                                float y11 = barEntry3.getY();
                                String barLabel2 = valueFormatter2.getBarLabel(barEntry3);
                                float fCalcTextWidth3 = Utils.calcTextWidth(this.mValuePaint, barLabel2);
                                float f38 = zIsDrawValueAboveBarEnabled ? fConvertDpToPixel : -(fCalcTextWidth3 + fConvertDpToPixel);
                                float f39 = zIsDrawValueAboveBarEnabled ? -(fCalcTextWidth3 + fConvertDpToPixel) : fConvertDpToPixel;
                                if (zIsInverted) {
                                    f38 = (-f38) - fCalcTextWidth3;
                                    f39 = (-f39) - fCalcTextWidth3;
                                }
                                float f41 = f38;
                                float f42 = f39;
                                if (iBarDataSet.isDrawValuesEnabled()) {
                                    float f43 = barBuffer2.buffer[i24 + 2];
                                    float f44 = y11 >= 0.0f ? f41 : f42;
                                    i14 = i24;
                                    list2 = dataSets;
                                    mPPointF2 = mPPointF3;
                                    f15 = f42;
                                    barBuffer = barBuffer2;
                                    i15 = i16;
                                    valueFormatter = valueFormatter2;
                                    drawValue(canvas, barLabel2, f43 + f44, f37 + fCalcTextHeight, iBarDataSet.getValueTextColor(i24 / 2));
                                } else {
                                    i14 = i24;
                                    list2 = dataSets;
                                    i15 = i16;
                                    f15 = f42;
                                    mPPointF2 = mPPointF3;
                                    barBuffer = barBuffer2;
                                    valueFormatter = valueFormatter2;
                                }
                                if (barEntry3.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                    Drawable icon3 = barEntry3.getIcon();
                                    float f45 = barBuffer.buffer[i14 + 2];
                                    if (y11 < 0.0f) {
                                        f41 = f15;
                                    }
                                    Utils.drawImage(canvas, icon3, (int) (f45 + f41 + mPPointF2.f3854x), (int) (f37 + mPPointF2.f3855y), icon3.getIntrinsicWidth(), icon3.getIntrinsicHeight());
                                }
                            } else {
                                i14 = i24;
                                barBuffer = barBuffer2;
                                list2 = dataSets;
                                i15 = i16;
                                mPPointF2 = mPPointF3;
                                valueFormatter = valueFormatter2;
                            }
                            i24 = i14 + 4;
                            mPPointF3 = mPPointF2;
                            valueFormatter2 = valueFormatter;
                            barBuffer2 = barBuffer;
                            dataSets = list2;
                            i16 = i15;
                            f16 = 2.0f;
                        }
                        list = dataSets;
                        i11 = i16;
                        mPPointF = mPPointF3;
                    }
                    MPPointF.recycleInstance(mPPointF);
                } else {
                    list = dataSets;
                    i11 = i16;
                }
                i16 = i11 + 1;
                dataSets = list;
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
        BarData barData = this.mChart.getBarData();
        this.mBarBuffers = new HorizontalBarBuffer[barData.getDataSetCount()];
        for (int i11 = 0; i11 < this.mBarBuffers.length; i11++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i11);
            this.mBarBuffers[i11] = new HorizontalBarBuffer(iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), barData.getDataSetCount(), iBarDataSet.isStacked());
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    protected boolean isDrawingValuesAllowed(ChartInterface chartInterface) {
        return ((float) chartInterface.getData().getEntryCount()) < ((float) chartInterface.getMaxVisibleCount()) * this.mViewPortHandler.getScaleY();
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    protected void prepareBarHighlight(float f11, float f12, float f13, float f14, Transformer transformer) {
        this.mBarRect.set(f12, f11 - f14, f13, f11 + f14);
        transformer.rectToPixelPhaseHorizontal(this.mBarRect, this.mAnimator.getPhaseY());
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    protected void setHighlightDrawPos(Highlight highlight, RectF rectF) {
        highlight.setDraw(rectF.centerY(), rectF.right);
    }
}
