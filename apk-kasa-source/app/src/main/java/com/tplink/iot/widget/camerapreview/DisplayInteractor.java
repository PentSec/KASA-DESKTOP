package com.tplink.iot.widget.camerapreview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.widget.camerapreview.DisplayViewState;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: DisplayInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b/\u00100J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bJ\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0006\u0010\u0016\u001a\u00020\u0015R.\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\"\u0010+\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-¨\u00061"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/DisplayInteractor;", "", "", "visible", "Lze0/q;", "Lcom/tplink/iot/widget/camerapreview/n;", "c", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "previewInfo", "m", "e", "Landroidx/lifecycle/MutableLiveData;", "Lx40/f;", "", "f", "Landroid/view/ViewGroup;", "viewGroup", "Landroid/content/Context;", "context", "i", "g", "Lpf0/j;", "d", "value", "a", "Ljava/lang/String;", "getDeviceIdMD5", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "deviceIdMD5", "Lcom/tplink/iot/widget/camerapreview/FirmwareEngine;", "b", "Lcom/tplink/iot/widget/camerapreview/FirmwareEngine;", "firmwareEngine", "Lcom/tplink/iot/widget/camerapreview/StreamDisplayEngine;", "Lcom/tplink/iot/widget/camerapreview/StreamDisplayEngine;", "streamDisplayEngine", "Lcom/tplink/iot/widget/camerapreview/n;", "getDisplayViewState", "()Lcom/tplink/iot/widget/camerapreview/n;", "l", "(Lcom/tplink/iot/widget/camerapreview/n;)V", "displayViewState", "Lio/reactivex/disposables/a;", "Lio/reactivex/disposables/a;", "compositeDisposable", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DisplayInteractor {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FirmwareEngine firmwareEngine = new FirmwareEngine();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final StreamDisplayEngine streamDisplayEngine = new StreamDisplayEngine();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private DisplayViewState displayViewState = DisplayViewState.INSTANCE.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable = new io.reactivex.disposables.a();

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayViewState h(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (DisplayViewState) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayViewState j(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (DisplayViewState) tmp0.invoke(obj);
    }

    public final ze0.q<DisplayViewState> c(boolean visible) {
        if (!visible) {
            ze0.q<DisplayViewState> qVarH0 = ze0.q.h0(DisplayViewState.INSTANCE.d().B("HideFuncBtn"));
            kotlin.jvm.internal.j.g(qVarH0, "just(DisplayViewState.Hi…().setTag(\"HideFuncBtn\"))");
            return qVarH0;
        }
        DisplayViewState.Companion companion = DisplayViewState.INSTANCE;
        ze0.q<DisplayViewState> qVarL = ze0.q.l(ze0.q.h0(companion.l().B("ShowFuncBtn")), ze0.q.h0(companion.d().B("HideFuncBtn after 5s")).q(5L, TimeUnit.SECONDS));
        kotlin.jvm.internal.j.g(qVarL, "concat(\n                …it.SECONDS)\n            )");
        return qVarL;
    }

    public final void d() {
        this.compositeDisposable.e();
        this.streamDisplayEngine.g();
    }

    public final ze0.q<DisplayViewState> e() {
        FirmwareEngine firmwareEngine = this.firmwareEngine;
        String str = this.deviceIdMD5;
        kotlin.jvm.internal.j.e(str);
        return firmwareEngine.b(str);
    }

    public final MutableLiveData<x40.f<String>> f() {
        return this.streamDisplayEngine.i();
    }

    public final ze0.q<DisplayViewState> g() {
        Boolean boolW = this.displayViewState.w();
        Boolean bool = Boolean.TRUE;
        if (!kotlin.jvm.internal.j.c(boolW, bool) && (kotlin.jvm.internal.j.c(this.displayViewState.y(), bool) || !kotlin.jvm.internal.j.c(this.displayViewState.t(), bool))) {
            if (this.displayViewState.A()) {
                ze0.q<DisplayViewState> qVarH0 = ze0.q.h0(DisplayViewState.INSTANCE.h().B("pausePlay"));
                kotlin.jvm.internal.j.g(qVarH0, "just(DisplayViewState.Pause().setTag(\"pausePlay\"))");
                return qVarH0;
            }
            ze0.q<DisplayViewState> qVarH02 = ze0.q.h0(this.displayViewState.B("pause no operation"));
            kotlin.jvm.internal.j.g(qVarH02, "just(displayViewState.se…ag(\"pause no operation\"))");
            return qVarH02;
        }
        StreamDisplayEngine streamDisplayEngine = this.streamDisplayEngine;
        String str = this.deviceIdMD5;
        kotlin.jvm.internal.j.e(str);
        ze0.q<DisplayViewState> qVarJ = streamDisplayEngine.j(str);
        final DisplayInteractor$pausePlay$1 displayInteractor$pausePlay$1 = new yf0.l<Throwable, DisplayViewState>() { // from class: com.tplink.iot.widget.camerapreview.DisplayInteractor$pausePlay$1
            @Override // yf0.l
            public final DisplayViewState invoke(Throwable it) {
                kotlin.jvm.internal.j.h(it, "it");
                return DisplayViewState.INSTANCE.b(it);
            }
        };
        ze0.q<DisplayViewState> qVarR0 = qVarJ.s0(new df0.l() { // from class: com.tplink.iot.widget.camerapreview.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return DisplayInteractor.h(displayInteractor$pausePlay$1, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "streamDisplayEngine\n    …scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.q<DisplayViewState> i(ViewGroup viewGroup, Context context) {
        kotlin.jvm.internal.j.h(viewGroup, "viewGroup");
        kotlin.jvm.internal.j.h(context, "context");
        if (kotlin.jvm.internal.j.c(this.displayViewState.w(), Boolean.TRUE)) {
            ze0.q<DisplayViewState> qVarH0 = ze0.q.h0(this.displayViewState.B("play no operation"));
            kotlin.jvm.internal.j.g(qVarH0, "just(displayViewState.setTag(\"play no operation\"))");
            return qVarH0;
        }
        StreamDisplayEngine streamDisplayEngine = this.streamDisplayEngine;
        String str = this.deviceIdMD5;
        kotlin.jvm.internal.j.e(str);
        ze0.q<DisplayViewState> qVarK0 = streamDisplayEngine.m(str, viewGroup, context).K0(DisplayViewState.INSTANCE.f().B("playPreLoading"));
        final DisplayInteractor$play$1 displayInteractor$play$1 = new yf0.l<Throwable, DisplayViewState>() { // from class: com.tplink.iot.widget.camerapreview.DisplayInteractor$play$1
            @Override // yf0.l
            public final DisplayViewState invoke(Throwable it) {
                kotlin.jvm.internal.j.h(it, "it");
                return DisplayViewState.INSTANCE.b(it);
            }
        };
        ze0.q<DisplayViewState> qVarR0 = qVarK0.s0(new df0.l() { // from class: com.tplink.iot.widget.camerapreview.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return DisplayInteractor.j(displayInteractor$play$1, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "streamDisplayEngine\n    …scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final void k(String str) {
        this.deviceIdMD5 = str;
        if (str != null) {
            this.streamDisplayEngine.p(str);
        }
    }

    public final void l(DisplayViewState displayViewState) {
        kotlin.jvm.internal.j.h(displayViewState, "<set-?>");
        this.displayViewState = displayViewState;
    }

    public final ze0.q<DisplayViewState> m(CameraPreviewInfo previewInfo) {
        kotlin.jvm.internal.j.h(previewInfo, "previewInfo");
        ze0.q<DisplayViewState> qVarH0 = ze0.q.h0(previewInfo.getOnline() ? DisplayViewState.INSTANCE.k(previewInfo.getName(), previewInfo.getInfo(), Boolean.valueOf(previewInfo.getInitialing())).B("device info") : DisplayViewState.INSTANCE.j(previewInfo.getName(), previewInfo.getInfo(), Boolean.valueOf(previewInfo.getInitialing())).B("device info"));
        kotlin.jvm.internal.j.g(qVarH0, "just(\n            if (pr…(\"device info\")\n        )");
        return qVarH0;
    }
}
