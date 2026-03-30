package com.tplink.hellotp.features.device.camera.livestream;

import android.content.Context;
import android.os.Handler;
import android.view.TextureView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import ji.n;
import td0.b;

/* JADX INFO: compiled from: LiveStreamPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends za.a<Object> implements ya.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f12612y = "a";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f12613z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f12614x;

    a(UserContext userContext, Handler handler, Context context, StreamType streamType, @Nullable Lifecycle lifecycle) {
        super(userContext, handler, context, streamType, lifecycle);
        this.f12614x = a0.h(context);
    }

    private void N8(DeviceContext deviceContext, TextureView textureView) {
        IOTContextImpl iOTContextImpl = new IOTContextImpl(this.f93707b, deviceContext);
        CameraDeviceState cameraDeviceState = (CameraDeviceState) b.e(deviceContext, CameraDeviceState.class);
        TPStreamingContext tPStreamingContext = cameraDeviceState != null ? new TPStreamingContext(ho.a.f77480a.b(cameraDeviceState)) : new TPStreamingContext();
        this.f93712g = deviceContext;
        n nVar = new n(tPStreamingContext, iOTContextImpl, textureView, this.f93718r, this.f93713i, this.f93715o);
        this.f93711f = nVar;
        nVar.r(this.f93719s);
        M8(this.f93711f);
        tPStreamingContext.setResolution(null);
        tPStreamingContext.setEnableHttps(b.l0(deviceContext));
        tPStreamingContext.setMediaCollector(this.f93711f);
        tPStreamingContext.e();
        this.f93709d.A(tPStreamingContext, iOTContextImpl);
    }

    private void O8() {
        r.f(f12612y, "endTrackingLiveMediaStream");
        f12613z = false;
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("live_media_stream_session").h());
    }

    private void P8() {
        r.f(f12612y, "startTrackingLiveMediaStream");
        f12613z = true;
        AnalyticsUtil.j(this.f93712g, this.f12614x);
    }

    @Override // za.a
    protected void I8(MediaStreamResponse mediaStreamResponse) {
        super.I8(mediaStreamResponse);
        O8();
    }

    @Override // ya.a
    public void J1(boolean z11) {
        ji.a aVar = this.f93711f;
        if (aVar instanceof n) {
            ((n) aVar).z(z11);
        }
    }

    @Override // za.a
    protected void J8(MediaData mediaData, boolean z11) {
        super.J8(mediaData, z11);
        if (E8(mediaData)) {
            O8();
        } else {
            if (mediaData == null || !z11 || !this.f93714k || f12613z) {
                return;
            }
            P8();
        }
    }

    @Override // ya.a
    public void S1(DeviceContext deviceContext, TextureView textureView, StreamType streamType) {
        this.f93712g = deviceContext;
        if (!this.f93714k) {
            N8(deviceContext, textureView);
            this.f93714k = true;
        }
        StreamType streamType2 = StreamType.VIDEO;
        if (streamType2.equals(streamType)) {
            if (textureView == null) {
                return;
            }
            this.f93711f.w(streamType2);
        } else {
            StreamType streamType3 = StreamType.AUDIO;
            if (streamType3.equals(streamType)) {
                this.f93711f.w(streamType3);
            }
        }
    }

    @Override // ya.a
    public void f2(DeviceContext deviceContext, TextureView textureView) {
        this.f93712g = deviceContext;
        N8(deviceContext, textureView);
        this.f93714k = true;
    }

    @Override // za.a, za.e
    public void k6(TextureView textureView) {
        super.k6(textureView);
        O8();
        M8(null);
    }
}
