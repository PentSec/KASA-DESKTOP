package vm;

import android.location.Location;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: DeviceLocationSetter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f91649b = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f91650a;

    /* JADX INFO: renamed from: vm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceLocationSetter.java */
    class C0772a extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceContext f91651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UserContext f91652c;

        C0772a(DeviceContext deviceContext, UserContext userContext) {
            this.f91651b = deviceContext;
            this.f91652c = userContext;
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(Location location) {
            com.tplinkra.iot.authentication.model.Location location2 = new com.tplinkra.iot.authentication.model.Location();
            location2.setLatitude(Double.valueOf(location.getLatitude()));
            location2.setLongitude(Double.valueOf(location.getLongitude()));
            a.this.c(this.f91651b, this.f91652c, location2);
        }
    }

    /* JADX INFO: compiled from: DeviceLocationSetter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(a.f91649b, "Set Location complete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a(a.f91649b, "Set Location exception");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(a.f91649b, "Set Location failed");
        }
    }

    public a(h hVar) {
        this.f91650a = hVar;
    }

    public void b(DeviceContext deviceContext, UserContext userContext) {
        this.f91650a.s().a(new C0772a(deviceContext, userContext)).b();
    }

    public void c(DeviceContext deviceContext, UserContext userContext, com.tplinkra.iot.authentication.model.Location location) {
        if (deviceContext == null) {
            r.b(f91649b, "Unable to set device location");
            return;
        }
        double dDoubleValue = location.getLongitude().doubleValue();
        double dDoubleValue2 = location.getLatitude().doubleValue();
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            SetDeviceLocationRequest setDeviceLocationRequest = new SetDeviceLocationRequest();
            setDeviceLocationRequest.setLongitude(Double.valueOf(dDoubleValue));
            setDeviceLocationRequest.setLatitude(Double.valueOf(dDoubleValue2));
            abstractSmartDevice.invoke(td0.c.l(ContextFactory.b(userContext, deviceContext), setDeviceLocationRequest), new b());
        } catch (UnknownDeviceException e11) {
            r.b(f91649b, e11.getMessage());
        }
    }
}
