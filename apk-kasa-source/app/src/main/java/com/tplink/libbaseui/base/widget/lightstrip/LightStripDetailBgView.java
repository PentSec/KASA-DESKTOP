package com.tplink.libbaseui.base.widget.lightstrip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightStripDetailBgView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0014\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripDetailBgView;", "Landroid/view/View;", "Lpf0/j;", "a", "Landroid/graphics/Canvas;", "canvas", "onDraw", "", "", "colors", "b", "", "Ljava/util/List;", "mColorList", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mBgPaint", "", "c", "Z", "mIsBgShaderSet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripDetailBgView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> mColorList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Paint mBgPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mIsBgShaderSet;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f65181d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripDetailBgView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void a() {
        if (this.mIsBgShaderSet) {
            return;
        }
        this.mIsBgShaderSet = true;
        if (this.mColorList.size() == 1) {
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            this.mBgPaint.setShader(new RadialGradient(width, height, (float) Math.hypot(width, height), new int[]{(this.mColorList.get(0).intValue() & 16777215) | (-1291845632), (16777215 & this.mColorList.get(0).intValue()) | 134217728}, (float[]) null, Shader.TileMode.MIRROR));
            return;
        }
        if (this.mColorList.size() > 1) {
            this.mBgPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), CollectionsKt___CollectionsKt.n0(this.mColorList), (float[]) null, Shader.TileMode.CLAMP));
        } else {
            this.mBgPaint.setShader(null);
            this.mBgPaint.setColor(-1);
        }
    }

    public final void b(List<Integer> colors) {
        j.h(colors, "colors");
        this.mColorList.clear();
        this.mColorList.addAll(colors);
        this.mIsBgShaderSet = false;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        a();
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.mBgPaint);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripDetailBgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripDetailBgView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f65181d = new LinkedHashMap();
        this.mColorList = r.n(-3355444);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-21811);
        this.mBgPaint = paint;
    }

    public /* synthetic */ LightStripDetailBgView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
