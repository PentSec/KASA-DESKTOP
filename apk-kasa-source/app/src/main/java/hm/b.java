package hm;

import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import gm.m;
import gm.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import td0.c;

/* JADX INFO: compiled from: QuickSetupNetWorkListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<n> implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f77474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f77475c;

    /* JADX INFO: compiled from: QuickSetupNetWorkListPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            List<AccessPoint> accessPoints = ((ScanWiFiResponse) iOTResponse.getData()).getAccessPoints();
            ArrayList arrayList = new ArrayList();
            Iterator<AccessPoint> it = accessPoints.iterator();
            while (it.hasNext()) {
                arrayList.add(new TPScanResult(it.next()));
            }
            if (b.this.C8()) {
                b.this.B8().Cf(arrayList);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (!b.this.C8() || iOTResponse == null) {
                return;
            }
            b.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (!b.this.C8() || iOTResponse == null) {
                return;
            }
            b.this.B8().a(iOTResponse.getMsg());
        }
    }

    public b(DeviceContext deviceContext, zd0.a aVar) {
        this.f77474b = deviceContext;
        this.f77475c = aVar;
    }

    @Override // gm.m
    public void p4() {
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) c.n(this.f77474b.getDeviceType(), this.f77474b.getModel());
            if (abstractSmartDevice == null) {
                return;
            }
            ScanWiFiRequest scanWiFiRequest = new ScanWiFiRequest();
            scanWiFiRequest.setRefresh(1);
            abstractSmartDevice.invoke(c.l(c.i(this.f77475c, this.f77474b), scanWiFiRequest), new a());
        } catch (UnknownDeviceException unused) {
        }
    }
}
