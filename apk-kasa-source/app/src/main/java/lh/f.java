package lh;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: InvokeRequestCallable.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements Callable<IOTResponse> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Long f81870b = 20000L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap<String, Long> f81871c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOTRequest f81872a;

    public f(IOTRequest iOTRequest) {
        this.f81872a = iOTRequest;
    }

    private boolean b(IOTResponse iOTResponse) {
        return iOTResponse.getStatus() == IOTResponseStatus.ERROR && ((iOTResponse.getException() instanceof SocketTimeoutException) || (iOTResponse.getException() instanceof IOException));
    }

    private String c(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String deviceModel = deviceContext.getDeviceModel();
        if (Utils.h0(deviceModel)) {
            deviceModel = deviceContext.getModel();
        }
        String strA = DiscoveryUtils.a(deviceModel, deviceContext.getHardwareVersion());
        return (!Utils.h0(strA) || deviceContext.getParentDeviceContext() == null) ? strA : c(deviceContext.getParentDeviceContext());
    }

    private boolean d(DeviceContext deviceContext) {
        ConcurrentHashMap<String, Long> concurrentHashMap = f81871c;
        Long l11 = concurrentHashMap.get(deviceContext.getDeviceId());
        if (l11 == null) {
            return false;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        if (lValueOf.longValue() - l11.longValue() <= f81870b.longValue()) {
            return true;
        }
        concurrentHashMap.replace(deviceContext.getDeviceId(), lValueOf);
        return false;
    }

    private void e(IOTResponse iOTResponse, DeviceContext deviceContext) {
        if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) {
            ConcurrentHashMap<String, Long> concurrentHashMap = f81871c;
            if (concurrentHashMap.containsKey(deviceContext.getDeviceId())) {
                concurrentHashMap.remove(deviceContext.getDeviceId());
                return;
            }
        }
        if (b(iOTResponse)) {
            ConcurrentHashMap<String, Long> concurrentHashMap2 = f81871c;
            if (concurrentHashMap2.putIfAbsent(deviceContext.getDeviceId(), Long.valueOf(System.currentTimeMillis())) != null) {
                concurrentHashMap2.replace(deviceContext.getDeviceId(), Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IOTResponse call() throws Exception {
        DeviceContextImpl deviceContext = this.f81872a.getIotContext().getDeviceContext();
        if (d(deviceContext)) {
            return this.f81872a.clone(IOTResponseStatus.FAILED, "Device timeout");
        }
        IOTResponse iOTResponseInvoke = ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), c(deviceContext))).invoke(this.f81872a);
        iOTResponseInvoke.setRequest(this.f81872a);
        iOTResponseInvoke.setRequestId(this.f81872a.getRequestId());
        e(iOTResponseInvoke, deviceContext);
        return iOTResponseInvoke;
    }
}
