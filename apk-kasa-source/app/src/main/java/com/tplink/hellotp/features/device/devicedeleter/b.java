package com.tplink.hellotp.features.device.devicedeleter;

import android.util.Log;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CommonLocalDeleter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements c<DeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14877a = b.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f14878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f14879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tplink.hellotp.features.scene.d f14880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lh.d f14881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.tplink.hellotp.features.notification.a f14882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final z8.a f14883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f f14884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j8.a f14885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ie.a f14886j;

    public b(AppManager appManager, zd0.a aVar, com.tplink.hellotp.features.scene.d dVar, lh.d dVar2, com.tplink.hellotp.features.notification.a aVar2, z8.a aVar3, com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f fVar, j8.a aVar4, ie.a aVar5) {
        this.f14878b = aVar;
        this.f14879c = appManager;
        this.f14880d = dVar;
        this.f14881e = dVar2;
        this.f14882f = aVar2;
        this.f14883g = aVar3;
        this.f14884h = fVar;
        this.f14885i = aVar4;
        this.f14886j = aVar5;
    }

    private void b(DeviceContext deviceContext) {
        if (DeviceType.getDeviceTypeFrom(deviceContext) == DeviceType.IP_CAMERA) {
            this.f14884h.c(deviceContext.getDeviceId());
            this.f14886j.g(deviceContext.getDeviceId(), false);
            this.f14886j.f(deviceContext.getDeviceId(), false);
        }
    }

    private void e(DeviceContext deviceContext, d.a aVar) {
        List<DeviceContext> listX;
        if (td0.b.z(deviceContext) && DeviceFactory.isClassBParentDevice(deviceContext) && (listX = this.f14879c.x(deviceContext)) != null && !listX.isEmpty()) {
            Iterator<DeviceContext> it = listX.iterator();
            while (it.hasNext()) {
                h(it.next());
            }
        }
        ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(ac0.a.h(deviceContext.getDeviceId()), KasaProviderRepository.class)).A0(deviceContext);
        this.f14879c.getDiscoveryManager().v(deviceContext);
        h(deviceContext);
        g(deviceContext);
        b(deviceContext);
        if (nd.a.INSTANCE.g(deviceContext)) {
            this.f14885i.a(deviceContext.getDeviceId());
        }
        if (aVar != null) {
            aVar.v1();
        }
    }

    private boolean f(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return "KC300".equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC310.equals(deviceContext.getModel());
    }

    private void g(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (td0.b.g0(deviceContext) || deviceTypeFrom == DeviceType.IP_CAMERA) {
            this.f14882f.c(deviceContext, new ud0.a());
        }
    }

    private void h(DeviceContext deviceContext) {
        if (this.f14878b.c0()) {
            if (deviceContext.getVirtualDevices() == null || (deviceContext.getVirtualDevices() != null && deviceContext.getVirtualDevices().isEmpty())) {
                this.f14880d.b(deviceContext.getDeviceId(), deviceContext.getDeviceKey());
                this.f14881e.c(deviceContext.getDeviceId());
                this.f14883g.V(deviceContext.getDeviceId());
                return;
            }
            for (Map.Entry<String, ? extends DeviceContext> entry : deviceContext.getVirtualDevices().entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    this.f14880d.b(entry.getValue().getDeviceId(), entry.getKey());
                    this.f14881e.c(deviceContext.getDeviceId());
                    this.f14883g.V(deviceContext.getDeviceId());
                }
            }
        }
    }

    private void i(DeviceContext deviceContext, d.a aVar) {
        ResetRequest resetRequest = new ResetRequest();
        resetRequest.setDelay(0);
        if (f(deviceContext)) {
            resetRequest.setFullReset(Boolean.TRUE);
        }
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion())).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f14878b), deviceContext), resetRequest), null);
        } catch (UnknownDeviceException e11) {
            r.b(this.f14877a, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void delete(DeviceContext deviceContext) {
        a(deviceContext, null);
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(DeviceContext deviceContext, d.a aVar) {
        r.a(this.f14877a, "deleteDeviceLocally deviceId - " + deviceContext.getDeviceId());
        if (aVar != null) {
            aVar.N9();
        }
        if (mb.a.o(deviceContext)) {
            i(deviceContext, aVar);
        }
        e(deviceContext, aVar);
    }
}
