package com.tplink.hellotp.features.device.devicelist.item.smartplug;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import cn.f;
import com.tplink.common.l;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.detail.base.DeviceDetailActivity;
import com.tplink.hellotp.features.device.detail.base.classa.ClassADeviceDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.psecertification.PSECertificationJPActivity;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import de.hdodenhof.circleimageview.CircleImageView;
import u7.h;
import u7.p;
import u7.q;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugListItemView extends AbstractDeviceListItemView<b, com.tplink.hellotp.features.device.devicelist.item.smartplug.a, DeviceListItemViewModel> implements b {
    private static final String M = "SmartPlugListItemView";
    private View A;
    private View B;
    private DevicePowerButtonView H;
    private View I;
    private View.OnClickListener L;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (he.a.d(((DeviceListItemViewModel) ((AbstractDeviceListItemView) SmartPlugListItemView.this).f14986e).c())) {
                SmartPlugListItemView.this.X5();
                return;
            }
            SmartPlugListItemView smartPlugListItemView = SmartPlugListItemView.this;
            if (!smartPlugListItemView.p(((AbstractDeviceListItemView) smartPlugListItemView).f14986e)) {
                SmartPlugListItemView.this.setPowerButtonView(false, false);
                return;
            }
            boolean zA = SmartPlugListItemView.this.H.a();
            if (SmartPlugListItemView.this.getPresenter() != 0) {
                if (((AbstractDeviceListItemView) SmartPlugListItemView.this).f14987f != null) {
                    ((AbstractDeviceListItemView) SmartPlugListItemView.this).f14987f.Z(f.f2106q.intValue());
                }
                SmartPlugListItemView.this.H.c(true);
                ((com.tplink.hellotp.features.device.devicelist.item.smartplug.a) SmartPlugListItemView.this.getPresenter()).c((DeviceListItemViewModel) ((AbstractDeviceListItemView) SmartPlugListItemView.this).f14986e, zA);
            }
        }
    }

    public SmartPlugListItemView(Context context) {
        super(context);
        this.L = new a();
        r0();
    }

    private void D0() {
        TextView textView = this.f14996v;
        if (textView == null || this.f14990k == null || this.f14986e == 0) {
            return;
        }
        textView.setVisibility(0);
        this.f14996v.setText("使用中のデバイス");
        this.f14990k.setVisibility(8);
    }

    private boolean E0(DeviceContext deviceContext) {
        return nd.a.INSTANCE.g(deviceContext) && !j8.b.a(new j8.a(getContext()), deviceContext.getDeviceId());
    }

    private boolean i0(DeviceContext deviceContext) {
        return !"HS105(JP)".equals(deviceContext.getDeviceModel()) || TextUtils.isEmpty(deviceContext.getTerminalId()) || deviceContext.getTerminalId().equals(zd0.a.s(getContext()).I());
    }

    private void s0(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.e(deviceContextC, SmartPlugDeviceState.class);
        boolean z11 = false;
        if (smartPlugDeviceState != null && Utils.J(smartPlugDeviceState.getRelayState(), 0) == 1) {
            z11 = true;
        }
        setPowerButtonView(z11, p(deviceListItemViewModel));
        e0(deviceContextC);
        setLocalOnlyView(deviceListItemViewModel);
        setJPButtonIfNeeded(deviceContextC);
        setJPDeviceImageIfNeeded(deviceContextC);
        setOverheatViewIfNeeded(deviceContextC);
    }

    private void setJPButtonIfNeeded(DeviceContext deviceContext) {
        if ("HS105(JP)".equals(deviceContext.getDeviceModel())) {
            this.H.setImageDrawable(getResources().getDrawable(h.icon_power_button_jp));
        } else {
            this.H.setImageDrawable(getResources().getDrawable(h.selector_button_device_power_small));
        }
    }

    private void setJPDeviceImageIfNeeded(DeviceContext deviceContext) {
        if (i0(deviceContext)) {
            return;
        }
        setJPTidStatusDeviceImage(this.f14986e);
    }

    private void setJPTidStatusDeviceImage(xa.a aVar) {
        DevicePowerButtonView devicePowerButtonView = this.H;
        boolean z11 = false;
        boolean z12 = devicePowerButtonView != null && devicePowerButtonView.a();
        ImageView imageView = this.f14989i;
        if (aVar.a() && z12) {
            z11 = true;
        }
        imageView.setActivated(z11);
        if (this.f14989i instanceof CircleImageView) {
            ((CircleImageView) this.f14989i).setDisableCircularTransformation(!w(aVar));
        }
        y(this.f14989i, aVar, z12);
    }

    private void setLocalOnlyView(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        boolean z11 = deviceContextC.isRemote() != null && deviceContextC.isRemote().booleanValue();
        boolean z12 = org.apache.commons.lang.b.d(deviceContextC.isLocal()) && !TextUtils.isEmpty(deviceContextC.getIPAddress());
        if (org.apache.commons.lang.b.d(deviceContextC.isBoundToCloud())) {
            if (!z12 || z11) {
                this.A.setVisibility(4);
                this.B.setVisibility(4);
            } else {
                this.A.setVisibility(0);
                this.B.setVisibility(0);
            }
        } else if (z12) {
            this.A.setVisibility(0);
            this.B.setVisibility(0);
        }
        if (he.a.d(deviceContextC)) {
            this.B.setVisibility(8);
            this.A.setVisibility(8);
        }
    }

    private void setOverheatViewIfNeeded(DeviceContext deviceContext) {
        if (!((DeviceListItemViewModel) this.f14986e).a()) {
            qb0.a.d(M, "setOverheatViewIfNeeded overheatView gone for offline");
            this.I.setVisibility(8);
        } else {
            if (deviceContext == null) {
                return;
            }
            if (he.a.d(deviceContext)) {
                this.I.setVisibility(0);
                return;
            }
            this.I.setVisibility(8);
            String str = M;
            qb0.a.d(str, "setOverheatViewIfNeeded overheatView gone not overheat");
            qb0.a.n(str, xc0.b.i(deviceContext));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            DeviceContext deviceContextC = ((DeviceListItemViewModel) vm2).c();
            if (he.a.d(deviceContextC)) {
                X5();
                return;
            }
            if (!E0(deviceContextC)) {
                if (td0.b.y(deviceContextC)) {
                    ClassADeviceDetailActivity.Mh(activity, deviceContextC);
                    return;
                } else {
                    DeviceDetailActivity.Ch(activity, deviceContextC, q.AppTheme2);
                    return;
                }
            }
            Intent intentYh = PSECertificationJPActivity.yh(getContext(), deviceContextC);
            com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
            if (aVar != null) {
                aVar.W(intentYh, PSECertificationJPActivity.f15403p);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void M() {
        super.M();
        this.f14996v.setText(getResources().getString(p.home_item_offline));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartplug.b
    public void X5() {
        com.tplink.hellotp.features.device.devicelist.a aVar;
        DialogFragment dialogFragmentA = he.a.a(((DeviceListItemViewModel) this.f14986e).c(), getContext());
        if (dialogFragmentA != null && (aVar = this.f14987f) != null) {
            aVar.x(dialogFragmentA, he.a.c());
        }
        s0((DeviceListItemViewModel) this.f14986e);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        if (deviceListItemViewModel != null) {
            s0(deviceListItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.devicelist.item.smartplug.a i1() {
        return new c(zd0.a.s(getContext()), i.u().c().getDiscoveryManager());
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.A = findViewById(u7.i.local_text);
        this.B = findViewById(u7.i.local_image);
        this.I = findViewById(u7.i.overheat_view);
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) findViewById(u7.i.power_button_view);
        this.H = devicePowerButtonView;
        devicePowerButtonView.setOnClickListener(this.L);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected boolean p(xa.a aVar) {
        DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) aVar;
        return aVar.a() && i0(deviceListItemViewModel.c()) && !he.a.d(deviceListItemViewModel.c());
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartplug.b
    public void q(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        if (com.tplink.common.i.j(msg)) {
            l.b(getContext(), getResources().getString(p.error_not_connect_to_device));
            return;
        }
        l.b(getContext(), getResources().getString(p.error_fail_to_control) + ((DeviceListItemViewModel) this.f14986e).getName() + ", error: " + msg);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(xa.a aVar) {
        DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) aVar;
        if (!aVar.a()) {
            M();
        } else if (i0(deviceListItemViewModel.c())) {
            N();
        } else {
            D0();
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.devicelist.item.camera.b
    public void setPowerButtonView(boolean z11, boolean z12) {
        super.setPowerButtonView(z11, z12);
        this.H.setVisibility((!z12 || this.f15000z) ? 4 : 0);
        this.H.setPowerState(z11);
        this.H.setEnabled(z12);
        this.H.c(false);
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            this.H.setButtonDescription(z11, ((DeviceListItemViewModel) vm2).getName());
        }
    }

    public SmartPlugListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = new a();
        r0();
    }

    public SmartPlugListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.L = new a();
        r0();
    }

    private void e0(DeviceContext deviceContext) {
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartplug.b
    public void setNextActionView(com.tplink.hellotp.features.device.devicelist.b bVar) {
    }

    private void r0() {
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartplug.b
    public void X1() {
    }

    public void setTimerDisplayText(String str, long j11) {
    }
}
