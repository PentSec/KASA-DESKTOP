package com.tplink.libtpinappmessaging.view.banner.indicator;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import o70.b;

/* JADX INFO: compiled from: BaseIndicator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0001H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J \u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016R\"\u0010\u0018\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006/"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator;", "Landroid/view/View;", "Lcom/tplink/libtpinappmessaging/view/banner/indicator/a;", "getIndicatorView", "Lo70/b;", "getIndicatorConfig", "", "count", "currentPosition", "Lpf0/j;", "a", "position", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "onPageSelected", DefaultStatesBean.KEY_STATE, "onPageScrollStateChanged", "Lo70/b;", "getConfig", "()Lo70/b;", "setConfig", "(Lo70/b;)V", "config", "Landroid/graphics/Paint;", "b", "Landroid/graphics/Paint;", "getMPaint", "()Landroid/graphics/Paint;", "setMPaint", "(Landroid/graphics/Paint;)V", "mPaint", "c", "F", "getOffset", "()F", "setOffset", "(F)V", "offset", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public class BaseIndicator extends View implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b config;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Paint mPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float offset;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f69816d;

    public BaseIndicator(Context context) {
        this(context, null, 0, 6, null);
    }

    @Override // com.tplink.libtpinappmessaging.view.banner.indicator.a
    public void a(int i11, int i12) {
        this.config.o(i11);
        this.config.l(i12);
        requestLayout();
    }

    protected final b getConfig() {
        return this.config;
    }

    @Override // com.tplink.libtpinappmessaging.view.banner.indicator.a
    public b getIndicatorConfig() {
        return this.config;
    }

    @Override // com.tplink.libtpinappmessaging.view.banner.indicator.a
    public View getIndicatorView() {
        if (this.config.j()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            int iB = this.config.b();
            if (iB == 0) {
                layoutParams.gravity = BadgeDrawable.BOTTOM_START;
            } else if (iB == 1) {
                layoutParams.gravity = 81;
            } else if (iB == 2) {
                layoutParams.gravity = BadgeDrawable.BOTTOM_END;
            }
            layoutParams.leftMargin = this.config.e().f83979a;
            layoutParams.rightMargin = this.config.e().f83981c;
            layoutParams.topMargin = this.config.e().f83980b;
            layoutParams.bottomMargin = this.config.e().f83982d;
            setLayoutParams(layoutParams);
        }
        return this;
    }

    protected final Paint getMPaint() {
        return this.mPaint;
    }

    protected final float getOffset() {
        return this.offset;
    }

    @Override // q70.c
    public void onPageScrolled(int i11, float f11, int i12) {
        this.offset = f11;
        invalidate();
    }

    @Override // q70.c
    public void onPageSelected(int i11) {
        this.config.l(i11);
        invalidate();
    }

    protected final void setConfig(b bVar) {
        j.h(bVar, "<set-?>");
        this.config = bVar;
    }

    protected final void setMPaint(Paint paint) {
        j.h(paint, "<set-?>");
        this.mPaint = paint;
    }

    protected final void setOffset(float f11) {
        this.offset = f11;
    }

    public BaseIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69816d = new LinkedHashMap();
        this.config = new b();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(this.config.f());
    }

    public /* synthetic */ BaseIndicator(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    @Override // q70.c
    public void onPageScrollStateChanged(int i11) {
    }
}
