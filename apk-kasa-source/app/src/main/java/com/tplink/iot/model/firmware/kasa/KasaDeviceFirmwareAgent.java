package com.tplink.iot.model.firmware.kasa;

import cn.k;
import com.tplink.hellotp.model.BaseDeviceUpdateInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Firmware;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListResponse;
import java.util.List;
import lt.i0;
import td0.c;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaDeviceFirmwareAgent extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private zd0.a f46527e;

    class a implements s<ThingFirmware> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AppServer f46528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IOTRequest f46529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f46530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f46531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ALKasaDevice f46532e;

        /* JADX INFO: renamed from: com.tplink.iot.model.firmware.kasa.KasaDeviceFirmwareAgent$a$a, reason: collision with other inner class name */
        class C0381a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f46534c;

            C0381a(r rVar) {
                this.f46534c = rVar;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                qb0.a.k("kasaFirmware", "get firmware list succeed ");
                qb0.a.f("kasaFirmware", xc0.b.i(iOTResponse));
                if (c.c(iOTResponse, GetIntlFwListResponse.class)) {
                    GetIntlFwListResponse getIntlFwListResponse = (GetIntlFwListResponse) iOTResponse.getData();
                    if (getIntlFwListResponse != null) {
                        if (!getIntlFwListResponse.getListing().isEmpty() && a.this.f46530c) {
                            qb0.a.k("kasaFirmware", "get firmware list succeed ");
                            getIntlFwListResponse.getListing().get(0);
                            this.f46534c.onNext(new ThingFirmware());
                        } else if (!getIntlFwListResponse.getListing().isEmpty() && !a.this.f46530c) {
                            Firmware firmware = getIntlFwListResponse.getListing().get(0);
                            a aVar = a.this;
                            KasaDeviceFirmwareAgent.this.h(aVar.f46531d, firmware);
                            ThingFirmware thingFirmwareJ = KasaDeviceFirmwareAgent.this.j(firmware);
                            this.f46534c.onNext(thingFirmwareJ);
                            ((TPIoTClientManager) s7.b.a(((s7.a) KasaDeviceFirmwareAgent.this).f88749b, TPIoTClientManager.class)).t0(a.this.f46532e.getDeviceIdMD5(), thingFirmwareJ);
                        }
                    }
                } else {
                    this.f46534c.onNext(new ThingFirmware());
                }
                this.f46534c.onComplete();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                this.f46534c.onError(new Exception("firmware onException"));
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                this.f46534c.onError(new Exception("firmware onFailed"));
            }
        }

        a(AppServer appServer, IOTRequest iOTRequest, boolean z11, DeviceContext deviceContext, ALKasaDevice aLKasaDevice) {
            this.f46528a = appServer;
            this.f46529b = iOTRequest;
            this.f46530c = z11;
            this.f46531d = deviceContext;
            this.f46532e = aLKasaDevice;
        }

        @Override // ze0.s
        public void subscribe(r<ThingFirmware> rVar) throws Exception {
            this.f46528a.invoke(this.f46529b, new C0381a(rVar));
        }
    }

    class b implements s<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractSmartDevice f46536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IOTRequest f46537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f46538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f46539d;

        class a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f46541c;

            a(r rVar) {
                this.f46541c = rVar;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                if (iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
                    this.f46541c.onNext(new k(false, true, false));
                    this.f46541c.onComplete();
                } else {
                    b bVar = b.this;
                    ((DeviceContextImpl) bVar.f46538c).setSoftwareVersion(bVar.f46539d);
                    this.f46541c.onNext(new k(true, false, false));
                    this.f46541c.onComplete();
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                k kVar = new k();
                kVar.o(false);
                kVar.n(true);
                kVar.p(false);
                kVar.r(b.this.f46538c.getDeviceAlias());
                kVar.j(b.this.f46538c.getDeviceId());
                this.f46541c.onNext(kVar);
                this.f46541c.onComplete();
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) b.this.f46538c;
                Boolean bool = Boolean.FALSE;
                deviceContextImpl.setIsLocal(bool);
                ((DeviceContextImpl) b.this.f46538c).setIsRemote(bool);
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                if (iOTResponse.getMsg().equalsIgnoreCase("Request timeout")) {
                    k kVar = new k();
                    kVar.o(false);
                    kVar.n(false);
                    kVar.p(true);
                    kVar.r(b.this.f46538c.getDeviceAlias());
                    kVar.j(b.this.f46538c.getDeviceId());
                    this.f46541c.onNext(kVar);
                    this.f46541c.onComplete();
                } else {
                    k kVar2 = new k();
                    kVar2.o(false);
                    kVar2.n(true);
                    kVar2.p(false);
                    kVar2.r(b.this.f46538c.getDeviceAlias());
                    kVar2.j(b.this.f46538c.getDeviceId());
                    this.f46541c.onNext(kVar2);
                    this.f46541c.onComplete();
                }
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) b.this.f46538c;
                Boolean bool = Boolean.FALSE;
                deviceContextImpl.setIsLocal(bool);
                ((DeviceContextImpl) b.this.f46538c).setIsRemote(bool);
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void i(IOTResponse iOTResponse) {
                qb0.a.f("kasaFirmware", "progress=" + xc0.b.i(iOTResponse));
                FirmwareDownloadProgress firmwareDownloadProgress = (iOTResponse == null || iOTResponse.getData() == null) ? null : (FirmwareDownloadProgress) iOTResponse.getData();
                if (firmwareDownloadProgress == null) {
                    this.f46541c.onError(new Exception("progress response is null"));
                    return;
                }
                k kVar = new k();
                kVar.o(false);
                kVar.n(false);
                kVar.p(false);
                kVar.m(true);
                kVar.r(b.this.f46538c.getDeviceAlias());
                kVar.j(b.this.f46538c.getDeviceId());
                kVar.l(firmwareDownloadProgress.getFlashTime());
                kVar.q(firmwareDownloadProgress.getRebootTime());
                kVar.k(firmwareDownloadProgress.getDownloadProgress().intValue());
                this.f46541c.onNext(kVar);
            }
        }

        b(AbstractSmartDevice abstractSmartDevice, IOTRequest iOTRequest, DeviceContext deviceContext, String str) {
            this.f46536a = abstractSmartDevice;
            this.f46537b = iOTRequest;
            this.f46538c = deviceContext;
            this.f46539d = str;
        }

        @Override // ze0.s
        public void subscribe(r<k> rVar) throws Exception {
            this.f46536a.invoke(this.f46537b, new a(rVar));
        }
    }

    public KasaDeviceFirmwareAgent(n7.b bVar) {
        super(bVar);
        this.f46527e = zd0.a.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseDeviceUpdateInfo h(DeviceContext deviceContext, Firmware firmware) {
        BaseDeviceUpdateInfo baseDeviceUpdateInfo = new BaseDeviceUpdateInfo(deviceContext);
        baseDeviceUpdateInfo.setFwReleaseLog(firmware.getFwReleaseLog());
        baseDeviceUpdateInfo.setFwType(String.valueOf(firmware.getFwType()));
        baseDeviceUpdateInfo.setFwUrl(firmware.getFwUrl());
        baseDeviceUpdateInfo.setFwVer(firmware.getFwVersion());
        baseDeviceUpdateInfo.setReleaseDate(firmware.getFwReleaseDate());
        return baseDeviceUpdateInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ThingFirmware j(Firmware firmware) {
        ThingFirmware thingFirmware = new ThingFirmware();
        if (firmware.getFwType() != null) {
            thingFirmware.setType(firmware.getFwType().intValue());
        }
        thingFirmware.setFwVer(firmware.getFwVersion());
        thingFirmware.setReleaseDate(firmware.getFwReleaseDate());
        thingFirmware.setReleaseNote(firmware.getFwReleaseLog());
        thingFirmware.setNeedToUpgrade(firmware.getFwVersion() != null);
        thingFirmware.setFwUrl(firmware.getFwUrl());
        return thingFirmware;
    }

    private boolean k(DeviceContext deviceContext) {
        return DeviceFactory.isClassAParentDevice(deviceContext) && deviceContext.getParentDeviceContext() == null;
    }

    private AbstractSmartDevice l(DeviceContext deviceContext) {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            com.tplink.hellotp.util.r.c("kasaFirmware", "Failed to resolve device", e11);
            return null;
        }
    }

    public q<ThingFirmware> i(ALKasaDevice aLKasaDevice, boolean z11) {
        DeviceContextImpl localIoTDevice = aLKasaDevice.getLocalIoTDevice();
        if (k(localIoTDevice)) {
            return q.h0(new ThingFirmware()).R0(jf0.a.c());
        }
        AppServer appServerFactory = AppServerFactory.getInstance();
        GetIntlFwListRequest getIntlFwListRequest = new GetIntlFwListRequest();
        String deviceId = localIoTDevice.getDeviceId();
        if (td0.b.y(localIoTDevice)) {
            deviceId = localIoTDevice.getParentDeviceContext().getDeviceId();
        }
        getIntlFwListRequest.setDeviceId(deviceId);
        getIntlFwListRequest.setOemId(localIoTDevice.getOemId());
        getIntlFwListRequest.setCurrentFirmwareVersion(td0.b.h(localIoTDevice.getSoftwareVersion()));
        getIntlFwListRequest.setHardwareId(localIoTDevice.getHardwareId());
        getIntlFwListRequest.setFirmwareId(localIoTDevice.getFirmwareId());
        return q.o(new a(appServerFactory, IOTRequest.builder().withUserContext((UserContextImpl) c.o(this.f46527e)).withRequest(getIntlFwListRequest).build(), z11, localIoTDevice, aLKasaDevice)).R0(jf0.a.c());
    }

    public q<k> m(String str, DeviceContext deviceContext, List<i0> list, String str2, boolean z11) {
        AbstractSmartDevice abstractSmartDeviceL = l(deviceContext);
        if (abstractSmartDeviceL == null) {
            return q.L(new Exception("device null"));
        }
        UpdateFwRequest updateFwRequest = new UpdateFwRequest();
        updateFwRequest.setFwUrl(str);
        updateFwRequest.setRequireFwDownload(Boolean.valueOf(!z11));
        return q.o(new b(abstractSmartDeviceL, new IOTRequest(c.i(this.f46527e, deviceContext), updateFwRequest), deviceContext, str2)).R0(jf0.a.c());
    }
}
