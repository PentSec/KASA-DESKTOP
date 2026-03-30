package com.tplink.libkasaapi.repository;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.activitycenter.impl.ListActivitiesResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.App;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseHandler;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.Device;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetDetectEventStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetDetectEventStateResponse;
import com.tplinkra.iot.devices.common.AccountSyncRequest;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.GetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.GetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetLinkieOnRequest;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.SetOnboardingStatusResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.tpcommon.tpclient.klap.HandShakerClient;
import com.tplinkra.tpcommon.tpclient.klap.KLAPSessionManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes6.dex */
public class KasaProviderRepository extends KasaDeviceRepository {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f65693d = "KasaProviderRepository";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LightState f65694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f65695c;

    class a implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f65696a;

        a(DeviceContextImpl deviceContextImpl) {
            this.f65696a = deviceContextImpl;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.k(KasaProviderRepository.f65693d, "ONLINE_LOG_TAG GetDeviceContextRequest doOnError... deviceModel = " + this.f65696a.getDeviceModel() + "  deviceId = " + this.f65696a.getDeviceId());
            qb0.a.e(Log.getStackTraceString(th2));
            KasaProviderRepository.this.x0(this.f65696a);
        }
    }

    class b implements df0.l<IOTResponse, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f65698a;

        b(DeviceContextImpl deviceContextImpl) {
            this.f65698a = deviceContextImpl;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(IOTResponse iOTResponse) throws Exception {
            GetDeviceContextResponse getDeviceContextResponse;
            ALKasaDevice ioTDevice;
            DeviceContextImpl localIoTDevice;
            if (iOTResponse != null && iOTResponse.getStatus() == IOTResponseStatus.SUCCESS && (getDeviceContextResponse = (GetDeviceContextResponse) iOTResponse.getData()) != null) {
                DeviceContext deviceContext = getDeviceContextResponse.getDeviceContext();
                if (deviceContext instanceof DeviceContextImpl) {
                    DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
                    KasaDeviceContext kasaDeviceContextA0 = KasaProviderRepository.this.a0(deviceContext.getDeviceId());
                    if (kasaDeviceContextA0 != null && (ioTDevice = kasaDeviceContextA0.getIoTDevice()) != null && (localIoTDevice = ioTDevice.getLocalIoTDevice()) != null) {
                        localIoTDevice.mergeFrom(deviceContextImpl);
                        Boolean bool = Boolean.TRUE;
                        localIoTDevice.setHasOnlined(bool);
                        localIoTDevice.setIsRemote(bool);
                        localIoTDevice.setCloudTTL(2);
                        KasaProviderRepository.this.T(localIoTDevice);
                        qb0.a.d(KasaProviderRepository.f65693d, "ONLINE_LOG_TAG updateDeviceContext : merge deviceModel = " + deviceContext.getDeviceModel() + "  deviceId = " + deviceContext.getDeviceId() + "  setCloudTTL(2)");
                    }
                    return Boolean.TRUE;
                }
            }
            KasaProviderRepository.this.x0(this.f65698a);
            return Boolean.FALSE;
        }
    }

    class d implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f65701a;

        d(DeviceContext deviceContext) {
            this.f65701a = deviceContext;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            KasaProviderRepository.this.B0(this.f65701a);
        }
    }

    class e implements df0.l<IOTResponse, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f65703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightState f65704b;

        e(DeviceContext deviceContext, LightState lightState) {
            this.f65703a = deviceContext;
            this.f65704b = lightState;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(IOTResponse iOTResponse) throws Exception {
            KasaProviderRepository.this.P0(this.f65703a, this.f65704b);
            return Boolean.TRUE;
        }
    }

    class f implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f65706a;

        f(DeviceContext deviceContext) {
            this.f65706a = deviceContext;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            KasaProviderRepository.this.B0(this.f65706a);
        }
    }

    class g implements df0.g<Boolean> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) KasaProviderRepository.this).mClientManager.b3();
            }
        }
    }

    class h implements df0.l<IOTResponse, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f65709a;

        h(DeviceContext deviceContext) {
            this.f65709a = deviceContext;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(IOTResponse iOTResponse) throws Exception {
            TransitionLightStateResponse transitionLightStateResponse;
            if (iOTResponse != null && iOTResponse.getStatus() == IOTResponseStatus.SUCCESS && (transitionLightStateResponse = (TransitionLightStateResponse) iOTResponse.getData()) != null) {
                KasaProviderRepository.this.P0(this.f65709a, transitionLightStateResponse.getLightState());
            }
            return Boolean.TRUE;
        }
    }

    class j implements df0.l<IOTResponse, List<Activity>> {
        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Activity> apply(IOTResponse iOTResponse) throws Exception {
            if (x10.b.a(iOTResponse, ListActivitiesResponse.class)) {
                ListActivitiesResponse listActivitiesResponse = (ListActivitiesResponse) iOTResponse.getData();
                if (listActivitiesResponse.getListing() != null && !listActivitiesResponse.getListing().isEmpty()) {
                    return listActivitiesResponse.getListing();
                }
            }
            return null;
        }
    }

    class k implements df0.l<IOTResponse, ze0.t<Boolean>> {
        k() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(@NonNull IOTResponse iOTResponse) throws Exception {
            return x10.b.a(iOTResponse, SetOnboardingStatusResponse.class) ? ze0.q.h0(Boolean.TRUE) : ze0.q.h0(Boolean.FALSE);
        }
    }

    class l implements df0.l<IOTResponse, ze0.t<String>> {
        l() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(@NonNull IOTResponse iOTResponse) throws Exception {
            return x10.b.a(iOTResponse, GetDeviceAliasResponse.class) ? ze0.q.h0(((GetDeviceAliasResponse) iOTResponse.getData()).getDeviceAlias()) : ze0.q.h0("");
        }
    }

    class m implements df0.g<Boolean> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) KasaProviderRepository.this).mClientManager.b3();
            }
        }
    }

    class n implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f65716a;

        n(DeviceContextImpl deviceContextImpl) {
            this.f65716a = deviceContextImpl;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            qb0.a.k(KasaProviderRepository.f65693d, "ONLINE_LOG_TAG hub camera status for passthrough  success =" + bool + " isKeepAlive =" + KasaProviderRepository.this.g0(this.f65716a) + " CloudTTL =" + this.f65716a.getCloudTTL());
            ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) KasaProviderRepository.this).mClientManager.b3();
        }
    }

    class o implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPDiscoverDevice f65718a;

        o(TPDiscoverDevice tPDiscoverDevice) {
            this.f65718a = tPDiscoverDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.k(KasaProviderRepository.f65693d, "KASA_TDP_CONTEXT_TAG GetDeviceContextRequest doOnError... deviceModel = " + this.f65718a.getDeviceModel() + "  deviceIdMD5 = " + this.f65718a.getTdpIoTDevice().getDeviceIdMd5());
            qb0.a.e(Log.getStackTraceString(th2));
        }
    }

    class p implements df0.l<IOTResponse, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPDiscoverDevice f65720a;

        p(TPDiscoverDevice tPDiscoverDevice) {
            this.f65720a = tPDiscoverDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(IOTResponse iOTResponse) throws Exception {
            DeviceContextImpl localIoTDevice;
            if (iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
                return Boolean.FALSE;
            }
            GetDeviceContextResponse getDeviceContextResponse = (GetDeviceContextResponse) iOTResponse.getData();
            if (getDeviceContextResponse != null) {
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) getDeviceContextResponse.getDeviceContext();
                Device deviceA = Configuration.getConfig().getFactory().getDevices().a(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel());
                Boolean bool = Boolean.TRUE;
                deviceContextImpl.setIsLocal(bool);
                deviceContextImpl.setKlap(bool);
                Integer klapVerison = this.f65720a.getTdpIoTDevice().getKlapVerison();
                Boolean boolValueOf = Boolean.valueOf(this.f65720a.getTdpIoTDevice().getANS());
                deviceContextImpl.setKlapVer(klapVerison);
                deviceContextImpl.setANS(boolValueOf);
                deviceContextImpl.setIPAddress(this.f65720a.getTdpIoTDevice().getIp());
                List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
                if (childDevices != null && !childDevices.isEmpty()) {
                    deviceContextImpl.setIsParent(bool);
                    Iterator<DeviceContext> it = childDevices.iterator();
                    while (it.hasNext()) {
                        DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) it.next();
                        if (deviceA != null && !Utils.h0(deviceA.getDeviceCategory())) {
                            deviceContextImpl2.setDeviceCategory(DeviceCategory.fromValue(deviceA.getDeviceCategory()));
                        }
                        Boolean bool2 = Boolean.TRUE;
                        deviceContextImpl2.setIsLocal(bool2);
                        deviceContextImpl2.setKlap(bool2);
                        deviceContextImpl2.setKlapVer(klapVerison);
                        deviceContextImpl2.setANS(boolValueOf);
                        deviceContextImpl2.setIPAddress(this.f65720a.getTdpIoTDevice().getIp());
                        qb0.a.d(KasaProviderRepository.f65693d, " save childDeviceContext : " + deviceContextImpl2.getDeviceId() + "---" + deviceContextImpl2.getDeviceId());
                        KasaProviderRepository.this.D0(deviceContextImpl2);
                    }
                }
                ALKasaDevice ioTDevice = KasaProviderRepository.this.a0(deviceContextImpl.getDeviceId()).getIoTDevice();
                if (ioTDevice != null && (localIoTDevice = ioTDevice.getLocalIoTDevice()) != null) {
                    localIoTDevice.mergeFrom(deviceContextImpl);
                    qb0.a.d(KasaProviderRepository.f65693d, "KASA_TDP_CONTEXT_TAG updateDeviceContext : merge deviceModel = " + deviceContextImpl.getDeviceModel() + "  deviceId = " + deviceContextImpl.getDeviceId() + "  isKlap = true");
                }
                KasaProviderRepository.this.T(deviceContextImpl);
            }
            return Boolean.TRUE;
        }
    }

    class q implements ze0.s<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPDiscoverDevice f65722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f65723b;

        q(TPDiscoverDevice tPDiscoverDevice, boolean z11) {
            this.f65722a = tPDiscoverDevice;
            this.f65723b = z11;
        }

        @Override // ze0.s
        public void subscribe(ze0.r<IOTResponse> rVar) throws Exception {
            KasaProviderRepository.this.d0(rVar, this.f65722a, this.f65723b);
        }
    }

    class r extends IOTResponseHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f65725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.r f65726b;

        r(DeviceContextImpl deviceContextImpl, ze0.r rVar) {
            this.f65725a = deviceContextImpl;
            this.f65726b = rVar;
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onComplete(IOTResponse iOTResponse) {
            qb0.a.e("postRequest onComplete" + this.f65725a.getDeviceModel() + "__deviceId=" + this.f65725a.getDeviceId());
            this.f65726b.onNext(iOTResponse);
            this.f65726b.onComplete();
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onException(IOTResponse iOTResponse) {
            if (iOTResponse == null) {
                qb0.a.e("postRequest onException response is null");
                this.f65726b.onError(new IoTException(-10004, "postRequest onException response is null"));
                return;
            }
            qb0.a.e("postRequest onException code=" + iOTResponse.getErrorCode() + " msg=" + iOTResponse.getMsg());
            Integer errorCode = iOTResponse.getErrorCode();
            this.f65726b.onError(new IoTException(errorCode != null ? errorCode.intValue() : -10003, iOTResponse.getMsg()));
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onFailed(IOTResponse iOTResponse) {
            if (iOTResponse == null) {
                qb0.a.e("postRequest onFailed response is null");
                this.f65726b.onError(new IoTException(MediaException.INVALID_DATA, "postRequest onFailed response is null"));
                return;
            }
            qb0.a.e("postRequest onFailed code=" + iOTResponse.getErrorCode() + " msg=" + iOTResponse.getMsg() + "model=" + this.f65725a.getDeviceModel() + "__deviceId=" + this.f65725a.getDeviceId());
            Integer errorCode = iOTResponse.getErrorCode();
            this.f65726b.onError(new IoTException(errorCode != null ? errorCode.intValue() : MediaException.CONNECTION_ERROR, iOTResponse.getMsg()));
        }
    }

    class s extends IOTResponseHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f65728a;

        s(DeviceContextImpl deviceContextImpl) {
            this.f65728a = deviceContextImpl;
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onComplete(IOTResponse iOTResponse) {
            qb0.a.f(KasaProviderRepository.f65693d, "sync account onComplete");
            KLAPSessionManager.INSTANCE.removeSessionInfoByDeviceId(this.f65728a.getDeviceId());
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onException(IOTResponse iOTResponse) {
            qb0.a.f(KasaProviderRepository.f65693d, "sync account onFailed");
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onFailed(IOTResponse iOTResponse) {
            qb0.a.f(KasaProviderRepository.f65693d, "sync account onFailed");
        }
    }

    class t extends AndroidResponseHandler {
        t() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            qb0.a.f(KasaProviderRepository.f65693d, "sync LinkieOn onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            qb0.a.f(KasaProviderRepository.f65693d, "sync LinkieOn onFailed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            qb0.a.f(KasaProviderRepository.f65693d, "sync LinkieOn onFailed");
        }
    }

    public KasaProviderRepository(KasaDeviceContext kasaDeviceContext) {
        super(kasaDeviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0(DeviceContext deviceContext) {
        P0(deviceContext, this.f65694b);
        this.mClientManager.b3();
    }

    private void C0() {
        ALKasaDevice ioTDevice = ((KasaDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice == null) {
            return;
        }
        ioTDevice.setDeviceOn(this.f65695c);
        this.mClientManager.b3();
    }

    private ze0.q<Boolean> J0(final DeviceContext deviceContext, final LightState lightState) {
        ((DeviceContextImpl) deviceContext.m129clone()).setProtocol(Protocol.UDP);
        SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
        setBrightnessRequest.setBrightness(Integer.valueOf(Utils.J(lightState.getBrightness(), 1)));
        setBrightnessRequest.setTransitionPeriod(lightState.getTransitionPeriod());
        if (lightState.getMode() != null) {
            setBrightnessRequest.setMode(lightState.getMode().getValue());
        }
        return t(setBrightnessRequest).H(new df0.g() { // from class: z10.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93522a.s0(deviceContext, lightState, (io.reactivex.disposables.b) obj);
            }
        }).i0(new e(deviceContext, lightState)).E(new d(deviceContext)).t0(Boolean.FALSE);
    }

    private ze0.q<Boolean> K0(final DeviceContext deviceContext, final LightState lightState) {
        ((DeviceContextImpl) deviceContext.m129clone()).setProtocol(Protocol.UDP);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
        transitionLightStateRequest.setIgnoreDefault(1);
        transitionLightStateRequest.setRelayState(1);
        if (lightState.getMode() != null) {
            transitionLightStateRequest.setMode(lightState.getMode());
        }
        if (lightState.getBrightness() != null) {
            transitionLightStateRequest.setBrightness(lightState.getBrightness());
        }
        if (lightState.getColorTemperature() != null && lightState.getColorTemperature().intValue() > 0) {
            transitionLightStateRequest.setColorTemperature(lightState.getColorTemperature());
            transitionLightStateRequest.setHue(0);
            transitionLightStateRequest.setSaturation(0);
        } else if (lightState.getHue() != null && lightState.getSaturation() != null) {
            transitionLightStateRequest.setColorTemperature(0);
            transitionLightStateRequest.setHue(lightState.getHue());
            transitionLightStateRequest.setSaturation(lightState.getSaturation());
        }
        return t(transitionLightStateRequest).H(new df0.g() { // from class: z10.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93525a.t0(deviceContext, lightState, (io.reactivex.disposables.b) obj);
            }
        }).i0(new h(deviceContext)).E(new f(deviceContext)).t0(Boolean.FALSE);
    }

    private void L0(IOTContext iOTContext, SmartDevice smartDevice) {
        try {
            AccountSyncRequest accountSyncRequest = new AccountSyncRequest();
            String strI = ac0.a.i(iOTContext.getUserContext().getEmail());
            String strI2 = ac0.a.i(iOTContext.getUserContext().getPassword());
            accountSyncRequest.setNewKlap(Boolean.TRUE);
            accountSyncRequest.setUsernameSha1(strI);
            accountSyncRequest.setPasswordSha1(strI2);
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) iOTContext.getDeviceContext();
            if (deviceContextImpl.isRemote().booleanValue()) {
                deviceContextImpl.setIsLocal(Boolean.FALSE);
            }
            qb0.a.f(f65693d, "Sync Account for ANS :\n email = " + iOTContext.getUserContext().getEmail() + "\npassword = " + iOTContext.getUserContext().getPassword() + "\ncontext = " + iOTContext.getUserContext().getApp().getAppClientId());
            IOTRequest iOTRequestBuild = IOTRequest.builder().deviceContext(deviceContextImpl).userContext(iOTContext.getUserContext()).request(accountSyncRequest).build();
            KLAPSessionManager.INSTANCE.removeSessionInfoByDeviceId(deviceContextImpl.getDeviceId());
            if (smartDevice != null) {
                smartDevice.invoke(iOTRequestBuild, new s(deviceContextImpl));
            }
        } catch (Exception e11) {
            qb0.a.f(f65693d, e11.getMessage());
        }
    }

    private void M0(DeviceContextImpl deviceContextImpl, Integer num) {
        try {
            SetLinkieOnRequest setLinkieOnRequest = new SetLinkieOnRequest();
            setLinkieOnRequest.setLnkOn(num);
            s(setLinkieOnRequest, new t());
        } catch (Exception e11) {
            qb0.a.f(f65693d, e11.getMessage());
        }
    }

    private void N0(DeviceContextImpl deviceContextImpl, boolean z11) {
        deviceContextImpl.setBoundEmail(j80.a.a().getEmail());
        if (f0(deviceContextImpl) && !org.apache.commons.lang.b.d(deviceContextImpl.isOnline())) {
            qb0.a.k(f65693d, "ONLINE_LOG_TAG hubCamera offline for remote discovery... deviceModel = " + deviceContextImpl.getDeviceModel() + "  deviceId = " + deviceContextImpl.getDeviceId() + " isFromGetDeviceContext = " + z11);
            Q0();
            return;
        }
        if ("IOT.ROUTER".equals(deviceContextImpl.getDeviceType()) || DeviceRegistry.IOT_CAMERA.equals(deviceContextImpl.getDeviceType()) || DeviceRegistry.IOT_HUB.equals(deviceContextImpl.getDeviceType())) {
            deviceContextImpl.setUsername(u10.a.f());
            deviceContextImpl.setPassword(u10.a.j());
        }
        qb0.a.k(f65693d, "ONLINE_LOG_TAG online for remote discovery... deviceModel = " + deviceContextImpl.getDeviceModel() + "  deviceId = " + deviceContextImpl.getDeviceId() + " isFromGetDeviceContext = " + z11);
        deviceContextImpl.setIsRemote(Boolean.TRUE);
        R0(deviceContextImpl);
    }

    @SuppressLint({"CheckResult"})
    private ze0.q<Boolean> O0(DeviceContextImpl deviceContextImpl) {
        System.currentTimeMillis();
        return t(new GetDeviceContextRequest()).i0(new b(deviceContextImpl)).E(new a(deviceContextImpl)).t0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0(DeviceContext deviceContext, LightState lightState) {
        SmartDimmerDeviceState smartDimmerDeviceState;
        if (deviceContext == null || lightState == null || deviceContext.getDeviceState() == null) {
            return;
        }
        if (deviceContext.getDeviceState() instanceof LightDeviceState) {
            LightDeviceState lightDeviceState = (LightDeviceState) x10.a.a(deviceContext, LightDeviceState.class);
            if (lightDeviceState != null) {
                lightDeviceState.setLightState(lightState);
                return;
            }
            return;
        }
        if (!(deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) || (smartDimmerDeviceState = (SmartDimmerDeviceState) x10.a.a(deviceContext, SmartDimmerDeviceState.class)) == null) {
            return;
        }
        smartDimmerDeviceState.setBrightness(lightState.getBrightness());
    }

    private void Q0() {
        ALKasaDevice ioTDevice = ((KasaDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice != null) {
            ioTDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
            DeviceContextImpl localIoTDevice = ioTDevice.getLocalIoTDevice();
            if (localIoTDevice != null) {
                Boolean bool = Boolean.FALSE;
                localIoTDevice.setIsRemote(bool);
                localIoTDevice.setIsLocal(bool);
            }
        }
    }

    private void R0(DeviceContextImpl deviceContextImpl) {
        deviceContextImpl.setHasOnlined(Boolean.TRUE);
        ALKasaDevice ioTDevice = ((KasaDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice != null) {
            ioTDevice.setDeviceState(EnumIoTDeviceState.ONLINE);
            ioTDevice.setLocalIoTDevice(deviceContextImpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(DeviceContextImpl deviceContextImpl) {
        Integer numValueOf = Integer.valueOf(w10.c.h0() != 1 ? 0 : 1);
        String str = f65693d;
        qb0.a.d(str, "Account LikieOn = " + numValueOf);
        if (deviceContextImpl.getLnkOn() == null || numValueOf.equals(deviceContextImpl.getLnkOn())) {
            return;
        }
        qb0.a.d(str, "deviceModel = " + deviceContextImpl.getDeviceModel() + "  " + deviceContextImpl.getDeviceId() + "\nDevice lnk_on = " + deviceContextImpl.getLnkOn() + " is not equal to Account LikieOn = " + numValueOf);
        M0(deviceContextImpl, numValueOf);
    }

    private void U(ALKasaDevice aLKasaDevice) {
        if (aLKasaDevice == null || !f0(aLKasaDevice.getDeviceContext()) || TextUtils.isEmpty(aLKasaDevice.getParentDeviceId()) || aLKasaDevice.getLocalIoTDevice() == null || aLKasaDevice.getLocalIoTDevice().getParentDeviceContext() != null) {
            return;
        }
        BaseALIoTDevice baseALIoTDeviceS1 = this.mClientManager.s1(aLKasaDevice.getParentDeviceIDMD5());
        if (baseALIoTDeviceS1 instanceof ALKasaDevice) {
            DeviceContextImpl deviceContext = ((ALKasaDevice) baseALIoTDeviceS1).getDeviceContext();
            DeviceContextImpl localIoTDevice = aLKasaDevice.getLocalIoTDevice();
            if (localIoTDevice != null) {
                localIoTDevice.setParentDeviceContext(deviceContext);
            }
        }
    }

    private List<DeviceContext> X(DeviceContext deviceContext) {
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceId())) {
            return Collections.emptyList();
        }
        List<ALKasaDevice> value = this.mClientManager.D1().getValue();
        if (value == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ALKasaDevice> it = value.iterator();
        while (it.hasNext()) {
            DeviceContextImpl localIoTDevice = it.next().getLocalIoTDevice();
            String strC = x10.a.c(localIoTDevice);
            if (!TextUtils.isEmpty(strC) && deviceContext.getDeviceId().equalsIgnoreCase(strC)) {
                arrayList.add(localIoTDevice);
            }
        }
        return arrayList;
    }

    @SuppressLint({"CheckResult"})
    private ze0.q<Boolean> Z(TPDiscoverDevice tPDiscoverDevice, boolean z11) {
        return ze0.q.o(new q(tPDiscoverDevice, z11)).i0(new p(tPDiscoverDevice)).E(new o(tPDiscoverDevice)).t0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public KasaDeviceContext a0(String str) {
        return TPIoTClientManager.C1(ac0.a.h(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(ze0.r<IOTResponse> rVar, TPDiscoverDevice tPDiscoverDevice, boolean z11) {
        TDPIoTDevice tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
        String deviceType = tdpIoTDevice.getDeviceType();
        String deviceModel = tdpIoTDevice.getDeviceModel();
        if (deviceType != null) {
            deviceType = DiscoveryUtils.b(deviceType);
        }
        String cloudUserName = null;
        if (deviceModel != null) {
            deviceModel = DiscoveryUtils.a(deviceModel, null);
        }
        String strJ = u10.a.j();
        String owner = tPDiscoverDevice.getOwner();
        zp.a aVarG = u10.a.g();
        if (aVarG != null && aVarG.e() != null && aVarG.e().getCloudUserName() != null) {
            cloudUserName = aVarG.e().getCloudUserName();
        }
        boolean zA = com.tplinkra.common.utils.TextUtils.a(owner);
        if (com.tplinkra.common.utils.TextUtils.a(cloudUserName) || zA || owner.equalsIgnoreCase(Utils.Y(cloudUserName))) {
            App app = new App();
            app.setAppClientId(Configuration.getConfig().getIot().getIotCloud().getClientId());
            UserContextImpl userContextImplBuild = UserContextImpl.builder().email(cloudUserName).password(strJ).app(app).build();
            DeviceContextImpl iPAddress = DeviceContextImpl.builder().deviceId(tPDiscoverDevice.getDeviceIdMd5()).build().setIPAddress(tdpIoTDevice.getIp());
            Boolean bool = Boolean.TRUE;
            DeviceContextImpl deviceModel2 = iPAddress.setIsLocal(bool).setIsRemote(Boolean.valueOf(z11)).setKlap(bool).setKlapVer(tdpIoTDevice.getKlapVerison()).setANS(Boolean.valueOf(tdpIoTDevice.getANS())).setDeviceType(deviceType).setDeviceModel(deviceModel);
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, deviceModel);
            IOTContext iOTContextB = ContextFactory.b(userContextImplBuild, deviceModel2);
            if (deviceModel2.getANS().booleanValue()) {
                L0(iOTContextB, smartDeviceResolve);
            }
            if (new HandShakerClient(new IOTRequest(iOTContextB), deviceModel2.getDeviceId(), tdpIoTDevice.getKlapVerison(), deviceModel2.getANS()).l()) {
                smartDeviceResolve.invoke(IOTRequest.builder().iotContext(iOTContextB).request(new GetDeviceContextRequest()).build(), new r(deviceModel2, rVar));
            }
        }
    }

    private boolean f0(DeviceContextImpl deviceContextImpl) {
        if (deviceContextImpl == null) {
            return false;
        }
        return qz.a.a(deviceContextImpl.getModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g0(DeviceContextImpl deviceContextImpl) {
        return deviceContextImpl.getCloudTTL() != null && deviceContextImpl.getCloudTTL().intValue() > 0;
    }

    private boolean h0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.e i0(IOTResponse iOTResponse) throws Exception {
        return x10.b.a(iOTResponse, ExecuteLightingEffectResponse.class) ? ze0.a.e() : ze0.a.p(iOTResponse.getException());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean j0(IOTResponse iOTResponse) throws Exception {
        if (!x10.b.a(iOTResponse, GetDetectEventStateResponse.class)) {
            return Boolean.FALSE;
        }
        GetDetectEventStateResponse getDetectEventStateResponse = (GetDetectEventStateResponse) iOTResponse.getData();
        return Boolean.valueOf(getDetectEventStateResponse != null && getDetectEventStateResponse.getVideoReady().booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(boolean z11, io.reactivex.disposables.b bVar) throws Exception {
        w0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(boolean z11, io.reactivex.disposables.b bVar) throws Exception {
        w0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(Throwable th2) throws Exception {
        C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(DeviceContext deviceContext, LightState lightState, io.reactivex.disposables.b bVar) throws Exception {
        v0(deviceContext, lightState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(DeviceContext deviceContext, Throwable th2) throws Exception {
        B0(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(boolean z11, io.reactivex.disposables.b bVar) throws Exception {
        w0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(Throwable th2) throws Exception {
        C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(DeviceContext deviceContext, LightState lightState, io.reactivex.disposables.b bVar) throws Exception {
        P0(deviceContext, lightState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(DeviceContext deviceContext, LightState lightState, io.reactivex.disposables.b bVar) throws Exception {
        P0(deviceContext, lightState);
    }

    private void v0(DeviceContext deviceContext, LightState lightState) {
        this.f65694b = ((LightDeviceState) x10.a.a(deviceContext, LightDeviceState.class)).getLightState();
        P0(deviceContext, lightState);
        this.mClientManager.b3();
    }

    private void w0(boolean z11) {
        ALKasaDevice ioTDevice = ((KasaDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice == null) {
            return;
        }
        this.f65695c = ioTDevice.isDeviceOn();
        ioTDevice.setDeviceOn(z11);
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(DeviceContextImpl deviceContextImpl) {
        ALKasaDevice ioTDevice;
        DeviceContextImpl localIoTDevice;
        KasaDeviceContext kasaDeviceContextA0 = a0(deviceContextImpl.getDeviceId());
        if (kasaDeviceContextA0 == null || (ioTDevice = kasaDeviceContextA0.getIoTDevice()) == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null || localIoTDevice.getCloudTTL() == null) {
            return;
        }
        if (localIoTDevice.getCloudTTL().intValue() > 0) {
            localIoTDevice.setIsRemote(Boolean.TRUE);
            localIoTDevice.setCloudTTL(Integer.valueOf(localIoTDevice.getCloudTTL().intValue() - 1));
        } else {
            localIoTDevice.setIsRemote(Boolean.FALSE);
        }
        qb0.a.k(f65693d, "ONLINE_LOG_TAG GetDeviceContextRequest not success... deviceModel = " + deviceContextImpl.getDeviceModel() + "  deviceId = " + deviceContextImpl.getDeviceId() + " reduce cloudTTL = " + localIoTDevice.getCloudTTL());
    }

    private void z0(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getDeviceId() == null) {
            return;
        }
        String strH = ac0.a.h(deviceContext.getDeviceId());
        this.mClientManager.O2(strH);
        this.mClientManager.R2(deviceContext.getDeviceId());
        this.mClientManager.Q2(strH);
    }

    public void A0(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getDeviceId() == null) {
            return;
        }
        if (g80.g.b(deviceContext.getDeviceId())) {
            qb0.a.d(f65693d, "wwww: removeDeviceFromCacheList isKasaClassAParent deviceId = " + deviceContext.getDeviceId());
            List<DeviceContext> listX = X(deviceContext);
            if (listX != null) {
                for (DeviceContext deviceContext2 : listX) {
                    qb0.a.d(f65693d, "wwww: removeDeviceFromCacheList childDeviceList deviceId = " + deviceContext2.getDeviceId());
                    z0(deviceContext2);
                }
            }
            z0(deviceContext);
        } else {
            z0(deviceContext);
        }
        this.mClientManager.b3();
        this.mClientManager.V2();
    }

    public void D0(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getDeviceId() == null) {
            return;
        }
        ALKasaDevice aLKasaDevice = org.apache.commons.lang.b.d(deviceContext.isLocal()) ? new ALKasaDevice((DeviceContextImpl) deviceContext) : new ALKasaDevice((DeviceContextImpl) deviceContext, false);
        if (org.apache.commons.lang.b.d(deviceContext.isLocal()) || org.apache.commons.lang.b.d(deviceContext.isRemote())) {
            aLKasaDevice.setDeviceState(EnumIoTDeviceState.ONLINE);
        } else if (aLKasaDevice.getDeviceState() != null) {
            aLKasaDevice.setDeviceState(aLKasaDevice.getDeviceState());
        }
        this.mClientManager.z3(aLKasaDevice);
        this.mClientManager.v2(ac0.a.h(deviceContext.getDeviceId()), aLKasaDevice);
        this.mClientManager.b3();
    }

    public ze0.a E0(DeviceContext deviceContext, final boolean z11) {
        ((DeviceContextImpl) deviceContext.m129clone()).setProtocol(Protocol.TCP);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setTransitionPeriod(0);
        if (z11) {
            transitionLightStateRequest.setRelayState(1);
        } else {
            transitionLightStateRequest.setRelayState(0);
        }
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setIgnoreDefault(0);
        return t(transitionLightStateRequest).b0().o(new df0.g() { // from class: z10.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93511a.k0(z11, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: z10.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93513a.l0((Throwable) obj);
            }
        });
    }

    public ze0.a F0(final boolean z11) {
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        return t(setRelayStateRequest).b0().o(new df0.g() { // from class: z10.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93508a.m0(z11, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: z10.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93510a.n0((Throwable) obj);
            }
        });
    }

    public ze0.q<Boolean> G0(final DeviceContext deviceContext, final LightState lightState) {
        if (deviceContext == null || lightState == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        String model = deviceContext.getModel();
        if (model == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        if (x10.a.i(model)) {
            return J0(deviceContext, lightState);
        }
        if (!x10.a.g(model)) {
            return K0(deviceContext, lightState);
        }
        if (lightState.getLightingEffectState() == null) {
            return K0(deviceContext, lightState);
        }
        lightState.setIndex(null);
        return k80.a.f80702k.l(deviceContext, lightState).H(new df0.g() { // from class: z10.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93517a.o0(deviceContext, lightState, (io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: z10.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93520a.p0(deviceContext, (Throwable) obj);
            }
        });
    }

    public ze0.q<Boolean> H0() {
        SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
        setOnboardingStatusRequest.setStatus("done");
        return t(setOnboardingStatusRequest).P(new k()).t0(Boolean.FALSE);
    }

    public ze0.a I0(final boolean z11) {
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        return v("IOT.SMARTPLUGSWITCH", setRelayStateRequest).b0().o(new df0.g() { // from class: z10.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93514a.q0(z11, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: z10.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93516a.r0((Throwable) obj);
            }
        });
    }

    public ze0.a V(DeviceLightingEffect deviceLightingEffect) {
        ExecuteLightingEffectRequest executeLightingEffectRequest = new ExecuteLightingEffectRequest();
        executeLightingEffectRequest.setLightingEffect(deviceLightingEffect);
        return t(executeLightingEffectRequest).T(new df0.l() { // from class: z10.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaProviderRepository.i0((IOTResponse) obj);
            }
        });
    }

    public ze0.q<List<Activity>> W(DeviceContext deviceContext, Long l11, boolean z11) {
        if (deviceContext == null || deviceContext.getDeviceId() == null) {
            return ze0.q.h0(null);
        }
        return u(ClientFactory.getActivityCenterClient(), (l11 == null || l11.longValue() < 0) ? com.tplink.libkasaapi.widgetapi.camera.a.g(deviceContext.getDeviceId(), h0()) : com.tplink.libkasaapi.widgetapi.camera.a.f(deviceContext.getDeviceId(), l11.longValue(), z11, h0())).i0(new j()).E(new i()).t0(new ArrayList());
    }

    public ze0.q<Boolean> Y(long j11) {
        GetDetectEventStateRequest getDetectEventStateRequest = new GetDetectEventStateRequest();
        getDetectEventStateRequest.setTimestamp(Long.valueOf(j11));
        return t(getDetectEventStateRequest).i0(new df0.l() { // from class: z10.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaProviderRepository.j0((IOTResponse) obj);
            }
        }).t0(Boolean.FALSE);
    }

    public ze0.q<List<LightState>> b0(DeviceContext deviceContext, boolean z11) {
        return deviceContext == null ? ze0.q.h0(null) : k80.a.f80702k.c0(deviceContext, z11).R0(jf0.a.c());
    }

    public ze0.q<Boolean> c0(DeviceContext deviceContext, j0 j0Var) {
        return k80.a.f80702k.A(deviceContext, j0Var).R0(jf0.a.c());
    }

    public boolean e0(DeviceContext deviceContext) {
        return x10.a.d(deviceContext, "traits.devices.ColorSpectrum");
    }

    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        return syncComponentInfoAndDeviceInfo().G(new c());
    }

    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        ThingInfo thingInfo;
        String str = f65693d;
        qb0.a.k(str, "refreshAllIoTDeviceList22 " + ((KasaDeviceContext) this.mThingContext).getThingName() + " threadId = " + Thread.currentThread().getId());
        ALKasaDevice ioTDevice = ((KasaDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        TPDiscoverDevice tDPDevice = ioTDevice.getTDPDevice();
        ThingDevice thingDevice = ioTDevice.getThingDevice();
        if (ioTDevice.getDeviceContext() == null) {
            ioTDevice.createUpdateDeviceContext();
        }
        U(ioTDevice);
        DeviceContextImpl deviceContext = ioTDevice.getDeviceContext();
        if (tDPDevice != null) {
            qb0.a.d(str, "ONLINE_LOG_TAG tpDeviceDiscovery = " + tDPDevice.getDeviceModel());
        }
        if (thingDevice != null && thingDevice.getThingInfo() != null) {
            qb0.a.d(str, "ONLINE_LOG_TAG thingDevice = " + thingDevice.getThingInfo().getModel());
        }
        if (tDPDevice == null && thingDevice == null) {
            Q0();
            qb0.a.k(str, "ONLINE_LOG_TAG offline -- tpDeviceDiscovery && thingDevice == null");
            return ze0.q.h0(Boolean.FALSE);
        }
        if (tDPDevice != null) {
            if (thingDevice == null || (thingInfo = thingDevice.getThingInfo()) == null || thingInfo.getStatus() != 1) {
                deviceContext.setIsRemote(Boolean.FALSE);
            } else {
                deviceContext.setIsRemote(Boolean.TRUE);
                deviceContext.setCloudTTL(2);
            }
            Boolean bool = Boolean.TRUE;
            deviceContext.setIsLocal(bool);
            R0(deviceContext);
            qb0.a.k(str, "ONLINE_LOG_TAG deviceModel = " + deviceContext.getDeviceModel() + "  deviceId = " + deviceContext.getDeviceId() + "deviceType = " + deviceContext.getDeviceType());
            if (tDPDevice.getKasaUdpDevice() == null && tDPDevice.getTdpIoTDevice() != null && EnumDeviceType.fromType(tDPDevice.getTdpIoTDevice().getDeviceType()).isKasa()) {
                qb0.a.f(str, "start getDeviceContextForTDPKasaDevice!");
                Z(tDPDevice, deviceContext.isRemote().booleanValue()).G(new g()).L0();
            }
            qb0.a.k(str, "ONLINE_LOG_TAG online for local discovery... deviceModel = " + deviceContext.getDeviceModel() + "  deviceId = " + deviceContext.getDeviceId() + " isRemote = " + deviceContext.isRemote());
            return ze0.q.h0(bool);
        }
        Boolean bool2 = Boolean.FALSE;
        deviceContext.setIsLocal(bool2);
        ThingInfo thingInfo2 = thingDevice.getThingInfo();
        if (thingInfo2 != null && thingInfo2.getStatus() == 1) {
            if (org.apache.commons.lang.b.d(deviceContext.getHasOnlined()) && g0(deviceContext)) {
                N0(deviceContext, false);
                qb0.a.f(str, "ONLINE_LOG_TAGhasOnlined ... deviceModel = " + deviceContext.getDeviceModel() + "  deviceId = " + deviceContext.getDeviceId());
            }
            O0(deviceContext).G(new m()).L0();
            return ze0.q.h0(Boolean.TRUE);
        }
        if (thingInfo2 == null || !f0(deviceContext)) {
            Q0();
            if (thingInfo2 == null) {
                qb0.a.k(str, "ONLINE_LOG_TAG offline for thingInfo == null");
            } else {
                qb0.a.k(str, "ONLINE_LOG_TAG offline for deviceModel = " + thingInfo2.getModel() + "  deviceId = " + thingInfo2.getThingName() + " thingInfo.getStatus() = " + thingInfo2.getStatus());
            }
        } else {
            if (org.apache.commons.lang.b.d(deviceContext.getHasOnlined()) && g0(deviceContext)) {
                qb0.a.k(str, "ONLINE_LOG_TAG hub camera online for keepAlive ... deviceModel = " + deviceContext.getDeviceModel() + "  deviceId = " + deviceContext.getDeviceId());
                N0(deviceContext, false);
            }
            O0(deviceContext).G(new n(deviceContext)).L0();
        }
        return ze0.q.h0(bool2);
    }

    public ze0.q<String> u0() {
        return t(new GetDeviceAliasRequest()).P(new l()).t0("");
    }

    public ze0.q<Boolean> y0(ALKasaDevice aLKasaDevice) {
        String deviceId;
        if (aLKasaDevice == null || aLKasaDevice.getDeviceContext() == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        DeviceContextImpl deviceContext = aLKasaDevice.getDeviceContext();
        if (this.mClientManager.E1().contains(aLKasaDevice)) {
            if (x10.a.e(deviceContext)) {
                DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
                if (parentDeviceContext != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<ALKasaDevice> it = this.mClientManager.E1().iterator();
                    while (it.hasNext()) {
                        DeviceContextImpl deviceContext2 = it.next().getDeviceContext();
                        if (deviceContext2 != null && deviceContext2.getParentDeviceContext() != null && (deviceId = deviceContext2.getParentDeviceContext().getDeviceId()) != null && deviceId.equals(parentDeviceContext.getDeviceId())) {
                            arrayList.add(deviceContext2);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        this.mClientManager.Q2(ac0.a.h(((DeviceContext) it2.next()).getDeviceId()));
                    }
                    this.mClientManager.Q2(ac0.a.h(parentDeviceContext.getDeviceId()));
                }
            } else {
                this.mClientManager.Q2(ac0.a.h(deviceContext.getDeviceId()));
            }
        }
        return k80.a.f80702k.L(aLKasaDevice.getDeviceContext());
    }

    class c implements df0.g<Boolean> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
        }
    }

    class i implements df0.g<Throwable> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
        }
    }
}
