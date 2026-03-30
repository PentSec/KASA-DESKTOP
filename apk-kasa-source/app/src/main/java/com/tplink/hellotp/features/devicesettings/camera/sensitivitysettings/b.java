package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import ag.g;
import ag.h;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetMinTriggerTimeRequest;
import com.tplinkra.iot.devices.camera.impl.GetMinTriggerTimeResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectSensitivityRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectSensitivityResponse;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.GetSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectSensitivityRequest;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectSensitivityResponse;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import p000do.f;

/* JADX INFO: compiled from: KCSensitivitySettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<h> implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f16670f = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f16671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f16672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16674e;

    /* JADX INFO: compiled from: KCSensitivitySettingPresenter.java */
    class a implements f<com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a> {
        a() {
        }

        @Override // p000do.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
            if (b.this.C8()) {
                if (aVar != null) {
                    b.this.B8().G3(aVar);
                } else {
                    b.this.B8().b("Get camera information failed, please try again later");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KCSensitivitySettingPresenter.java */
    class C0290b implements f<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a f16676a;

        C0290b(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
            this.f16676a = aVar;
        }

        @Override // p000do.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse iOTResponse) {
            if (b.this.C8()) {
                if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) {
                    b.this.B8().M4(this.f16676a, true);
                } else {
                    b.this.m9(iOTResponse);
                    b.this.B8().M4(this.f16676a, false);
                }
            }
        }
    }

    /* JADX INFO: compiled from: KCSensitivitySettingPresenter.java */
    class c implements Callable<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f16678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartDevice f16679b;

        c(List list, SmartDevice smartDevice) {
            this.f16678a = list;
            this.f16679b = smartDevice;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IOTResponse call() throws Exception {
            Iterator it = this.f16678a.iterator();
            while (it.hasNext()) {
                IOTResponse iOTResponseInvoke = this.f16679b.invoke(b.this.e9((Request) it.next()));
                if (iOTResponseInvoke.getStatus() != IOTResponseStatus.SUCCESS) {
                    return iOTResponseInvoke;
                }
            }
            return new IOTResponse(IOTResponseStatus.SUCCESS);
        }
    }

    /* JADX INFO: compiled from: KCSensitivitySettingPresenter.java */
    class d implements Callable<com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SmartDevice f16681a;

        d(SmartDevice smartDevice) {
            this.f16681a = smartDevice;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a call() throws Exception {
            a.C0289a c0289a = new a.C0289a();
            if (!b.this.b9(c0289a, this.f16681a) || !b.this.Y8(c0289a, this.f16681a) || !b.this.d9(c0289a, this.f16681a) || !b.this.g9(c0289a, this.f16681a) || !b.this.l9(c0289a, this.f16681a)) {
                return null;
            }
            if (b.this.f16673d) {
                if (!b.this.c9(c0289a, this.f16681a)) {
                    return null;
                }
                if (td0.b.W(b.this.f16672c) && !b.this.j9(c0289a, this.f16681a)) {
                    return null;
                }
            }
            if (b.this.f16674e) {
                if (!b.this.Z8(c0289a, this.f16681a)) {
                    return null;
                }
                if (td0.b.W(b.this.f16672c) && !b.this.a9(c0289a, this.f16681a)) {
                    return null;
                }
            }
            if (b.this.i9(c0289a, this.f16681a) && b.this.h9(c0289a, this.f16681a)) {
                c0289a.p(true);
            } else {
                c0289a.p(false);
            }
            if (xf.b.e(b.this.f16672c) && !b.this.V8(c0289a, this.f16681a)) {
                return null;
            }
            if (!td0.b.Z(b.this.f16672c) || b.this.X8(c0289a, this.f16681a)) {
                return c0289a.a();
            }
            return null;
        }
    }

    public b(zd0.a aVar, DeviceContext deviceContext) {
        this.f16671b = aVar;
        this.f16672c = deviceContext;
        this.f16673d = o9(deviceContext);
        this.f16674e = n9(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean V8(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetPowerSaveModeRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetPowerSaveModeResponse.class)) {
            return false;
        }
        GetPowerSaveModeResponse getPowerSaveModeResponse = (GetPowerSaveModeResponse) iOTResponseInvoke.getData();
        PowerSaveModeType powerSaveModeType = PowerSaveModeType.ON;
        if (powerSaveModeType == getPowerSaveModeResponse.getDevicePowerSaveModeSetting() || (PowerSaveModeType.AUTO == getPowerSaveModeResponse.getDevicePowerSaveModeSetting() && powerSaveModeType == getPowerSaveModeResponse.getCurrentPowerSaveModeStatus())) {
            c0289a.f(true);
        } else {
            c0289a.f(false);
        }
        return true;
    }

    private boolean W8(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetNightVisionModeRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetNightVisionModeResponse.class)) {
            return false;
        }
        c0289a.g(NightVisionMode.MOTION_LAMP == ((GetNightVisionModeResponse) iOTResponseInvoke.getData()).getNightVisionMode());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean X8(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetDayNightModeRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetDayNightModeResponse.class)) {
            return false;
        }
        if (DayNightMode.DAY != ((GetDayNightModeResponse) iOTResponseInvoke.getData()).getDayNightMode()) {
            return W8(c0289a, smartDevice);
        }
        c0289a.g(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean Y8(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetClipAudioEnableRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetClipAudioEnableResponse.class)) {
            return false;
        }
        c0289a.c(Utils.O(((GetClipAudioEnableResponse) iOTResponseInvoke.getData()).getEnabled(), true));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean Z8(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetBabyCryDetectionEnableRequest()));
        if (td0.c.c(iOTResponseInvoke, GetBabyCryDetectionEnableResponse.class)) {
            c0289a.d(Utils.O(Boolean.valueOf(((GetBabyCryDetectionEnableResponse) iOTResponseInvoke.getData()).isEnable()), false));
            return true;
        }
        c0289a.d(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean a9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetBabyCryDetectionSensitivityLevelRequest()));
        if (td0.c.c(iOTResponseInvoke, GetBabyCryDetectionSensitivityLevelResponse.class)) {
            c0289a.b(((GetBabyCryDetectionSensitivityLevelResponse) iOTResponseInvoke.getData()).getSensitivity());
            return true;
        }
        c0289a.d(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean b9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetMotionDetectEnableRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetMotionDetectEnableResponse.class)) {
            return false;
        }
        c0289a.h(Utils.O(((GetMotionDetectEnableResponse) iOTResponseInvoke.getData()).getEnabled(), false));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean c9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetPersonDetectionEnableRequest()));
        if (td0.c.c(iOTResponseInvoke, GetPersonDetectionEnableResponse.class)) {
            c0289a.e(Utils.O(Boolean.valueOf(((GetPersonDetectionEnableResponse) iOTResponseInvoke.getData()).isEnable()), false));
            return true;
        }
        c0289a.e(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean d9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetSoundDetectEnableRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetSoundDetectEnableResponse.class)) {
            return false;
        }
        c0289a.n(Utils.O(((GetSoundDetectEnableResponse) iOTResponseInvoke.getData()).getEnabled(), false));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IOTRequest e9(Request request) {
        return td0.c.l(td0.c.i(this.f16671b, this.f16672c), request);
    }

    private Callable<com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a> f9(SmartDevice smartDevice) {
        return new d(smartDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean g9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetMotionDetectSensitivityRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetMotionDetectSensitivityResponse.class)) {
            return false;
        }
        c0289a.i(((GetMotionDetectSensitivityResponse) iOTResponseInvoke.getData()).getSensitivity());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean h9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetMinTriggerTimeRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetMinTriggerTimeResponse.class)) {
            return false;
        }
        c0289a.j(((GetMinTriggerTimeResponse) iOTResponseInvoke.getData()).getDayModeValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean i9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetSensitivityLevelRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetSensitivityLevelResponse.class)) {
            return false;
        }
        c0289a.k(((GetSensitivityLevelResponse) iOTResponseInvoke.getData()).getDayModeLevel());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean j9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetPersonDetectionSensitivityLevelRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetPersonDetectionSensitivityLevelResponse.class)) {
            return false;
        }
        c0289a.l(((GetPersonDetectionSensitivityLevelResponse) iOTResponseInvoke.getData()).getDayModeLevel());
        return true;
    }

    @Nullable
    private SmartDevice k9() {
        DeviceContext deviceContext = this.f16672c;
        if (deviceContext == null) {
            return null;
        }
        try {
            return DeviceFactory.resolve(deviceContext);
        } catch (UnknownDeviceException e11) {
            r.b(f16670f, e11.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean l9(a.C0289a c0289a, SmartDevice smartDevice) {
        IOTResponse iOTResponseInvoke = smartDevice.invoke(e9(new GetSoundDetectSensitivityRequest()));
        if (!td0.c.c(iOTResponseInvoke, GetSoundDetectSensitivityResponse.class)) {
            return false;
        }
        c0289a.o(((GetSoundDetectSensitivityResponse) iOTResponseInvoke.getData()).getSensitivity());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m9(IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            return;
        }
        if (TextUtils.isEmpty(iOTResponse.getMsg())) {
            B8().b(iOTResponse.getMsg());
        } else if (iOTResponse.getException() != null) {
            B8().b(iOTResponse.getException().getMessage());
        } else {
            B8().b("");
        }
    }

    private boolean n9(DeviceContext deviceContext) {
        return t8.a.INSTANCE.a(deviceContext);
    }

    private boolean o9(DeviceContext deviceContext) {
        return t8.a.INSTANCE.c(deviceContext);
    }

    @Override // ag.g
    public void C2(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        List<Request> listC;
        SmartDevice smartDeviceK9 = k9();
        if (smartDeviceK9 == null || (listC = aVar.c()) == null) {
            return;
        }
        p000do.a.c(new c(listC, smartDeviceK9)).f(new C0290b(aVar));
    }

    @Override // ag.g
    public void U1() {
        SmartDevice smartDeviceK9 = k9();
        if (smartDeviceK9 == null) {
            return;
        }
        p000do.a.c(f9(smartDeviceK9)).f(new a());
    }
}
