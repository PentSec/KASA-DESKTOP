package com.tplink.hellotp.features.devicesettings.doorbell.buttonled;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: ButtonLEDComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cB\u001d\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001b\u0010\u001fB%\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\u001b\u0010\"J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0004H\u0014J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/ButtonLEDComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpLinearLayout;", "Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/c;", "Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/b;", "Lpf0/j;", "onAttachedToWindow", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "p", "", "onState", "E3", "show", "e", "k", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "toggleSwitch", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "g", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "switchCheckChangeListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ButtonLEDComponentView extends AbstractMvpLinearLayout<c, b> implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private SwitchWithProgressView toggleSwitch;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final CompoundButton.OnCheckedChangeListener switchCheckChangeListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f16961i = new LinkedHashMap();

    public ButtonLEDComponentView(Context context) {
        super(context);
        this.switchCheckChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.hellotp.features.devicesettings.doorbell.buttonled.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                ButtonLEDComponentView.w(this.f16965a, compoundButton, z11);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(ButtonLEDComponentView this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        if (this$0.getPresenter() != null) {
            this$0.e(true);
            b presenter = this$0.getPresenter();
            if (presenter != null) {
                presenter.s(this$0.deviceContext, z11);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c
    public void E3(boolean z11) {
        e(false);
        AbstractMvpLinearLayout.a aVar = this.f22619d;
        if (aVar != null) {
            aVar.a(z11);
        }
        SwitchWithProgressView switchWithProgressView = this.toggleSwitch;
        if (switchWithProgressView != null) {
            switchWithProgressView.setEnableState(z11, true);
        }
    }

    public void e(boolean z11) {
        if (z11) {
            SwitchWithProgressView switchWithProgressView = this.toggleSwitch;
            if (switchWithProgressView != null) {
                switchWithProgressView.b();
                return;
            }
            return;
        }
        SwitchWithProgressView switchWithProgressView2 = this.toggleSwitch;
        if (switchWithProgressView2 != null) {
            switchWithProgressView2.a();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new d(aVarS);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        if (this.toggleSwitch == null) {
            View viewFindViewById = findViewById(i.switch_with_progress_view);
            j.f(viewFindViewById, "null cannot be cast to non-null type com.tplink.hellotp.ui.SwitchWithProgressView");
            this.toggleSwitch = (SwitchWithProgressView) viewFindViewById;
        }
        SwitchWithProgressView switchWithProgressView = this.toggleSwitch;
        if (switchWithProgressView != null) {
            switchWithProgressView.setOnCheckedChangeListener(this.switchCheckChangeListener);
        }
        setPresenter(td());
    }

    public final void p(DeviceContext deviceContext) {
        this.deviceContext = deviceContext;
        if (deviceContext == null || getPresenter() == null) {
            return;
        }
        e(this.f22619d == null);
        b presenter = getPresenter();
        if (presenter != null) {
            presenter.a1(deviceContext);
        }
    }

    public ButtonLEDComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.switchCheckChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.hellotp.features.devicesettings.doorbell.buttonled.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                ButtonLEDComponentView.w(this.f16965a, compoundButton, z11);
            }
        };
    }

    public ButtonLEDComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.switchCheckChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.hellotp.features.devicesettings.doorbell.buttonled.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                ButtonLEDComponentView.w(this.f16965a, compoundButton, z11);
            }
        };
    }
}
