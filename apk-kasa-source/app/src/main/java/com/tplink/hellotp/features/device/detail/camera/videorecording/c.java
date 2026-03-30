package com.tplink.hellotp.features.device.detail.camera.videorecording;

import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.camera.impl.GetRecordingStatusRequest;
import com.tplinkra.camera.impl.GetRecordingStatusResponse;
import com.tplinkra.camera.impl.StartRecordingRequest;
import com.tplinkra.camera.impl.StartRecordingResponse;
import com.tplinkra.camera.impl.StopRecordingRequest;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iotclient.ClientFactory;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.Date;

/* JADX INFO: compiled from: VideoRecordingComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends e<com.tplink.hellotp.features.device.detail.camera.videorecording.b> implements com.tplink.hellotp.features.device.detail.camera.videorecording.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f13347i = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f13348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f13349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f13350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.domain.device.camera.clipaudiosetting.a f13351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13352g;

    /* JADX INFO: compiled from: VideoRecordingComponentPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13353c;

        a(DeviceContext deviceContext) {
            this.f13353c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f13347i, "startRecording :onComplete");
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            StartRecordingResponse startRecordingResponse = (StartRecordingResponse) iOTResponse.getData();
            c.this.d8(startRecordingResponse.getStreamUrl(), startRecordingResponse.getCookie());
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).m5(true);
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).X6(startRecordingResponse.getTimeLimit().longValue(), startRecordingResponse.getRecordingCountdown().longValue());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f13347i, "startRecording :" + r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                if (c.this.O8(iOTResponse)) {
                    ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).u2();
                }
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).P5(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13347i, "startRecording :onFailed");
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).P5(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            c.this.P8(this.f13353c, "startRecording", iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).P5(false);
            }
        }
    }

    /* JADX INFO: compiled from: VideoRecordingComponentPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13355c;

        b(DeviceContext deviceContext) {
            this.f13355c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.b(c.f13347i, "stopRecording :onComplete");
            if (!c.this.C8() || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).m5(false);
            ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).b1();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f13347i, "stopRecording :" + r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                if (c.this.O8(iOTResponse)) {
                    ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).u2();
                }
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).P5(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13347i, "stopRecording :onFailed");
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).P5(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            c.this.P8(this.f13355c, "stopRecording", iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).P5(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.videorecording.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoRecordingComponentPresenter.java */
    class C0251c extends AndroidResponseHandler {
        C0251c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f13347i, "getRecordingStatus :onComplete");
            if (!c.this.C8() || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            GetRecordingStatusResponse getRecordingStatusResponse = (GetRecordingStatusResponse) iOTResponse.getData();
            if (!org.apache.commons.lang.b.d(getRecordingStatusResponse.getRecording())) {
                r.a(c.f13347i, "getRecordingStatus :isRecording = F");
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).m5(false);
            } else {
                r.a(c.f13347i, "getRecordingStatus :isRecording = T");
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).m5(true);
                ((com.tplink.hellotp.features.device.detail.camera.videorecording.b) c.this.B8()).X6(getRecordingStatusResponse.getTimeLimit().longValue(), getRecordingStatusResponse.getRecordingCountdown().longValue());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f13347i, "getRecordingStatus :" + r.d(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13347i, "getRecordingStatus :onFailed");
        }
    }

    /* JADX INFO: compiled from: VideoRecordingComponentPresenter.java */
    class d implements p000do.c<IOTResponse<GetClipAudioEnableResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13358a;

        d(DeviceContext deviceContext) {
            this.f13358a = deviceContext;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            r.a(c.f13347i, "Failed to get Clip Audio Setting");
            c.this.D8(this.f13358a);
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<GetClipAudioEnableResponse> iOTResponse) {
            if (td0.c.c(iOTResponse, GetClipAudioEnableResponse.class)) {
                c.this.f13352g = Utils.O(iOTResponse.getData().getEnabled(), true);
                r.a(c.f13347i, "Clip Audio isEnabled: " + c.this.f13352g);
                c.this.D8(this.f13358a);
            }
        }
    }

    c(zd0.a aVar, com.tplink.hellotp.domain.device.camera.clipaudiosetting.a aVar2) {
        this.f13348c = aVar;
        this.f13351f = aVar2;
        aVar2.c(this);
        this.f13352g = true;
    }

    private boolean J8(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.ContinuousVideoRecording");
    }

    private DeviceContext K8(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setDeviceId(deviceContext.getDeviceId());
        deviceContextImpl.setAppServerUrl(deviceContext.getAppServerUrl());
        deviceContextImpl.setDeviceAlias(deviceContext.getDeviceAlias());
        deviceContextImpl.setDeviceModel(deviceContext.getDeviceModel());
        deviceContextImpl.setDeviceCategory(deviceContext.getDeviceCategory());
        deviceContextImpl.setDeviceType(deviceContext.getDeviceType());
        if (td0.b.z(deviceContext)) {
            deviceContextImpl.setParentDeviceContext(L8(deviceContext.getParentDeviceContext()));
        }
        return deviceContextImpl;
    }

    private DeviceContext L8(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setDeviceId(deviceContext.getDeviceId());
        deviceContextImpl.setAppServerUrl(deviceContext.getAppServerUrl());
        deviceContextImpl.setDeviceAlias(deviceContext.getDeviceAlias());
        deviceContextImpl.setDeviceModel(deviceContext.getDeviceModel());
        deviceContextImpl.setDeviceCategory(deviceContext.getDeviceCategory());
        deviceContextImpl.setDeviceType(deviceContext.getDeviceType());
        return deviceContextImpl;
    }

    private void N8(DeviceContext deviceContext) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f13348c), K8(deviceContext));
        GetRecordingStatusRequest getRecordingStatusRequest = new GetRecordingStatusRequest();
        getRecordingStatusRequest.setStreamUrl(this.f13349d);
        getRecordingStatusRequest.setCookie(this.f13350e);
        ClientFactory.getCameraClient().invoke(IOTRequest.builder().withIotContext(iOTContextB).withRequest(getRecordingStatusRequest).build(), new C0251c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O8(IOTResponse iOTResponse) {
        if (iOTResponse == null || iOTResponse.getException() == null) {
            return false;
        }
        return (iOTResponse.getException() instanceof UnknownHostException) || (iOTResponse.getException() instanceof ConnectException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P8(DeviceContext deviceContext, String str, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, str).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_detail").g(AnalyticsUtil.a(deviceContext)).h());
    }

    public void D8(DeviceContext deviceContext) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f13348c), K8(deviceContext));
        StartRecordingRequest startRecordingRequest = new StartRecordingRequest();
        startRecordingRequest.setAudio(Boolean.valueOf(this.f13352g));
        startRecordingRequest.setStreamUrl(this.f13349d);
        startRecordingRequest.setCookie(this.f13350e);
        ClientFactory.getCameraClient().invoke(IOTRequest.builder().withIotContext(iOTContextB).withRequest(startRecordingRequest).build(), new a(deviceContext));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.a
    public String K0() {
        return this.f13350e;
    }

    public void M8(DeviceContext deviceContext) {
        this.f13351f.E(deviceContext).c(new d(deviceContext));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.a
    public void P5(DeviceContext deviceContext) {
        if (J8(deviceContext)) {
            M8(deviceContext);
        } else {
            D8(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.a
    public void d8(String str, String str2) {
        this.f13349d = str;
        this.f13350e = str2;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.a
    public void h4(DeviceContext deviceContext) {
        if (TextUtils.isEmpty(this.f13349d) || TextUtils.isEmpty(this.f13350e)) {
            return;
        }
        r.a(f13347i, "refreshRecordingStatus: TimeStamp " + new Date());
        N8(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.a
    public String x4() {
        return this.f13349d;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.a
    public void x6(DeviceContext deviceContext) {
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f13348c), K8(deviceContext));
        StopRecordingRequest stopRecordingRequest = new StopRecordingRequest();
        stopRecordingRequest.setStreamUrl(this.f13349d);
        stopRecordingRequest.setCookie(this.f13350e);
        ClientFactory.getCameraClient().invoke(IOTRequest.builder().withIotContext(iOTContextB).withRequest(stopRecordingRequest).build(), new b(deviceContext));
    }
}
