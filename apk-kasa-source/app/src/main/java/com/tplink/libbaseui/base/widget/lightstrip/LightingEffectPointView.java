package com.tplink.libbaseui.base.widget.lightstrip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import com.tplinkra.iot.devices.light.AbstractLight;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import rz.h;
import rz.k;

/* JADX INFO: compiled from: LightingEffectPointView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u0001\u000bB'\b\u0007\u0012\u0006\u00102\u001a\u000201\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\b\b\u0002\u00105\u001a\u00020\u0002¢\u0006\u0004\b6\u00107J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0014J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014J\u0010\u0010\u0015\u001a\u00020\u00072\b\b\u0001\u0010\u0014\u001a\u00020\u0002J\u0010\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0014\u001a\u00020\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\b\b\u0001\u0010\u0014\u001a\u00020\u0002J\u0010\u0010\u0019\u001a\u00020\u00072\b\b\u0001\u0010\u0018\u001a\u00020\u0002J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0002R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0016\u0010$\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0016\u0010%\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010'\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001cR\u0018\u00100\u001a\u00020\u001e*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010/¨\u00069"}, d2 = {"Lcom/tplink/libbaseui/base/widget/lightstrip/LightingEffectPointView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "measureSpec", "g", "Landroid/graphics/Canvas;", "canvas", "Lpf0/j;", "b", "c", "d", "a", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/graphics/Bitmap;", "e", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "color", AbstractLight.setColor, "setOutlineColor", "setColorAndUpdateContent", "resId", "setEffectImageId", "style", "h", "I", "mDefaultSize", "", "F", "mOutlineWidth", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mOutlinePaint", "mColorPointPadding", "mSolidColor", "f", "mSolidPaint", "mStyle", "", "i", "Z", "mIsShaderSet", "k", "mEffectImageId", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectPointView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float mOutlineWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Paint mOutlinePaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float mColorPointPadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mSolidColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Paint mSolidPaint;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mStyle;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShaderSet;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mEffectImageId;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f65192o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectPointView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void a(Canvas canvas) {
        Drawable drawable = getDrawable();
        Matrix imageMatrix = getImageMatrix();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            return;
        }
        if (imageMatrix == null && getPaddingTop() == 0 && getPaddingLeft() == 0) {
            drawable.draw(canvas);
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        if (getCropToPadding()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            canvas.clipRect(getPaddingLeft() + scrollX, getPaddingTop() + scrollY, ((scrollX + getRight()) - getLeft()) - getPaddingRight(), ((scrollY + getBottom()) - getTop()) - getPaddingBottom());
        }
        canvas.translate(getPaddingLeft(), getPaddingTop());
        if (!this.mIsShaderSet) {
            Bitmap bitmapE = e(drawable);
            Paint paint = this.mSolidPaint;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapE, tileMode, tileMode));
            this.mIsShaderSet = true;
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 2.0f, this.mSolidPaint);
        canvas.restoreToCount(saveCount);
    }

    private final void b(Canvas canvas) {
        this.mSolidPaint.setShader(null);
        this.mSolidPaint.setColor(this.mSolidColor);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() / 2.0f) - this.mColorPointPadding, this.mSolidPaint);
    }

    private final void c(Canvas canvas) {
        if (this.mSolidPaint.getShader() == null || !this.mIsShaderSet) {
            this.mIsShaderSet = false;
            int i11 = this.mEffectImageId;
            if (i11 == -1) {
                i11 = h.icon_lighting_effect_scene;
            }
            setImageResource(i11);
        }
        a(canvas);
    }

    private final void d(Canvas canvas) {
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - this.mOutlineWidth) / 2.0f) - this.mColorPointPadding, this.mOutlinePaint);
    }

    private final Bitmap e(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        j.g(bitmapCreateBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        if (drawable == null) {
            return bitmapCreateBitmap;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix imageMatrix = getImageMatrix();
        if (imageMatrix != null) {
            canvas.concat(imageMatrix);
        }
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final float f(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final int g(int measureSpec) {
        int i11 = this.mDefaultSize;
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? i11 : size : this.mDefaultSize : Math.min(this.mDefaultSize, size);
    }

    public final void h(int i11) {
        if (i11 != 0 && i11 != 1) {
            i11 = -1;
        }
        this.mStyle = i11;
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        int i11 = this.mStyle;
        if (i11 == 0) {
            b(canvas);
            d(canvas);
        } else {
            if (i11 != 1) {
                return;
            }
            c(canvas);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(g(i11), g(i12));
        setMeasuredDimension(iMin, iMin);
    }

    public final void setColor(@ColorInt int i11) {
        this.mSolidColor = i11;
        invalidate();
    }

    public final void setColorAndUpdateContent(@ColorInt int i11) {
        this.mSolidColor = i11;
        this.mStyle = 0;
        invalidate();
    }

    public final void setEffectImageId(@DrawableRes int i11) {
        this.mIsShaderSet = false;
        this.mEffectImageId = i11;
    }

    public final void setOutlineColor(@ColorInt int i11) {
        this.mOutlinePaint.setColor(i11);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectPointView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectPointView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f65192o = new LinkedHashMap();
        this.mDefaultSize = (int) f(24);
        float f11 = f(2);
        this.mOutlineWidth = f11;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f11);
        paint.setColor(-1);
        this.mOutlinePaint = paint;
        this.mSolidColor = -1;
        this.mSolidPaint = new Paint(3);
        this.mEffectImageId = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.LightingEffectPointView);
        this.mColorPointPadding = typedArrayObtainStyledAttributes.getDimension(k.LightingEffectPointView_pv_color_point_padding, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ LightingEffectPointView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
