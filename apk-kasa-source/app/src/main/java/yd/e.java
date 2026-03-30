package yd;

import android.content.res.Resources;
import androidx.annotation.Nullable;
import cn.k;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.BaseDeviceUpdateInfo;
import com.tplink.hellotp.util.r;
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
import com.tplinkra.iot.devices.common.GetFirmwareListRequest;
import com.tplinkra.iot.devices.common.GetFirmwareListResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListResponse;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import u7.p;

/* JADX INFO: compiled from: FirmwareUpdateFragmentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends com.tplink.hellotp.ui.mvp.a<yd.b> implements yd.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f93243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f93244c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppManager f93246e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<String> f93245d = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    AtomicInteger f93247f = new AtomicInteger(0);

    /* JADX INFO: compiled from: FirmwareUpdateFragmentPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f93248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f93249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f93250e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f93251f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object[] objArr, boolean z11, DeviceContext deviceContext, List list, List list2) {
            super(objArr);
            this.f93248c = z11;
            this.f93249d = deviceContext;
            this.f93250e = list;
            this.f93251f = list2;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.e("FirmwareUpdateFragmentPresenter", "get firmware list succeed ");
                GetFirmwareListResponse getFirmwareListResponse = (GetFirmwareListResponse) iOTResponse.getData();
                if (!getFirmwareListResponse.getFwList().isEmpty() && this.f93248c) {
                    Firmware firmware = getFirmwareListResponse.getFwList().get(0);
                    e.this.Y8(firmware.getFwUrl(), this.f93249d, firmware.getFwVersion());
                } else if (!getFirmwareListResponse.getFwList().isEmpty() && !this.f93248c && this.f93250e != null) {
                    e.this.L8(getFirmwareListResponse.getFwList().get(0), this.f93249d, this.f93251f, this.f93250e);
                    if (e.this.C8()) {
                        e.this.B8().Kc();
                    }
                }
            }
            e.this.V8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            e.this.V8();
            if (iOTResponse != null) {
                r.e("FirmwareUpdateFragmentPresenter", "get firmware list exception ");
                e eVar = e.this;
                eVar.X8(eVar.f93244c.getString(p.firmware_update_one_device_failed));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            e.this.V8();
            if (iOTResponse != null) {
                r.e("FirmwareUpdateFragmentPresenter", "get firmware list failed ");
                e eVar = e.this;
                eVar.X8(eVar.f93244c.getString(p.firmware_update_one_device_failed));
                k kVar = new k();
                kVar.o(false);
                kVar.n(true);
                kVar.p(false);
                ve0.c.b().i(kVar);
            }
        }
    }

    /* JADX INFO: compiled from: FirmwareUpdateFragmentPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f93253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f93254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f93255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f93256f;

        b(boolean z11, DeviceContext deviceContext, List list, List list2) {
            this.f93253c = z11;
            this.f93254d = deviceContext;
            this.f93255e = list;
            this.f93256f = list2;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetIntlFwListResponse getIntlFwListResponse;
            if (td0.c.c(iOTResponse, GetIntlFwListResponse.class) && (getIntlFwListResponse = (GetIntlFwListResponse) iOTResponse.getData()) != null) {
                if (!getIntlFwListResponse.getListing().isEmpty() && this.f93253c) {
                    r.e("FirmwareUpdateFragmentPresenter", "get firmware list succeed ");
                    Firmware firmware = getIntlFwListResponse.getListing().get(0);
                    e.this.Y8(firmware.getFwUrl(), this.f93254d, firmware.getFwVersion());
                } else if (!getIntlFwListResponse.getListing().isEmpty() && !this.f93253c && this.f93255e != null) {
                    e.this.L8(getIntlFwListResponse.getListing().get(0), this.f93254d, this.f93256f, this.f93255e);
                    if (e.this.C8()) {
                        e.this.B8().Kc();
                    }
                }
            }
            e.this.V8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            e eVar = e.this;
            eVar.X8(eVar.f93244c.getString(p.firmware_update_one_device_failed));
            e.this.V8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            e.this.V8();
            e eVar = e.this;
            eVar.X8(eVar.f93244c.getString(p.firmware_update_one_device_failed));
            k kVar = new k();
            kVar.o(false);
            kVar.n(true);
            kVar.p(false);
            ve0.c.b().i(kVar);
        }
    }

    /* JADX INFO: compiled from: FirmwareUpdateFragmentPresenter.java */
    class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f93258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f93259d;

        c(DeviceContext deviceContext, String str) {
            this.f93258c = deviceContext;
            this.f93259d = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
                k kVar = new k();
                kVar.o(false);
                kVar.n(true);
                kVar.p(false);
                ve0.c.b().i(kVar);
            } else {
                ((DeviceContextImpl) this.f93258c).setSoftwareVersion(this.f93259d);
            }
            e.this.M8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            k kVar = new k();
            kVar.o(false);
            kVar.n(true);
            kVar.p(false);
            kVar.r(this.f93258c.getDeviceAlias());
            kVar.j(this.f93258c.getDeviceId());
            ve0.c.b().i(kVar);
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f93258c;
            Boolean bool = Boolean.FALSE;
            deviceContextImpl.setIsLocal(bool);
            ((DeviceContextImpl) this.f93258c).setIsRemote(bool);
            e.this.M8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse.getMsg().equalsIgnoreCase("Request timeout")) {
                k kVar = new k();
                kVar.o(false);
                kVar.n(false);
                kVar.p(true);
                kVar.r(this.f93258c.getDeviceAlias());
                kVar.j(this.f93258c.getDeviceId());
                ve0.c.b().i(kVar);
            } else {
                k kVar2 = new k();
                kVar2.o(false);
                kVar2.n(true);
                kVar2.p(false);
                kVar2.r(this.f93258c.getDeviceAlias());
                kVar2.j(this.f93258c.getDeviceId());
                ve0.c.b().i(kVar2);
            }
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f93258c;
            Boolean bool = Boolean.FALSE;
            deviceContextImpl.setIsLocal(bool);
            ((DeviceContextImpl) this.f93258c).setIsRemote(bool);
            e.this.M8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            FirmwareDownloadProgress firmwareDownloadProgress;
            if (iOTResponse == null || (firmwareDownloadProgress = (FirmwareDownloadProgress) iOTResponse.getData()) == null) {
                return;
            }
            k kVar = new k();
            kVar.o(false);
            kVar.n(false);
            kVar.p(false);
            kVar.m(true);
            kVar.r(this.f93258c.getDeviceAlias());
            kVar.j(this.f93258c.getDeviceId());
            kVar.l(firmwareDownloadProgress.getFlashTime());
            kVar.q(firmwareDownloadProgress.getRebootTime());
            kVar.k(firmwareDownloadProgress.getDownloadProgress().intValue());
            ve0.c.b().i(kVar);
        }
    }

    public e(zd0.a aVar, Resources resources, AppManager appManager) {
        this.f93243b = aVar;
        this.f93244c = resources;
        this.f93246e = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L8(Firmware firmware, DeviceContext deviceContext, List<DeviceContext> list, List<BaseDeviceUpdateInfo> list2) {
        if (!td0.b.y(deviceContext) || !td0.b.Q(deviceContext)) {
            list2.add(O8(deviceContext, firmware));
            list.add(deviceContext);
            return;
        }
        for (DeviceContext deviceContext2 : this.f93246e.x(deviceContext)) {
            list2.add(O8(deviceContext2, firmware));
            list.add(deviceContext2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8() {
        if (N8() == 0) {
            r.e("FirmwareUpdateFragmentPresenter", "post finish event");
            k kVar = new k();
            kVar.o(true);
            kVar.n(false);
            kVar.p(false);
            ve0.c.b().i(kVar);
        }
    }

    private int N8() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("counter decrement num ");
        sb2.append(P8() - 1);
        r.e("FirmwareUpdateFragmentPresenter", sb2.toString());
        return this.f93247f.decrementAndGet();
    }

    private BaseDeviceUpdateInfo O8(DeviceContext deviceContext, Firmware firmware) {
        BaseDeviceUpdateInfo baseDeviceUpdateInfo = new BaseDeviceUpdateInfo(deviceContext);
        baseDeviceUpdateInfo.setFwReleaseLog(firmware.getFwReleaseLog());
        baseDeviceUpdateInfo.setFwType(String.valueOf(firmware.getFwType()));
        baseDeviceUpdateInfo.setFwUrl(firmware.getFwUrl());
        baseDeviceUpdateInfo.setFwVer(firmware.getFwVersion());
        baseDeviceUpdateInfo.setReleaseDate(firmware.getFwReleaseDate());
        return baseDeviceUpdateInfo;
    }

    private int P8() {
        return this.f93247f.get();
    }

    private void Q8(DeviceContext deviceContext, boolean z11, List<DeviceContext> list, List<BaseDeviceUpdateInfo> list2) {
        AppServer appServerFactory = AppServerFactory.getInstance();
        GetIntlFwListRequest getIntlFwListRequest = new GetIntlFwListRequest();
        getIntlFwListRequest.setDeviceId(deviceContext.getDeviceId());
        getIntlFwListRequest.setOemId(deviceContext.getOemId());
        getIntlFwListRequest.setCurrentFirmwareVersion(td0.b.h(deviceContext.getSoftwareVersion()));
        getIntlFwListRequest.setHardwareId(deviceContext.getHardwareId());
        getIntlFwListRequest.setFirmwareId(deviceContext.getFirmwareId());
        appServerFactory.invoke(IOTRequest.builder().withUserContext((UserContextImpl) td0.c.o(this.f93243b)).withRequest(getIntlFwListRequest).build(), new b(z11, deviceContext, list2, list));
    }

    private void R8(DeviceContext deviceContext, boolean z11, List<DeviceContext> list, List<BaseDeviceUpdateInfo> list2) {
        r.e("FirmwareUpdateFragmentPresenter", "Get all the firmwareLists of all the Device");
        GetFirmwareListRequest getFirmwareListRequest = new GetFirmwareListRequest();
        AbstractSmartDevice abstractSmartDeviceW8 = W8(deviceContext);
        if (abstractSmartDeviceW8 != null) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
            deviceContextImpl.setIsBoundToCloud(Boolean.FALSE);
            abstractSmartDeviceW8.invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f93243b), deviceContextImpl), getFirmwareListRequest), new a(new Object[]{deviceContext}, z11, deviceContext, list2, list));
        } else {
            X8("Can not find the implementation of device " + deviceContext.getDeviceAlias());
            V8();
        }
    }

    private int S8() {
        r.e("FirmwareUpdateFragmentPresenter", "counter increment num " + (P8() + 1));
        return this.f93247f.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void T8() throws Exception {
        this.f93246e.getDiscoveryManager().o();
        Thread.sleep(8000L);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U8(Void r22) {
        if (C8()) {
            B8().o5(this.f93246e.getSavedDevices());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V8() {
        if (C8()) {
            B8().A8();
        }
    }

    @Nullable
    private AbstractSmartDevice W8(DeviceContext deviceContext) {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c("FirmwareUpdateFragmentPresenter", "Failed to resolve device", e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X8(String str) {
        if (C8()) {
            B8().a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y8(String str, DeviceContext deviceContext, String str2) {
        AbstractSmartDevice abstractSmartDeviceW8 = W8(deviceContext);
        if (abstractSmartDeviceW8 == null) {
            X8("Can not find the implementation of device " + deviceContext.getDeviceAlias());
            return;
        }
        S8();
        UpdateFwRequest updateFwRequest = new UpdateFwRequest();
        updateFwRequest.setFwUrl(str);
        abstractSmartDeviceW8.invoke(new IOTRequest(td0.c.i(this.f93243b, deviceContext), updateFwRequest), new c(deviceContext, str2));
    }

    @Override // yd.a
    public void G6() {
        p000do.a.c(new Callable() { // from class: yd.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f93241a.T8();
            }
        }).f(new p000do.f() { // from class: yd.d
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                this.f93242a.U8((Void) obj);
            }
        });
    }

    @Override // yd.a
    public void M3(DeviceContext deviceContext) {
        if (this.f93243b.c0()) {
            Q8(deviceContext, true, null, null);
        } else {
            R8(deviceContext, true, null, null);
        }
    }

    @Override // yd.a
    public void v1(DeviceContext deviceContext, List<DeviceContext> list, List<BaseDeviceUpdateInfo> list2) {
        if (this.f93243b.c0()) {
            Q8(deviceContext, false, list, list2);
        } else {
            R8(deviceContext, false, list, list2);
        }
    }
}
