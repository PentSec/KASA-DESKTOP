package com.tplink.hellotp.features.device.devicelist.item.rangeextender;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.activity.EnterPasswordActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import u7.n;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class RangeExtenderListItemView extends AbstractDeviceListItemView<b, a, DeviceListItemViewModel> implements b {
    private static final String Q = "RangeExtenderListItemView";
    private View A;
    private View B;
    private View H;
    private View I;
    private TextView L;
    private TextView M;
    private ImageView P;

    public RangeExtenderListItemView(Context context) {
        super(context);
    }

    private void V(DeviceListItemViewModel deviceListItemViewModel) {
        zd0.a aVarS = zd0.a.s(getContext());
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) deviceListItemViewModel.c().getDeviceState();
        String strC = aVarS.C(rangeExtenderDeviceState.getMac2g());
        setInfo2GPanelView(rangeExtenderDeviceState.getEnabledDownlink2G().booleanValue(), (TextUtils.isEmpty(strC) || "TP-LINK_2G_EXT".equals(strC)) ? false : true, rangeExtenderDeviceState.getClientNum2G().intValue());
    }

    private void W(DeviceListItemViewModel deviceListItemViewModel) {
        zd0.a aVarS = zd0.a.s(getContext());
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) deviceListItemViewModel.c().getDeviceState();
        String strC = aVarS.C(rangeExtenderDeviceState.getMac5g());
        setInfo5GPanelView(rangeExtenderDeviceState.getEnabledDownlink5G().booleanValue(), (TextUtils.isEmpty(strC) || "TP-LINK_5G_EXT".equals(strC)) ? false : true, rangeExtenderDeviceState.getClientNum5G().intValue());
    }

    private boolean Y(DeviceListItemViewModel deviceListItemViewModel) {
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) deviceListItemViewModel.c().getDeviceState();
        if (rangeExtenderDeviceState == null) {
            return true;
        }
        return (rangeExtenderDeviceState.getEnabledUplink2G().booleanValue() && !rangeExtenderDeviceState.getConnectedUplink2G().booleanValue()) && (rangeExtenderDeviceState.getEnabledUplink5G().booleanValue() && !rangeExtenderDeviceState.getConnectedUplink5G().booleanValue());
    }

    private void Z(DeviceListItemViewModel deviceListItemViewModel) {
        if (Y(deviceListItemViewModel)) {
            a0();
        } else {
            V(deviceListItemViewModel);
            W(deviceListItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        if (this.f14986e == 0 || getPresenter() == 0) {
            return;
        }
        ((a) getPresenter()).m7((DeviceListItemViewModel) this.f14986e, i11);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        ImageView imageView = this.P;
        if (imageView != null) {
            imageView.setVisibility(this.f15000z ? 8 : 0);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        if (deviceListItemViewModel != null) {
            Z(deviceListItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        i iVarU = i.u();
        return new c(aVarS, iVarU.l(), iVarU.q(), (WifiManager) getContext().getSystemService(ResetParams.WIFI));
    }

    public void a0() {
        this.A.setVisibility(0);
        this.B.setVisibility(8);
        this.H.setVisibility(8);
        this.I.setVisibility(0);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.rangeextender.b
    public void g9() {
        try {
            Activity activity = (Activity) getContext();
            activity.startActivity(new Intent(activity, (Class<?>) EnterPasswordActivity.class));
            activity.finish();
        } catch (ClassCastException e11) {
            r.b(Q, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.rangeextender.b
    public void h3(boolean z11) {
        if (z11 && this.f14987f != null) {
            this.f14987f.g0(getResources().getString(p.alert_device_unreachable_title), getResources().getString(p.alert_device_unreachable_message));
        } else if (this.f14987f != null) {
            this.f14987f.g0(getResources().getString(p.alert_unreachable_title), getResources().getString(p.alert_unreachable_desc));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.rangeextender.b
    public void k4() {
        if (this.f14987f != null) {
            this.f14987f.U(getResources().getString(p.connecting_to_range_extender));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.A = findViewById(u7.i.re_info_panel);
        this.B = findViewById(u7.i.re_info_2g);
        this.H = findViewById(u7.i.re_info_5g);
        this.I = findViewById(u7.i.disconnected_text);
        this.L = (TextView) findViewById(u7.i.client_num_2g);
        this.M = (TextView) findViewById(u7.i.client_num_5g);
        this.P = (ImageView) findViewById(u7.i.tv_right_arrow);
    }

    public void setInfo2GPanelView(boolean z11, boolean z12, int i11) {
        if (!z12 || !z11) {
            if (!z12) {
                this.B.setVisibility(8);
                return;
            }
            this.A.setVisibility(0);
            this.B.setVisibility(0);
            this.I.setVisibility(8);
            this.L.setText(p.device_off_uppercase);
            return;
        }
        this.A.setVisibility(0);
        this.B.setVisibility(0);
        this.I.setVisibility(8);
        this.L.setText(i11 + SSLClient.WHITE_SPACE + getResources().getQuantityString(n.client_label, i11));
    }

    public void setInfo5GPanelView(boolean z11, boolean z12, int i11) {
        if (!z12 || !z11) {
            if (!z12) {
                this.H.setVisibility(8);
                return;
            }
            this.A.setVisibility(0);
            this.H.setVisibility(0);
            this.I.setVisibility(8);
            this.L.setText(p.device_off_uppercase);
            return;
        }
        this.A.setVisibility(0);
        this.H.setVisibility(0);
        this.I.setVisibility(8);
        this.M.setText(i11 + SSLClient.WHITE_SPACE + getResources().getQuantityString(n.client_label, i11));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(xa.a aVar) {
        super.setOnlineStateView(aVar);
        if (aVar.a()) {
            return;
        }
        this.A.setVisibility(8);
    }

    public RangeExtenderListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RangeExtenderListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
