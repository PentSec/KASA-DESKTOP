package mi;

import android.text.TextUtils;
import com.tplink.hellotp.features.networkdetail.SmartReNetworkDetailsFragment;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.WirelessBand;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import java.util.List;

/* JADX INFO: compiled from: SmartReNetworkDetailsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements mi.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f82912f = SmartReNetworkDetailsFragment.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f82913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f82914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppManager f82915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f82916e;

    /* JADX INFO: compiled from: SmartReNetworkDetailsPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetUplinkWiFiInfoResponse getUplinkWiFiInfoResponse;
            if (iOTResponse == null || iOTResponse.getData() == null || (getUplinkWiFiInfoResponse = (GetUplinkWiFiInfoResponse) iOTResponse.getData()) == null || getUplinkWiFiInfoResponse.getUplinkWifiInfo() == null) {
                return;
            }
            RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(c.this.f82913b, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
            c.this.G8(rangeExtenderDeviceState);
            c.this.H8(rangeExtenderDeviceState, getUplinkWiFiInfoResponse.getUplinkWifiInfo());
            if (c.this.C8()) {
                c cVar = c.this;
                if (cVar.f82916e != null) {
                    b bVarB8 = cVar.B8();
                    int[] iArr = c.this.f82916e;
                    bVarB8.se(iArr[0], iArr[1]);
                }
                c.this.B8().Qe(rangeExtenderDeviceState);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.C8() && iOTResponse.getException() != null && c.this.C8()) {
                c.this.B8().b(iOTResponse.getException().getMessage());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getMsg() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getMsg());
        }
    }

    public c(DeviceContext deviceContext, zd0.a aVar, AppManager appManager) {
        this.f82913b = deviceContext;
        this.f82914c = aVar;
        this.f82915d = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(RangeExtenderDeviceState rangeExtenderDeviceState) {
        if (rangeExtenderDeviceState == null) {
            RangeExtenderDeviceState rangeExtenderDeviceState2 = new RangeExtenderDeviceState();
            if (this.f82913b.getVirtualDevices() == null || !this.f82913b.getVirtualDevices().containsKey("IOT.RANGEEXTENDER.SMARTPLUG")) {
                return;
            }
            ((DeviceContextImpl) this.f82913b.getVirtualDevices().get("IOT.RANGEEXTENDER.SMARTPLUG")).setDeviceState(rangeExtenderDeviceState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8(RangeExtenderDeviceState rangeExtenderDeviceState, List<AccessPoint> list) {
        for (AccessPoint accessPoint : list) {
            if (WirelessBand.BAND_2G.getValue().equalsIgnoreCase(accessPoint.getWirelessBand())) {
                if (!TextUtils.isEmpty(accessPoint.getSsid())) {
                    I8(accessPoint, rangeExtenderDeviceState);
                }
            } else if (WirelessBand.BAND_5G.getValue().equalsIgnoreCase(accessPoint.getWirelessBand()) && !TextUtils.isEmpty(accessPoint.getSsid())) {
                J8(accessPoint, rangeExtenderDeviceState);
            }
        }
    }

    private void I8(AccessPoint accessPoint, RangeExtenderDeviceState rangeExtenderDeviceState) {
        rangeExtenderDeviceState.setSsid2g(accessPoint.getSsid());
        rangeExtenderDeviceState.setConnectedUplink2G(accessPoint.getConnected());
        rangeExtenderDeviceState.setEnabledUplink2G(accessPoint.getEnabled());
        rangeExtenderDeviceState.setPassphrase2g(accessPoint.getPassword());
        rangeExtenderDeviceState.setMac2g(accessPoint.getBssid());
        rangeExtenderDeviceState.setRssi2G(accessPoint.getRssi());
        if (this.f82916e == null) {
            this.f82916e = new int[2];
        }
        this.f82916e[0] = accessPoint.getUplinkSpeed().intValue();
    }

    private void J8(AccessPoint accessPoint, RangeExtenderDeviceState rangeExtenderDeviceState) {
        rangeExtenderDeviceState.setSsid5g(accessPoint.getSsid());
        rangeExtenderDeviceState.setConnectedUplink5G(accessPoint.getConnected());
        rangeExtenderDeviceState.setEnabledUplink5G(accessPoint.getEnabled());
        rangeExtenderDeviceState.setPassphrase5g(accessPoint.getPassword());
        rangeExtenderDeviceState.setMac5g(accessPoint.getBssid());
        rangeExtenderDeviceState.setRssi5G(accessPoint.getRssi());
        if (this.f82916e == null) {
            this.f82916e = new int[2];
        }
        this.f82916e[1] = accessPoint.getUplinkSpeed().intValue();
    }

    @Override // mi.a
    public void P6() {
        AbstractSmartDevice abstractSmartDevice;
        if (this.f82913b == null) {
            return;
        }
        IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(td0.c.o(this.f82914c), this.f82913b), new GetUplinkWiFiInfoRequest());
        try {
            abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(this.f82913b.getDeviceType(), this.f82913b.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f82912f, "Failed to resolve device", e11);
            abstractSmartDevice = null;
        }
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequest, new a());
    }
}
