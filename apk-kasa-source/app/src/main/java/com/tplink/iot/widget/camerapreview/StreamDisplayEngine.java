package com.tplink.iot.widget.camerapreview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.widget.camerapreview.DisplayViewState;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.live.PreviewMediaAPI;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: StreamDisplayEngine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bU\u0010VJ\u0006\u0010\u0003\u001a\u00020\u0002J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0014\u0010\u001d\u001a\u00020\u00022\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001bH\u0016J\u0012\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010!\u001a\u00020\u0002H\u0016J\b\u0010\"\u001a\u00020\u0002H\u0016J\b\u0010#\u001a\u00020\u0002H\u0016J\u0018\u0010&\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0004H\u0016J\u0010\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0017H\u0016J\u0010\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016J\b\u0010,\u001a\u00020\u0002H\u0016J\b\u0010-\u001a\u00020\u0002H\u0016J(\u00100\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0017H\u0016J\u0010\u00102\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0017H\u0016J\b\u00103\u001a\u00020\u0002H\u0016J\u0010\u00105\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0014H\u0016R\u001a\u0010:\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010?\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010\u000b0\u000b0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u00107\u001a\u0004\bG\u00109\"\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR.\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040N0M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006W"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/StreamDisplayEngine;", "Lcom/tplink/libmediaapi/common/apicallback/StreamDisplayCommonCallback;", "Lpf0/j;", "g", "", "deviceIdMD5", "Landroid/view/ViewGroup;", "viewGroup", "Landroid/content/Context;", "context", "Lze0/q;", "Lcom/tplink/iot/widget/camerapreview/n;", "m", "(Ljava/lang/String;Landroid/view/ViewGroup;Landroid/content/Context;)Lze0/q;", "j", "(Ljava/lang/String;)Lze0/q;", "showLoadingView", "hideLoadingView", ActionRequest.TYPE_URI, "onSnapshotComplete", "", "kBs", "displayNetworkSpeed", "", "fps", "framePerSecond", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "playFatalException", "Lcom/tplink/libtpappcommonmedia/bean/stream/BitStreamType;", "bitStreamType", "retryResolutions", "displayDestroy", "recordStart", "recordStop", "recordDuration", "filePath", "recordSuccess", "errorCode", "recordFailed", "", "recordTime", "recordProgress", "startHoldToTalk", "stopHoldToTalk", "", FirebaseAnalytics.Param.SUCCESS, "changeVideoBitStreamType", "timeoutSeconds", "relayPreviewTimeLimit", "onStreamFinish", "scaleRadio", "onVisionScaleChanged", "a", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "tag", "Lio/reactivex/subjects/PublishSubject;", "kotlin.jvm.PlatformType", "b", "Lio/reactivex/subjects/PublishSubject;", "playStateSubject", "Lio/reactivex/disposables/b;", "c", "Lio/reactivex/disposables/b;", "lastStateDisposable", "d", "Lcom/tplink/iot/widget/camerapreview/n;", "lastPlayState", "h", "p", "(Ljava/lang/String;)V", "f", "Z", "hideSpeedTag", "Landroidx/lifecycle/MutableLiveData;", "Lx40/f;", "Landroidx/lifecycle/MutableLiveData;", "i", "()Landroidx/lifecycle/MutableLiveData;", "setPreViewResult", "(Landroidx/lifecycle/MutableLiveData;)V", "preViewResult", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class StreamDisplayEngine implements StreamDisplayCommonCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String tag = "StreamDisplayEngine";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<DisplayViewState> playStateSubject;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b lastStateDisposable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private DisplayViewState lastPlayState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public String deviceIdMD5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean hideSpeedTag;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<x40.f<String>> preViewResult;

    public StreamDisplayEngine() {
        PublishSubject<DisplayViewState> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create<DisplayViewState>()");
        this.playStateSubject = publishSubjectX1;
        this.lastPlayState = DisplayViewState.INSTANCE.e();
        this.hideSpeedTag = !r10.d.H0().c("SPEED_ICON_VISIBLE", true);
        this.preViewResult = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void changeVideoBitStreamType(String deviceIdMD5, BitStreamType bitStreamType, boolean z11, int i11) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        kotlin.jvm.internal.j.h(bitStreamType, "bitStreamType");
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayDestroy() {
        this.playStateSubject.onNext(DisplayViewState.INSTANCE.a().B("Display destroy"));
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayNetworkSpeed(float f11) {
        if (this.hideSpeedTag) {
            return;
        }
        PublishSubject<DisplayViewState> publishSubject = this.playStateSubject;
        DisplayViewState.Companion companion = DisplayViewState.INSTANCE;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%.1f/kbs", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        publishSubject.onNext(companion.m(str));
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void framePerSecond(String deviceIdMD5, int i11) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
    }

    public final void g() {
        io.reactivex.disposables.b bVar = this.lastStateDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.lastStateDisposable = null;
    }

    public final String h() {
        String str = this.deviceIdMD5;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.j.y("deviceIdMD5");
        return null;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void hideLoadingView() {
        this.playStateSubject.onNext(DisplayViewState.INSTANCE.i().B("hideLoadingView"));
    }

    public final MutableLiveData<x40.f<String>> i() {
        return this.preViewResult;
    }

    public final ze0.q<DisplayViewState> j(final String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ze0.q qVarQ = ze0.q.h0(DisplayViewState.INSTANCE.h().B("pausePlay")).q(600L, TimeUnit.MILLISECONDS);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.widget.camerapreview.StreamDisplayEngine$pausePlay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                PreviewMediaAPI.previewScreenShot(deviceIdMD5, this.i());
                PreviewMediaAPI.removeSteamDisplayCommonCallback(deviceIdMD5, this);
            }
        };
        ze0.q qVarR0 = qVarQ.H(new df0.g() { // from class: com.tplink.iot.widget.camerapreview.c0
            @Override // df0.g
            public final void accept(Object obj) {
                StreamDisplayEngine.k(lVar, obj);
            }
        }).R0(jf0.a.c());
        final yf0.l<DisplayViewState, pf0.j> lVar2 = new yf0.l<DisplayViewState, pf0.j>() { // from class: com.tplink.iot.widget.camerapreview.StreamDisplayEngine$pausePlay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DisplayViewState displayViewState) {
                invoke2(displayViewState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DisplayViewState displayViewState) {
                PreviewMediaAPI.stopDisplay(deviceIdMD5);
            }
        };
        ze0.q<DisplayViewState> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.iot.widget.camerapreview.d0
            @Override // df0.g
            public final void accept(Object obj) {
                StreamDisplayEngine.l(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "internal fun pausePlay(d…dMD5)\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<DisplayViewState> m(String deviceIdMD5, ViewGroup viewGroup, Context context) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        kotlin.jvm.internal.j.h(viewGroup, "viewGroup");
        kotlin.jvm.internal.j.h(context, "context");
        if (this.lastStateDisposable == null) {
            PublishSubject<DisplayViewState> publishSubject = this.playStateSubject;
            final yf0.l<DisplayViewState, pf0.j> lVar = new yf0.l<DisplayViewState, pf0.j>() { // from class: com.tplink.iot.widget.camerapreview.StreamDisplayEngine$play$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(DisplayViewState displayViewState) {
                    invoke2(displayViewState);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DisplayViewState state) {
                    StreamDisplayEngine streamDisplayEngine = this.this$0;
                    kotlin.jvm.internal.j.g(state, "state");
                    streamDisplayEngine.lastPlayState = state;
                }
            };
            this.lastStateDisposable = publishSubject.M0(new df0.g() { // from class: com.tplink.iot.widget.camerapreview.f0
                @Override // df0.g
                public final void accept(Object obj) {
                    StreamDisplayEngine.n(lVar, obj);
                }
            });
        }
        PreviewMediaAPI.addSteamDisplayCommonCallback(deviceIdMD5, this);
        PreviewMediaAPI.startLiveStreamDisplay(deviceIdMD5, viewGroup, n40.a.b(deviceIdMD5));
        return this.playStateSubject;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onSnapshotComplete(String uri) {
        kotlin.jvm.internal.j.h(uri, "uri");
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onStreamFinish() {
        j(h());
    }

    public final void p(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.deviceIdMD5 = str;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void playFatalException(final Exception e11) {
        kotlin.jvm.internal.j.h(e11, "e");
        if (kotlin.jvm.internal.j.c(this.lastPlayState.t(), Boolean.TRUE)) {
            ze0.q<Long> qVarR0 = ze0.q.f1(1L, TimeUnit.SECONDS).R0(jf0.a.c());
            final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.widget.camerapreview.StreamDisplayEngine$playFatalException$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                    invoke2(l11);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Long l11) {
                    this.this$0.playStateSubject.onNext(DisplayViewState.INSTANCE.b(e11).B("playFatalException1"));
                }
            };
            qVarR0.M0(new df0.g() { // from class: com.tplink.iot.widget.camerapreview.e0
                @Override // df0.g
                public final void accept(Object obj) {
                    StreamDisplayEngine.o(lVar, obj);
                }
            });
        } else {
            this.playStateSubject.onNext(DisplayViewState.INSTANCE.b(e11).B("playFatalException2"));
        }
        j(h());
        if ((e11 instanceof MediaException) && ((MediaException) e11).getErrorCode() == -52405) {
            n40.a.e(h(), BitStreamType.MINOR_VGA);
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordSuccess(int i11, String filePath) {
        kotlin.jvm.internal.j.h(filePath, "filePath");
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void relayPreviewTimeLimit(int i11) {
        this.playStateSubject.onNext(DisplayViewState.INSTANCE.h().B("RelayPreview Timeout"));
        PreviewMediaAPI.stopDisplay(h());
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void showLoadingView() {
        if (kotlin.jvm.internal.j.c(this.lastPlayState.t(), Boolean.TRUE)) {
            return;
        }
        this.playStateSubject.onNext(DisplayViewState.INSTANCE.f().B("showLoadingView"));
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onVisionScaleChanged(float f11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordFailed(int i11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordProgress(long j11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void retryResolutions(BitStreamType bitStreamType) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStart() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStop() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void startHoldToTalk() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void stopHoldToTalk() {
    }
}
