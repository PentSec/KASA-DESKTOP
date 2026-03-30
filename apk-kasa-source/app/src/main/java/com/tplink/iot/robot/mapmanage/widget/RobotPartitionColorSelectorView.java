package com.tplink.iot.robot.mapmanage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import oo.b;
import va0.a;

/* JADX INFO: compiled from: RobotPartitionColorSelectorView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001\u0004B'\b\u0007\u0012\u0006\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0014J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u0002J\u0010\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u0002R\u0016\u0010\u0013\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0016\u0010\u001e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006-"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/widget/RobotPartitionColorSelectorView;", "Landroid/view/View;", "", "measureSpec", "a", "widthMeasureSpec", "heightMeasureSpec", "Lpf0/j;", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "", "selected", "setColorSelected", "color", "setInnerColor", "setOutlineColor", "Z", "mSelected", "", "b", "F", "mViewRadius", "c", "I", "mDefaultSize", "d", "mOutlineWidth", "e", "mGapWidth", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "mOutlinePaint", "g", "mInnerPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotPartitionColorSelectorView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mSelected;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float mViewRadius;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mDefaultSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float mOutlineWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float mGapWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Paint mOutlinePaint;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Paint mInnerPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f47616i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotPartitionColorSelectorView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final int a(int measureSpec) {
        int i11 = this.mDefaultSize;
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? i11 : size : this.mDefaultSize : Math.min(this.mDefaultSize, size);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        float f11 = this.mViewRadius;
        float f12 = f11 - this.mOutlineWidth;
        if (this.mSelected) {
            canvas.drawCircle(f11, f11, f12, this.mOutlinePaint);
        }
        float f13 = this.mViewRadius;
        canvas.drawCircle(f13, f13, (f13 - this.mOutlineWidth) - this.mGapWidth, this.mInnerPaint);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(a(i11), a(i12));
        this.mViewRadius = iMin / 2.0f;
        setMeasuredDimension(iMin, iMin);
    }

    public final void setColorSelected(boolean z11) {
        this.mSelected = z11;
        invalidate();
    }

    public final void setInnerColor(@ColorInt int i11) {
        this.mInnerPaint.setColor(i11);
        invalidate();
    }

    public final void setOutlineColor(@ColorInt int i11) {
        this.mOutlinePaint.setColor(i11);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotPartitionColorSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotPartitionColorSelectorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f47616i = new LinkedHashMap();
        this.mSelected = true;
        this.mDefaultSize = a.r(2, context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.RobotPartitionColorSelectorView);
        this.mOutlineWidth = typedArrayObtainStyledAttributes.getDimension(1, a.r(2, context));
        this.mGapWidth = typedArrayObtainStyledAttributes.getDimension(0, a.r(4, context));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(ContextCompat.getColor(context, R.color.common_iot_main_blue));
        paint.setStrokeWidth(this.mOutlineWidth);
        this.mOutlinePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(ContextCompat.getColor(context, R.color.common_iot_main_blue));
        this.mInnerPaint = paint2;
    }

    public /* synthetic */ RobotPartitionColorSelectorView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
