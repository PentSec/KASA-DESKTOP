package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SolidRoundView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u0019\u0010\r\u001a\u00020\u00072\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 ¨\u0006,"}, d2 = {"Lcom/tplink/iot/widget/SolidRoundView;", "Landroid/view/View;", "", "spec", "a", "Landroid/graphics/Canvas;", "canvas", "Lpf0/j;", "onDraw", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "res", "setCenterDrawable", "(Ljava/lang/Integer;)V", "Landroid/content/res/ColorStateList;", "Landroid/content/res/ColorStateList;", "getSolidColor", "()Landroid/content/res/ColorStateList;", "solidColor", "Landroid/graphics/Bitmap;", "b", "Landroid/graphics/Bitmap;", "getCenterBitmap", "()Landroid/graphics/Bitmap;", "setCenterBitmap", "(Landroid/graphics/Bitmap;)V", "centerBitmap", "Landroid/graphics/Paint;", "c", "Landroid/graphics/Paint;", "getMPaint", "()Landroid/graphics/Paint;", "mPaint", "d", "getCenterPaint", "centerPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SolidRoundView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ColorStateList solidColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Bitmap centerBitmap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Paint mPaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Paint centerPaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f62766e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SolidRoundView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final int a(int spec) {
        int mode = View.MeasureSpec.getMode(spec);
        int size = View.MeasureSpec.getSize(spec);
        if (mode == Integer.MIN_VALUE || mode != 1073741824) {
            return 0;
        }
        return size;
    }

    public final Bitmap getCenterBitmap() {
        return this.centerBitmap;
    }

    public final Paint getCenterPaint() {
        return this.centerPaint;
    }

    public final Paint getMPaint() {
        return this.mPaint;
    }

    @Override // android.view.View
    public final ColorStateList getSolidColor() {
        return this.solidColor;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() > getHeight() ? getHeight() : getWidth()) / 2.0f, this.mPaint);
        Bitmap bitmap = this.centerBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (r0 - bitmap.getWidth()) / 2.0f, (r0 - bitmap.getHeight()) / 2.0f, this.mPaint);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(a(i11), a(i12));
    }

    public final void setCenterBitmap(Bitmap bitmap) {
        this.centerBitmap = bitmap;
    }

    public final void setCenterDrawable(@DrawableRes Integer res) {
        this.centerBitmap = res == null ? null : BitmapFactory.decodeResource(getResources(), res.intValue());
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SolidRoundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolidRoundView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62766e = new LinkedHashMap();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setFlags(1);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mPaint = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setFlags(1);
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.centerPaint = paint2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.SolidRoundView);
        kotlin.jvm.internal.j.g(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…styleable.SolidRoundView)");
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        this.solidColor = colorStateList;
        if (colorStateList != null) {
            paint.setColor(colorStateList.getDefaultColor());
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ SolidRoundView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
