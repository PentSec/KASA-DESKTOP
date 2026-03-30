package com.tplink.hellotp.features.device.detail.smartre.plug;

import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.powerstats.CallType;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: SmartREPlugDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.detail.smartre.plug.b> implements com.tplink.hellotp.features.device.detail.smartre.plug.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14627f = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f14628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f14629c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f14631e = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ql.a f14630d = new ql.a();

    /* JADX INFO: compiled from: SmartREPlugDetailPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().zf(c.this.K8(iOTResponse));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14627f, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14627f, "Failed to resolve runtime usage - " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }
    }

    /* JADX INFO: compiled from: SmartREPlugDetailPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            c.this.J8(iOTResponse);
            c.this.D8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14627f, Log.getStackTraceString(iOTResponse.getException()));
            c.this.D8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14627f, "Failed to resolve time - " + iOTResponse.getMsg());
            c.this.D8();
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.smartre.plug.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartREPlugDetailPresenter.java */
    class C0267c extends AndroidResponseHandler {
        C0267c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            NextAction nextScheduledEvent = ((GetNextScheduledEventResponse) iOTResponse.getData()).getNextScheduledEvent();
            if (!c.this.C8() || nextScheduledEvent == null) {
                return;
            }
            c.this.B8().c6(nextScheduledEvent, c.this.f14631e);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14627f, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14627f, "Failed to resolve next scheduled event - " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }
    }

    public c(DeviceContext deviceContext, zd0.a aVar) {
        this.f14628b = deviceContext;
        this.f14629c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D8() {
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14629c, this.f14628b), new GetNextScheduledEventRequest());
        AbstractSmartDevice abstractSmartDeviceM8 = M8();
        if (abstractSmartDeviceM8 != null) {
            abstractSmartDeviceM8.invoke(iOTRequest, new C0267c());
            return;
        }
        r.b(f14627f, "Failed to resolve device - " + this.f14628b.getDeviceAlias());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8(IOTResponse iOTResponse) {
        GetTimeResponse getTimeResponse = (GetTimeResponse) iOTResponse.getData();
        DateTime dateTime = new DateTime();
        dateTime.withYear(getTimeResponse.getYear().intValue()).withMonthOfYear(getTimeResponse.getMonth().intValue()).withDayOfMonth(getTimeResponse.getDay().intValue()).withHourOfDay(getTimeResponse.getHour().intValue()).withMinuteOfHour(getTimeResponse.getMinutes().intValue()).withSecondOfMinute(getTimeResponse.getSeconds().intValue());
        this.f14631e = Long.valueOf(DateTime.now().getMillis() - dateTime.getMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Double K8(IOTResponse iOTResponse) {
        if (iOTResponse == null || iOTResponse.getData() == null) {
            return null;
        }
        this.f14630d.o(((GetRuntimeDailyStatsResponse) iOTResponse.getData()).getStats());
        return Double.valueOf(new ql.b(this.f14630d, CallType.runtime).b());
    }

    private void L8(AndroidResponseHandler androidResponseHandler) {
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14629c, this.f14628b), new GetTimeRequest());
        AbstractSmartDevice abstractSmartDeviceM8 = M8();
        if (abstractSmartDeviceM8 != null) {
            abstractSmartDeviceM8.invoke(iOTRequest, androidResponseHandler);
            return;
        }
        r.b(f14627f, "Failed to resolve device - " + this.f14628b.getDeviceAlias());
    }

    @Nullable
    private AbstractSmartDevice M8() {
        try {
            DeviceContext deviceContext = this.f14628b;
            if (deviceContext != null) {
                return (AbstractSmartDevice) DeviceFactory.resolve("IOT.SMARTPLUGSWITCH", td0.c.t(deviceContext.getModel()));
            }
            return null;
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f14627f, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.plug.a
    public void e() {
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.k(this.f14628b, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
        if (smartPlugDeviceState != null) {
            NextAction nextAction = smartPlugDeviceState.getNextAction();
            if (C8()) {
                B8().c6(nextAction, this.f14631e);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.plug.a
    public void k2() {
        if (this.f14631e == null) {
            L8(new b());
        } else {
            D8();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.plug.a
    public void o(DeviceContext deviceContext) {
        this.f14628b = deviceContext;
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.plug.a
    public void w4() {
        int iH = this.f14630d.h();
        int iG = this.f14630d.g();
        GetRuntimeDailyStatsRequest getRuntimeDailyStatsRequest = new GetRuntimeDailyStatsRequest();
        getRuntimeDailyStatsRequest.setYear(Integer.valueOf(iH));
        getRuntimeDailyStatsRequest.setMonth(Integer.valueOf(iG));
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14629c, this.f14628b), getRuntimeDailyStatsRequest);
        AbstractSmartDevice abstractSmartDeviceM8 = M8();
        if (abstractSmartDeviceM8 != null) {
            abstractSmartDeviceM8.invoke(iOTRequest, new a());
            return;
        }
        r.b(f14627f, "Failed to resolve device - " + this.f14628b.getDeviceAlias());
    }
}
