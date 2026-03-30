package com.tplink.hellotp.features.device.detail.camera.cvr;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.TextureView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.work.WorkRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.ResetPlaybackConnectionRequest;
import com.tplinkra.iot.devices.camera.impl.SendHeartbeatRequest;
import com.tplinkra.iot.devices.camera.impl.SetPausePlaybackRequest;
import com.tplinkra.iot.devices.camera.impl.SetStartPlaybackRequest;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import xb.CVREvent;
import za.g;

/* JADX INFO: compiled from: CVRStreamPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001KBC\b\u0016\u0012\b\u0010?\u001a\u0004\u0018\u00010>\u0012\b\u0010A\u001a\u0004\u0018\u00010@\u0012\b\u0010C\u001a\u0004\u0018\u00010B\u0012\u0006\u0010E\u001a\u00020D\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u0012\b\u00109\u001a\u0004\u0018\u000106¢\u0006\u0004\bH\u0010IJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u0011H\u0014J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\u000bH\u0016J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0014J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010#\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010$\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010&\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010(\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010)\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010*\u001a\u00020\u000bH\u0002J\b\u0010+\u001a\u00020\u000bH\u0002J\u0018\u0010,\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u0018\u0010.\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020-H\u0002R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0004\u0018\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006L"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter;", "Lza/a;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/e;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/d;", "Lki/e;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroid/view/TextureView;", "textureView", "", "startTimestamp", "Lpf0/j;", "v8", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRPlaybackControl;", "playbackControl", "o5", "h3", "", "T1", "g3", "e1", "U6", "k6", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "H8", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "hasDecodingStarted", "J8", "timestamp", "K4", "k0", "K8", "i9", "V8", "h9", "o9", "w9", "q9", "s9", "v9", "x9", "l9", "m9", "Ls8/e;", "n9", "", "x", "Ljava/lang/String;", "usersId", "y", "Ljava/lang/Long;", "currentPlayTime", "Ls8/a;", "z", "Ls8/a;", "cameraCVRInteractor", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/lang/Object;", "sync", "Lcom/tplinkra/iot/UserContext;", "userContext", "Landroid/os/Handler;", "handler", "Landroid/content/Context;", "context", "Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "streamMode", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "<init>", "(Lcom/tplinkra/iot/UserContext;Landroid/os/Handler;Landroid/content/Context;Lcom/tplinkra/iot/devices/camera/impl/StreamType;Landroidx/lifecycle/Lifecycle;Ls8/a;)V", "B", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRStreamPresenter extends za.a<com.tplink.hellotp.features.device.detail.camera.cvr.e> implements com.tplink.hellotp.features.device.detail.camera.cvr.d, ki.e {
    private static long H;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Object sync;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String usersId;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Long currentPlayTime;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final s8.a cameraCVRInteractor;

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12883a;

        static {
            int[] iArr = new int[CVRPlaybackControl.values().length];
            try {
                iArr[CVRPlaybackControl.RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CVRPlaybackControl.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12883a = iArr;
        }
    }

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter$d", "Lmo/a;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends mo.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CVRStreamPresenter f12886d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f12887e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, CVRStreamPresenter cVRStreamPresenter, long j11) {
            super(bVar);
            this.f12886d = cVRStreamPresenter;
            this.f12887e = j11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.cvr.e eVar;
            super.d(iOTResponse);
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            s8.e eVar2 = data instanceof s8.e ? (s8.e) data : null;
            if (eVar2 != null) {
                CVRStreamPresenter cVRStreamPresenter = this.f12886d;
                if (cVRStreamPresenter.n9(this.f12887e, eVar2) || (eVar = (com.tplink.hellotp.features.device.detail.camera.cvr.e) cVRStreamPresenter.B8()) == null) {
                    return;
                }
                eVar.yf();
            }
        }
    }

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter$e", "Lza/g$a;", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "Lpf0/j;", "c", "", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements g.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TPStreamingContext f12889b;

        e(TPStreamingContext tPStreamingContext) {
            this.f12889b = tPStreamingContext;
        }

        @Override // za.g.a
        public boolean a() {
            boolean zF8 = CVRStreamPresenter.this.F8();
            if (!zF8) {
                CVRStreamPresenter.this.G8();
                if (((za.a) CVRStreamPresenter.this).f93712g != null) {
                    bb.j.d().b(((za.a) CVRStreamPresenter.this).f93712g.getDeviceId());
                }
            }
            return zF8;
        }

        @Override // za.g.a
        public void b() {
            CVRStreamPresenter.this.G8();
            if (((za.a) CVRStreamPresenter.this).f93712g != null) {
                bb.j.d().b(((za.a) CVRStreamPresenter.this).f93712g.getDeviceId());
            }
        }

        @Override // za.g.a
        public void c(MediaStreamResponse response) {
            Integer responseCode;
            kotlin.jvm.internal.j.h(response, "response");
            ((za.a) CVRStreamPresenter.this).f93709d.B(((za.a) CVRStreamPresenter.this).f93711f.getTpStreamingContext(), ((za.a) CVRStreamPresenter.this).f93711f.getIotContext());
            this.f12889b.e();
            boolean z11 = (response.getResponseCode() == null || (responseCode = response.getResponseCode()) == null || 503 != responseCode.intValue()) ? false : true;
            if (z11 && StreamNetworkType.PROXY_LOCAL == response.getStreamNatType()) {
                this.f12889b.setDisableLocalProxy(true);
                ((za.a) CVRStreamPresenter.this).f93709d.A(this.f12889b, ((za.a) CVRStreamPresenter.this).f93711f.getIotContext());
            } else {
                if (z11) {
                    this.f12889b.setDisableLocalConn(true);
                }
                CVRStreamPresenter cVRStreamPresenter = CVRStreamPresenter.this;
                ((za.a) CVRStreamPresenter.this).f93709d.A(this.f12889b, cVRStreamPresenter.D8(((za.a) cVRStreamPresenter).f93711f.getIotContext()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CVRStreamPresenter(UserContext userContext, Handler handler, Context context, StreamType streamMode, Lifecycle lifecycle, s8.a aVar) {
        super(userContext, handler, context, streamMode, lifecycle);
        kotlin.jvm.internal.j.h(streamMode, "streamMode");
        this.sync = new Object();
        this.cameraCVRInteractor = aVar;
    }

    private final void V8(DeviceContext deviceContext, TextureView textureView, long j11) {
        this.f93712g = deviceContext;
        IOTContextImpl iOTContextImpl = new IOTContextImpl(this.f93707b, deviceContext);
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        TPStreamingContext tPStreamingContext = cameraDeviceState != null ? new TPStreamingContext(ho.a.f77480a.b(cameraDeviceState)) : new TPStreamingContext();
        ki.d dVar = new ki.d(this);
        ji.q qVar = this.f93718r;
        zd0.a appConfig = this.f93713i;
        kotlin.jvm.internal.j.g(appConfig, "appConfig");
        ki.c cVar = new ki.c(tPStreamingContext, iOTContextImpl, textureView, qVar, appConfig, this.f93715o, dVar);
        this.f93711f = cVar;
        cVar.u(this.f93720v);
        M8(this.f93711f);
        tPStreamingContext.setResolution(null);
        tPStreamingContext.setCvrStartTime(j11);
        tPStreamingContext.setPlayerId(this.f93713i.X());
        tPStreamingContext.setEnableHttps(td0.b.l0(deviceContext));
        tPStreamingContext.setStreamType(this.f93715o);
        tPStreamingContext.setMediaCollector(this.f93711f);
        tPStreamingContext.e();
        this.f93709d.A(tPStreamingContext, iOTContextImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pf0.j f9(ki.c cVar, CVRPlaybackControl playbackControl) {
        kotlin.jvm.internal.j.h(playbackControl, "$playbackControl");
        if (cVar != null) {
            int i11 = b.f12883a[playbackControl.ordinal()];
            if (i11 == 1) {
                cVar.J(false);
            } else if (i11 == 2) {
                cVar.J(true);
            }
        }
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void h9(DeviceContext deviceContext, long j11) {
        SetStartPlaybackRequest setStartPlaybackRequest = new SetStartPlaybackRequest();
        setStartPlaybackRequest.setStartTime(Long.valueOf(j11));
        setStartPlaybackRequest.setUserId(this.usersId);
        setStartPlaybackRequest.setAppId(this.f93713i.X());
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setStartPlaybackRequest).userContext(this.f93707b).deviceContext(deviceContext).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new c(j11));
        }
    }

    private final void i9(final CVRPlaybackControl cVRPlaybackControl, final long j11) {
        ji.a aVar = this.f93711f;
        final ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        p000do.b bVarC = p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CVRStreamPresenter.j9(cVar, j11);
            }
        });
        final yf0.l<pf0.j, pf0.j> lVar = new yf0.l<pf0.j, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.CVRStreamPresenter$changeCVRPlaybackControl$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(pf0.j jVar) {
                invoke2(jVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(pf0.j jVar) {
                e eVar = (e) this.this$0.B8();
                if (eVar != null) {
                    eVar.Qd(cVRPlaybackControl);
                }
            }
        };
        bVarC.f(new p000do.f() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.m
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                CVRStreamPresenter.k9(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pf0.j j9(ki.c cVar, long j11) {
        if (cVar != null) {
            cVar.I(j11);
        }
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void l9() {
        Lifecycle.State currentState;
        synchronized (this.sync) {
            if (H == 0) {
                H = System.currentTimeMillis();
            }
            if (H <= 0 || System.currentTimeMillis() - H >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                H = System.currentTimeMillis();
                pf0.j jVar = pf0.j.f86523a;
                if (!this.f93714k || TextUtils.isEmpty(this.usersId)) {
                    return;
                }
                Lifecycle lifecycle = this.f93717q;
                boolean z11 = false;
                if (lifecycle != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                    z11 = true;
                }
                if (z11) {
                    x9();
                }
            }
        }
    }

    private final void m9(DeviceContext deviceContext, long j11) {
        p000do.b<IOTResponse<s8.e>> bVarT;
        long j12 = 1000;
        s8.d dVar = new s8.d(j11 - j12, j12 + j11);
        com.tplink.hellotp.util.b bVarF = com.tplink.hellotp.util.b.a().g(deviceContext).f();
        s8.a aVar = this.cameraCVRInteractor;
        if (aVar == null || (bVarT = aVar.t(deviceContext, dVar)) == null) {
            return;
        }
        bVarT.c(new d(bVarF, this, j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n9(long timestamp, s8.e response) {
        for (CVREvent cVREvent : response.getCameraCVRInformation().a()) {
            if (timestamp >= cVREvent.getStartTime() && timestamp <= cVREvent.getEndTime()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o9(final long j11) {
        p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CVRStreamPresenter.p9(this.f13016a, j11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pf0.j p9(CVRStreamPresenter this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ji.a aVar = this$0.f93711f;
        ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        if (cVar != null) {
            cVar.C();
            cVar.R();
            if (cVar.getIsPausing().get()) {
                this$0.i9(CVRPlaybackControl.RESUME, j11);
            }
        }
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q9(final long j11) {
        p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CVRStreamPresenter.r9(this.f13020a, j11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pf0.j r9(CVRStreamPresenter this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ji.a aVar = this$0.f93711f;
        ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        if (cVar != null && cVar.getIsPausing().get()) {
            this$0.i9(CVRPlaybackControl.RESUME, j11);
        }
        return pf0.j.f86523a;
    }

    private final void s9(DeviceContext deviceContext) {
        if (TextUtils.isEmpty(this.usersId)) {
            return;
        }
        SetPausePlaybackRequest setPausePlaybackRequest = new SetPausePlaybackRequest();
        setPausePlaybackRequest.setUserId(this.usersId);
        setPausePlaybackRequest.setAppId(this.f93713i.X());
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setPausePlaybackRequest).userContext(this.f93707b).deviceContext(deviceContext).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean t9(ki.c cVar, CVRStreamPresenter this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return cVar != null ? Boolean.valueOf(cVar.getIsPausing().get()) : Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void v9(DeviceContext deviceContext) {
        if (deviceContext != null) {
            ResetPlaybackConnectionRequest resetPlaybackConnectionRequest = new ResetPlaybackConnectionRequest();
            resetPlaybackConnectionRequest.setAppId(this.f93713i.X());
            resetPlaybackConnectionRequest.setResetType(ResetPlaybackConnectionRequest.ResetType.CVR);
            IOTRequest iOTRequestBuild = IOTRequest.builder().request(resetPlaybackConnectionRequest).userContext(this.f93707b).deviceContext(deviceContext).build();
            SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
            if (smartDeviceM != null) {
                smartDeviceM.invoke(iOTRequestBuild, new g());
            }
        }
    }

    private final void w9(DeviceContext deviceContext, long j11) {
        SetStartPlaybackRequest setStartPlaybackRequest = new SetStartPlaybackRequest();
        setStartPlaybackRequest.setStartTime(Long.valueOf(j11));
        setStartPlaybackRequest.setUserId(this.usersId);
        setStartPlaybackRequest.setAppId(this.f93713i.X());
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setStartPlaybackRequest).userContext(this.f93707b).deviceContext(deviceContext).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new h(j11));
        }
    }

    private final void x9() {
        SendHeartbeatRequest sendHeartbeatRequest = new SendHeartbeatRequest();
        sendHeartbeatRequest.setAppId(this.f93713i.X());
        sendHeartbeatRequest.setUserId(this.usersId);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(sendHeartbeatRequest).userContext(this.f93707b).deviceContext(this.f93712g).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, this.f93712g);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new i());
        }
    }

    @Override // za.a
    protected void H8(MediaStreamResponse mediaStreamResponse) {
        super.H8(mediaStreamResponse);
    }

    @Override // za.a
    protected void J8(MediaData mediaData, boolean z11) {
        super.J8(mediaData, z11);
        String usersId = mediaData != null ? mediaData.getUsersId() : null;
        if (usersId != null) {
            this.usersId = usersId;
        }
        Long currentFrameTimeMs = mediaData != null ? mediaData.getCurrentFrameTimeMs() : null;
        if (currentFrameTimeMs != null) {
            this.currentPlayTime = Long.valueOf(currentFrameTimeMs.longValue());
        }
        l9();
    }

    @Override // ki.e
    public void K4(long j11) {
        DeviceContext deviceContext = this.f93712g;
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        w9(deviceContext, j11);
    }

    @Override // za.a
    protected void K8(MediaStreamResponse response) {
        kotlin.jvm.internal.j.h(response, "response");
        TPStreamingContext tpStreamingContext = this.f93711f.getTpStreamingContext();
        Long l11 = this.currentPlayTime;
        if (l11 != null) {
            tpStreamingContext.setCvrStartTime(l11.longValue());
        }
        if (this.f93716p == null) {
            this.f93716p = new za.g(new e(tpStreamingContext));
        }
        this.f93716p.b(response);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.d
    public boolean T1() {
        ji.a aVar = this.f93711f;
        ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        if ((cVar != null ? cVar.getIsPausing() : null) == null) {
            return false;
        }
        return cVar.getIsPausing().get();
    }

    @Override // za.a, za.e
    public boolean U6() {
        ji.a aVar = this.f93711f;
        ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        if (cVar != null) {
            return kotlin.jvm.internal.j.c(cVar.G(), Boolean.TRUE);
        }
        return false;
    }

    @Override // za.a, za.e
    public void e1() {
        super.e1();
        ji.a aVar = this.f93711f;
        ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        if (cVar != null) {
            cVar.Q();
        }
    }

    @Override // za.a, za.e
    public boolean g3() {
        super.g3();
        ji.a aVar = this.f93711f;
        ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        return cVar != null && cVar.O();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.d
    public void h3() {
        ji.a aVar = this.f93711f;
        final ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        p000do.b bVarC = p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CVRStreamPresenter.t9(cVar, this);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.CVRStreamPresenter$queryPlaybackControlState$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean isPausing) {
                kotlin.jvm.internal.j.g(isPausing, "isPausing");
                CVRPlaybackControl cVRPlaybackControl = isPausing.booleanValue() ? CVRPlaybackControl.PAUSE : CVRPlaybackControl.RESUME;
                e eVar = (e) this.this$0.B8();
                if (eVar != null) {
                    eVar.y9(cVRPlaybackControl);
                }
            }
        };
        bVarC.f(new p000do.f() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.g
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                CVRStreamPresenter.u9(lVar, obj);
            }
        });
    }

    @Override // ki.e
    public void k0() {
        DeviceContext deviceContext = this.f93712g;
        if (deviceContext != null) {
            s9(deviceContext);
        }
    }

    @Override // za.a, za.e
    public void k6(TextureView textureView) {
        IOTContext iotContext;
        DeviceContext deviceContext;
        super.k6(textureView);
        this.f93714k = false;
        ji.a aVar = this.f93711f;
        if (aVar != null && (iotContext = aVar.getIotContext()) != null && (deviceContext = iotContext.getDeviceContext()) != null) {
            v9(deviceContext);
        }
        ji.a aVar2 = this.f93711f;
        TPStreamingContext tpStreamingContext = aVar2 != null ? aVar2.getTpStreamingContext() : null;
        if (tpStreamingContext != null) {
            tpStreamingContext.setMediaCollector(null);
        }
        ji.a aVar3 = this.f93711f;
        ki.c cVar = aVar3 instanceof ki.c ? (ki.c) aVar3 : null;
        if (cVar != null) {
            cVar.D();
        }
        M8(null);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.d
    public void o5(final CVRPlaybackControl playbackControl) {
        kotlin.jvm.internal.j.h(playbackControl, "playbackControl");
        ji.a aVar = this.f93711f;
        final ki.c cVar = aVar instanceof ki.c ? (ki.c) aVar : null;
        p000do.b bVarC = p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CVRStreamPresenter.f9(cVar, playbackControl);
            }
        });
        final yf0.l<pf0.j, pf0.j> lVar = new yf0.l<pf0.j, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.CVRStreamPresenter$applyPlaybackControl$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(pf0.j jVar) {
                invoke2(jVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(pf0.j jVar) {
                e eVar = (e) this.this$0.B8();
                if (eVar != null) {
                    eVar.Qd(playbackControl);
                }
            }
        };
        bVarC.f(new p000do.f() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.i
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                CVRStreamPresenter.g9(lVar, obj);
            }
        });
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.d
    public void v8(DeviceContext deviceContext, TextureView textureView, long j11) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(textureView, "textureView");
        this.f93712g = deviceContext;
        this.currentPlayTime = Long.valueOf(j11);
        if (!TextUtils.isEmpty(this.usersId) && this.f93714k) {
            o5(CVRPlaybackControl.PAUSE);
            h9(deviceContext, j11);
            e1();
        } else if (!this.f93714k) {
            V8(deviceContext, textureView, j11);
            this.f93714k = true;
            H = 0L;
        }
        m9(deviceContext, j11);
    }

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f12885d;

        c(long j11) {
            this.f12885d = j11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            CVRStreamPresenter.this.o9(this.f12885d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
        }
    }

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter$f", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends AndroidResponseHandler {
        f() {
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

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter$g", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends AndroidResponseHandler {
        g() {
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

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter$h", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class h extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f12891d;

        h(long j11) {
            this.f12891d = j11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            CVRStreamPresenter.this.q9(this.f12891d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
        }
    }

    /* JADX INFO: compiled from: CVRStreamPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamPresenter$i", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class i extends AndroidResponseHandler {
        i() {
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
