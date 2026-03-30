package com.tplink.iot.dailysummary.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.dailysummary.util.d;
import com.tplink.kasa_android.R;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.events.EventConstants;
import eq.SummaryPlayerThumbnail;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import qb0.a;

/* JADX INFO: compiled from: SummaryTimeAxisScaleView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0089\u00012\u00020\u0001:\u0002$\u0019B,\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\b\u0002\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001\u0012\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J0\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J0\u0010\u0019\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J8\u0010\u001e\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J8\u0010#\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J0\u0010$\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0002J\u0018\u0010'\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0002H\u0014J0\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0014J(\u0010.\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0002H\u0014J\u0010\u0010/\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0014J\u0010\u00102\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u000100J\u000e\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0002J\u000e\u00107\u001a\u00020\u00122\u0006\u00106\u001a\u000205J\u0014\u0010;\u001a\u00020\u00122\f\u0010:\u001a\b\u0012\u0004\u0012\u00020908J\u001e\u0010?\u001a\u00020\u00122\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u0002050<j\b\u0012\u0004\u0012\u000205`=J\u0016\u0010B\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u000205J\u000e\u0010C\u001a\u0002052\u0006\u0010\u000e\u001a\u00020\u0002J\u000e\u0010+\u001a\u00020\u00022\u0006\u0010D\u001a\u000205R\u0016\u0010F\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010ER\u0016\u0010G\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010ER\u0016\u0010H\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010ER\u0016\u0010I\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010ER\u0016\u0010K\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010JR\u0016\u0010L\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u0016\u0010M\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010ER\u0016\u0010N\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010ER\u0016\u0010P\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010ER\u0016\u0010R\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010ER\u0016\u0010U\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010ER\u0016\u0010Y\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010ER\u0016\u0010[\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010ER\u0016\u0010^\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010]R\u0016\u0010`\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010]R\u0016\u0010a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010]R\u0016\u0010c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010]R\u0016\u0010e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010]R\u0016\u0010g\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010]R\u0016\u0010i\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010]R\u0016\u0010k\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010jR\u0016\u0010m\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0016\u0010o\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010jR\u0018\u0010r\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u001c\u0010u\u001a\b\u0012\u0004\u0012\u000209088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR&\u0010x\u001a\u0012\u0012\u0004\u0012\u0002050<j\b\u0012\u0004\u0012\u000205`=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010{\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010TR\u0016\u0010\u007f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010ER\u0018\u0010\u0081\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010ER\u0018\u0010\u0083\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010z¨\u0006\u008a\u0001"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisScaleView;", "Landroid/view/View;", "", FirebaseAnalytics.Param.INDEX, "f", "Landroid/content/Context;", "context", "", "i", "Landroid/graphics/Canvas;", "canvas", "", "text", "", "x", "y", "Landroid/graphics/Paint;", "mPaint", "Lpf0/j;", "e", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Rect;", "src", "dst", "b", MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "d", "startX", "startY", "stopX", "stopY", "c", "a", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", EventConstants.ClientConnection.NAME_CHANGED, "onLayout", "w", "h", "oldw", "oldh", "onSizeChanged", "onDraw", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisScaleView$b;", "scaleViewListener", "setScaleViewListener", "blankWidth", "setBlankWidth", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "setSummaryDuration", "Ljava/util/LinkedList;", "Leq/b;", "thumbnailList", "setThumbnailList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "splitPointList", "setClipSplitPointList", "highlight", "cursorTime", "j", "g", "millisecond", "I", "mHeight", "mDefaultHeight", "mValidLength", "mScaleWidthPerSecond", "F", "mTextHeight", "mLineAreaHeight", "mThumbnailWidth", "mTextMarginTop", "k", "mBlankWidth", "o", "mTextSize", "p", "J", "mSummaryDuration", "q", "mScaleColor", "r", "mScaleLightColor", "s", "mScaleLandColor", "v", "Landroid/graphics/Paint;", "mScalePaint", "mClipHighlightPaint", "mTextPaint", "mTextLandPaint", "z", "mCoverPaint", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mBackgroundPaint", "B", "mBitmapPaint", "H", "mThumbnailDefaultPaint", "Landroid/graphics/Rect;", "mThumbnailDstRect", "L", "mThumbnailSrcRect", "M", "mThumbnailLandSrcRect", "P", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisScaleView$b;", "mScaleViewListener", "Q", "Ljava/util/LinkedList;", "mThumbnailList", ExifInterface.LONGITUDE_WEST, "Ljava/util/ArrayList;", "mClipSplitPointList", "p0", "Z", "mClipHighlight", "b1", "mCursorTime", "i1", "bitmapWidth", "p1", "bitmapHeight", "v1", "isRtl", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryTimeAxisScaleView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Paint mBackgroundPaint;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Paint mBitmapPaint;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Paint mThumbnailDefaultPaint;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Rect mThumbnailDstRect;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private Rect mThumbnailSrcRect;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private Rect mThumbnailLandSrcRect;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private b mScaleViewListener;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private LinkedList<SummaryPlayerThumbnail> mThumbnailList;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private ArrayList<Long> mClipSplitPointList;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mDefaultHeight;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private long mCursorTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mValidLength;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mScaleWidthPerSecond;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float mTextHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mLineAreaHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mThumbnailWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mTextMarginTop;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private int bitmapWidth;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mBlankWidth;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mTextSize;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long mSummaryDuration;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private boolean mClipHighlight;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private int bitmapHeight;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mScaleColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mScaleLightColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int mScaleLandColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Paint mScalePaint;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private boolean isRtl;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Paint mClipHighlightPaint;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Paint mTextPaint;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public Map<Integer, View> f25410x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Paint mTextLandPaint;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Paint mCoverPaint;

    /* JADX INFO: compiled from: SummaryTimeAxisScaleView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisScaleView$b;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SummaryTimeAxisScaleView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void a(Canvas canvas, int i11, int i12, int i13, int i14) {
        if (this.isRtl) {
            canvas.clipRect(getWidth() - i13, i12, getWidth() - i11, i14);
        } else {
            canvas.clipRect(i11, i12, i13, i14);
        }
    }

    private final void b(Canvas canvas, Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        if (this.isRtl) {
            int i11 = rect2.left;
            rect2.left = getWidth() - rect2.right;
            rect2.right = getWidth() - i11;
        }
        canvas.drawBitmap(bitmap, rect, rect2, this.mBitmapPaint);
    }

    private final void c(Canvas canvas, float f11, float f12, float f13, float f14, Paint paint) {
        if (this.isRtl) {
            canvas.drawLine(getWidth() - f11, f12, getWidth() - f13, f14, paint);
        } else {
            canvas.drawLine(f11, f12, f13, f14, paint);
        }
    }

    private final void d(Canvas canvas, float f11, float f12, float f13, float f14, Paint paint) {
        if (this.isRtl) {
            canvas.drawRect(getWidth() - f13, f12, getWidth() - f11, f14, paint);
        } else {
            canvas.drawRect(f11, f12, f13, f14, paint);
        }
    }

    private final void e(Canvas canvas, String str, float f11, float f12, Paint paint) {
        if (this.isRtl) {
            canvas.drawText(str, (getWidth() - f11) - paint.measureText(str), f12, paint);
        } else {
            canvas.drawText(str, f11, f12, paint);
        }
    }

    private final int f(int index) {
        int i11 = index % 5 == 0 ? 12 : 6;
        d dVar = d.f24948a;
        Context context = getContext();
        j.g(context, "context");
        return dVar.a(i11, context);
    }

    private final boolean i(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public final long g(int x11) {
        if (this.isRtl) {
            return Math.min(this.mSummaryDuration, Math.max(0L, (long) (((this.mValidLength - x11) / this.mScaleWidthPerSecond) * 1000)));
        }
        return Math.min(this.mSummaryDuration, Math.max(0L, (long) ((x11 / this.mScaleWidthPerSecond) * 1000)));
    }

    public final int h(long millisecond) {
        if (this.isRtl) {
            int i11 = this.mValidLength;
            return Math.min(i11, Math.max(0, i11 - ((int) ((millisecond / 1000) * this.mScaleWidthPerSecond))));
        }
        return Math.min(this.mValidLength, Math.max(0, (int) ((millisecond / 1000) * this.mScaleWidthPerSecond)));
    }

    public final void j(boolean z11, long j11) {
        if (z11 || this.mClipHighlight) {
            this.mClipHighlight = z11;
            this.mCursorTime = j11;
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0448  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r29) {
        /*
            Method dump skipped, instruction units count: 1277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.dailysummary.widget.SummaryTimeAxisScaleView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        b bVar = this.mScaleViewListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getMode(i12) == 1073741824 ? View.MeasureSpec.getSize(i12) : this.mDefaultHeight;
        this.mHeight = size;
        setMeasuredDimension((((int) (this.mSummaryDuration / ((long) 1000))) * this.mScaleWidthPerSecond) + (this.mBlankWidth * 2), size);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.mValidLength = i11 - (this.mBlankWidth * 2);
    }

    public final void setBlankWidth(int i11) {
        this.mBlankWidth = i11;
    }

    public final void setClipSplitPointList(ArrayList<Long> splitPointList) {
        j.h(splitPointList, "splitPointList");
        this.mClipSplitPointList = splitPointList;
    }

    public final void setScaleViewListener(b bVar) {
        this.mScaleViewListener = bVar;
    }

    public final void setSummaryDuration(long j11) {
        this.mSummaryDuration = j11;
        requestLayout();
    }

    public final void setThumbnailList(LinkedList<SummaryPlayerThumbnail> thumbnailList) {
        j.h(thumbnailList, "thumbnailList");
        a.b("setThumbnailList: \n thumbnailList.size = " + thumbnailList.size() + " \n thumbnailList = " + thumbnailList);
        this.mThumbnailList = thumbnailList;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SummaryTimeAxisScaleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryTimeAxisScaleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f25410x1 = new LinkedHashMap();
        this.mThumbnailList = new LinkedList<>();
        this.mClipSplitPointList = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.TimeAxisScaleView);
        j.g(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…leable.TimeAxisScaleView)");
        this.mScaleColor = typedArrayObtainStyledAttributes.getColor(20, ContextCompat.getColor(context, R.color.black));
        this.mScaleLightColor = typedArrayObtainStyledAttributes.getColor(22, ContextCompat.getColor(context, R.color.color_999999));
        this.mScaleLandColor = ContextCompat.getColor(context, R.color.white);
        Paint paint = new Paint();
        paint.setColor(this.mScaleColor);
        d dVar = d.f24948a;
        paint.setStrokeWidth(dVar.a(1, context));
        this.mScalePaint = paint;
        int color = typedArrayObtainStyledAttributes.getColor(24, ContextCompat.getColor(context, R.color.color_333333));
        this.mTextSize = typedArrayObtainStyledAttributes.getDimensionPixelOffset(27, dVar.a(9, context));
        Paint paint2 = new Paint();
        paint2.setColor(color);
        paint2.setTextSize(this.mTextSize);
        paint2.setAntiAlias(true);
        this.mTextPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(ContextCompat.getColor(context, R.color.white));
        paint3.setTextSize(this.mTextSize);
        paint3.setAntiAlias(true);
        this.mTextLandPaint = paint3;
        this.mTextMarginTop = typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, dVar.a(2, context));
        this.mTextHeight = this.mTextPaint.getFontMetrics().descent - this.mTextPaint.getFontMetrics().ascent;
        Paint paint4 = new Paint();
        paint4.setColor(ContextCompat.getColor(context, R.color.camera_standard_background));
        paint4.setStyle(Paint.Style.FILL);
        this.mBackgroundPaint = paint4;
        Paint paint5 = new Paint();
        paint5.setColor(ContextCompat.getColor(context, R.color.background_black_transparent_30));
        paint5.setStyle(Paint.Style.FILL);
        this.mCoverPaint = paint5;
        Paint paint6 = new Paint();
        paint6.setAntiAlias(true);
        this.mBitmapPaint = paint6;
        Paint paint7 = new Paint();
        paint7.setColor(ContextCompat.getColor(context, R.color.common_iot_main_blue));
        paint7.setStrokeWidth(dVar.a(2, context));
        this.mClipHighlightPaint = paint7;
        Paint paint8 = new Paint();
        paint8.setColor(ContextCompat.getColor(context, R.color.summary_time_axis_default));
        paint8.setStyle(Paint.Style.FILL);
        this.mThumbnailDefaultPaint = paint8;
        this.mDefaultHeight = dVar.a(50, context);
        this.mScaleWidthPerSecond = dVar.a(50, context);
        this.mLineAreaHeight = dVar.a(12, context);
        this.mThumbnailWidth = dVar.a(100, context);
        this.mThumbnailDstRect = new Rect();
        this.mThumbnailSrcRect = new Rect();
        this.mThumbnailLandSrcRect = new Rect();
        typedArrayObtainStyledAttributes.recycle();
        this.isRtl = n00.a.d(context);
    }

    public /* synthetic */ SummaryTimeAxisScaleView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
