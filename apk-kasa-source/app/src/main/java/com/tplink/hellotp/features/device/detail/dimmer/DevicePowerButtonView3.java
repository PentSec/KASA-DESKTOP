package com.tplink.hellotp.features.device.detail.dimmer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.features.device.DevicePowerButtonView2;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: DevicePowerButtonView3.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010%\u001a\u00020$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0014R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/DevicePowerButtonView3;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpf0/j;", "onFinishInflate", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "a", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "getPowerControlView", "()Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "setPowerControlView", "(Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;)V", "powerControlView", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "b", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "getCountingDownRingView", "()Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "setCountingDownRingView", "(Lcom/tplink/libbaseui/base/widget/CountdownRingView;)V", "countingDownRingView", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;", "c", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;", "getAutoOffCountdownLayout", "()Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;", "setAutoOffCountdownLayout", "(Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;)V", "autoOffCountdownLayout", "Landroid/view/View;", "d", "Landroid/view/View;", "getRingCircle", "()Landroid/view/View;", "setRingCircle", "(Landroid/view/View;)V", "ringCircle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DevicePowerButtonView3 extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private DevicePowerButtonView2 powerControlView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CountdownRingView countingDownRingView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AutoOffCountdownLayout autoOffCountdownLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private View ringCircle;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f13545e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DevicePowerButtonView3(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    public final AutoOffCountdownLayout getAutoOffCountdownLayout() {
        return this.autoOffCountdownLayout;
    }

    public final CountdownRingView getCountingDownRingView() {
        return this.countingDownRingView;
    }

    public final DevicePowerButtonView2 getPowerControlView() {
        return this.powerControlView;
    }

    public final View getRingCircle() {
        return this.ringCircle;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.powerControlView = (DevicePowerButtonView2) findViewById(i.button_device_power);
        this.countingDownRingView = (CountdownRingView) findViewById(i.countdown_ring_view);
        this.autoOffCountdownLayout = (AutoOffCountdownLayout) findViewById(i.auto_off_countdown_layout);
        this.ringCircle = findViewById(i.ring_circle);
    }

    public final void setAutoOffCountdownLayout(AutoOffCountdownLayout autoOffCountdownLayout) {
        this.autoOffCountdownLayout = autoOffCountdownLayout;
    }

    public final void setCountingDownRingView(CountdownRingView countdownRingView) {
        this.countingDownRingView = countdownRingView;
    }

    public final void setPowerControlView(DevicePowerButtonView2 devicePowerButtonView2) {
        this.powerControlView = devicePowerButtonView2;
    }

    public final void setRingCircle(View view) {
        this.ringCircle = view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DevicePowerButtonView3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicePowerButtonView3(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f13545e = new LinkedHashMap();
    }

    public /* synthetic */ DevicePowerButtonView3(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
