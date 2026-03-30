package com.tplinkra.camera.network;

import com.tplinkra.camera.impl.PrepareStreamRequest;
import com.tplinkra.camera.impl.PrepareStreamResponse;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.light.AbstractLight;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.network.transport.URLConnectionProvider;
import com.tplinkra.network.transport.http.HTTPURLConnectionProvider;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TPCloudStreamingClient extends TPHttpStreamingClient {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final SDKLogger f72256o = SDKLogger.v(TPCloudStreamingClient.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f72258l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f72259m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f72260n;

    public TPCloudStreamingClient(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
    }

    private boolean i(IOTResponse iOTResponse) {
        return iOTResponse == null || iOTResponse.getErrorCode() == null || iOTResponse.getErrorCode().intValue() != -40913;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse connect() {
        f72256o.info(AbstractLight.connect);
        IOTResponse iOTResponseL = null;
        while (this.f72259m < 3 && (TextUtils.a(k()) || TextUtils.a(j()))) {
            try {
                f72256o.info("setPrepareRelayRetry: " + this.f72259m);
                this.f72259m = this.f72259m + 1;
                iOTResponseL = l();
                if (!i(iOTResponseL)) {
                    MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(IOTResponseStatus.FAILED, null, f());
                    mediaStreamResponse.setResponseCode(iOTResponseL.getErrorCode());
                    mediaStreamResponse.setResponseMessage(iOTResponseL.getMsg());
                    return mediaStreamResponse;
                }
                continue;
            } catch (Exception e11) {
                f72256o.n(e11.getMessage(), e11);
            }
        }
        if (TextUtils.a(k()) || TextUtils.a(j())) {
            MediaStreamResponse mediaStreamResponse2 = new MediaStreamResponse(IOTResponseStatus.FAILED, new GeneralException("Unable to retrive url/cookie"), f());
            if (iOTResponseL != null) {
                mediaStreamResponse2.setResponseCode(iOTResponseL.getErrorCode());
                mediaStreamResponse2.setResponseMessage(iOTResponseL.getMsg());
            }
            return mediaStreamResponse2;
        }
        MediaStreamResponse mediaStreamResponse3 = new MediaStreamResponse(IOTResponseStatus.FAILED, new GeneralException("Unable to connect"), f());
        while (this.f72260n < 10 && (mediaStreamResponse3 == null || mediaStreamResponse3.getResponseStatus() != IOTResponseStatus.SUCCESS)) {
            try {
                f72256o.info("connectRetry: " + this.f72260n);
                this.f72260n = this.f72260n + 1;
                mediaStreamResponse3 = super.connect();
                Thread.sleep(500L);
            } catch (Exception e12) {
                f72256o.n(e12.getMessage(), e12);
            }
        }
        mediaStreamResponse3.setStreamUrl(k());
        mediaStreamResponse3.setCookie(j());
        mediaStreamResponse3.setLocal(Boolean.FALSE);
        return mediaStreamResponse3;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.RELAY;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected URLConnectionProvider g() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return new HTTPURLConnectionProvider();
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        if (TextUtils.a(this.f72258l)) {
            throw new InvalidRequestException("Cookie is empty.");
        }
        map.put("Cookie", this.f72258l);
        UserContext userContext = this.f72265b.getUserContext();
        if (userContext == null || Utils.h0(userContext.getAccountToken())) {
            throw new InvalidRequestException("Unable to get user account token.");
        }
        map.put("X-token", userContext.getAccountToken());
        if (this.f72264a.getStreamType() != null && this.f72264a.getStreamType() == StreamType.SPEAKER) {
            map.put("Content-Type", "multipart/x-mixed-replace;boundary=audio-boundary--");
        }
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public String getUrl() {
        return this.f72257k;
    }

    protected String j() {
        return this.f72258l;
    }

    protected String k() {
        return this.f72257k;
    }

    protected IOTResponse l() {
        PrepareStreamRequest prepareStreamRequest = new PrepareStreamRequest();
        if (this.f72264a.getStreamType() != null) {
            prepareStreamRequest.setType(this.f72264a.getStreamType().getValue());
        }
        if (this.f72264a.getFrameType() != null) {
            prepareStreamRequest.setFrameType(this.f72264a.getFrameType().getValue());
        }
        if (this.f72264a.getResolution() != null) {
            prepareStreamRequest.setVideoResolution(this.f72264a.getResolution());
        }
        if (this.f72264a.getPlayerId() != null) {
            prepareStreamRequest.setPlayerId(this.f72264a.getPlayerId());
        }
        if (StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType()) {
            prepareStreamRequest.setStartTime(Long.valueOf(this.f72264a.getCvrStartTime() / 1000));
        }
        IOTResponse iOTResponseInvoke = ClientFactory.getCameraClient().invoke(new IOTRequest(this.f72265b, prepareStreamRequest));
        PrepareStreamResponse prepareStreamResponse = (PrepareStreamResponse) iOTResponseInvoke.getData();
        if (prepareStreamResponse != null) {
            this.f72257k = prepareStreamResponse.getStreamUrl();
            this.f72258l = prepareStreamResponse.getCookie();
        }
        return iOTResponseInvoke;
    }
}
