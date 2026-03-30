package com.tplink.hellotp.features.device.devicelist.item.rangeextender;

import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.tplink.common.g;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.model.RangeExtenderManager;
import com.tplink.hellotp.model.TaskManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;

/* JADX INFO: compiled from: RangeExtenderListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<b> implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f15113f = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f15114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RangeExtenderManager f15115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TaskManager f15116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WifiManager f15117e;

    c(zd0.a aVar, RangeExtenderManager rangeExtenderManager, TaskManager taskManager, WifiManager wifiManager) {
        this.f15114b = aVar;
        this.f15115c = rangeExtenderManager;
        this.f15116d = taskManager;
        this.f15117e = wifiManager;
    }

    private boolean D8(DeviceListItemViewModel deviceListItemViewModel) {
        String strTrim = g.c(this.f15117e).trim();
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) deviceListItemViewModel.c().getDeviceState();
        String strTrim2 = this.f15114b.Z(rangeExtenderDeviceState.getMac2g()).trim();
        String strTrim3 = this.f15114b.Z(rangeExtenderDeviceState.getMac5g()).trim();
        return (strTrim.equalsIgnoreCase(strTrim2) && !strTrim2.equals("")) || (strTrim.equalsIgnoreCase(strTrim3) && !strTrim3.equals(""));
    }

    private void E8(DeviceListItemViewModel deviceListItemViewModel, int i11) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        this.f15115c.setDeviceIndex(deviceListItemViewModel.c().getDeviceId());
        r.a(f15113f, "set host ip: " + deviceContextC.getIPAddress());
        this.f15115c.setHost(deviceContextC.getIPAddress());
        String password = deviceContextC.getPassword();
        if (TextUtils.isEmpty(password)) {
            if (C8()) {
                B8().g9();
            }
        } else {
            this.f15116d.u("admin", password);
            if (C8()) {
                B8().k4();
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.rangeextender.a
    public void m7(DeviceListItemViewModel deviceListItemViewModel, int i11) {
        if (deviceListItemViewModel.a()) {
            E8(deviceListItemViewModel, i11);
        } else if (C8()) {
            B8().h3(D8(deviceListItemViewModel));
        }
    }
}
