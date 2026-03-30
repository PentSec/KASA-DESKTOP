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
import androidx.exifinterface.media.ExifInterface;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightDetectionRangeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b3\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001fB'\b\u0007\u0012\u0006\u0010`\u001a\u00020_\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010a\u0012\b\b\u0002\u0010c\u001a\u00020\f¢\u0006\u0004\bd\u0010eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0006\u0010\u0006\u001a\u00020\u0004J\u001e\u0010\u000b\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012R$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00102\u001a\u00020+8\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010-R\u0016\u00105\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010$R\u0016\u00109\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010$R\u0016\u0010;\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010$R\u0014\u0010=\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u0010$R\u0014\u0010?\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u0010$R\u0014\u0010A\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010$R\u0014\u0010C\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\bB\u0010$R\u0014\u0010E\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010$R\u0014\u0010G\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010$R\"\u0010M\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010$\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010P\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR\u0014\u0010R\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bQ\u0010)R\u0014\u0010T\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bS\u0010)R\u0014\u0010V\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bU\u0010)R\u0014\u0010X\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bW\u0010)R\u0014\u0010Z\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bY\u0010)R\u0014\u0010\\\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010)R\u0014\u0010^\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b]\u0010)¨\u0006g"}, d2 = {"Lcom/tplink/iot/widget/FloodLightDetectionRangeView;", "Landroid/widget/FrameLayout;", "Landroid/graphics/Canvas;", "canvas", "Lpf0/j;", "onDraw", "setIsTeachPagePic", "Ljava/util/HashSet;", "Lcom/tplink/iot/widget/FloodLightDetectionRangeView$PirArea;", "Lkotlin/collections/HashSet;", "pirAreaSet", "setSelectedArea", "", "sensitivity", AbstractCamera.setSensitivityLevel, "pirArea", "a", "b", "", "isVisible", "setYellowArcIsVisibility", "Ljava/util/HashSet;", "mCurSelectedArea", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mRect", "c", "mRectMoveMax", "d", "mYellowRectF", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "mPaint", "", "f", "F", "MAX_MOVE_BLUE_ARC_RADIUS", "g", "MIN_MOVE_BLUE_ARC_RADIUS", "i", "I", "MAX_SENSITIVITY", "", "k", "D", "COS45", "o", "COS75", "p", "SIN75", "q", "Z", "mIsYellowVisible", "r", "mImageDetectionRadius", "s", "mMoveArcMaxRadius", "v", "mMoveArcRadius", "w", "mArcMoveStartAngle", "x", "mArcMoveEndAngle", "y", "mOneAreaSweepAngle", "z", "mYellowArcStart", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mYellowSweepAngle", "B", "mStrokeWidth", "H", "getCenterX", "()F", "setCenterX", "(F)V", "centerX", "getCenterY", "setCenterY", "centerY", "L", "mImageMoveDetectArcMaxColor", "M", "mImageDetectArcColor", "P", "mImageDetectArcStrokeColor", "Q", "mSelectMoveDetectionAreaColor", ExifInterface.LONGITUDE_WEST, "mSelectMoveDetectArcStrokeColor", "p0", "mUnSelectMoveDetectArcAreaColor", "b1", "mUnSelectMoveDetectArcStrokeColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "PirArea", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightDetectionRangeView extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final float mYellowSweepAngle;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final float mStrokeWidth;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private float centerX;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private float centerY;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final int mImageMoveDetectArcMaxColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final int mImageDetectArcColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final int mImageDetectArcStrokeColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final int mSelectMoveDetectionAreaColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final int mSelectMoveDetectArcStrokeColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final HashSet<PirArea> mCurSelectedArea;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RectF mRect;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final int mUnSelectMoveDetectArcStrokeColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private RectF mRectMoveMax;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private RectF mYellowRectF;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Paint mPaint;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float MAX_MOVE_BLUE_ARC_RADIUS;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float MIN_MOVE_BLUE_ARC_RADIUS;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int MAX_SENSITIVITY;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map<Integer, View> f62557i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final double COS45;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final double COS75;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final double SIN75;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final int mUnSelectMoveDetectArcAreaColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mIsYellowVisible;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final float mImageDetectionRadius;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private float mMoveArcMaxRadius;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private float mMoveArcRadius;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final float mArcMoveStartAngle;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final float mArcMoveEndAngle;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final float mOneAreaSweepAngle;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final float mYellowArcStart;

    /* JADX INFO: compiled from: FloodLightDetectionRangeView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/widget/FloodLightDetectionRangeView$PirArea;", "", "(Ljava/lang/String;I)V", "LEFT", "FRONT", "RIGHT", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum PirArea {
        LEFT,
        FRONT,
        RIGHT
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloodLightDetectionRangeView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void a(PirArea pirArea) {
        kotlin.jvm.internal.j.h(pirArea, "pirArea");
        this.mCurSelectedArea.add(pirArea);
        invalidate();
    }

    public final void b(PirArea pirArea) {
        kotlin.jvm.internal.j.h(pirArea, "pirArea");
        this.mCurSelectedArea.remove(pirArea);
        invalidate();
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
        float height = (getHeight() >> 1) - a30.d.b(11, getContext());
        this.centerY = height;
        RectF rectF = this.mRectMoveMax;
        float f11 = this.mMoveArcMaxRadius;
        rectF.top = height - f11;
        rectF.bottom = height + f11;
        float f12 = this.centerX;
        rectF.left = f12 - f11;
        rectF.right = f12 + f11;
        this.mPaint.setColor(this.mImageMoveDetectArcMaxColor);
        this.mPaint.setStyle(Paint.Style.FILL);
        canvas.drawArc(this.mRectMoveMax, this.mArcMoveStartAngle, this.mArcMoveEndAngle, true, this.mPaint);
        RectF rectF2 = this.mRect;
        float f13 = this.centerY;
        float f14 = this.mMoveArcRadius;
        rectF2.top = f13 - f14;
        rectF2.bottom = f13 + f14;
        float f15 = this.centerX;
        rectF2.left = f15 - f14;
        rectF2.right = f15 + f14;
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        Paint paint = this.mPaint;
        HashSet<PirArea> hashSet = this.mCurSelectedArea;
        PirArea pirArea = PirArea.RIGHT;
        paint.setColor(hashSet.contains(pirArea) ? this.mSelectMoveDetectionAreaColor : this.mUnSelectMoveDetectArcAreaColor);
        canvas.drawArc(this.mRect, this.mArcMoveStartAngle, this.mOneAreaSweepAngle, true, this.mPaint);
        Paint paint2 = this.mPaint;
        HashSet<PirArea> hashSet2 = this.mCurSelectedArea;
        PirArea pirArea2 = PirArea.FRONT;
        paint2.setColor(hashSet2.contains(pirArea2) ? this.mSelectMoveDetectionAreaColor : this.mUnSelectMoveDetectArcAreaColor);
        RectF rectF3 = this.mRect;
        float f16 = this.mArcMoveStartAngle;
        float f17 = this.mOneAreaSweepAngle;
        canvas.drawArc(rectF3, f16 + f17, f17, true, this.mPaint);
        Paint paint3 = this.mPaint;
        HashSet<PirArea> hashSet3 = this.mCurSelectedArea;
        PirArea pirArea3 = PirArea.LEFT;
        paint3.setColor(hashSet3.contains(pirArea3) ? this.mSelectMoveDetectionAreaColor : this.mUnSelectMoveDetectArcAreaColor);
        RectF rectF4 = this.mRect;
        float f18 = this.mArcMoveStartAngle;
        float f19 = this.mOneAreaSweepAngle;
        float f21 = 2;
        canvas.drawArc(rectF4, (f19 * f21) + f18, f19, true, this.mPaint);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(this.mCurSelectedArea.contains(pirArea) ? this.mSelectMoveDetectArcStrokeColor : this.mUnSelectMoveDetectArcStrokeColor);
        canvas.drawArc(this.mRect, this.mArcMoveStartAngle, this.mOneAreaSweepAngle, false, this.mPaint);
        this.mPaint.setColor(this.mCurSelectedArea.contains(pirArea2) ? this.mSelectMoveDetectArcStrokeColor : this.mUnSelectMoveDetectArcStrokeColor);
        RectF rectF5 = this.mRect;
        float f22 = this.mArcMoveStartAngle;
        float f23 = this.mOneAreaSweepAngle;
        canvas.drawArc(rectF5, f22 + f23, f23, false, this.mPaint);
        this.mPaint.setColor(this.mCurSelectedArea.contains(pirArea3) ? this.mSelectMoveDetectArcStrokeColor : this.mUnSelectMoveDetectArcStrokeColor);
        RectF rectF6 = this.mRect;
        float f24 = this.mArcMoveStartAngle;
        float f25 = this.mOneAreaSweepAngle;
        canvas.drawArc(rectF6, f24 + (f21 * f25), f25, false, this.mPaint);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setColor(this.mCurSelectedArea.contains(pirArea) ? this.mSelectMoveDetectArcStrokeColor : this.mUnSelectMoveDetectArcStrokeColor);
        float f26 = this.centerX;
        float f27 = this.centerY;
        double d11 = this.COS45;
        float f28 = this.mMoveArcRadius;
        canvas.drawLine(f26, f27, (float) (((double) f26) + (((double) f28) * d11)), (float) (((double) f27) - (d11 * ((double) f28))), this.mPaint);
        float f29 = this.centerX;
        float f31 = this.centerY;
        double d12 = this.COS45;
        float f32 = this.mMoveArcRadius;
        canvas.drawLine(f29, f31, (float) (((double) f29) + (((double) f32) * d12)), (float) (((double) f31) + (d12 * ((double) f32))), this.mPaint);
        this.mPaint.setColor(this.mCurSelectedArea.contains(pirArea2) ? this.mSelectMoveDetectArcStrokeColor : this.mUnSelectMoveDetectArcStrokeColor);
        if (!this.mCurSelectedArea.contains(pirArea)) {
            float f33 = this.centerX;
            float f34 = this.centerY;
            double d13 = this.COS45;
            float f35 = this.mMoveArcRadius;
            canvas.drawLine(f33, f34, (float) (((double) f33) + (((double) f35) * d13)), (float) (((double) f34) + (d13 * ((double) f35))), this.mPaint);
        }
        float f36 = this.centerX;
        float f37 = this.centerY;
        double d14 = this.COS45;
        float f38 = this.mMoveArcRadius;
        canvas.drawLine(f36, f37, (float) (((double) f36) - (((double) f38) * d14)), (float) (((double) f37) + (d14 * ((double) f38))), this.mPaint);
        this.mPaint.setColor(this.mCurSelectedArea.contains(pirArea3) ? this.mSelectMoveDetectArcStrokeColor : this.mUnSelectMoveDetectArcStrokeColor);
        if (!this.mCurSelectedArea.contains(pirArea2)) {
            float f39 = this.centerX;
            float f41 = this.centerY;
            double d15 = this.COS45;
            float f42 = this.mMoveArcRadius;
            canvas.drawLine(f39, f41, (float) (((double) f39) - (((double) f42) * d15)), (float) (((double) f41) + (d15 * ((double) f42))), this.mPaint);
        }
        float f43 = this.centerX;
        float f44 = this.centerY;
        double d16 = this.COS45;
        float f45 = this.mMoveArcRadius;
        canvas.drawLine(f43, f44, (float) (((double) f43) - (((double) f45) * d16)), (float) (((double) f44) - (d16 * ((double) f45))), this.mPaint);
        if (this.mIsYellowVisible) {
            RectF rectF7 = this.mYellowRectF;
            float f46 = this.centerY;
            float f47 = this.mImageDetectionRadius;
            rectF7.top = f46 - f47;
            rectF7.bottom = f46 + f47;
            float f48 = this.centerX;
            rectF7.left = f48 - f47;
            rectF7.right = f48 + f47;
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setColor(this.mImageDetectArcColor);
            canvas.drawArc(this.mYellowRectF, this.mYellowArcStart, this.mYellowSweepAngle, true, this.mPaint);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setColor(this.mImageDetectArcStrokeColor);
            canvas.drawArc(this.mYellowRectF, this.mYellowArcStart, this.mYellowSweepAngle, false, this.mPaint);
            float f49 = this.centerX;
            float f51 = this.centerY;
            double d17 = this.SIN75;
            float f52 = this.mImageDetectionRadius;
            canvas.drawLine(f49, f51, (float) (((double) f49) + (d17 * ((double) f52))), (float) (((double) f51) + (this.COS75 * ((double) f52))), this.mPaint);
            float f53 = this.centerX;
            float f54 = this.centerY;
            double d18 = this.SIN75;
            float f55 = this.mImageDetectionRadius;
            canvas.drawLine(f53, f54, (float) (((double) f53) - (d18 * ((double) f55))), (float) (((double) f54) + (this.COS75 * ((double) f55))), this.mPaint);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.text_size_14);
        this.mPaint.setColor(getResources().getColor(R.color.common_iot_light_black));
        this.mPaint.setTextSize(dimensionPixelSize);
        this.mPaint.setStyle(Paint.Style.FILL);
        canvas.drawText("L", (float) ((((double) this.centerX) - (this.SIN75 * ((double) this.mImageDetectionRadius))) - ((double) a30.d.a(12, getContext()))), this.centerY + a30.d.a(14, getContext()), this.mPaint);
        canvas.drawText("R", (float) (((double) this.centerX) + (this.SIN75 * ((double) this.mImageDetectionRadius))), this.centerY + a30.d.a(14, getContext()), this.mPaint);
    }

    public final void setCenterX(float f11) {
        this.centerX = f11;
    }

    public final void setCenterY(float f11) {
        this.centerY = f11;
    }

    public final void setIsTeachPagePic() {
        this.mCurSelectedArea.add(PirArea.LEFT);
        this.mCurSelectedArea.add(PirArea.FRONT);
        this.mCurSelectedArea.add(PirArea.RIGHT);
        this.mMoveArcRadius = a30.d.b(68, getContext());
        this.mIsYellowVisible = true;
        invalidate();
    }

    public final void setSelectedArea(HashSet<PirArea> pirAreaSet) {
        kotlin.jvm.internal.j.h(pirAreaSet, "pirAreaSet");
        this.mCurSelectedArea.clear();
        this.mCurSelectedArea.addAll(pirAreaSet);
        invalidate();
    }

    public final void setSensitivityLevel(int i11) {
        float f11 = this.MIN_MOVE_BLUE_ARC_RADIUS;
        this.mMoveArcRadius = f11 + ((this.MAX_MOVE_BLUE_ARC_RADIUS - f11) * (i11 / this.MAX_SENSITIVITY));
        invalidate();
    }

    public final void setYellowArcIsVisibility(boolean z11) {
        this.mIsYellowVisible = z11;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloodLightDetectionRangeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightDetectionRangeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62557i1 = new LinkedHashMap();
        this.mCurSelectedArea = new HashSet<>();
        this.mRect = new RectF();
        this.mRectMoveMax = new RectF();
        this.mYellowRectF = new RectF();
        this.mPaint = new Paint();
        float fB = a30.d.b(98, context);
        this.MAX_MOVE_BLUE_ARC_RADIUS = fB;
        this.MIN_MOVE_BLUE_ARC_RADIUS = a30.d.b(32, context);
        this.MAX_SENSITIVITY = 10;
        this.COS45 = 0.7071d;
        this.COS75 = 0.2588d;
        this.SIN75 = 0.9659d;
        this.mIsYellowVisible = true;
        this.mImageDetectionRadius = a30.d.b(120, context);
        this.mMoveArcMaxRadius = fB;
        this.mMoveArcRadius = fB;
        this.mArcMoveStartAngle = -45.0f;
        this.mArcMoveEndAngle = 270.0f;
        this.mOneAreaSweepAngle = 90.0f;
        this.mYellowArcStart = 15.0f;
        this.mYellowSweepAngle = 150.0f;
        this.mStrokeWidth = a30.d.b(1, context);
        this.mImageMoveDetectArcMaxColor = -526345;
        this.mImageDetectArcColor = 452962816;
        this.mImageDetectArcStrokeColor = -13210;
        this.mSelectMoveDetectionAreaColor = 438029311;
        this.mSelectMoveDetectArcStrokeColor = -14955521;
        this.mUnSelectMoveDetectArcAreaColor = -526345;
        this.mUnSelectMoveDetectArcStrokeColor = -2039584;
        setWillNotDraw(false);
        LayoutInflater.from(context).inflate(R.layout.flood_light_detection_range_view, (ViewGroup) this, true);
    }

    public /* synthetic */ FloodLightDetectionRangeView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
