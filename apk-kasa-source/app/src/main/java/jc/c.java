package jc;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.video.analytics.impl.CreateVideoSummaryRequest;
import com.tplinkra.video.analytics.impl.CreateVideoSummaryResponse;
import com.tplinkra.video.analytics.impl.RetrieveVideoSummaryStateRequest;
import com.tplinkra.video.analytics.model.SummaryOptions;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: compiled from: CreateSummaryPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<jc.b> implements jc.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f79938i = "c";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Integer f79939k = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f79940b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f79942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f79943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ic.b f79944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f79945g = new RunnableC0559c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f79941c = new Handler();

    /* JADX INFO: compiled from: CreateSummaryPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
        @Override // com.tplinkra.android.AndroidResponseHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void d(com.tplinkra.iot.IOTResponse r7) {
            /*
                Method dump skipped, instruction units count: 380
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: jc.c.a.d(com.tplinkra.iot.IOTResponse):void");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f79938i, "retrieveVideoSummaryState :" + r.d(iOTResponse.getException()));
            c.this.A2();
            if (c.this.C8()) {
                c.this.B8().cb();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f79938i, "retrieveVideoSummaryState :onFailed");
            c.this.A2();
            if (c.this.C8()) {
                c.this.B8().cb();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            r.a(c.f79938i, "retrieveVideoSummaryState :onFinish");
        }
    }

    /* JADX INFO: compiled from: CreateSummaryPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f79938i, "createSummary :onComplete");
            if (td0.c.c(iOTResponse, CreateVideoSummaryResponse.class)) {
                c.this.M8();
                if (c.this.C8()) {
                    c.this.B8().wd();
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f79938i, "createSummary :" + r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().cb();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f79938i, "createSummary :onFailed");
            if (c.this.C8()) {
                c.this.B8().cb();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            r.a(c.f79938i, "createSummary :onFinish");
        }
    }

    /* JADX INFO: renamed from: jc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CreateSummaryPresenter.java */
    class RunnableC0559c implements Runnable {
        RunnableC0559c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.K5(cVar.f79942d, c.this.f79943e);
        }
    }

    public c(zd0.a aVar, ic.b bVar) {
        this.f79940b = aVar;
        this.f79944f = bVar;
    }

    private DateFilter I8(Date date) {
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey("event.timestamp");
        dateFilter.setGte(Long.valueOf(new Date(org.apache.commons.lang.time.a.d(date, 5).getTime() - (((long) (Integer.valueOf(1440 - this.f79944f.a().intValue()).intValue() * 60)) * 1000)).getTime()));
        dateFilter.setLte(Long.valueOf(date.getTime()));
        return dateFilter;
    }

    private DeviceContextImpl J8(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setModel(deviceContext.getModel());
        deviceContextImpl.setDeviceModel(deviceContext.getDeviceModel());
        deviceContextImpl.setDeviceAlias(deviceContext.getDeviceAlias());
        deviceContextImpl.setDeviceId(deviceContext.getDeviceId());
        deviceContextImpl.setDeviceType(deviceContext.getDeviceType());
        deviceContextImpl.setDeviceCategory(deviceContext.getDeviceCategory());
        return deviceContextImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Video K8(EventData eventData) {
        if (eventData instanceof VideoSummaryEventData) {
            return ((VideoSummaryEventData) eventData).getVideo();
        }
        return null;
    }

    private void L8(DateFilter dateFilter, String str) {
        if (dateFilter == null || dateFilter.getGte() == null || dateFilter.getLte() == null) {
            return;
        }
        r.a(f79938i, str + " : gte = " + String.valueOf(dateFilter.getGte()) + ", lte = " + String.valueOf(dateFilter.getLte()));
    }

    @Override // jc.a
    public void A2() {
        Runnable runnable;
        Handler handler = this.f79941c;
        if (handler == null || (runnable = this.f79945g) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    @Override // jc.a
    public void E6(DeviceContext deviceContext, Date date) {
        UserContext userContextO = td0.c.o(this.f79940b);
        CreateVideoSummaryRequest createVideoSummaryRequest = new CreateVideoSummaryRequest();
        DateFilter dateFilterI8 = I8(date);
        createVideoSummaryRequest.setDateRange(dateFilterI8);
        createVideoSummaryRequest.setDevices(Arrays.asList(J8(deviceContext)));
        SummaryOptions summaryOptions = new SummaryOptions();
        summaryOptions.setEnableTimestampOverlay(0);
        createVideoSummaryRequest.setOptions(summaryOptions);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(createVideoSummaryRequest).withUserContext(userContextO).build();
        CloudClient videoAnalyticsClient = ClientFactory.getVideoAnalyticsClient();
        L8(dateFilterI8, CreateVideoSummaryRequest.class.getSimpleName());
        videoAnalyticsClient.invoke(iOTRequestBuild, new b());
    }

    @Override // jc.a
    public void K5(DeviceContext deviceContext, Date date) {
        this.f79942d = deviceContext;
        this.f79943e = date;
        UserContext userContextO = td0.c.o(this.f79940b);
        RetrieveVideoSummaryStateRequest retrieveVideoSummaryStateRequest = new RetrieveVideoSummaryStateRequest();
        retrieveVideoSummaryStateRequest.setDevices(Arrays.asList(J8(deviceContext)));
        DateFilter dateFilterI8 = I8(date);
        retrieveVideoSummaryStateRequest.setDateRange(dateFilterI8);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(retrieveVideoSummaryStateRequest).withUserContext(userContextO).build();
        CloudClient videoAnalyticsClient = ClientFactory.getVideoAnalyticsClient();
        L8(dateFilterI8, RetrieveVideoSummaryStateRequest.class.getSimpleName());
        videoAnalyticsClient.invoke(iOTRequestBuild, new a());
    }

    public void M8() {
        Runnable runnable;
        Handler handler = this.f79941c;
        if (handler == null || (runnable = this.f79945g) == null) {
            return;
        }
        handler.postDelayed(runnable, f79939k.intValue());
    }
}
