package com.tplink.hellotp.domain.device.alertsound;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.data.appsetting.GlobalSiren;
import com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.response.ResponseHandler;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes3.dex */
public class PlaySirenInteractor extends v8.a implements com.tplink.hellotp.domain.device.alertsound.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f11283o = "PlaySirenInteractor";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final zd0.a f11284l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final i8.a f11285m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AppManager f11286n;

    private class SirenCapableDeviceListFilter extends AbstractDeviceListFilter {
        private DeviceContext currentDevice;

        SirenCapableDeviceListFilter(DeviceContext deviceContext) {
            this.currentDevice = deviceContext;
        }

        @Override // com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter, com.tplink.hellotp.features.device.filter.DeviceListFilter
        public boolean excludeDevice(DeviceContext deviceContext) {
            return this.currentDevice.getDeviceId().equalsIgnoreCase(deviceContext.getDeviceId()) || td0.b.d(deviceContext, "traits.devices.Siren") == null;
        }
    }

    class a implements Callable<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f11287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f11288b;

        a(DeviceContext deviceContext, boolean z11) {
            this.f11287a = deviceContext;
            this.f11288b = z11;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IOTResponse call() {
            GlobalSiren globalSiren;
            try {
                try {
                    IOTResponse<?> iOTResponse = PlaySirenInteractor.this.f11285m.O0(CachePolicy.Type.CACHE_FIRST).get();
                    int i11 = 1;
                    if (IOTUtils.Q(iOTResponse) && (globalSiren = (GlobalSiren) com.tplink.hellotp.data.appsetting.b.b(iOTResponse, GlobalSiren.class)) != null && globalSiren.getEnabled()) {
                        PlaySirenInteractor.this.V0(this.f11288b, PlaySirenInteractor.this.U0(this.f11287a));
                    }
                    mo.b bVarL = mo.b.l();
                    PlaySirenInteractor.this.W0(this.f11287a, this.f11288b, bVarL);
                    IOTResponse iOTResponseK = bVarL.k();
                    PlaySirenInteractor playSirenInteractor = PlaySirenInteractor.this;
                    DeviceContext deviceContext = this.f11287a;
                    if (!this.f11288b) {
                        i11 = 0;
                    }
                    playSirenInteractor.X0(deviceContext, Integer.valueOf(i11), null, iOTResponseK);
                    return iOTResponseK;
                } catch (Exception e11) {
                    r.b(PlaySirenInteractor.f11283o, r.d(e11));
                    return new IOTResponse(e11);
                }
            } catch (Exception e12) {
                r.b(PlaySirenInteractor.f11283o, r.d(e12));
                return new IOTResponse(e12);
            }
        }
    }

    class b extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f11290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f11291e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, boolean z11) {
            super(bVar);
            this.f11290d = deviceContext;
            this.f11291e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(PlaySirenInteractor.f11283o, "onFailed - playing device " + this.f11290d.getDeviceId());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            PlaySirenInteractor.this.X0(this.f11290d, Integer.valueOf(this.f11291e ? 1 : 0), RobotCleanConfigParams.TYPE_GLOBAL, iOTResponse);
        }
    }

    public PlaySirenInteractor(zd0.a aVar, AppManager appManager, i8.a aVar2) {
        this.f11284l = aVar;
        this.f11286n = appManager;
        this.f11285m = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public List<DeviceContext> U0(DeviceContext deviceContext) {
        List<DeviceContext> listFilter = new SirenCapableDeviceListFilter(deviceContext).filter(this.f11286n.getSavedDevices());
        return listFilter == null ? Collections.emptyList() : listFilter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(boolean z11, List<DeviceContext> list) {
        for (DeviceContext deviceContext : list) {
            W0(deviceContext, z11, new b(com.tplink.hellotp.util.b.a().g(deviceContext).j(td0.c.o(this.f11284l)).i(Boolean.FALSE).f(), deviceContext, z11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0(DeviceContext deviceContext, boolean z11, ResponseHandler responseHandler) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f11284l, deviceContext);
        SetSirenStateRequest setSirenStateRequest = new SetSirenStateRequest();
        setSirenStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setSirenStateRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f11283o, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            r.b(f11283o, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, responseHandler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(DeviceContext deviceContext, Integer num, String str, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSiren.setSirenState).c("value", num == null ? 0 : num.intValue()).e("value_2", str).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_detail").g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 j0Var) {
        super.c(j0Var);
        this.f11285m.c(j0Var);
    }

    @Override // com.tplink.hellotp.domain.device.alertsound.a
    public p000do.b<IOTResponse> u0(DeviceContext deviceContext, boolean z11) {
        return L0(new a(deviceContext, z11));
    }
}
