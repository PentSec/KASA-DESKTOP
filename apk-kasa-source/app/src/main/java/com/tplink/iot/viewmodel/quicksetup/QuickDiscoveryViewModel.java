package com.tplink.iot.viewmodel.quicksetup;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.b;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.QuickDiscoveryRepository;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Iterator;
import java.util.List;
import s7.b;
import vm.f;
import x7.i;
import zp.a;

/* JADX INFO: loaded from: classes5.dex */
public class QuickDiscoveryViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final QuickDiscoveryRepository f61760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPIoTClientManager f61761b;

    public QuickDiscoveryViewModel(Application application) {
        super(application);
        a aVarG = u10.a.g();
        this.f61760a = (QuickDiscoveryRepository) b.a(aVarG, QuickDiscoveryRepository.class);
        this.f61761b = (TPIoTClientManager) b.a(aVarG, TPIoTClientManager.class);
    }

    private void o(DeviceContext deviceContext) {
        if ("IOT.SMARTPLUGSWITCH".equals(deviceContext.getDeviceType()) || "IOT.SMARTBULB".equals(deviceContext.getDeviceType())) {
            new c(zd0.a.s(i.e())).d(deviceContext);
        }
    }

    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a s() {
        zd0.a aVarR = zd0.a.r();
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getApplication().getApplicationContext());
        i iVarU = i.u();
        f fVarA = iVarU.i().a();
        return new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a(new b.C0329b().o(aVarR).z(timeZoneInfo).t(fVarA).q(new vm.a(iVarU.i().b())).y(iVarU.p()).u(iVarU.i().b()).v((com.tplink.hellotp.domain.device.psecertification.a) iVarU.h().get(com.tplink.hellotp.domain.device.psecertification.a.class)).n());
    }

    private void u(DeviceContextImpl deviceContextImpl) {
        if (deviceContextImpl != null) {
            this.f61761b.W2(new ALKasaDevice(deviceContextImpl));
            this.f61760a.v(ac0.a.h(deviceContextImpl.getDeviceId()));
        }
    }

    private void w(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return;
        }
        s().j(deviceContext);
    }

    public boolean p() {
        return this.f61760a.n();
    }

    public LiveData<List<TPDiscoverDevice>> q() {
        return this.f61760a.o();
    }

    @NonNull
    public List<TPDiscoverDevice> r() {
        return this.f61760a.p();
    }

    public void t() {
        this.f61761b.H2().L0();
    }

    public void v(TPDiscoverDevice tPDiscoverDevice) {
        if (tPDiscoverDevice == null || tPDiscoverDevice.getKasaUdpDevice() == null) {
            return;
        }
        DeviceContextImpl kasaUdpDevice = tPDiscoverDevice.getKasaUdpDevice();
        if (!td0.b.y(kasaUdpDevice)) {
            u(kasaUdpDevice);
            w(kasaUdpDevice);
            o(kasaUdpDevice);
            return;
        }
        DeviceContextImpl parentDeviceContext = kasaUdpDevice.getParentDeviceContext();
        if (parentDeviceContext != null) {
            List<DeviceContext> childDevices = parentDeviceContext.getChildDevices();
            if (childDevices != null) {
                Iterator<DeviceContext> it = childDevices.iterator();
                while (it.hasNext()) {
                    u((DeviceContextImpl) it.next());
                }
                u(parentDeviceContext);
                w(parentDeviceContext);
            }
            o(parentDeviceContext);
        }
    }
}
