package le;

import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplink.net.ControlResult;
import com.tplink.smarthome.model.ScheduleRule;
import com.tplink.smarthome.model.SmartDevice;
import com.tplink.smarthome.model.TimeControlRule;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetRequest;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.light.lball.SmartBulb;
import com.tplinkra.rangeextender.linkie.LinkieRESmartPlug;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: ScheduleApiAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f81819d = "le.b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SmartDevice f81820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeviceContext f81821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f81822c;

    /* JADX INFO: compiled from: ScheduleApiAdapter.java */
    private static class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CountDownLatch f81823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        IOTResponse f81824e;

        public a(IOTContext iOTContext) {
            super(new b.C0358b().g(iOTContext.getDeviceContext()).j(iOTContext.getUserContext()).i(Boolean.TRUE).f());
            this.f81823d = new CountDownLatch(1);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            this.f81824e = iOTResponse;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            this.f81824e = iOTResponse;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            this.f81824e = iOTResponse;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            this.f81824e = iOTResponse;
            this.f81823d.countDown();
        }

        public IOTResponse k() {
            try {
                this.f81823d.await();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            return this.f81824e;
        }
    }

    public b(SmartDevice smartDevice, DeviceContext deviceContext, zd0.a aVar) {
        this.f81820a = smartDevice;
        this.f81821b = deviceContext;
        this.f81822c = aVar;
    }

    private ControlResult b(ScheduleRule scheduleRule, @Nullable String str) {
        DeviceContext deviceContext = this.f81821b;
        if (deviceContext == null) {
            deviceContext = this.f81820a.getDeviceContext();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), deviceContext);
        UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
        Schedule schedule = ScheduleRule.toSchedule(scheduleRule);
        updateScheduledEventRequest.setSchedule(schedule);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, updateScheduledEventRequest);
        com.tplinkra.iot.devices.SmartDevice smartDeviceJ = j(deviceContext);
        a aVar = new a(iOTContextB);
        smartDeviceJ.invoke(iOTRequest, aVar);
        ControlResult controlResult = new ControlResult();
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK != null) {
            boolean z11 = iOTResponseK.getStatus() == IOTResponseStatus.SUCCESS;
            controlResult.k(z11);
            if (!z11) {
                if (iOTResponseK.getErrorCode() != null) {
                    controlResult.h(iOTResponseK.getErrorCode().intValue());
                }
                controlResult.i(iOTResponseK.getMsg());
            }
            UpdateScheduledEventResponse updateScheduledEventResponse = (UpdateScheduledEventResponse) iOTResponseK.getData();
            if (updateScheduledEventResponse != null && !z11) {
                controlResult.g(updateScheduledEventResponse.getConflictId());
            }
        }
        l("updateScheduledEvent", str, iOTResponseK, schedule);
        return controlResult;
    }

    private TimeControlRule h() {
        DeviceContext deviceContext = this.f81821b;
        if (deviceContext == null) {
            deviceContext = this.f81820a.getDeviceContext();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), deviceContext);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, new GetScheduleRequest());
        com.tplinkra.iot.devices.SmartDevice smartDeviceJ = j(deviceContext);
        a aVar = new a(iOTContextB);
        smartDeviceJ.invoke(iOTRequest, aVar);
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK == null || iOTResponseK.getData() == null) {
            return null;
        }
        GetScheduleResponse getScheduleResponse = (GetScheduleResponse) iOTResponseK.getData();
        return TimeControlRule.from(getScheduleResponse.getScheduleList(), getScheduleResponse);
    }

    private TimeControlRule i() {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), this.f81821b);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, new GetScheduleRequest());
        LinkieRESmartPlug linkieRESmartPlug = new LinkieRESmartPlug(MessageBrokerFactory.getDefaultMessageBroker());
        a aVar = new a(iOTContextB);
        linkieRESmartPlug.invoke(iOTRequest, aVar);
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK == null || iOTResponseK.getData() == null) {
            return null;
        }
        GetScheduleResponse getScheduleResponse = (GetScheduleResponse) iOTResponseK.getData();
        return TimeControlRule.from(getScheduleResponse.getScheduleList(), getScheduleResponse);
    }

    @Nullable
    private com.tplinkra.iot.devices.SmartDevice j(DeviceContext deviceContext) {
        try {
            return DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f81819d, r.d(e11));
            return null;
        }
    }

    private void l(String str, @Nullable String str2, @Nullable IOTResponse iOTResponse, @Nullable Schedule schedule) {
        com.tplink.hellotp.tpanalytics.b bVarC = AnalyticsUtil.c(this.f81821b, schedule, iOTResponse);
        bVarC.b(com.tplink.hellotp.tpanalytics.b.c().e(FirebaseAnalytics.Param.METHOD, str).e("value", str2).h());
        com.tplink.hellotp.tpanalytics.a.c(bVarC);
    }

    public ControlResult a(ScheduleRule scheduleRule) {
        DeviceContext deviceContext = this.f81821b;
        if (deviceContext == null) {
            deviceContext = this.f81820a.getDeviceContext();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), deviceContext);
        DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
        deleteScheduledEventRequest.setId(scheduleRule.getId());
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, deleteScheduledEventRequest);
        com.tplinkra.iot.devices.SmartDevice smartDeviceJ = j(deviceContext);
        a aVar = new a(iOTContextB);
        smartDeviceJ.invoke(iOTRequest, aVar);
        ControlResult controlResult = new ControlResult();
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK != null) {
            controlResult.k(iOTResponseK.getStatus() == IOTResponseStatus.SUCCESS);
        }
        l("deleteScheduledEvent", "", iOTResponseK, null);
        return controlResult;
    }

    public ControlResult c(ScheduleRule scheduleRule, @Nullable String str) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), this.f81820a.getDeviceContext());
        CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
        Schedule schedule = ScheduleRule.toSchedule(scheduleRule);
        createScheduledEventRequest.setSchedule(schedule);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, createScheduledEventRequest);
        SmartBulb smartBulb = new SmartBulb(MessageBrokerFactory.getDefaultMessageBroker());
        a aVar = new a(iOTContextB);
        smartBulb.invoke(iOTRequest, aVar);
        ControlResult controlResult = new ControlResult();
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK != null) {
            boolean z11 = iOTResponseK.getStatus() == IOTResponseStatus.SUCCESS;
            controlResult.k(z11);
            if (!z11) {
                if (iOTResponseK.getErrorCode() != null) {
                    controlResult.h(iOTResponseK.getErrorCode().intValue());
                }
                controlResult.i(iOTResponseK.getMsg());
            }
            CreateScheduledEventResponse createScheduledEventResponse = (CreateScheduledEventResponse) iOTResponseK.getData();
            if (createScheduledEventResponse != null) {
                if (z11) {
                    controlResult.g(createScheduledEventResponse.getId());
                    k(true);
                } else {
                    controlResult.g(createScheduledEventResponse.getConflictId());
                }
            }
        }
        l("createScheduledEvent", str, iOTResponseK, schedule);
        return controlResult;
    }

    public ControlResult d(ScheduleRule scheduleRule) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), this.f81821b);
        DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
        deleteScheduledEventRequest.setId(scheduleRule.getId());
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, deleteScheduledEventRequest);
        LinkieRESmartPlug linkieRESmartPlug = new LinkieRESmartPlug(MessageBrokerFactory.getDefaultMessageBroker());
        a aVar = new a(iOTContextB);
        linkieRESmartPlug.invoke(iOTRequest, aVar);
        ControlResult controlResult = new ControlResult();
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK != null) {
            controlResult.k(iOTResponseK.getStatus() == IOTResponseStatus.SUCCESS);
        }
        return controlResult;
    }

    public ControlResult e(ScheduleRule scheduleRule) {
        return this.f81820a.isExtenderSmartPlug() ? d(scheduleRule) : a(scheduleRule);
    }

    public int f() {
        GetAllPresetResponse getAllPresetResponse;
        DeviceContext deviceContext = this.f81821b;
        if (deviceContext == null) {
            deviceContext = this.f81820a.getDeviceContext();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), deviceContext);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, new GetAllPresetRequest());
        com.tplinkra.iot.devices.SmartDevice smartDeviceJ = j(deviceContext);
        a aVar = new a(iOTContextB);
        smartDeviceJ.invoke(iOTRequest, aVar);
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK == null || iOTResponseK.getData() == null || (getAllPresetResponse = (GetAllPresetResponse) iOTResponseK.getData()) == null || getAllPresetResponse.getListing() == null) {
            return 0;
        }
        return getAllPresetResponse.getListing().size();
    }

    public TimeControlRule g() {
        return this.f81820a.isExtenderSmartPlug() ? i() : h();
    }

    public void k(boolean z11) {
        DeviceContext deviceContext = this.f81821b;
        if (deviceContext == null) {
            deviceContext = this.f81820a.getDeviceContext();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), deviceContext);
        SetScheduleRequest setScheduleRequest = new SetScheduleRequest();
        setScheduleRequest.setEnable(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, setScheduleRequest);
        com.tplinkra.iot.devices.SmartDevice smartDeviceJ = j(deviceContext);
        a aVar = new a(iOTContextB);
        if (smartDeviceJ == null) {
            r.b(f81819d, "Could not resolve smart device");
            return;
        }
        smartDeviceJ.invoke(iOTRequest, aVar);
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK != null) {
            boolean z12 = iOTResponseK.getStatus() == IOTResponseStatus.SUCCESS;
            r.a(f81819d, "set overall enable successful: " + z12);
        }
    }

    public ControlResult m(ScheduleRule scheduleRule) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f81822c), this.f81821b);
        UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
        updateScheduledEventRequest.setSchedule(ScheduleRule.toSchedule(scheduleRule));
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, updateScheduledEventRequest);
        LinkieRESmartPlug linkieRESmartPlug = new LinkieRESmartPlug(MessageBrokerFactory.getDefaultMessageBroker());
        a aVar = new a(iOTContextB);
        linkieRESmartPlug.invoke(iOTRequest, aVar);
        ControlResult controlResult = new ControlResult();
        IOTResponse iOTResponseK = aVar.k();
        if (iOTResponseK != null) {
            boolean z11 = iOTResponseK.getStatus() == IOTResponseStatus.SUCCESS;
            controlResult.k(z11);
            if (!z11) {
                controlResult.h(iOTResponseK.getErrorCode().intValue());
                controlResult.i(iOTResponseK.getMsg());
            }
            UpdateScheduledEventResponse updateScheduledEventResponse = (UpdateScheduledEventResponse) iOTResponseK.getData();
            if (updateScheduledEventResponse != null && !z11) {
                controlResult.g(updateScheduledEventResponse.getConflictId());
            }
        }
        return controlResult;
    }

    public ControlResult n(ScheduleRule scheduleRule) {
        return o(scheduleRule, "");
    }

    public ControlResult o(ScheduleRule scheduleRule, @Nullable String str) {
        return this.f81820a.isExtenderSmartPlug() ? m(scheduleRule) : b(scheduleRule, str);
    }
}
