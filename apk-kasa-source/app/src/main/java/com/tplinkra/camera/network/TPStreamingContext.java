package com.tplinkra.camera.network;

import com.tplinkra.iot.devices.camera.impl.FrameType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;

/* JADX INFO: loaded from: classes7.dex */
public class TPStreamingContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCollector f72277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StreamType f72278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FrameType f72279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VideoResolution f72282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f72284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f72285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f72286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f72287k;

    public TPStreamingContext() {
        this.f72278b = StreamType.MIXED;
        this.f72279c = FrameType.FULL_FRAME;
        this.f72280d = "H264";
        this.f72281e = "AAC";
        this.f72282f = VideoResolution.RESOLUTION_1080P;
        this.f72284h = false;
        this.f72285i = System.currentTimeMillis();
        this.f72286j = false;
        this.f72287k = false;
    }

    public TPStreamingContext a() {
        TPStreamingContext tPStreamingContext = new TPStreamingContext();
        tPStreamingContext.f72278b = this.f72278b;
        tPStreamingContext.f72279c = this.f72279c;
        tPStreamingContext.f72280d = this.f72280d;
        tPStreamingContext.f72281e = this.f72281e;
        tPStreamingContext.f72282f = this.f72282f;
        tPStreamingContext.f72283g = this.f72283g;
        tPStreamingContext.f72284h = this.f72284h;
        tPStreamingContext.f72285i = this.f72285i;
        tPStreamingContext.f72286j = this.f72286j;
        tPStreamingContext.f72287k = this.f72287k;
        return tPStreamingContext;
    }

    public boolean b() {
        return this.f72287k;
    }

    public boolean c() {
        return this.f72286j;
    }

    public boolean d() {
        return this.f72284h;
    }

    public void e() {
        this.f72286j = false;
        this.f72287k = false;
    }

    public String getAudio() {
        return this.f72281e;
    }

    public long getCvrStartTime() {
        return this.f72285i;
    }

    public FrameType getFrameType() {
        return this.f72279c;
    }

    public MediaCollector getMediaCollector() {
        return this.f72277a;
    }

    public String getPlayerId() {
        return this.f72283g;
    }

    public VideoResolution getResolution() {
        return this.f72282f;
    }

    public StreamType getStreamType() {
        return this.f72278b;
    }

    public String getVideo() {
        return this.f72280d;
    }

    public void setAudio(String str) {
        this.f72281e = str;
    }

    public void setCvrStartTime(long j11) {
        this.f72285i = j11;
    }

    public void setDisableLocalConn(boolean z11) {
        this.f72287k = z11;
    }

    public void setDisableLocalProxy(boolean z11) {
        this.f72286j = z11;
    }

    public void setEnableHttps(boolean z11) {
        this.f72284h = z11;
    }

    public void setFrameType(FrameType frameType) {
        this.f72279c = frameType;
    }

    public void setMediaCollector(MediaCollector mediaCollector) {
        this.f72277a = mediaCollector;
    }

    public void setPlayerId(String str) {
        this.f72283g = str;
    }

    public void setResolution(VideoResolution videoResolution) {
        this.f72282f = videoResolution;
    }

    public void setStreamType(StreamType streamType) {
        this.f72278b = streamType;
    }

    public void setVideo(String str) {
        this.f72280d = str;
    }

    public TPStreamingContext(String str) {
        this.f72278b = StreamType.MIXED;
        this.f72279c = FrameType.FULL_FRAME;
        this.f72280d = "H264";
        this.f72281e = "AAC";
        this.f72282f = VideoResolution.RESOLUTION_1080P;
        this.f72284h = false;
        this.f72285i = System.currentTimeMillis();
        this.f72286j = false;
        this.f72287k = false;
        this.f72281e = str;
    }
}
