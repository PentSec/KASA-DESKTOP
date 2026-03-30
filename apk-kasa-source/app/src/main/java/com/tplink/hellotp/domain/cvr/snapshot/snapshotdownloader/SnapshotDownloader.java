package com.tplink.hellotp.domain.cvr.snapshot.snapshotdownloader;

import android.os.Handler;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.domain.cvr.snapshot.snapshotdownloader.SnapshotDownloader;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.camera.network.TPStreamingUtils;
import com.tplinkra.camera.network.downloadimage.TPCloudImageStreamClient;
import com.tplinkra.camera.network.downloadimage.TPLocalImageStreamClient;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.ResetPlaybackConnectionRequest;
import com.tplinkra.iot.devices.camera.impl.SetDownloadPlaybackRequest;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.exceptions.IOTIOException;
import hb.o;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import r8.SnapshotDownloadRequest;
import td0.c;
import zd0.a;

/* JADX INFO: compiled from: SnapshotDownloader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u001bB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0011\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010*¨\u0006-"}, d2 = {"Lcom/tplink/hellotp/domain/cvr/snapshot/snapshotdownloader/SnapshotDownloader;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lzd0/a;", "appConfig", "Lcom/tplinkra/camera/network/TPStreamingContext;", "e", "Lcom/tplinkra/camera/network/MediaStreamResponse;", "f", "Lpf0/j;", "m", "", "g", "j", "mediaStreamResponse", "h", "i", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStop", "Lcom/tplinkra/iot/IOTRequest;", "Lr8/a;", StreamControlType.REQUEST, "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "d", "a", "Lcom/tplinkra/camera/network/TPStreamingContext;", "streamContext", "b", "Lzd0/a;", "Lcom/tplinkra/camera/network/TPStreamingClient;", "c", "Lcom/tplinkra/camera/network/TPStreamingClient;", "snapshotMediaStreamClient", "", "Ljava/lang/String;", "userId", "Landroid/os/Handler;", "Landroid/os/Handler;", "heartbeatHandler", "Lcom/tplinkra/iot/devices/DeviceContext;", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SnapshotDownloader implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f11276i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TPStreamingContext streamContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a appConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TPStreamingClient snapshotMediaStreamClient;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String userId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Handler heartbeatHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    static {
        String simpleName = SnapshotDownloader.class.getSimpleName();
        j.g(simpleName, "SnapshotDownloader::class.java.simpleName");
        f11276i = simpleName;
    }

    public SnapshotDownloader(a appConfig) {
        j.h(appConfig, "appConfig");
        this.userId = "";
        this.heartbeatHandler = new Handler();
        this.appConfig = appConfig;
    }

    private final TPStreamingContext e(DeviceContext deviceContext, a appConfig) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        TPStreamingContext tPStreamingContext = cameraDeviceState != null ? new TPStreamingContext(ho.a.f77480a.b(cameraDeviceState)) : new TPStreamingContext();
        tPStreamingContext.setPlayerId(appConfig.X());
        tPStreamingContext.setEnableHttps(td0.b.l0(deviceContext));
        tPStreamingContext.setStreamType(StreamType.DOWNLOAD_SNAPSHOT);
        return tPStreamingContext;
    }

    private final MediaStreamResponse f(DeviceContext deviceContext) {
        MediaData data;
        this.deviceContext = deviceContext;
        this.streamContext = e(deviceContext, this.appConfig);
        IOTContextImpl iOTContextImpl = new IOTContextImpl(c.o(this.appConfig), deviceContext);
        if (g(deviceContext)) {
            this.snapshotMediaStreamClient = new TPLocalImageStreamClient(this.streamContext, iOTContextImpl);
        } else if (o.r().K(iOTContextImpl.getDeviceContext())) {
            this.snapshotMediaStreamClient = new cb.a(this.streamContext, iOTContextImpl);
        } else {
            this.snapshotMediaStreamClient = new TPCloudImageStreamClient(this.streamContext, iOTContextImpl);
        }
        TPStreamingClient tPStreamingClient = this.snapshotMediaStreamClient;
        MediaStreamResponse mediaStreamResponseConnect = tPStreamingClient != null ? tPStreamingClient.connect() : null;
        String usersId = (mediaStreamResponseConnect == null || (data = mediaStreamResponseConnect.getData()) == null) ? null : data.getUsersId();
        if (usersId == null) {
            usersId = "";
        }
        this.userId = usersId;
        if ((mediaStreamResponseConnect != null ? mediaStreamResponseConnect.getResponseStatus() : null) == IOTResponseStatus.SUCCESS) {
            j();
        }
        return mediaStreamResponseConnect;
    }

    private final boolean g(DeviceContext deviceContext) {
        return TPStreamingUtils.d(deviceContext);
    }

    private final boolean h(MediaStreamResponse mediaStreamResponse) {
        Integer errorCode;
        Exception exception = mediaStreamResponse != null ? mediaStreamResponse.getException() : null;
        IOTIOException iOTIOException = exception instanceof IOTIOException ? (IOTIOException) exception : null;
        return (iOTIOException == null || (errorCode = iOTIOException.getErrorCode()) == null || -99006 != errorCode.intValue() || TextUtils.a(this.userId)) ? false : true;
    }

    private final void i() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ResetPlaybackConnectionRequest resetPlaybackConnectionRequest = new ResetPlaybackConnectionRequest();
            resetPlaybackConnectionRequest.setAppId(this.appConfig.X());
            resetPlaybackConnectionRequest.setResetType(ResetPlaybackConnectionRequest.ResetType.DOWNLOAD_SNAPSHOT);
            IOTRequest iOTRequestBuild = IOTRequest.builder().request(resetPlaybackConnectionRequest).userContext(c.o(this.appConfig)).deviceContext(deviceContext).build();
            SmartDevice smartDeviceM = c.m(iOTRequestBuild, this.deviceContext);
            if (smartDeviceM != null) {
                smartDeviceM.invoke(iOTRequestBuild, new b());
            }
        }
    }

    private final void j() {
        if (TextUtils.a(this.userId)) {
            return;
        }
        this.heartbeatHandler.removeCallbacksAndMessages(null);
        this.heartbeatHandler.postDelayed(new Runnable() { // from class: r8.c
            @Override // java.lang.Runnable
            public final void run() {
                SnapshotDownloader.k(this.f87768a);
            }
        }, 28000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(final SnapshotDownloader this$0) {
        j.h(this$0, "this$0");
        p000do.a.c(new Callable() { // from class: r8.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SnapshotDownloader.l(this.f87770a);
            }
        });
        this$0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaStreamResponse l(SnapshotDownloader this$0) {
        j.h(this$0, "this$0");
        TPStreamingClient tPStreamingClient = this$0.snapshotMediaStreamClient;
        if (tPStreamingClient != null) {
            return tPStreamingClient.b();
        }
        return null;
    }

    private final void m() {
        this.userId = "";
        this.heartbeatHandler.removeCallbacksAndMessages(null);
        i();
        p000do.a.c(new Callable() { // from class: r8.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SnapshotDownloader.n(this.f87769a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pf0.j n(SnapshotDownloader this$0) {
        j.h(this$0, "this$0");
        TPStreamingClient tPStreamingClient = this$0.snapshotMediaStreamClient;
        if (tPStreamingClient == null) {
            return null;
        }
        tPStreamingClient.close();
        return pf0.j.f86523a;
    }

    @WorkerThread
    public final IOTResponse<r8.b> d(IOTRequest<SnapshotDownloadRequest> request) {
        j.h(request, "request");
        if (TextUtils.a(this.userId)) {
            DeviceContextImpl deviceContext = request.getIotContext().getDeviceContext();
            j.g(deviceContext, "request.iotContext.deviceContext");
            MediaStreamResponse mediaStreamResponseF = f(deviceContext);
            if (mediaStreamResponseF == null || mediaStreamResponseF.getResponseStatus() != IOTResponseStatus.SUCCESS) {
                IOTResponse iOTResponseClone = request.clone(IOTResponseStatus.FAILED, "Failed to connect to camera");
                j.g(iOTResponseClone, "request.clone(IOTRespons…ed to connect to camera\")");
                return iOTResponseClone;
            }
        }
        SetDownloadPlaybackRequest setDownloadPlaybackRequest = new SetDownloadPlaybackRequest();
        setDownloadPlaybackRequest.setAppId(this.appConfig.X());
        setDownloadPlaybackRequest.setUserId(this.userId);
        setDownloadPlaybackRequest.setStartTime(Long.valueOf(((SnapshotDownloadRequest) request.getData()).getTimestamp()));
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setDownloadPlaybackRequest).userContext(c.o(this.appConfig)).deviceContext(request.getIotContext().getDeviceContext()).build();
        SmartDevice smartDeviceR = c.r(request.getIotContext().getDeviceContext(), iOTRequestBuild);
        IOTResponse iOTResponseInvoke = smartDeviceR != null ? smartDeviceR.invoke(iOTRequestBuild) : null;
        IOTResponseStatus status = iOTResponseInvoke != null ? iOTResponseInvoke.getStatus() : null;
        IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
        if (status != iOTResponseStatus) {
            if (iOTResponseInvoke == null) {
                IOTResponse iOTResponseClone2 = request.clone(IOTResponseStatus.FAILED, "Failed to connect to camera");
                j.g(iOTResponseClone2, "{\n                val re…   response\n            }");
                return iOTResponseClone2;
            }
            if (iOTResponseInvoke.getStatus() == IOTResponseStatus.FAILED) {
                IOTResponse iOTResponseClone3 = request.clone(iOTResponseInvoke.getStatus(), iOTResponseInvoke.getMsg());
                j.g(iOTResponseClone3, "{\n                val re…   response\n            }");
                return iOTResponseClone3;
            }
            IOTResponse iOTResponseClone4 = request.clone(iOTResponseInvoke.getStatus(), iOTResponseInvoke.getException());
            j.g(iOTResponseClone4, "{\n                val re…   response\n            }");
            return iOTResponseClone4;
        }
        TPStreamingClient tPStreamingClient = this.snapshotMediaStreamClient;
        MediaStreamResponse data = tPStreamingClient != null ? tPStreamingClient.getData() : null;
        if (data == null) {
            IOTResponse iOTResponseClone5 = request.clone(IOTResponseStatus.FAILED, "Failed to download image");
            j.g(iOTResponseClone5, "request.clone(IOTRespons…ailed to download image\")");
            return iOTResponseClone5;
        }
        if (h(data)) {
            this.userId = "";
            TPStreamingClient tPStreamingClient2 = this.snapshotMediaStreamClient;
            if (tPStreamingClient2 != null) {
                tPStreamingClient2.close();
            }
            DeviceContextImpl deviceContext2 = request.getIotContext().getDeviceContext();
            j.g(deviceContext2, "request.iotContext.deviceContext");
            f(deviceContext2);
        }
        r8.b bVar = new r8.b();
        bVar.c(data.getData().getRawData());
        bVar.d(Long.valueOf(((SnapshotDownloadRequest) request.getData()).getTimestamp()));
        bVar.setDeviceId(request.getIotContext().getDeviceContext().getDeviceId());
        IOTResponse<r8.b> iOTResponseClone6 = iOTRequestBuild.clone(iOTResponseStatus, bVar);
        j.g(iOTResponseClone6, "iotRequest.clone(IOTResp…Status.SUCCESS, response)");
        return iOTResponseClone6;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        j.h(owner, "owner");
        m();
    }

    /* JADX INFO: compiled from: SnapshotDownloader.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/domain/cvr/snapshot/snapshotdownloader/SnapshotDownloader$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
        }
    }
}
