package com.tplinkra.camera.network;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;

/* JADX INFO: loaded from: classes7.dex */
public class MediaStreamResponse {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final SDKLogger f72246j = SDKLogger.v(MediaStreamResponse.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaData f72247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f72250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IOTResponseStatus f72251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f72252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Exception f72254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private StreamNetworkType f72255i;

    public MediaStreamResponse() {
        this.f72255i = StreamNetworkType.INVALID;
    }

    public String getCookie() {
        return this.f72249c;
    }

    public MediaData getData() {
        return this.f72247a;
    }

    public Exception getException() {
        return this.f72254h;
    }

    public Boolean getLocal() {
        return Boolean.valueOf(Utils.O(this.f72250d, true));
    }

    public Integer getResponseCode() {
        return this.f72252f;
    }

    public String getResponseMessage() {
        return this.f72253g;
    }

    public IOTResponseStatus getResponseStatus() {
        return this.f72251e;
    }

    public StreamNetworkType getStreamNatType() {
        return this.f72255i;
    }

    public String getStreamUrl() {
        return this.f72248b;
    }

    public void setCookie(String str) {
        this.f72249c = str;
    }

    public void setData(MediaData mediaData) {
        this.f72247a = mediaData;
    }

    public void setException(Exception exc) {
        this.f72254h = exc;
    }

    public void setLocal(Boolean bool) {
        this.f72250d = bool;
    }

    public void setResponseCode(Integer num) {
        this.f72252f = num;
    }

    public void setResponseMessage(String str) {
        this.f72253g = str;
    }

    public void setResponseStatus(IOTResponseStatus iOTResponseStatus) {
        this.f72251e = iOTResponseStatus;
    }

    public void setStreamNatType(StreamNetworkType streamNetworkType) {
        this.f72255i = streamNetworkType;
    }

    public void setStreamUrl(String str) {
        this.f72248b = str;
    }

    public MediaStreamResponse(StreamNetworkType streamNetworkType) {
        this.f72255i = streamNetworkType;
    }

    public MediaStreamResponse(IOTResponseStatus iOTResponseStatus, Exception exc, StreamNetworkType streamNetworkType) {
        this.f72251e = iOTResponseStatus;
        this.f72254h = exc;
        this.f72255i = streamNetworkType;
    }
}
