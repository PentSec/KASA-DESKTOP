package com.tplinkra.camera.network;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class MediaStream implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final SDKLogger f72232i = SDKLogger.v(MediaStream.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPStreamingClient f72233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPStreamingContext f72234b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Timer f72238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnStreamDataCallback f72239g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72235c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f72237e = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f72236d = new AtomicBoolean(false);

    public interface OnStreamDataCallback {
        void a(MediaStreamResponse mediaStreamResponse);
    }

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MediaStream.this.f72235c = false;
            MediaStream.f72232i.info("getData Timeout");
            if (MediaStream.this.f72234b.getMediaCollector() != null) {
                MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(IOTResponseStatus.ERROR, null, MediaStream.this.getNatType());
                if (StreamNetworkType.P2P == MediaStream.this.getNatType()) {
                    mediaStreamResponse.setResponseCode(503);
                }
                MediaStream.this.f72234b.getMediaCollector().f(mediaStreamResponse);
            }
        }
    }

    public MediaStream(TPStreamingClient tPStreamingClient) {
        this.f72233a = tPStreamingClient;
        this.f72234b = tPStreamingClient.getStreamingContext();
    }

    private void e() {
        Timer timer = this.f72238f;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.f72238f = timer2;
        timer2.schedule(new a(), AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
    }

    private void g() {
        Timer timer = this.f72238f;
        if (timer != null) {
            timer.cancel();
            this.f72238f = null;
        }
    }

    public boolean d() {
        return this.f72236d.get();
    }

    public void f() {
        f72232i.info("stop");
        this.f72235c = false;
    }

    public StreamNetworkType getNatType() {
        TPStreamingClient tPStreamingClient = this.f72233a;
        return tPStreamingClient instanceof TPHttpStreamingClient ? ((TPHttpStreamingClient) tPStreamingClient).f() : StreamNetworkType.INVALID;
    }

    public TPStreamingClient getStreamingClient() {
        return this.f72233a;
    }

    @Override // java.lang.Runnable
    public void run() {
        MediaStreamResponse mediaStreamResponseConnect;
        try {
            try {
                mediaStreamResponseConnect = this.f72233a.connect();
            } catch (Exception e11) {
                if (this.f72234b.getMediaCollector() != null) {
                    this.f72234b.getMediaCollector().f(new MediaStreamResponse(IOTResponseStatus.ERROR, e11, getNatType()));
                }
                f72232i.n("Streaming failed", e11);
            }
            if (mediaStreamResponseConnect.getResponseStatus() != IOTResponseStatus.SUCCESS) {
                if (this.f72234b.getMediaCollector() != null) {
                    this.f72234b.getMediaCollector().f(mediaStreamResponseConnect);
                }
                return;
            }
            SDKLogger sDKLogger = f72232i;
            sDKLogger.info("connection success!");
            if (this.f72234b.getMediaCollector() != null) {
                this.f72234b.getMediaCollector().b(mediaStreamResponseConnect);
            }
            this.f72236d.set(true);
            e();
            sDKLogger.info("isRunning: " + this.f72235c);
            while (this.f72235c) {
                MediaStreamResponse data = this.f72233a.getData();
                g();
                if (this.f72234b.getMediaCollector() != null) {
                    if (data != null && IOTResponseStatus.ERROR.equals(data.getResponseStatus())) {
                        this.f72234b.getMediaCollector().f(data);
                    } else if (data != null && data.getData() != null) {
                        if (!this.f72237e) {
                            this.f72237e = true;
                            OnStreamDataCallback onStreamDataCallback = this.f72239g;
                            if (onStreamDataCallback != null) {
                                onStreamDataCallback.a(data);
                            }
                        }
                        this.f72234b.getMediaCollector().d(data.getData());
                    }
                }
            }
        } finally {
            g();
            this.f72233a.close();
            this.f72236d.set(false);
        }
    }

    public void setCallback(OnStreamDataCallback onStreamDataCallback) {
        this.f72239g = onStreamDataCallback;
    }

    public void setStreamingClient(TPStreamingClient tPStreamingClient) {
        this.f72233a = tPStreamingClient;
    }

    public MediaStream(TPStreamingClient tPStreamingClient, OnStreamDataCallback onStreamDataCallback) {
        this.f72233a = tPStreamingClient;
        this.f72234b = tPStreamingClient.getStreamingContext();
        this.f72239g = onStreamDataCallback;
    }
}
