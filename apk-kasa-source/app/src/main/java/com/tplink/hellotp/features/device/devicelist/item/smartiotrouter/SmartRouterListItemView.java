package com.tplink.hellotp.features.device.devicelist.item.smartiotrouter;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.detail.smartiotrouter.SRDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.NoMvpDeviceListItemView;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.InternetStatus;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import u7.i;
import u7.p;
import xa.a;

/* JADX INFO: loaded from: classes3.dex */
public class SmartRouterListItemView extends NoMvpDeviceListItemView<DeviceListItemViewModel> {
    private View A;
    private View B;
    private TextView H;
    private View I;
    private TextView L;
    private ImageView M;

    public SmartRouterListItemView(Context context) {
        super(context);
    }

    private void V(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        if (deviceContextC == null || deviceContextC.getDeviceState() == null || !(deviceContextC.getDeviceState() instanceof RouterDeviceState)) {
            return;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) deviceContextC.getDeviceState();
        boolean z11 = Utils.O(routerDeviceState.isWan2gEnable(), false) || Utils.O(routerDeviceState.isWan5gEnable(), false);
        String string = getResources().getString(p.device_off);
        if (z11) {
            int iJ = Utils.J(routerDeviceState.getWirelessClientsCount(), 0);
            String string2 = getResources().getString(p.device_list_re_clients);
            if (iJ == 1) {
                string2 = getResources().getString(p.device_list_re_client);
            }
            string = Integer.toString(iJ) + SSLClient.WHITE_SPACE + string2;
        }
        this.H.setText(string);
        this.B.setVisibility(0);
    }

    private void W(boolean z11) {
        this.A.setVisibility(z11 ? 0 : 8);
        this.B.setVisibility(z11 ? 8 : 0);
        this.I.setVisibility(z11 ? 8 : 0);
    }

    private boolean Y(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        if (deviceContextC == null || deviceContextC.getDeviceState() == null || !(deviceContextC.getDeviceState() instanceof RouterDeviceState) || ((RouterDeviceState) deviceContextC.getDeviceState()).getWanConnectionStatus() == null) {
            return false;
        }
        InternetStatus wanConnectionStatus = ((RouterDeviceState) deviceContextC.getDeviceState()).getWanConnectionStatus();
        return wanConnectionStatus == InternetStatus.UNPLUGGED || wanConnectionStatus == InternetStatus.NOT_CONNECTED;
    }

    private void Z(DeviceListItemViewModel deviceListItemViewModel) {
        if (deviceListItemViewModel.a()) {
            if (Y(deviceListItemViewModel)) {
                W(true);
                return;
            }
            W(false);
            V(deviceListItemViewModel);
            S(deviceListItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            SRDetailActivity.th(activity, ((DeviceListItemViewModel) vm2).c().getDeviceId());
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(a aVar) {
        super.O(aVar);
        ImageView imageView = this.M;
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

    public void S(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        if (deviceContextC == null || deviceContextC.getDeviceState() == null || !(deviceContextC.getDeviceState() instanceof RouterDeviceState)) {
            return;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) deviceContextC.getDeviceState();
        boolean z11 = Utils.O(routerDeviceState.isWan2gGuestEnable(), false) || Utils.O(routerDeviceState.isWan5gGuestEnable(), false);
        String string = getResources().getString(p.device_off);
        if (z11) {
            int iJ = Utils.J(routerDeviceState.getGuestClientsCount(), 0);
            String string2 = getResources().getString(p.device_list_guests);
            if (iJ == 1) {
                string2 = getResources().getString(p.device_list_guest);
            }
            string = Integer.toString(iJ) + SSLClient.WHITE_SPACE + string2;
        }
        this.L.setText(string);
        this.I.setVisibility(0);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.A = findViewById(i.disconnected_text);
        this.B = findViewById(i.network_status_info);
        this.H = (TextView) findViewById(i.network_status_text);
        this.I = findViewById(i.guest_status_info);
        this.L = (TextView) findViewById(i.guest_status_text);
        this.M = (ImageView) findViewById(i.tv_right_arrow);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setDeviceImage(a aVar) {
        super.B(aVar, true);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(a aVar) {
        super.setOnlineStateView(aVar);
        if (aVar.a()) {
            return;
        }
        this.A.setVisibility(8);
        this.B.setVisibility(8);
        this.I.setVisibility(8);
    }

    public SmartRouterListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SmartRouterListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
