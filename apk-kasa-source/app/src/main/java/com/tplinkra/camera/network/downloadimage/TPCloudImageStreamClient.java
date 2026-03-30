package com.tplinkra.camera.network.downloadimage;

import com.tplinkra.camera.impl.PrepareStreamRequest;
import com.tplinkra.camera.impl.PrepareStreamResponse;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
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
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iotclient.ClientFactory;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TPCloudImageStreamClient extends AbstractImageStreamClient {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final SDKLogger f72291r = SDKLogger.v(TPCloudImageStreamClient.class);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f72292n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f72293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f72294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f72295q;

    public TPCloudImageStreamClient(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
    }

    @Override // com.tplinkra.camera.network.downloadimage.AbstractImageStreamClient, com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse connect() {
        IOTResponse iOTResponseK = null;
        while (this.f72294p < 3 && (TextUtils.a(j()) || TextUtils.a(i()))) {
            try {
                f72291r.info("setPrepareRelayRetry: " + this.f72294p);
                this.f72294p = this.f72294p + 1;
                iOTResponseK = k();
            } catch (Exception e11) {
                f72291r.n(e11.getMessage(), e11);
            }
        }
        if (TextUtils.a(j()) || TextUtils.a(i())) {
            MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(IOTResponseStatus.FAILED, new GeneralException("Unable to retrive url/cookie"), f());
            if (iOTResponseK != null) {
                mediaStreamResponse.setResponseCode(iOTResponseK.getErrorCode());
                mediaStreamResponse.setResponseMessage(iOTResponseK.getMsg());
            }
            return mediaStreamResponse;
        }
        MediaStreamResponse mediaStreamResponse2 = new MediaStreamResponse(IOTResponseStatus.FAILED, new GeneralException("Unable to connect"), f());
        while (this.f72295q < 10 && (mediaStreamResponse2 == null || mediaStreamResponse2.getResponseStatus() != IOTResponseStatus.SUCCESS)) {
            try {
                f72291r.info("connectRetry: " + this.f72295q);
                this.f72295q = this.f72295q + 1;
                mediaStreamResponse2 = super.connect();
                Thread.sleep(500L);
            } catch (Exception e12) {
                f72291r.n(e12.getMessage(), e12);
            }
        }
        mediaStreamResponse2.setStreamUrl(j());
        mediaStreamResponse2.setCookie(i());
        mediaStreamResponse2.setLocal(Boolean.FALSE);
        return mediaStreamResponse2;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.RELAY;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        if (TextUtils.a(this.f72293o)) {
            throw new InvalidRequestException("Cookie is empty.");
        }
        map.put("Cookie", this.f72293o);
        UserContext userContext = this.f72265b.getUserContext();
        if (userContext == null || Utils.h0(userContext.getAccountToken())) {
            throw new InvalidRequestException("Unable to get user account token.");
        }
        map.put("X-token", userContext.getAccountToken());
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected String getUrl() {
        return this.f72292n;
    }

    protected String i() {
        return this.f72293o;
    }

    protected String j() {
        return this.f72292n;
    }

    protected IOTResponse k() {
        PrepareStreamRequest prepareStreamRequest = new PrepareStreamRequest();
        if (this.f72264a.getStreamType() != null) {
            prepareStreamRequest.setType(StreamType.DOWNLOAD_SNAPSHOT.getValue());
        }
        if (this.f72264a.getPlayerId() != null) {
            prepareStreamRequest.setPlayerId(this.f72264a.getPlayerId());
        }
        IOTResponse iOTResponseInvoke = ClientFactory.getCameraClient().invoke(new IOTRequest(this.f72265b, prepareStreamRequest));
        PrepareStreamResponse prepareStreamResponse = (PrepareStreamResponse) iOTResponseInvoke.getData();
        if (prepareStreamResponse != null) {
            this.f72292n = prepareStreamResponse.getStreamUrl();
            this.f72293o = prepareStreamResponse.getCookie();
        }
        return iOTResponseInvoke;
    }
}
