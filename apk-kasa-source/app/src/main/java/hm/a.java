package hm;

import android.content.res.Resources;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.common.i;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.SetWiFiInfoRequest;
import gm.k;
import gm.l;
import td0.c;
import u7.p;

/* JADX INFO: compiled from: QuickSetupManualSetWifiPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<l> implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zd0.a f77466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DeviceContext f77467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Resources f77468d;

    /* JADX INFO: renamed from: hm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QuickSetupManualSetWifiPresenter.java */
    class C0515a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TPScanResult f77469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f77470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SetWiFiInfoRequest f77471e;

        C0515a(TPScanResult tPScanResult, String str, SetWiFiInfoRequest setWiFiInfoRequest) {
            this.f77469c = tPScanResult;
            this.f77470d = str;
            this.f77471e = setWiFiInfoRequest;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("QuickSetupManualSetWifiPresenter", "set network succeed go to config progress screen");
            if (!a.this.C8() || iOTResponse == null) {
                return;
            }
            a.this.B8().Ra(this.f77469c, this.f77470d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("QuickSetupManualSetWifiPresenter", "set network exception");
            if (!a.this.C8() || iOTResponse == null) {
                return;
            }
            a.this.B8().R3(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e("QuickSetupManualSetWifiPresenter", "set network failed");
            if (!a.this.C8() || iOTResponse == null) {
                return;
            }
            a.this.B8().R3(iOTResponse.getMsg());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            a aVar = a.this;
            aVar.G8(aVar.f77467c, this.f77471e, iOTResponse);
        }
    }

    /* JADX INFO: compiled from: QuickSetupManualSetWifiPresenter.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f77473a;

        static {
            int[] iArr = new int[AccessPointKeyType.values().length];
            f77473a = iArr;
            try {
                iArr[AccessPointKeyType.WPAPSK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f77473a[AccessPointKeyType.WPA2PSK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f77473a[AccessPointKeyType.WEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(zd0.a aVar, DeviceContext deviceContext, Resources resources) {
        this.f77466b = aVar;
        this.f77467c = deviceContext;
        this.f77468d = resources;
    }

    private boolean E8() {
        DeviceContext deviceContext = this.f77467c;
        if (deviceContext == null || !deviceContext.getDeviceType().equalsIgnoreCase("IOT.SMARTPLUGSWITCH") || this.f77467c.getModel().startsWith(DeviceRegistry.SmartPlug.HS105) || i.e(i.f(this.f77467c.getSoftwareVersion()), "1.0.9") >= 0 || !C8()) {
            return true;
        }
        B8().R3(this.f77468d.getString(p.firmware_update_manual_setup_upgrade));
        return false;
    }

    private AccessPointCipherType F8(TPScanResult tPScanResult) {
        int i11 = b.f77473a[AccessPointKeyType.fromId(Integer.valueOf(tPScanResult.getKeyType())).ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? AccessPointCipherType.AES : AccessPointCipherType.NONE : AccessPointCipherType.AES : AccessPointCipherType.TKIP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(DeviceContext deviceContext, SetWiFiInfoRequest setWiFiInfoRequest, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSmartDevice.setWiFiInfo).c("value", setWiFiInfoRequest.getKeyType().getId()).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", ResetParams.ON_BOARDING).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // gm.k
    public void U(TPScanResult tPScanResult, String str) {
        r.e("QuickSetupManualSetWifiPresenter", "Set device to join network" + tPScanResult.getSsid());
        if (E8()) {
            try {
                SmartDevice smartDeviceResolve = DeviceFactory.resolve(this.f77467c.getDeviceType(), this.f77467c.getModel());
                SetWiFiInfoRequest setWiFiInfoRequest = new SetWiFiInfoRequest();
                setWiFiInfoRequest.setSsid(tPScanResult.getSsid());
                setWiFiInfoRequest.setPassword(str);
                setWiFiInfoRequest.setKeyType(AccessPointKeyType.fromId(Integer.valueOf(tPScanResult.getKeyType())));
                if (this.f77467c.getDeviceType().equalsIgnoreCase("IOT.SMARTBULB")) {
                    setWiFiInfoRequest.setCipherType(F8(tPScanResult));
                }
                if (this.f77467c.getDeviceType().equalsIgnoreCase(DeviceRegistry.IOT_CAMERA)) {
                    setWiFiInfoRequest.setCipherType(AccessPointCipherType.AUTO);
                }
                smartDeviceResolve.invoke(c.l(c.i(this.f77466b, this.f77467c), setWiFiInfoRequest), new C0515a(tPScanResult, str, setWiFiInfoRequest));
            } catch (UnknownDeviceException e11) {
                e11.printStackTrace();
                if (C8()) {
                    B8().R3("Device not Supported");
                }
            }
        }
    }
}
