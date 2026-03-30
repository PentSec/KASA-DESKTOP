package com.tplink.iot.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PirRangeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010=\u001a\u00020<\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010@\u001a\u00020\u0006¢\u0006\u0004\bA\u0010BJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010#\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0015R\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0015R\u0016\u0010'\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0015R\u0014\u0010)\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u0014\u0010+\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010\u0015R\"\u00101\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0015\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00105\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0015\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u0010\u0018R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u0010\u0018R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010\u0018¨\u0006C"}, d2 = {"Lcom/tplink/iot/widget/PirRangeView;", "Landroid/widget/FrameLayout;", "Landroid/graphics/Canvas;", "canvas", "Lpf0/j;", "onDraw", "", "sensitivity", AbstractCamera.setSensitivityLevel, "Landroid/graphics/RectF;", "a", "Landroid/graphics/RectF;", "mGreyRectF", "Landroid/graphics/Paint;", "b", "Landroid/graphics/Paint;", "mPaint", "c", "mRect", "", "d", "F", "mImageDetectionRadius", "e", "I", "MAX_SENSITIVITY", "", "f", "D", "COS45", "g", "COS75", "i", "SIN75", "k", "ARC_STEP_RADIUS", "o", "mStrokeWidth", "p", "mMoveArcRadius", "q", "mArcStart", "r", "mSweepAngle", "s", "getCenterX", "()F", "setCenterX", "(F)V", "centerX", "v", "getCenterY", "setCenterY", "centerY", "w", "mImageDetectArcColor", "x", "mSelectMoveDetectionAreaColor", "y", "mSelectMoveDetectArcStrokeColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PirRangeView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private RectF mGreyRectF;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Paint mPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private RectF mRect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float mImageDetectionRadius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int MAX_SENSITIVITY;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final double COS45;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final double COS75;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final double SIN75;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final float ARC_STEP_RADIUS;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final float mStrokeWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float mMoveArcRadius;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final float mArcStart;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final float mSweepAngle;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private float centerX;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private float centerY;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int mImageDetectArcColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final int mSelectMoveDetectionAreaColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final int mSelectMoveDetectArcStrokeColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f62707z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PirRangeView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        this.centerX = getWidth() >> 1;
        float height = getHeight() / 3.0f;
        this.centerY = height;
        RectF rectF = this.mGreyRectF;
        float f11 = this.mImageDetectionRadius;
        rectF.top = height - f11;
        rectF.bottom = height + f11;
        float f12 = this.centerX;
        rectF.left = f12 - f11;
        rectF.right = f12 + f11;
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(this.mImageDetectArcColor);
        canvas.drawArc(this.mGreyRectF, this.mArcStart, this.mSweepAngle, true, this.mPaint);
        float f13 = this.centerX;
        float f14 = this.centerY;
        double d11 = this.SIN75;
        float f15 = this.mImageDetectionRadius;
        canvas.drawLine(f13, f14, (float) (((double) f13) + (d11 * ((double) f15))), (float) (((double) f14) + (this.COS75 * ((double) f15))), this.mPaint);
        float f16 = this.centerX;
        float f17 = this.centerY;
        double d12 = this.SIN75;
        float f18 = this.mImageDetectionRadius;
        canvas.drawLine(f16, f17, (float) (((double) f16) - (d12 * ((double) f18))), (float) (((double) f17) + (this.COS75 * ((double) f18))), this.mPaint);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.text_size_14);
        this.mPaint.setColor(getResources().getColor(R.color.common_iot_light_black));
        this.mPaint.setTextSize(dimensionPixelSize);
        this.mPaint.setStyle(Paint.Style.FILL);
        RectF rectF2 = this.mRect;
        float f19 = this.centerY;
        float f21 = this.mMoveArcRadius;
        rectF2.top = f19 - f21;
        rectF2.bottom = f19 + f21;
        float f22 = this.centerX;
        rectF2.left = f22 - f21;
        rectF2.right = f22 + f21;
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeWidth(a30.d.b(1, getContext()));
        this.mPaint.setColor(this.mSelectMoveDetectionAreaColor);
        canvas.drawArc(this.mRect, this.mArcStart, this.mSweepAngle, true, this.mPaint);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setColor(this.mSelectMoveDetectArcStrokeColor);
        canvas.drawArc(this.mRect, this.mArcStart, this.mSweepAngle, true, this.mPaint);
    }

    public final void setCenterX(float f11) {
        this.centerX = f11;
    }

    public final void setCenterY(float f11) {
        this.centerY = f11;
    }

    public final void setSensitivityLevel(int i11) {
        this.mMoveArcRadius = this.ARC_STEP_RADIUS * (i11 / this.MAX_SENSITIVITY);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PirRangeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PirRangeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62707z = new LinkedHashMap();
        this.mGreyRectF = new RectF();
        this.mPaint = new Paint();
        this.mRect = new RectF();
        float fB = a30.d.b(120, context);
        this.mImageDetectionRadius = fB;
        this.MAX_SENSITIVITY = 10;
        this.COS45 = 0.7071d;
        this.COS75 = 0.2588d;
        this.SIN75 = 0.9659d;
        float f11 = fB / 10;
        this.ARC_STEP_RADIUS = f11;
        this.mStrokeWidth = a30.d.b(1, context);
        this.mMoveArcRadius = f11;
        this.mArcStart = 15.0f;
        this.mSweepAngle = 150.0f;
        this.mImageDetectArcColor = -526345;
        this.mSelectMoveDetectionAreaColor = 438029311;
        this.mSelectMoveDetectArcStrokeColor = -14955521;
        setWillNotDraw(false);
        LayoutInflater.from(context).inflate(R.layout.pir_detection_range_view, (ViewGroup) this, true);
    }

    public /* synthetic */ PirRangeView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
