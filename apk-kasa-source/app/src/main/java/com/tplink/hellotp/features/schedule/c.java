package com.tplink.hellotp.features.schedule;

import android.content.Context;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.smartplug.linkie.LinkieSmartPlug;
import u7.p;

/* JADX INFO: compiled from: SmartREAddSchedulePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.schedule.b> implements com.tplink.hellotp.features.schedule.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20561f = "com.tplink.hellotp.features.schedule.c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f20562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AbstractSmartDevice f20563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f20564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UserContext f20565e;

    /* JADX INFO: compiled from: SmartREAddSchedulePresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Schedule f20566c;

        a(Schedule schedule) {
            this.f20566c = schedule;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                this.f20566c.setId(((CreateScheduledEventResponse) iOTResponse.getData()).getId());
            } else {
                r.b(c.f20561f, "no response in create schedule success");
            }
            if (c.this.C8()) {
                c.this.B8().y5();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().f4(c.this.f20562b.getString(p.event_update_fail_message));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null) {
                if (c.this.C8()) {
                    c.this.B8().f4(c.this.f20562b.getString(p.event_update_fail_message));
                }
            } else if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == 20101) {
                if (c.this.C8()) {
                    c.this.B8().f4(c.this.f20562b.getString(p.error_event_conflict_with_another_one_6_2_sdp52));
                }
            } else if (c.this.C8()) {
                c.this.B8().f4(c.this.f20562b.getString(p.event_update_fail_sub) + iOTResponse.getMsg());
            }
        }
    }

    /* JADX INFO: compiled from: SmartREAddSchedulePresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
            } else {
                r.b(c.f20561f, "no response in create schedule success");
            }
            if (c.this.C8()) {
                c.this.B8().y5();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            c.this.B8().f4(c.this.f20562b.getString(p.event_update_fail_message));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null) {
                if (c.this.C8()) {
                    c.this.B8().f4(c.this.f20562b.getString(p.event_update_fail_message));
                }
            } else if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == 20101) {
                if (c.this.C8()) {
                    c.this.B8().f4(c.this.f20562b.getString(p.error_event_conflict_with_another_one_6_2_sdp52));
                }
            } else if (c.this.C8()) {
                c.this.B8().f4(c.this.f20562b.getString(p.event_update_fail_sub) + iOTResponse.getMsg());
            }
        }
    }

    public c(Context context, DeviceContext deviceContext, UserContext userContext) {
        this.f20562b = context;
        this.f20564d = deviceContext;
        this.f20565e = userContext;
        if (deviceContext != null) {
            try {
                this.f20563c = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", td0.c.t(deviceContext.getModel()));
            } catch (UnknownDeviceException | ClassCastException e11) {
                r.b(f20561f, Log.getStackTraceString(e11));
            }
        }
    }

    @Override // com.tplink.hellotp.features.schedule.a
    public void b6(Schedule schedule) {
        IOTContext iOTContextB = ContextFactory.b(this.f20565e, this.f20564d);
        UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
        updateScheduledEventRequest.setSchedule(schedule);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, updateScheduledEventRequest);
        AbstractSmartDevice abstractSmartDevice = this.f20563c;
        if (abstractSmartDevice != null) {
            abstractSmartDevice.invoke(iOTRequest, new b());
        }
    }

    @Override // com.tplink.hellotp.features.schedule.a
    public void b8(Schedule schedule) {
        IOTContext iOTContextB = ContextFactory.b(this.f20565e, this.f20564d);
        CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
        createScheduledEventRequest.setSchedule(schedule);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, createScheduledEventRequest);
        AbstractSmartDevice abstractSmartDevice = this.f20563c;
        if (abstractSmartDevice != null) {
            abstractSmartDevice.invoke(iOTRequest, new a(schedule));
        }
    }
}
