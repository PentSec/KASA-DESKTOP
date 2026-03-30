package oe;

import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: DeviceScheduleBuilderCommonPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends e<oe.b> implements oe.a<oe.b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f84085d = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f84086c;

    /* JADX INFO: compiled from: DeviceScheduleBuilderCommonPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Schedule f84087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f84088d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f84089e;

        a(Schedule schedule, DeviceContext deviceContext, String str) {
            this.f84087c = schedule;
            this.f84088d = deviceContext;
            this.f84089e = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, CreateScheduledEventResponse.class)) {
                if (c.this.C8()) {
                    ((oe.b) c.this.B8()).k0(iOTResponse);
                }
            } else {
                this.f84087c.setId(((CreateScheduledEventResponse) iOTResponse.getData()).getId());
                c.this.H8(true, this.f84088d);
                if (c.this.C8()) {
                    ((oe.b) c.this.B8()).bf(this.f84087c);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f84085d, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                ((oe.b) c.this.B8()).k0(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.b(c.f84085d, "Failed to create rule : " + iOTResponse.getMsg());
                if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE.l(this.f84088d) && c.this.C8()) {
                    ((oe.b) c.this.B8()).te(iOTResponse, this.f84087c);
                    return;
                } else if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE.m(this.f84088d) && c.this.C8()) {
                    ((oe.b) c.this.B8()).Af();
                    return;
                }
            }
            if (c.this.C8()) {
                ((oe.b) c.this.B8()).k0(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.I8(this.f84088d, "createScheduledEvent", iOTResponse, this.f84087c, this.f84089e);
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleBuilderCommonPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Schedule f84091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f84092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f84093e;

        b(Schedule schedule, DeviceContext deviceContext, String str) {
            this.f84091c = schedule;
            this.f84092d = deviceContext;
            this.f84093e = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, UpdateScheduledEventResponse.class)) {
                if (c.this.C8()) {
                    ((oe.b) c.this.B8()).k0(iOTResponse);
                }
            } else {
                if (c.this.C8()) {
                    ((oe.b) c.this.B8()).bf(this.f84091c);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f84085d, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                ((oe.b) c.this.B8()).k0(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.b(c.f84085d, "Failed to edit rule : " + iOTResponse.getMsg());
                if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE.l(this.f84092d) && c.this.C8()) {
                    ((oe.b) c.this.B8()).te(iOTResponse, this.f84091c);
                    return;
                }
            }
            if (c.this.C8()) {
                ((oe.b) c.this.B8()).k0(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.I8(this.f84092d, "updateScheduledEvent", iOTResponse, this.f84091c, this.f84093e);
        }
    }

    /* JADX INFO: renamed from: oe.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceScheduleBuilderCommonPresenter.java */
    class C0637c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Schedule f84095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f84096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f84097e;

        C0637c(Schedule schedule, DeviceContext deviceContext, String str) {
            this.f84095c = schedule;
            this.f84096d = deviceContext;
            this.f84097e = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, DeleteScheduledEventResponse.class)) {
                if (c.this.C8()) {
                    ((oe.b) c.this.B8()).Ja(this.f84095c);
                }
            } else if (c.this.C8()) {
                ((oe.b) c.this.B8()).k0(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f84085d, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                ((oe.b) c.this.B8()).k0(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.b(c.f84085d, "Failed to delete rule : " + iOTResponse.getMsg());
            }
            if (c.this.C8()) {
                ((oe.b) c.this.B8()).k0(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c cVar = c.this;
            DeviceContext deviceContext = this.f84096d;
            String str = this.f84097e;
            cVar.I8(deviceContext, str, iOTResponse, this.f84095c, str);
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleBuilderCommonPresenter.java */
    class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f84085d, "setOverallEnable onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f84085d, r.d(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f84085d, "setOverallEnable onFailed : " + iOTResponse.getMsg());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
        }
    }

    public c(zd0.a aVar) {
        this.f84086c = aVar;
    }

    @Nullable
    private SmartDevice G8(DeviceContext deviceContext) {
        try {
            return DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f84085d, r.d(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8(boolean z11, DeviceContext deviceContext) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f84086c), deviceContext);
        SetScheduleRequest setScheduleRequest = new SetScheduleRequest();
        setScheduleRequest.setEnable(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, setScheduleRequest);
        SmartDevice smartDeviceG8 = G8(deviceContext);
        if (smartDeviceG8 == null) {
            r.b(f84085d, "Could not resolve smart device");
        } else {
            smartDeviceG8.invoke(iOTRequest, new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(DeviceContext deviceContext, String str, @Nullable IOTResponse iOTResponse, Schedule schedule, String str2) {
        com.tplink.hellotp.tpanalytics.b bVarH = com.tplink.hellotp.tpanalytics.b.c().e(FirebaseAnalytics.Param.METHOD, str).e("value", str2).h();
        com.tplink.hellotp.tpanalytics.b bVarC = AnalyticsUtil.c(deviceContext, schedule, iOTResponse);
        bVarC.b(bVarH);
        com.tplink.hellotp.tpanalytics.a.c(bVarC);
    }

    @Override // oe.a
    public void e5(DeviceContext deviceContext, Schedule schedule, String str) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f84086c), deviceContext);
        DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
        deleteScheduledEventRequest.setId(schedule.getId());
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextB).request(deleteScheduledEventRequest).build();
        SmartDevice smartDeviceG8 = G8(deviceContext);
        if (smartDeviceG8 != null) {
            smartDeviceG8.invoke(iOTRequestBuild, new C0637c(schedule, deviceContext, str));
        } else if (C8()) {
            ((oe.b) B8()).k0(new IOTResponse(IOTResponseStatus.FAILED, (Exception) new UnknownDeviceException("Could not resolve device")));
        }
    }

    public void r0(DeviceContext deviceContext, Schedule schedule, String str) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f84086c), deviceContext);
        UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
        updateScheduledEventRequest.setSchedule(schedule);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(updateScheduledEventRequest).build();
        SmartDevice smartDeviceG8 = G8(deviceContext);
        if (smartDeviceG8 != null) {
            smartDeviceG8.invoke(iOTRequestBuild, new b(schedule, deviceContext, str));
        } else if (C8()) {
            ((oe.b) B8()).k0(new IOTResponse(IOTResponseStatus.FAILED, (Exception) new UnknownDeviceException("Could not resolve device")));
        }
    }

    public void r7(DeviceContext deviceContext, Schedule schedule, String str) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f84086c), deviceContext);
        CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
        createScheduledEventRequest.setSchedule(schedule);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(createScheduledEventRequest).build();
        SmartDevice smartDeviceG8 = G8(deviceContext);
        if (smartDeviceG8 != null) {
            smartDeviceG8.invoke(iOTRequestBuild, new a(schedule, deviceContext, str));
        } else if (C8()) {
            ((oe.b) B8()).k0(new IOTResponse(IOTResponseStatus.FAILED, (Exception) new UnknownDeviceException("Could not resolve device")));
        }
    }
}
