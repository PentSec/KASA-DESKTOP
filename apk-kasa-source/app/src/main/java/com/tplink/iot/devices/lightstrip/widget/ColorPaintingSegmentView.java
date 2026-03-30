package com.tplink.iot.devices.lightstrip.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ComposePathEffect;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ColorPaintingSegmentView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010]\u001a\u00020\\\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010^\u0012\b\b\u0002\u0010`\u001a\u00020\u0002¢\u0006\u0004\ba\u0010bJ\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0014J0\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0014J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0017J\u0014\u0010#\u001a\u00020\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020!J\u000e\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0002J \u0010)\u001a\u00020\u000e2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0'R\"\u00100\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00102R\u0016\u00105\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00102R\u0016\u00107\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u00108\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010+R\u0016\u0010:\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010+R\u0016\u0010<\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00102R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00102R\u0016\u0010@\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00102R\u0016\u0010B\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00102R\u001e\u0010F\u001a\f\u0012\b\u0012\u00060DR\u00020\u00000C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER*\u0010K\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bL\u0010+R\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u00102R\u0014\u0010Y\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010PR\u0018\u0010[\u001a\u000201*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u0010Z¨\u0006c"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/ColorPaintingSegmentView;", "Landroid/view/View;", "", "size", "measureSpec", "f", "row", "col", "Landroid/graphics/RectF;", "b", "r", "c", "idx", "color", "Lpf0/j;", "g", "h", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "", "colors", "i", "getColorList", "newCols", "d", "Lkotlin/Function2;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnColorUpdateListener", "a", "I", "getPaintingColor", "()I", "setPaintingColor", "(I)V", "paintingColor", "", "F", "mDefaultWidth", "mAreaWidth", "mAreaHeight", "e", "mBlockWidth", "mBlockHeight", "mCols", "mRows", "k", "mGapX", "o", "mGapY", "p", "mZeroX", "q", "mZeroY", "", "Lcom/tplink/iot/devices/lightstrip/widget/ColorPaintingSegmentView$a;", "Ljava/util/List;", "mColorBlockList", "s", "mColorList", "v", "Lyf0/p;", "mUpdateListener", "w", "mDefBlockColor", "Landroid/graphics/Paint;", "x", "Landroid/graphics/Paint;", "mBlockPaint", "Landroid/graphics/Path;", "y", "Landroid/graphics/Path;", "mDashLinePath", "z", "mDashLineWidth", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mDashLinePaint", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingSegmentView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Paint mDashLinePaint;
    public Map<Integer, View> B;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @ColorInt
    private int paintingColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float mDefaultWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float mAreaWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float mAreaHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float mBlockWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float mBlockHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mCols;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mRows;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float mGapX;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float mGapY;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float mZeroX;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float mZeroY;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final List<a> mColorBlockList;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> mColorList;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private p<? super Integer, ? super Integer, j> mUpdateListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int mDefBlockColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Paint mBlockPaint;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Path mDashLinePath;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final float mDashLineWidth;

    /* JADX INFO: compiled from: ColorPaintingSegmentView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u000e\u0010\bR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/ColorPaintingSegmentView$a;", "", "", "a", "I", "getRow", "()I", "setRow", "(I)V", "row", "b", "getCol", "setCol", "col", "c", "color", "Landroid/graphics/RectF;", "d", "Landroid/graphics/RectF;", "_drawRectF", "()Landroid/graphics/RectF;", "drawRectF", "<init>", "(Lcom/tplink/iot/devices/lightstrip/widget/ColorPaintingSegmentView;III)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int row;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int col;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int color;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private RectF _drawRectF;

        public a(int i11, int i12, int i13) {
            this.row = i11;
            this.col = i12;
            this.color = i13;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        public final RectF b() {
            RectF rectF = this._drawRectF;
            if (rectF != null) {
                return rectF;
            }
            RectF rectFB = ColorPaintingSegmentView.this.b(this.row, this.col);
            this._drawRectF = rectFB;
            return rectFB;
        }

        public final void c(int i11) {
            this.color = i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorPaintingSegmentView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RectF b(int row, int col) {
        float f11 = ((this.mBlockWidth + this.mGapX) * col) + this.mZeroX;
        float f12 = ((this.mBlockHeight + this.mGapY) * row) + this.mZeroY;
        return new RectF(f11, f12, this.mBlockWidth + f11, this.mBlockHeight + f12);
    }

    private final int c(int r11, int c11) {
        return (r11 * this.mCols) + c11;
    }

    private final float e(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final int f(int size, int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size2 = View.MeasureSpec.getSize(measureSpec);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? size : size2 : Math.max(size2, size);
    }

    private final void g(int i11, int i12) {
        if (i11 >= 0 && i11 < this.mColorList.size()) {
            this.mColorList.set(i11, Integer.valueOf(i12));
        }
        if (i11 >= 0 && i11 < this.mColorBlockList.size()) {
            this.mColorBlockList.get(i11).c(i12);
        }
        p<? super Integer, ? super Integer, j> pVar = this.mUpdateListener;
        if (pVar != null) {
            pVar.mo6invoke(Integer.valueOf(i11), Integer.valueOf(i12));
        }
    }

    private final void h() {
        this.mColorBlockList.clear();
        int i11 = 0;
        for (Object obj : this.mColorList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            int iIntValue = ((Number) obj).intValue();
            int i13 = this.mCols;
            this.mColorBlockList.add(new a(i11 / i13, i11 % i13, iIntValue));
            i11 = i12;
        }
    }

    public final void d(int i11) {
        this.mCols = i11;
        i(this.mColorList);
    }

    public final List<Integer> getColorList() {
        return this.mColorList;
    }

    public final int getPaintingColor() {
        return this.paintingColor;
    }

    public final void i(List<Integer> colors) {
        kotlin.jvm.internal.j.h(colors, "colors");
        if (colors.isEmpty()) {
            return;
        }
        this.mColorList.clear();
        this.mColorList.addAll(colors);
        this.mRows = (int) Math.ceil(this.mColorList.size() / this.mCols);
        h();
        requestLayout();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        Log.e("TAG", "onDraw: ");
        for (a aVar : this.mColorBlockList) {
            this.mBlockPaint.setColor(aVar.getColor());
            canvas.drawRect(aVar.b(), this.mBlockPaint);
        }
        int i11 = this.mRows;
        if (i11 > 1) {
            int i12 = i11 - 1;
            int i13 = 0;
            while (i13 < i12) {
                float f11 = (this.mAreaWidth + this.mZeroX) - (this.mDashLineWidth / 2.0f);
                int i14 = i13 + 1;
                float f12 = (this.mBlockHeight * i14) + (this.mGapY * i13) + this.mZeroY;
                Path path = this.mDashLinePath;
                path.reset();
                path.moveTo(f11, f12);
                path.rLineTo(0.0f, this.mGapY / 2.0f);
                path.rLineTo((-this.mAreaWidth) + this.mDashLineWidth, 0.0f);
                path.rLineTo(0.0f, this.mGapY / 2.0f);
                canvas.drawPath(this.mDashLinePath, this.mDashLinePaint);
                i13 = i14;
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.mAreaWidth = (getWidth() - getPaddingLeft()) - getPaddingRight();
        this.mAreaHeight = (getHeight() - getPaddingTop()) - getPaddingBottom();
        this.mZeroX = getPaddingLeft();
        this.mZeroY = getPaddingTop();
        float f11 = this.mAreaWidth;
        float f12 = this.mGapX;
        this.mBlockWidth = (f11 - (f12 * (r3 - 1))) / this.mCols;
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(f((int) this.mDefaultWidth, i11), (int) ((this.mGapY * (r0 - 1)) + (this.mBlockHeight * this.mRows) + getPaddingTop() + getPaddingBottom()));
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.j.h(event, "event");
        if (event.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        float x11 = event.getX() - this.mZeroX;
        float y11 = event.getY() - this.mZeroY;
        int iFloor = (int) Math.floor(x11 / (this.mBlockWidth + this.mGapX));
        int iFloor2 = (int) Math.floor(y11 / (this.mBlockHeight + this.mGapY));
        boolean z11 = false;
        if ((iFloor >= 0 && iFloor < this.mCols) && b(iFloor2, iFloor).contains(event.getX(), event.getY())) {
            int iC = c(iFloor2, iFloor);
            if (iC >= 0 && iC < this.mColorList.size()) {
                z11 = true;
            }
            if (z11) {
                int iIntValue = this.mColorList.get(iC).intValue();
                int i11 = this.paintingColor;
                if (iIntValue != i11) {
                    g(iC, i11);
                    invalidate();
                }
            }
        }
        return true;
    }

    public final void setOnColorUpdateListener(p<? super Integer, ? super Integer, j> listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mUpdateListener = listener;
    }

    public final void setPaintingColor(int i11) {
        this.paintingColor = i11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorPaintingSegmentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPaintingSegmentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.B = new LinkedHashMap();
        this.paintingColor = -1;
        this.mDefaultWidth = e(300);
        this.mCols = 10;
        this.mRows = 1;
        this.mColorBlockList = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.mColorList = arrayList;
        this.mDefBlockColor = -1;
        this.mBlockPaint = new Paint(1);
        this.mDashLinePath = new Path();
        float fE = e(2);
        this.mDashLineWidth = fE;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fE);
        paint.setColor(1721342361);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setPathEffect(new ComposePathEffect(new DashPathEffect(new float[]{6.0f, 10.0f}, 0.0f), new CornerPathEffect(e(12))));
        this.mDashLinePaint = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ColorPaintingSegmentView);
        this.mCols = Math.max(1, typedArrayObtainStyledAttributes.getInt(1, 10));
        this.mRows = Math.max(1, typedArrayObtainStyledAttributes.getInt(4, 1));
        this.mBlockHeight = typedArrayObtainStyledAttributes.getDimension(0, e(30));
        this.mGapX = typedArrayObtainStyledAttributes.getDimension(2, e(2));
        this.mGapY = typedArrayObtainStyledAttributes.getDimension(3, e(28));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(4);
        typedArrayObtainStyledAttributes.recycle();
        if (zHasValue) {
            int i12 = this.mRows * this.mCols;
            ArrayList arrayList2 = new ArrayList(i12);
            for (int i13 = 0; i13 < i12; i13++) {
                arrayList2.add(Integer.valueOf(this.mDefBlockColor));
            }
            arrayList.addAll(arrayList2);
            h();
        }
    }

    public /* synthetic */ ColorPaintingSegmentView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
