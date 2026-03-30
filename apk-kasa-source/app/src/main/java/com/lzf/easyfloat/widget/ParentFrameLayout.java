package com.lzf.easyfloat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.lzf.easyfloat.data.FloatConfig;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import q5.d;
import q5.e;

/* JADX INFO: compiled from: ParentFrameLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B-\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\b\b\u0002\u0010-\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0014J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017J\u0012\u0010\u0010\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u00060"}, d2 = {"Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "Landroid/widget/FrameLayout;", "", EventConstants.ClientConnection.NAME_CHANGED, "", MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "Lpf0/j;", "onLayout", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onInterceptTouchEvent", "onTouchEvent", "Landroid/view/KeyEvent;", "dispatchKeyEventPreIme", "onDetachedFromWindow", "Lcom/lzf/easyfloat/data/FloatConfig;", "a", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "Lq5/e;", "b", "Lq5/e;", "getTouchListener", "()Lq5/e;", "setTouchListener", "(Lq5/e;)V", "touchListener", "Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "c", "Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "getLayoutListener", "()Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "setLayoutListener", "(Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;)V", "layoutListener", "d", "Z", "isCreated", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Lcom/lzf/easyfloat/data/FloatConfig;Landroid/util/AttributeSet;I)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
@SuppressLint({"ViewConstructor"})
public final class ParentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FloatConfig config;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e touchListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a layoutListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isCreated;

    /* JADX INFO: compiled from: ParentFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "", "Lpf0/j;", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public interface a {
        void a();
    }

    public /* synthetic */ ParentFrameLayout(Context context, FloatConfig floatConfig, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, floatConfig, (i12 & 4) != 0 ? null : attributeSet, (i12 & 8) != 0 ? 0 : i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent event) {
        if (this.config.getHasEditText()) {
            boolean z11 = false;
            if (event != null && event.getAction() == 0) {
                z11 = true;
            }
            if (z11 && event.getKeyCode() == 4) {
                t5.e.c(this.config.getFloatTag());
            }
        }
        return super.dispatchKeyEventPreIme(event);
    }

    public final a getLayoutListener() {
        return this.layoutListener;
    }

    public final e getTouchListener() {
        return this.touchListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d callbacks = this.config.getCallbacks();
        if (callbacks != null) {
            callbacks.dismiss();
        }
        this.config.getFloatCallbacks();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        e eVar;
        if (event != null && (eVar = this.touchListener) != null) {
            eVar.a(event);
        }
        return this.config.isDrag() || super.onInterceptTouchEvent(event);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.isCreated) {
            return;
        }
        this.isCreated = true;
        a aVar = this.layoutListener;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        e eVar;
        if (event != null && (eVar = this.touchListener) != null) {
            eVar.a(event);
        }
        return this.config.isDrag() || super.onTouchEvent(event);
    }

    public final void setLayoutListener(a aVar) {
        this.layoutListener = aVar;
    }

    public final void setTouchListener(e eVar) {
        this.touchListener = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentFrameLayout(Context context, FloatConfig config, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        j.h(config, "config");
        this.config = config;
    }
}
