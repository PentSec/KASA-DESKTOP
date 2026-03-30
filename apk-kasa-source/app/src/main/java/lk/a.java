package lk;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: CameraPostSetupFirmwareUpdater.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f81985a = "a";

    /* JADX INFO: renamed from: lk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraPostSetupFirmwareUpdater.java */
    class RunnableC0599a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f81986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractFirmwareUpgradeAgent f81987b;

        RunnableC0599a(AndroidResponseHandler androidResponseHandler, AbstractFirmwareUpgradeAgent abstractFirmwareUpgradeAgent) {
            this.f81986a = androidResponseHandler;
            this.f81987b = abstractFirmwareUpgradeAgent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f81986a.handle(this.f81987b.send());
        }
    }

    @Nullable
    private AbstractSmartDevice b(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f81985a, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // lk.c
    public void a(IOTRequest iOTRequest, AndroidResponseHandler androidResponseHandler) {
        DeviceContextImpl deviceContext = iOTRequest.getIotContext().getDeviceContext();
        if (b(deviceContext) == null) {
            return;
        }
        iOTRequest.setResponseHandler(androidResponseHandler);
        new Thread(new RunnableC0599a(androidResponseHandler, d.d(deviceContext, iOTRequest))).start();
    }
}
