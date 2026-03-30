package com.tplink.hellotp.features.device.devicelist.item.dimmer;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.detail.base.DeviceDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230V2WiringActivity;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230WiringActivity;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import java.util.List;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDimmerListItemView extends LightCommonListItemView<b, a> implements b {
    private TextView V2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private Activity f15024p3;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private View f15025v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private LinearLayout f15026v3;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private View f15027x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ImageView f15028y2;

    public SmartDimmerListItemView(Context context) {
        super(context);
    }

    @Nullable
    private LightState n1(List<LightState> list, int i11) {
        if (list != null) {
            for (LightState lightState : list) {
                if (lightState != null && Utils.J(lightState.getIndex(), -1) == i11) {
                    return lightState;
                }
            }
        }
        return null;
    }

    private void p1() {
        xa.a aVar = this.f14986e;
        if (aVar == null) {
            return;
        }
        if (!p(aVar)) {
            this.f15025v2.setVisibility(0);
            if (!this.f15000z) {
                this.f15077v1.setVisibility(0);
            }
            this.I.setClickable(true);
            this.f15077v1.setClickable(true);
            this.f14989i.setClickable(true);
            this.f15027x2.setVisibility(8);
            this.B.setVisibility(4);
            this.B.c(false);
            return;
        }
        if (!td0.b.D(((DeviceListItemViewModel) this.f14986e).c())) {
            this.f15025v2.setVisibility(0);
            this.B.c(false);
            if (!this.f15000z) {
                this.B.setVisibility(0);
            }
            this.f15027x2.setVisibility(8);
            if (!this.f15000z) {
                this.f15077v1.setVisibility(0);
            }
            this.I.setClickable(true);
            this.f15077v1.setClickable(true);
            this.f14989i.setClickable(true);
            return;
        }
        this.f15025v2.setVisibility(8);
        this.f15077v1.setVisibility(4);
        this.I.setClickable(false);
        this.f15077v1.setClickable(false);
        this.f14989i.setClickable(false);
        this.f15027x2.setVisibility(0);
        if (!ie.b.c(getContext()).b(((DeviceListItemViewModel) this.f14986e).getId())) {
            this.B.c(false);
            this.B.setVisibility(8);
            this.f15028y2.setVisibility(0);
            this.V2.setText(p.ks230_wiring_issues);
            return;
        }
        if (!this.f15000z) {
            this.B.setVisibility(0);
        }
        this.B.c(true);
        this.f15028y2.setVisibility(8);
        this.V2.setText(p.checking_device);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            this.f15024p3 = activity;
            DeviceContext deviceContextC = ((DeviceListItemViewModel) vm2).c();
            if (!td0.b.D(deviceContextC)) {
                DeviceDetailActivity.Bh(activity, deviceContextC);
                return;
            }
            this.B.setVisibility(0);
            this.B.c(true);
            this.f15028y2.setVisibility(8);
            this.V2.setText(p.checking_device);
            ((a) getPresenter()).X4((DeviceListItemViewModel) this.f14986e);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    @Nullable
    protected LightState E0(int i11) {
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(((DeviceListItemViewModel) this.f14986e).c(), SmartDimmerDeviceState.class);
        if (smartDimmerDeviceState != null) {
            return n1(smartDimmerDeviceState.getPreferredStates(), i11);
        }
        return null;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    public boolean F0(DeviceListItemViewModel deviceListItemViewModel) {
        return true;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    protected boolean I0() {
        DeviceState deviceState = ((DeviceListItemViewModel) this.f14986e).c().getDeviceState();
        return (deviceState instanceof SmartDimmerDeviceState) && Integer.valueOf(Utils.J(((SmartDimmerDeviceState) deviceState).getRelayState(), 0)).intValue() == 1;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView, com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        DevicePowerButtonView devicePowerButtonView;
        super.O(aVar);
        if (this.f15026v3 == null || (devicePowerButtonView = this.B) == null || devicePowerButtonView.getVisibility() != 8 || !(this.f15026v3.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f15026v3.getLayoutParams();
        if (this.f15000z) {
            layoutParams.setMargins(0, com.tplink.libbaseui.base.utils.c.a(getContext(), 10.0f), com.tplink.libbaseui.base.utils.c.a(getContext(), 50.0f), 0);
        } else {
            layoutParams.setMargins(0, com.tplink.libbaseui.base.utils.c.a(getContext(), 10.0f), 0, 0);
        }
        this.f15026v3.setLayoutParams(layoutParams);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.dimmer.b
    public void Uf() {
        p1();
        if (td0.b.D(((DeviceListItemViewModel) this.f14986e).c())) {
            if (td0.b.f0(((DeviceListItemViewModel) this.f14986e).c())) {
                CheckKS230WiringActivity.oh(this.f15024p3);
            } else {
                CheckKS230V2WiringActivity.qh(this.f15024p3);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    protected void g1(DeviceState deviceState) {
        DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
        if (deviceContextC == null) {
            return;
        }
        if (!p(this.f14986e)) {
            setPowerButtonView(false, false, false);
        } else {
            if (deviceState == null || !(deviceState instanceof SmartDimmerDeviceState)) {
                return;
            }
            setPowerButtonView(I0(), td0.b.q(deviceContextC), ((DeviceListItemViewModel) this.f14986e).a());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new c(getContext(), zd0.a.t(i.u()));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView, com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f15025v2 = findViewById(u7.i.layout_view_device_lb_light_state);
        this.f15027x2 = findViewById(u7.i.layout_view_device_incorrect_wiring_state);
        this.f15028y2 = (ImageView) findViewById(u7.i.view_device_incorrect_wiring_state_icon);
        this.V2 = (TextView) findViewById(u7.i.view_device_incorrect_wiring_state);
        this.f15026v3 = (LinearLayout) findViewById(u7.i.ll_device_name_container);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView, com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: r0 */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        p1();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    protected void setBulbPreferredStateView(DeviceListItemViewModel deviceListItemViewModel) {
        if (td0.b.D(deviceListItemViewModel.c())) {
            this.f15077v1.setVisibility(4);
        } else {
            super.setBulbPreferredStateView(deviceListItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    @Nullable
    protected void setupPreferredActionView(BulbPreferredStateView bulbPreferredStateView) {
        ((View) bulbPreferredStateView.getParent()).setVisibility(4);
    }

    public SmartDimmerListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SmartDimmerListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
