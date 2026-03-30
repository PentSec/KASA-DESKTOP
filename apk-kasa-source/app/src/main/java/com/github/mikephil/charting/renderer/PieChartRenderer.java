package com.github.mikephil.charting.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IPieDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class PieChartRenderer extends DataRenderer {
    protected Canvas mBitmapCanvas;
    private RectF mCenterTextLastBounds;
    private CharSequence mCenterTextLastValue;
    private StaticLayout mCenterTextLayout;
    private TextPaint mCenterTextPaint;
    protected PieChart mChart;
    protected WeakReference<Bitmap> mDrawBitmap;
    protected Path mDrawCenterTextPathBuffer;
    protected RectF mDrawHighlightedRectF;
    private Paint mEntryLabelsPaint;
    private Path mHoleCirclePath;
    protected Paint mHolePaint;
    private RectF mInnerRectBuffer;
    private Path mPathBuffer;
    private RectF[] mRectBuffer;
    protected Paint mTransparentCirclePaint;
    protected Paint mValueLinePaint;

    public PieChartRenderer(PieChart pieChart, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(chartAnimator, viewPortHandler);
        this.mCenterTextLastBounds = new RectF();
        this.mRectBuffer = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.mPathBuffer = new Path();
        this.mInnerRectBuffer = new RectF();
        this.mHoleCirclePath = new Path();
        this.mDrawCenterTextPathBuffer = new Path();
        this.mDrawHighlightedRectF = new RectF();
        this.mChart = pieChart;
        Paint paint = new Paint(1);
        this.mHolePaint = paint;
        paint.setColor(-1);
        this.mHolePaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mTransparentCirclePaint = paint2;
        paint2.setColor(-1);
        this.mTransparentCirclePaint.setStyle(Paint.Style.FILL);
        this.mTransparentCirclePaint.setAlpha(105);
        TextPaint textPaint = new TextPaint(1);
        this.mCenterTextPaint = textPaint;
        textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mCenterTextPaint.setTextSize(Utils.convertDpToPixel(12.0f));
        this.mValuePaint.setTextSize(Utils.convertDpToPixel(13.0f));
        this.mValuePaint.setColor(-1);
        this.mValuePaint.setTextAlign(Paint.Align.CENTER);
        Paint paint3 = new Paint(1);
        this.mEntryLabelsPaint = paint3;
        paint3.setColor(-1);
        this.mEntryLabelsPaint.setTextAlign(Paint.Align.CENTER);
        this.mEntryLabelsPaint.setTextSize(Utils.convertDpToPixel(13.0f));
        Paint paint4 = new Paint(1);
        this.mValueLinePaint = paint4;
        paint4.setStyle(Paint.Style.STROKE);
    }

    protected float calculateMinimumRadiusForSpacedSlice(MPPointF mPPointF, float f11, float f12, float f13, float f14, float f15, float f16) {
        double d11 = (f15 + f16) * 0.017453292f;
        float fCos = mPPointF.f3854x + (((float) Math.cos(d11)) * f11);
        float fSin = mPPointF.f3855y + (((float) Math.sin(d11)) * f11);
        double d12 = (f15 + (f16 / 2.0f)) * 0.017453292f;
        return (float) (((double) (f11 - ((float) ((Math.sqrt(Math.pow(fCos - f13, 2.0d) + Math.pow(fSin - f14, 2.0d)) / 2.0d) * Math.tan(((180.0d - ((double) f12)) / 2.0d) * 0.017453292519943295d))))) - Math.sqrt(Math.pow((mPPointF.f3854x + (((float) Math.cos(d12)) * f11)) - ((fCos + f13) / 2.0f), 2.0d) + Math.pow((mPPointF.f3855y + (((float) Math.sin(d12)) * f11)) - ((fSin + f14) / 2.0f), 2.0d)));
    }

    protected void drawCenterText(Canvas canvas) {
        MPPointF mPPointF;
        CharSequence centerText = this.mChart.getCenterText();
        if (!this.mChart.isDrawCenterTextEnabled() || centerText == null) {
            return;
        }
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        MPPointF centerTextOffset = this.mChart.getCenterTextOffset();
        float f11 = centerCircleBox.f3854x + centerTextOffset.f3854x;
        float f12 = centerCircleBox.f3855y + centerTextOffset.f3855y;
        float radius = (!this.mChart.isDrawHoleEnabled() || this.mChart.isDrawSlicesUnderHoleEnabled()) ? this.mChart.getRadius() : this.mChart.getRadius() * (this.mChart.getHoleRadius() / 100.0f);
        RectF[] rectFArr = this.mRectBuffer;
        RectF rectF = rectFArr[0];
        rectF.left = f11 - radius;
        rectF.top = f12 - radius;
        rectF.right = f11 + radius;
        rectF.bottom = f12 + radius;
        RectF rectF2 = rectFArr[1];
        rectF2.set(rectF);
        float centerTextRadiusPercent = this.mChart.getCenterTextRadiusPercent() / 100.0f;
        if (centerTextRadiusPercent > 0.0d) {
            rectF2.inset((rectF2.width() - (rectF2.width() * centerTextRadiusPercent)) / 2.0f, (rectF2.height() - (rectF2.height() * centerTextRadiusPercent)) / 2.0f);
        }
        if (centerText.equals(this.mCenterTextLastValue) && rectF2.equals(this.mCenterTextLastBounds)) {
            mPPointF = centerTextOffset;
        } else {
            this.mCenterTextLastBounds.set(rectF2);
            this.mCenterTextLastValue = centerText;
            mPPointF = centerTextOffset;
            this.mCenterTextLayout = new StaticLayout(centerText, 0, centerText.length(), this.mCenterTextPaint, (int) Math.max(Math.ceil(this.mCenterTextLastBounds.width()), 1.0d), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        float height = this.mCenterTextLayout.getHeight();
        canvas.save();
        Path path = this.mDrawCenterTextPathBuffer;
        path.reset();
        path.addOval(rectF, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.translate(rectF2.left, rectF2.top + ((rectF2.height() - height) / 2.0f));
        this.mCenterTextLayout.draw(canvas);
        canvas.restore();
        MPPointF.recycleInstance(centerCircleBox);
        MPPointF.recycleInstance(mPPointF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas canvas) {
        int chartWidth = (int) this.mViewPortHandler.getChartWidth();
        int chartHeight = (int) this.mViewPortHandler.getChartHeight();
        WeakReference<Bitmap> weakReference = this.mDrawBitmap;
        Bitmap bitmapCreateBitmap = weakReference == null ? null : weakReference.get();
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() != chartWidth || bitmapCreateBitmap.getHeight() != chartHeight) {
            if (chartWidth <= 0 || chartHeight <= 0) {
                return;
            }
            bitmapCreateBitmap = Bitmap.createBitmap(chartWidth, chartHeight, Bitmap.Config.ARGB_4444);
            this.mDrawBitmap = new WeakReference<>(bitmapCreateBitmap);
            this.mBitmapCanvas = new Canvas(bitmapCreateBitmap);
        }
        bitmapCreateBitmap.eraseColor(0);
        for (IPieDataSet iPieDataSet : ((PieData) this.mChart.getData()).getDataSets()) {
            if (iPieDataSet.isVisible() && iPieDataSet.getEntryCount() > 0) {
                drawDataSet(canvas, iPieDataSet);
            }
        }
    }

    protected void drawDataSet(Canvas canvas, IPieDataSet iPieDataSet) {
        int i11;
        int i12;
        int i13;
        float f11;
        float f12;
        float[] fArr;
        float f13;
        float f14;
        int i14;
        RectF rectF;
        RectF rectF2;
        MPPointF mPPointF;
        float f15;
        MPPointF mPPointF2;
        int i15;
        float fMax;
        MPPointF mPPointF3;
        IPieDataSet iPieDataSet2 = iPieDataSet;
        float rotationAngle = this.mChart.getRotationAngle();
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        RectF circleBox = this.mChart.getCircleBox();
        int entryCount = iPieDataSet.getEntryCount();
        float[] drawAngles = this.mChart.getDrawAngles();
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        float radius = this.mChart.getRadius();
        boolean z11 = this.mChart.isDrawHoleEnabled() && !this.mChart.isDrawSlicesUnderHoleEnabled();
        float holeRadius = z11 ? (this.mChart.getHoleRadius() / 100.0f) * radius : 0.0f;
        float holeRadius2 = (radius - ((this.mChart.getHoleRadius() * radius) / 100.0f)) / 2.0f;
        RectF rectF3 = new RectF();
        boolean z12 = z11 && this.mChart.isDrawRoundedSlicesEnabled();
        int i16 = 0;
        for (int i17 = 0; i17 < entryCount; i17++) {
            if (Math.abs(iPieDataSet2.getEntryForIndex(i17).getY()) > Utils.FLOAT_EPSILON) {
                i16++;
            }
        }
        float sliceSpace = i16 <= 1 ? 0.0f : getSliceSpace(iPieDataSet2);
        int i18 = 0;
        float f16 = 0.0f;
        while (i18 < entryCount) {
            float f17 = drawAngles[i18];
            float fAbs = Math.abs(iPieDataSet2.getEntryForIndex(i18).getY());
            float f18 = Utils.FLOAT_EPSILON;
            if (fAbs > f18 && (!this.mChart.needsHighlight(i18) || z12)) {
                boolean z13 = sliceSpace > 0.0f && f17 <= 180.0f;
                i11 = entryCount;
                this.mRenderPaint.setColor(iPieDataSet2.getColor(i18));
                float f19 = i16 == 1 ? 0.0f : sliceSpace / (radius * 0.017453292f);
                float f21 = rotationAngle + ((f16 + (f19 / 2.0f)) * phaseY);
                float f22 = (f17 - f19) * phaseY;
                float f23 = f22 < 0.0f ? 0.0f : f22;
                this.mPathBuffer.reset();
                if (z12) {
                    float f24 = radius - holeRadius2;
                    i12 = i18;
                    i13 = i16;
                    double d11 = f21 * 0.017453292f;
                    f11 = rotationAngle;
                    f12 = phaseX;
                    float fCos = centerCircleBox.f3854x + (((float) Math.cos(d11)) * f24);
                    float fSin = centerCircleBox.f3855y + (f24 * ((float) Math.sin(d11)));
                    rectF3.set(fCos - holeRadius2, fSin - holeRadius2, fCos + holeRadius2, fSin + holeRadius2);
                } else {
                    i12 = i18;
                    i13 = i16;
                    f11 = rotationAngle;
                    f12 = phaseX;
                }
                double d12 = f21 * 0.017453292f;
                float f25 = holeRadius;
                float fCos2 = centerCircleBox.f3854x + (((float) Math.cos(d12)) * radius);
                float fSin2 = centerCircleBox.f3855y + (((float) Math.sin(d12)) * radius);
                if (f23 < 360.0f || f23 % 360.0f > f18) {
                    fArr = drawAngles;
                    if (z12) {
                        this.mPathBuffer.arcTo(rectF3, f21 + 180.0f, -180.0f);
                    }
                    this.mPathBuffer.arcTo(circleBox, f21, f23);
                } else {
                    fArr = drawAngles;
                    this.mPathBuffer.addCircle(centerCircleBox.f3854x, centerCircleBox.f3855y, radius, Path.Direction.CW);
                }
                RectF rectF4 = this.mInnerRectBuffer;
                float f26 = centerCircleBox.f3854x;
                float f27 = centerCircleBox.f3855y;
                RectF rectF5 = rectF3;
                rectF4.set(f26 - f25, f27 - f25, f26 + f25, f27 + f25);
                if (!z11) {
                    f13 = radius;
                    f14 = f25;
                    i14 = i13;
                    rectF = rectF5;
                    rectF2 = circleBox;
                    mPPointF = centerCircleBox;
                    f15 = 360.0f;
                } else if (f25 > 0.0f || z13) {
                    if (z13) {
                        i14 = i13;
                        rectF2 = circleBox;
                        f14 = f25;
                        i15 = 1;
                        f13 = radius;
                        mPPointF2 = centerCircleBox;
                        float fCalculateMinimumRadiusForSpacedSlice = calculateMinimumRadiusForSpacedSlice(centerCircleBox, radius, f17 * phaseY, fCos2, fSin2, f21, f23);
                        if (fCalculateMinimumRadiusForSpacedSlice < 0.0f) {
                            fCalculateMinimumRadiusForSpacedSlice = -fCalculateMinimumRadiusForSpacedSlice;
                        }
                        fMax = Math.max(f14, fCalculateMinimumRadiusForSpacedSlice);
                    } else {
                        f13 = radius;
                        mPPointF2 = centerCircleBox;
                        f14 = f25;
                        i14 = i13;
                        rectF2 = circleBox;
                        i15 = 1;
                        fMax = f14;
                    }
                    float f28 = (i14 == i15 || fMax == 0.0f) ? 0.0f : sliceSpace / (fMax * 0.017453292f);
                    float f29 = f11 + ((f16 + (f28 / 2.0f)) * phaseY);
                    float f31 = (f17 - f28) * phaseY;
                    if (f31 < 0.0f) {
                        f31 = 0.0f;
                    }
                    float f32 = f29 + f31;
                    if (f23 < 360.0f || f23 % 360.0f > f18) {
                        if (z12) {
                            float f33 = f13 - holeRadius2;
                            double d13 = 0.017453292f * f32;
                            mPPointF3 = mPPointF2;
                            float fCos3 = mPPointF2.f3854x + (((float) Math.cos(d13)) * f33);
                            float fSin3 = mPPointF3.f3855y + (f33 * ((float) Math.sin(d13)));
                            rectF = rectF5;
                            rectF.set(fCos3 - holeRadius2, fSin3 - holeRadius2, fCos3 + holeRadius2, fSin3 + holeRadius2);
                            this.mPathBuffer.arcTo(rectF, f32, 180.0f);
                        } else {
                            mPPointF3 = mPPointF2;
                            rectF = rectF5;
                            double d14 = f32 * 0.017453292f;
                            this.mPathBuffer.lineTo(mPPointF3.f3854x + (((float) Math.cos(d14)) * fMax), mPPointF3.f3855y + (fMax * ((float) Math.sin(d14))));
                        }
                        this.mPathBuffer.arcTo(this.mInnerRectBuffer, f32, -f31);
                    } else {
                        this.mPathBuffer.addCircle(mPPointF2.f3854x, mPPointF2.f3855y, fMax, Path.Direction.CCW);
                        mPPointF3 = mPPointF2;
                        rectF = rectF5;
                    }
                    mPPointF = mPPointF3;
                    this.mPathBuffer.close();
                    this.mBitmapCanvas.drawPath(this.mPathBuffer, this.mRenderPaint);
                    f16 += f17 * f12;
                } else {
                    f13 = radius;
                    f14 = f25;
                    i14 = i13;
                    rectF = rectF5;
                    f15 = 360.0f;
                    rectF2 = circleBox;
                    mPPointF = centerCircleBox;
                }
                if (f23 % f15 > f18) {
                    if (z13) {
                        float fCalculateMinimumRadiusForSpacedSlice2 = calculateMinimumRadiusForSpacedSlice(mPPointF, f13, f17 * phaseY, fCos2, fSin2, f21, f23);
                        double d15 = 0.017453292f * (f21 + (f23 / 2.0f));
                        this.mPathBuffer.lineTo(mPPointF.f3854x + (((float) Math.cos(d15)) * fCalculateMinimumRadiusForSpacedSlice2), mPPointF.f3855y + (fCalculateMinimumRadiusForSpacedSlice2 * ((float) Math.sin(d15))));
                    } else {
                        this.mPathBuffer.lineTo(mPPointF.f3854x, mPPointF.f3855y);
                    }
                }
                this.mPathBuffer.close();
                this.mBitmapCanvas.drawPath(this.mPathBuffer, this.mRenderPaint);
                f16 += f17 * f12;
            } else {
                f16 += f17 * phaseX;
                i12 = i18;
                f13 = radius;
                f11 = rotationAngle;
                f12 = phaseX;
                rectF2 = circleBox;
                i11 = entryCount;
                fArr = drawAngles;
                i14 = i16;
                rectF = rectF3;
                f14 = holeRadius;
                mPPointF = centerCircleBox;
            }
            i18 = i12 + 1;
            iPieDataSet2 = iPieDataSet;
            holeRadius = f14;
            rectF3 = rectF;
            centerCircleBox = mPPointF;
            i16 = i14;
            radius = f13;
            entryCount = i11;
            circleBox = rectF2;
            rotationAngle = f11;
            phaseX = f12;
            drawAngles = fArr;
        }
        MPPointF.recycleInstance(centerCircleBox);
    }

    protected void drawEntryLabel(Canvas canvas, String str, float f11, float f12) {
        canvas.drawText(str, f11, f12, this.mEntryLabelsPaint);
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawExtras(Canvas canvas) {
        drawHole(canvas);
        canvas.drawBitmap(this.mDrawBitmap.get(), 0.0f, 0.0f, (Paint) null);
        drawCenterText(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        int i11;
        RectF rectF;
        float f11;
        float[] fArr;
        boolean z11;
        float f12;
        float f13;
        MPPointF mPPointF;
        IPieDataSet dataSetByIndex;
        float f14;
        int i12;
        float[] fArr2;
        float f15;
        int i13;
        float fCalculateMinimumRadiusForSpacedSlice;
        float fMax;
        Highlight[] highlightArr2 = highlightArr;
        boolean z12 = this.mChart.isDrawHoleEnabled() && !this.mChart.isDrawSlicesUnderHoleEnabled();
        if (z12 && this.mChart.isDrawRoundedSlicesEnabled()) {
            return;
        }
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        float rotationAngle = this.mChart.getRotationAngle();
        float[] drawAngles = this.mChart.getDrawAngles();
        float[] absoluteAngles = this.mChart.getAbsoluteAngles();
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        float radius = this.mChart.getRadius();
        float holeRadius = z12 ? (this.mChart.getHoleRadius() / 100.0f) * radius : 0.0f;
        RectF rectF2 = this.mDrawHighlightedRectF;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        int i14 = 0;
        while (i14 < highlightArr2.length) {
            int x11 = (int) highlightArr2[i14].getX();
            if (x11 < drawAngles.length && (dataSetByIndex = ((PieData) this.mChart.getData()).getDataSetByIndex(highlightArr2[i14].getDataSetIndex())) != null && dataSetByIndex.isHighlightEnabled()) {
                int entryCount = dataSetByIndex.getEntryCount();
                int i15 = 0;
                for (int i16 = 0; i16 < entryCount; i16++) {
                    if (Math.abs(dataSetByIndex.getEntryForIndex(i16).getY()) > Utils.FLOAT_EPSILON) {
                        i15++;
                    }
                }
                if (x11 == 0) {
                    i12 = 1;
                    f14 = 0.0f;
                } else {
                    f14 = absoluteAngles[x11 - 1] * phaseX;
                    i12 = 1;
                }
                float sliceSpace = i15 <= i12 ? 0.0f : dataSetByIndex.getSliceSpace();
                float f16 = drawAngles[x11];
                float selectionShift = dataSetByIndex.getSelectionShift();
                int i17 = i14;
                float f17 = radius + selectionShift;
                float f18 = holeRadius;
                rectF2.set(this.mChart.getCircleBox());
                float f19 = -selectionShift;
                rectF2.inset(f19, f19);
                boolean z13 = sliceSpace > 0.0f && f16 <= 180.0f;
                this.mRenderPaint.setColor(dataSetByIndex.getColor(x11));
                float f21 = i15 == 1 ? 0.0f : sliceSpace / (radius * 0.017453292f);
                float f22 = i15 == 1 ? 0.0f : sliceSpace / (f17 * 0.017453292f);
                float f23 = rotationAngle + (((f21 / 2.0f) + f14) * phaseY);
                float f24 = (f16 - f21) * phaseY;
                float f25 = f24 < 0.0f ? 0.0f : f24;
                float f26 = (((f22 / 2.0f) + f14) * phaseY) + rotationAngle;
                float f27 = (f16 - f22) * phaseY;
                if (f27 < 0.0f) {
                    f27 = 0.0f;
                }
                this.mPathBuffer.reset();
                if (f25 < 360.0f || f25 % 360.0f > Utils.FLOAT_EPSILON) {
                    fArr2 = drawAngles;
                    f15 = f14;
                    double d11 = f26 * 0.017453292f;
                    i13 = i15;
                    z11 = z12;
                    this.mPathBuffer.moveTo(centerCircleBox.f3854x + (((float) Math.cos(d11)) * f17), centerCircleBox.f3855y + (f17 * ((float) Math.sin(d11))));
                    this.mPathBuffer.arcTo(rectF2, f26, f27);
                } else {
                    this.mPathBuffer.addCircle(centerCircleBox.f3854x, centerCircleBox.f3855y, f17, Path.Direction.CW);
                    fArr2 = drawAngles;
                    f15 = f14;
                    i13 = i15;
                    z11 = z12;
                }
                if (z13) {
                    double d12 = f23 * 0.017453292f;
                    i11 = i17;
                    rectF = rectF2;
                    f11 = f18;
                    mPPointF = centerCircleBox;
                    fArr = fArr2;
                    fCalculateMinimumRadiusForSpacedSlice = calculateMinimumRadiusForSpacedSlice(centerCircleBox, radius, f16 * phaseY, (((float) Math.cos(d12)) * radius) + centerCircleBox.f3854x, centerCircleBox.f3855y + (((float) Math.sin(d12)) * radius), f23, f25);
                } else {
                    rectF = rectF2;
                    mPPointF = centerCircleBox;
                    i11 = i17;
                    f11 = f18;
                    fArr = fArr2;
                    fCalculateMinimumRadiusForSpacedSlice = 0.0f;
                }
                RectF rectF3 = this.mInnerRectBuffer;
                float f28 = mPPointF.f3854x;
                float f29 = mPPointF.f3855y;
                rectF3.set(f28 - f11, f29 - f11, f28 + f11, f29 + f11);
                if (!z11 || (f11 <= 0.0f && !z13)) {
                    f12 = phaseX;
                    f13 = phaseY;
                    if (f25 % 360.0f > Utils.FLOAT_EPSILON) {
                        if (z13) {
                            double d13 = (f23 + (f25 / 2.0f)) * 0.017453292f;
                            this.mPathBuffer.lineTo(mPPointF.f3854x + (((float) Math.cos(d13)) * fCalculateMinimumRadiusForSpacedSlice), mPPointF.f3855y + (fCalculateMinimumRadiusForSpacedSlice * ((float) Math.sin(d13))));
                        } else {
                            this.mPathBuffer.lineTo(mPPointF.f3854x, mPPointF.f3855y);
                        }
                    }
                } else {
                    if (z13) {
                        if (fCalculateMinimumRadiusForSpacedSlice < 0.0f) {
                            fCalculateMinimumRadiusForSpacedSlice = -fCalculateMinimumRadiusForSpacedSlice;
                        }
                        fMax = Math.max(f11, fCalculateMinimumRadiusForSpacedSlice);
                    } else {
                        fMax = f11;
                    }
                    float f31 = (i13 == 1 || fMax == 0.0f) ? 0.0f : sliceSpace / (fMax * 0.017453292f);
                    float f32 = ((f15 + (f31 / 2.0f)) * phaseY) + rotationAngle;
                    float f33 = (f16 - f31) * phaseY;
                    if (f33 < 0.0f) {
                        f33 = 0.0f;
                    }
                    float f34 = f32 + f33;
                    if (f25 < 360.0f || f25 % 360.0f > Utils.FLOAT_EPSILON) {
                        double d14 = f34 * 0.017453292f;
                        f12 = phaseX;
                        f13 = phaseY;
                        this.mPathBuffer.lineTo(mPPointF.f3854x + (((float) Math.cos(d14)) * fMax), mPPointF.f3855y + (fMax * ((float) Math.sin(d14))));
                        this.mPathBuffer.arcTo(this.mInnerRectBuffer, f34, -f33);
                    } else {
                        this.mPathBuffer.addCircle(mPPointF.f3854x, mPPointF.f3855y, fMax, Path.Direction.CCW);
                        f12 = phaseX;
                        f13 = phaseY;
                    }
                }
                this.mPathBuffer.close();
                this.mBitmapCanvas.drawPath(this.mPathBuffer, this.mRenderPaint);
            } else {
                i11 = i14;
                rectF = rectF2;
                f11 = holeRadius;
                fArr = drawAngles;
                z11 = z12;
                f12 = phaseX;
                f13 = phaseY;
                mPPointF = centerCircleBox;
            }
            i14 = i11 + 1;
            phaseX = f12;
            rectF2 = rectF;
            holeRadius = f11;
            centerCircleBox = mPPointF;
            phaseY = f13;
            drawAngles = fArr;
            z12 = z11;
            highlightArr2 = highlightArr;
        }
        MPPointF.recycleInstance(centerCircleBox);
    }

    protected void drawHole(Canvas canvas) {
        if (!this.mChart.isDrawHoleEnabled() || this.mBitmapCanvas == null) {
            return;
        }
        float radius = this.mChart.getRadius();
        float holeRadius = (this.mChart.getHoleRadius() / 100.0f) * radius;
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        if (Color.alpha(this.mHolePaint.getColor()) > 0) {
            this.mBitmapCanvas.drawCircle(centerCircleBox.f3854x, centerCircleBox.f3855y, holeRadius, this.mHolePaint);
        }
        if (Color.alpha(this.mTransparentCirclePaint.getColor()) > 0 && this.mChart.getTransparentCircleRadius() > this.mChart.getHoleRadius()) {
            int alpha = this.mTransparentCirclePaint.getAlpha();
            float transparentCircleRadius = radius * (this.mChart.getTransparentCircleRadius() / 100.0f);
            this.mTransparentCirclePaint.setAlpha((int) (alpha * this.mAnimator.getPhaseX() * this.mAnimator.getPhaseY()));
            this.mHoleCirclePath.reset();
            this.mHoleCirclePath.addCircle(centerCircleBox.f3854x, centerCircleBox.f3855y, transparentCircleRadius, Path.Direction.CW);
            this.mHoleCirclePath.addCircle(centerCircleBox.f3854x, centerCircleBox.f3855y, holeRadius, Path.Direction.CCW);
            this.mBitmapCanvas.drawPath(this.mHoleCirclePath, this.mTransparentCirclePaint);
            this.mTransparentCirclePaint.setAlpha(alpha);
        }
        MPPointF.recycleInstance(centerCircleBox);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void drawRoundedSlices(Canvas canvas) {
        float f11;
        float[] fArr;
        float f12;
        if (this.mChart.isDrawRoundedSlicesEnabled()) {
            IPieDataSet dataSet = ((PieData) this.mChart.getData()).getDataSet();
            if (dataSet.isVisible()) {
                float phaseX = this.mAnimator.getPhaseX();
                float phaseY = this.mAnimator.getPhaseY();
                MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
                float radius = this.mChart.getRadius();
                float holeRadius = (radius - ((this.mChart.getHoleRadius() * radius) / 100.0f)) / 2.0f;
                float[] drawAngles = this.mChart.getDrawAngles();
                float rotationAngle = this.mChart.getRotationAngle();
                int i11 = 0;
                while (i11 < dataSet.getEntryCount()) {
                    float f13 = drawAngles[i11];
                    if (Math.abs(dataSet.getEntryForIndex(i11).getY()) > Utils.FLOAT_EPSILON) {
                        double d11 = radius - holeRadius;
                        double d12 = (rotationAngle + f13) * phaseY;
                        f11 = phaseY;
                        fArr = drawAngles;
                        f12 = rotationAngle;
                        float fCos = (float) (((double) centerCircleBox.f3854x) + (Math.cos(Math.toRadians(d12)) * d11));
                        float fSin = (float) ((d11 * Math.sin(Math.toRadians(d12))) + ((double) centerCircleBox.f3855y));
                        this.mRenderPaint.setColor(dataSet.getColor(i11));
                        this.mBitmapCanvas.drawCircle(fCos, fSin, holeRadius, this.mRenderPaint);
                    } else {
                        f11 = phaseY;
                        fArr = drawAngles;
                        f12 = rotationAngle;
                    }
                    rotationAngle = f12 + (f13 * phaseX);
                    i11++;
                    phaseY = f11;
                    drawAngles = fArr;
                }
                MPPointF.recycleInstance(centerCircleBox);
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawValue(Canvas canvas, String str, float f11, float f12, int i11) {
        this.mValuePaint.setColor(i11);
        canvas.drawText(str, f11, f12, this.mValuePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03da  */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawValues(android.graphics.Canvas r54) {
        /*
            Method dump skipped, instruction units count: 1079
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.PieChartRenderer.drawValues(android.graphics.Canvas):void");
    }

    public TextPaint getPaintCenterText() {
        return this.mCenterTextPaint;
    }

    public Paint getPaintEntryLabels() {
        return this.mEntryLabelsPaint;
    }

    public Paint getPaintHole() {
        return this.mHolePaint;
    }

    public Paint getPaintTransparentCircle() {
        return this.mTransparentCirclePaint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected float getSliceSpace(IPieDataSet iPieDataSet) {
        if (!iPieDataSet.isAutomaticallyDisableSliceSpacingEnabled()) {
            return iPieDataSet.getSliceSpace();
        }
        if (iPieDataSet.getSliceSpace() / this.mViewPortHandler.getSmallestContentExtension() > (iPieDataSet.getYMin() / ((PieData) this.mChart.getData()).getYValueSum()) * 2.0f) {
            return 0.0f;
        }
        return iPieDataSet.getSliceSpace();
    }

    public void releaseBitmap() {
        Canvas canvas = this.mBitmapCanvas;
        if (canvas != null) {
            canvas.setBitmap(null);
            this.mBitmapCanvas = null;
        }
        WeakReference<Bitmap> weakReference = this.mDrawBitmap;
        if (weakReference != null) {
            Bitmap bitmap = weakReference.get();
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.mDrawBitmap.clear();
            this.mDrawBitmap = null;
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
    }
}
