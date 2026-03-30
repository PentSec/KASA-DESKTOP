package com.tplink.hellotp.discovery;

import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import kotlin.Metadata;

/* JADX INFO: compiled from: ThirdPartDeviceListTaskExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/discovery/m;", "", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f11272b = m.class.getSimpleName();

    /* JADX INFO: renamed from: com.tplink.hellotp.discovery.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThirdPartDeviceListTaskExecutor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004R\u001f\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/discovery/m$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lzd0/a;", "appConfig", "Lpf0/j;", "c", "Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/a;", "postSetupBackgroundTaskExecutor", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final void c(DeviceContext deviceContext, zd0.a aVar) {
            SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
            setOnboardingStatusRequest.setStatus("done");
            try {
                IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(td0.c.o(aVar), deviceContext), setOnboardingStatusRequest);
                SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequest, deviceContext);
                if (smartDeviceResolve != null) {
                    smartDeviceResolve.invoke(iOTRequest);
                }
            } catch (UnknownDeviceException e11) {
                r.b(a(), r.d(e11));
            } catch (InvalidRequestException e12) {
                r.b(a(), r.d(e12));
            }
        }

        public final String a() {
            return m.f11272b;
        }

        public final void b(DeviceContext deviceContext, com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a postSetupBackgroundTaskExecutor, zd0.a appConfig) {
            kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
            kotlin.jvm.internal.j.h(postSetupBackgroundTaskExecutor, "postSetupBackgroundTaskExecutor");
            kotlin.jvm.internal.j.h(appConfig, "appConfig");
            postSetupBackgroundTaskExecutor.j(deviceContext);
            c(deviceContext, appConfig);
        }

        private Companion() {
        }
    }
}
