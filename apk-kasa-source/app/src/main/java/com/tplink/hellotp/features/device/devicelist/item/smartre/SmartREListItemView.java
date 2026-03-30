package com.tplink.hellotp.features.device.devicelist.item.smartre;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import cn.f;
import com.tplink.common.l;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.device.detail.smartre.SmartREDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import org.apache.commons.lang.ObjectUtils;
import u7.i;
import u7.n;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREListItemView extends AbstractDeviceListItemView<com.tplink.hellotp.features.device.devicelist.item.smartre.b, com.tplink.hellotp.features.device.devicelist.item.smartre.a, DeviceListItemViewModel> implements com.tplink.hellotp.features.device.devicelist.item.smartre.b {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final String f15127b1 = "SmartREListItemView";
    private View A;
    private View B;
    private TextView H;
    private TextView I;
    private TextView L;
    private DevicePowerButtonView M;
    private View P;
    private SmartREAuthenticationDialogFragment Q;
    private View.OnClickListener W;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private SmartREAuthenticationDialogFragment.d f15128p0;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!((DeviceListItemViewModel) ((AbstractDeviceListItemView) SmartREListItemView.this).f14986e).a()) {
                SmartREListItemView.this.setPowerButtonView(false, false);
                return;
            }
            boolean zA = SmartREListItemView.this.M.a();
            if (SmartREListItemView.this.getPresenter() != 0) {
                if (((AbstractDeviceListItemView) SmartREListItemView.this).f14987f != null) {
                    ((AbstractDeviceListItemView) SmartREListItemView.this).f14987f.Z(f.f2106q.intValue());
                }
                SmartREListItemView.this.M.c(true);
                ((com.tplink.hellotp.features.device.devicelist.item.smartre.a) SmartREListItemView.this.getPresenter()).c((DeviceListItemViewModel) ((AbstractDeviceListItemView) SmartREListItemView.this).f14986e, zA);
            }
        }
    }

    class b implements SmartREAuthenticationDialogFragment.d {
        b() {
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void a() {
            r.g(SmartREListItemView.f15127b1, "Cancel authenticate with device - ");
            ((DeviceContextImpl) ((DeviceListItemViewModel) ((AbstractDeviceListItemView) SmartREListItemView.this).f14986e).c()).setPassword("");
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void b(String str) {
            ((DeviceContextImpl) ((DeviceListItemViewModel) ((AbstractDeviceListItemView) SmartREListItemView.this).f14986e).c()).setPassword(str);
            try {
                SmartREDetailActivity.qh((Activity) SmartREListItemView.this.getContext(), ((DeviceListItemViewModel) ((AbstractDeviceListItemView) SmartREListItemView.this).f14986e).c());
            } catch (ClassCastException e11) {
                r.b(SmartREListItemView.f15127b1, Log.getStackTraceString(e11));
            }
        }
    }

    public SmartREListItemView(Context context) {
        super(context);
        this.W = new a();
        this.f15128p0 = new b();
    }

    private void D0(DeviceListItemViewModel deviceListItemViewModel) {
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(deviceListItemViewModel.c(), RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        if (rangeExtenderDeviceState != null) {
            setInfo5GPanelView(org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledDownlink5G()), !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid5g()) && org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledUplink5G()), ((Integer) ObjectUtils.a(rangeExtenderDeviceState.getClientNum5G(), 0)).intValue());
        }
    }

    private boolean E0(DeviceListItemViewModel deviceListItemViewModel) {
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(deviceListItemViewModel.c(), RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        if (rangeExtenderDeviceState == null) {
            return true;
        }
        boolean z11 = !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid2g()) && org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledUplink2G());
        boolean z12 = org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledUplink2G()) && org.apache.commons.lang.b.a(rangeExtenderDeviceState.getConnectedUplink2G());
        boolean z13 = org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledUplink5G()) && org.apache.commons.lang.b.a(rangeExtenderDeviceState.getConnectedUplink5G());
        boolean z14 = !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid5g()) && org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledUplink5G());
        if (z11 && z12) {
            return true;
        }
        return z14 && z13;
    }

    private void F0(DeviceListItemViewModel deviceListItemViewModel) {
        if (E0(deviceListItemViewModel)) {
            I0();
        } else {
            s0(deviceListItemViewModel);
            D0(deviceListItemViewModel);
        }
        J0(deviceListItemViewModel);
        setNextActionView(deviceListItemViewModel.e());
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.k(deviceListItemViewModel.c(), SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
        boolean z11 = false;
        if (smartPlugDeviceState != null && Utils.J(smartPlugDeviceState.getRelayState(), 0) == 1) {
            z11 = true;
        }
        setPowerButtonView(z11, deviceListItemViewModel.a());
    }

    private void G0(String str, int i11) {
        if (TextUtils.isEmpty(str) || !((DeviceListItemViewModel) this.f14986e).a()) {
            this.L.setVisibility(4);
        } else {
            this.L.setVisibility(0);
            this.L.setText(str);
        }
        if (i11 > 0) {
            this.L.setCompoundDrawablePadding(m1.a.a(4.0f, getResources()));
            this.L.setCompoundDrawablesWithIntrinsicBounds(i11, 0, 0, 0);
        }
    }

    private void I0() {
        this.A.setVisibility(0);
        this.H.setVisibility(8);
        this.I.setVisibility(8);
        this.P.setVisibility(8);
        this.B.setVisibility(0);
    }

    private void J0(DeviceListItemViewModel deviceListItemViewModel) {
        com.tplink.hellotp.features.device.devicelist.a aVar;
        com.tplink.hellotp.features.device.devicelist.b bVarE = deviceListItemViewModel.e();
        if (bVarE == null || !bVarE.h() || (aVar = this.f14987f) == null) {
            return;
        }
        aVar.i0(deviceListItemViewModel.getId(), this, bVarE);
    }

    private void s0(DeviceListItemViewModel deviceListItemViewModel) {
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(deviceListItemViewModel.c(), RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        if (rangeExtenderDeviceState != null) {
            setInfo2GPanelView(org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledDownlink2G()), !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid2g()) && org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledUplink2G()), ((Integer) ObjectUtils.a(rangeExtenderDeviceState.getClientNum2G(), 0)).intValue());
        }
    }

    private void setInfo2GPanelView(boolean z11, boolean z12, int i11) {
        if (!z12 || !z11) {
            if (!z12) {
                this.H.setVisibility(8);
                this.P.setVisibility(8);
                return;
            } else {
                this.A.setVisibility(0);
                this.B.setVisibility(8);
                this.P.setVisibility(0);
                this.H.setText(p.device_off_uppercase);
                return;
            }
        }
        this.A.setVisibility(0);
        this.H.setVisibility(0);
        this.B.setVisibility(8);
        this.P.setVisibility(0);
        this.H.setText(i11 + SSLClient.WHITE_SPACE + getResources().getQuantityString(n.client_label, i11));
    }

    private void setInfo5GPanelView(boolean z11, boolean z12, int i11) {
        if (!z12 || !z11) {
            if (!z12) {
                this.I.setVisibility(8);
                return;
            }
            this.A.setVisibility(0);
            this.B.setVisibility(8);
            this.I.setText(p.device_off_uppercase);
            return;
        }
        this.A.setVisibility(0);
        this.I.setVisibility(0);
        this.B.setVisibility(8);
        this.I.setText(i11 + SSLClient.WHITE_SPACE + getResources().getQuantityString(n.client_label, i11));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(((DeviceListItemViewModel) vm2).c().getPassword());
            boolean zD = org.apache.commons.lang.b.d(((DeviceListItemViewModel) this.f14986e).c().isLocal());
            if (zIsEmpty && zD) {
                rb(this.f15128p0);
            } else {
                SmartREDetailActivity.qh(activity, ((DeviceListItemViewModel) this.f14986e).c());
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartre.b
    public void X1() {
        VM vm2 = this.f14986e;
        if (vm2 != 0 && ((DeviceListItemViewModel) vm2).e() != null && ((DeviceListItemViewModel) this.f14986e).e().h()) {
            DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
            DeviceState deviceStateK = td0.b.k(deviceContextC, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
            if (deviceStateK != null) {
                deviceStateK.setNextAction(null);
            }
            ((DeviceListItemViewModel) this.f14986e).j(null);
            ((DeviceListItemViewModel) this.f14986e).k(deviceContextC);
        }
        VM vm3 = this.f14986e;
        if (vm3 == 0 || this.f14987f == null) {
            return;
        }
        this.f14987f.i0(((DeviceListItemViewModel) vm3).getId(), this, null);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        if (deviceListItemViewModel != null) {
            F0(deviceListItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.L = (TextView) findViewById(i.active_text);
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) findViewById(i.power_button_view);
        this.M = devicePowerButtonView;
        devicePowerButtonView.setOnClickListener(this.W);
        this.A = findViewById(i.re_info_panel);
        this.B = findViewById(i.disconnected_text);
        this.H = (TextView) findViewById(i.client_num_2g);
        this.I = (TextView) findViewById(i.client_num_5g);
        this.P = findViewById(i.spacerBetweenBands);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartre.b
    public void q(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        if (com.tplink.common.i.j(msg)) {
            l.b(getContext(), getResources().getString(p.error_not_connect_to_device));
            return;
        }
        l.b(getContext(), getResources().getString(p.error_fail_to_control) + ((DeviceListItemViewModel) this.f14986e).getName() + ", error: " + msg);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.devicelist.item.smartre.a i1() {
        return new c(zd0.a.s(getContext()), x7.i.u().c().getDiscoveryManager());
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartre.b
    public void rb(SmartREAuthenticationDialogFragment.d dVar) {
        if (this.Q == null) {
            SmartREAuthenticationDialogFragment smartREAuthenticationDialogFragmentKd = SmartREAuthenticationDialogFragment.kd(((DeviceListItemViewModel) this.f14986e).c());
            this.Q = smartREAuthenticationDialogFragmentKd;
            smartREAuthenticationDialogFragmentKd.pd(dVar);
        }
        com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
        if (aVar != null) {
            aVar.x(this.Q, SmartREAuthenticationDialogFragment.f12576s);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartre.b
    public void setNextActionView(com.tplink.hellotp.features.device.devicelist.b bVar) {
        String str;
        str = "";
        int i11 = 0;
        if (bVar != null) {
            String strD = bVar.d(getContext());
            int iC = bVar.c();
            str = iC != 0 ? strD : "";
            if (!TextUtils.isEmpty(str)) {
                i11 = iC;
            }
        }
        G0(str, i11);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(xa.a aVar) {
        super.setOnlineStateView(aVar);
        if (aVar.a()) {
            return;
        }
        this.A.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.devicelist.item.camera.b
    public void setPowerButtonView(boolean z11, boolean z12) {
        super.setPowerButtonView(z11, z12);
        this.M.setVisibility((!z12 || this.f15000z) ? 4 : 0);
        this.M.setPowerState(z11);
        this.M.setEnabled(z12);
        this.M.c(false);
    }

    public void setTimerDisplayText(String str, long j11) {
        if (TextUtils.isEmpty(str) || j11 <= 0) {
            VM vm2 = this.f14986e;
            if (vm2 != 0 && ((DeviceListItemViewModel) vm2).e() != null) {
                com.tplink.hellotp.features.device.devicelist.b bVarE = ((DeviceListItemViewModel) this.f14986e).e();
                G0(bVarE.g(getContext()), bVarE.c());
            }
            X1();
            return;
        }
        VM vm3 = this.f14986e;
        if (vm3 != 0) {
            com.tplink.hellotp.features.device.devicelist.b bVarE2 = ((DeviceListItemViewModel) vm3).e();
            if (bVarE2 != null && !bVarE2.h()) {
                X1();
                return;
            }
            if (bVarE2 == null || !bVarE2.h()) {
                return;
            }
            G0(str + SSLClient.WHITE_SPACE + bVarE2.e(getContext()), bVarE2.c());
        }
    }

    public SmartREListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = new a();
        this.f15128p0 = new b();
    }

    public SmartREListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.W = new a();
        this.f15128p0 = new b();
    }
}
