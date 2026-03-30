package com.tplink.iot.widget.trv;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RadialGradientBackgroundView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/widget/trv/RadialGradientBackgroundView;", "Landroid/view/View;", "Lpf0/j;", "c", "", "color", "", "a", "Landroid/graphics/Canvas;", "canvas", "onDraw", "b", "", "Z", "mShaderSet", "I", "mMainColor", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RadialGradientBackgroundView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mShaderSet;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMainColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Paint mPaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f63724d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadialGradientBackgroundView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final int[] a(int color) {
        int i11 = color & 16777215;
        return new int[]{(-1711276032) | i11, i11 | 218103808};
    }

    private final void c() {
        if (this.mShaderSet) {
            return;
        }
        this.mShaderSet = true;
        this.mPaint.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, (float) Math.hypot(getWidth() / 2.0f, getHeight() / 2.0f), a(this.mMainColor), (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b(int i11) {
        this.mMainColor = i11;
        this.mShaderSet = false;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        c();
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.mPaint);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadialGradientBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadialGradientBackgroundView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63724d = new LinkedHashMap();
        this.mMainColor = -854278;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.mPaint = paint;
    }

    public /* synthetic */ RadialGradientBackgroundView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
