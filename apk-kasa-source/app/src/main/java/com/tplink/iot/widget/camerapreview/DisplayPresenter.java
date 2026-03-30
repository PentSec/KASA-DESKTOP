package com.tplink.iot.widget.camerapreview;

import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import kotlin.Metadata;
import t4.c;

/* JADX INFO: compiled from: DisplayPresenter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\bH\u0014J\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bJ\b\u0010\u000f\u001a\u00020\bH\u0016R.\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/DisplayPresenter;", "Lt4/c;", "Lcom/tplink/iot/widget/camerapreview/m;", "Lcom/tplink/iot/widget/camerapreview/n;", "currentState", "changes", "J", "view", "Lpf0/j;", "x", "e", "Landroidx/lifecycle/MutableLiveData;", "Lx40/f;", "", "H", "destroy", "value", "i", "Ljava/lang/String;", "getDeviceIdMD5", "()Ljava/lang/String;", "I", "(Ljava/lang/String;)V", "deviceIdMD5", "Lcom/tplink/iot/widget/camerapreview/DisplayInteractor;", "j", "Lcom/tplink/iot/widget/camerapreview/DisplayInteractor;", "displayInteractor", "k", "Lcom/tplink/iot/widget/camerapreview/m;", "attachedView", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DisplayPresenter extends t4.c<m, DisplayViewState> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final DisplayInteractor displayInteractor = new DisplayInteractor();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private m attachedView;

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.q A(m it) {
        kotlin.jvm.internal.j.h(it, "it");
        return it.x5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.q C(m it) {
        kotlin.jvm.internal.j.h(it, "it");
        return it.Ac();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.q E(m it) {
        kotlin.jvm.internal.j.h(it, "it");
        return it.getFirmwareIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayViewState G(yf0.p tmp0, DisplayViewState displayViewState, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (DisplayViewState) tmp0.mo6invoke(displayViewState, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DisplayViewState J(DisplayViewState currentState, DisplayViewState changes) {
        Boolean boolY = changes.y();
        Boolean bool = Boolean.FALSE;
        if (!kotlin.jvm.internal.j.c(boolY, bool) || !kotlin.jvm.internal.j.c(changes.u(), bool) || changes.v() != null) {
            return changes.z(currentState);
        }
        Boolean boolY2 = currentState.y();
        Boolean bool2 = Boolean.TRUE;
        return (kotlin.jvm.internal.j.c(boolY2, bool2) || kotlin.jvm.internal.j.c(currentState.u(), bool2)) ? changes.z(currentState) : currentState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.q y(m it) {
        kotlin.jvm.internal.j.h(it, "it");
        return it.vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public final MutableLiveData<x40.f<String>> H() {
        return this.displayInteractor.f();
    }

    public final void I(String str) {
        this.deviceIdMD5 = str;
        this.displayInteractor.k(str);
    }

    @Override // t4.c, u4.a
    public void destroy() {
        super.destroy();
        this.displayInteractor.d();
    }

    @Override // t4.c
    protected void e() {
        ze0.q<I> qVarG = g(new c.InterfaceC0733c() { // from class: com.tplink.iot.widget.camerapreview.c
            @Override // t4.c.InterfaceC0733c
            public final ze0.q a(u4.b bVar) {
                return DisplayPresenter.y((m) bVar);
            }
        });
        final yf0.l<Boolean, ze0.t<? extends DisplayViewState>> lVar = new yf0.l<Boolean, ze0.t<? extends DisplayViewState>>() { // from class: com.tplink.iot.widget.camerapreview.DisplayPresenter$bindIntents$play$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends DisplayViewState> invoke(Boolean isPlay) {
                kotlin.jvm.internal.j.h(isPlay, "isPlay");
                DisplayInteractor displayInteractor = this.this$0.displayInteractor;
                DisplayPresenter displayPresenter = this.this$0;
                if (!isPlay.booleanValue()) {
                    return displayInteractor.g();
                }
                m mVar = displayPresenter.attachedView;
                kotlin.jvm.internal.j.e(mVar);
                ViewGroup parentView = mVar.getParentView();
                m mVar2 = displayPresenter.attachedView;
                kotlin.jvm.internal.j.e(mVar2);
                return displayInteractor.i(parentView, mVar2.getContextForView());
            }
        };
        ze0.q qVarO0 = qVarG.U0(new df0.l() { // from class: com.tplink.iot.widget.camerapreview.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return DisplayPresenter.z(lVar, obj);
            }
        }).o0(bf0.a.a());
        ze0.q<I> qVarG2 = g(new c.InterfaceC0733c() { // from class: com.tplink.iot.widget.camerapreview.e
            @Override // t4.c.InterfaceC0733c
            public final ze0.q a(u4.b bVar) {
                return DisplayPresenter.A((m) bVar);
            }
        });
        final yf0.l<Boolean, ze0.t<? extends DisplayViewState>> lVar2 = new yf0.l<Boolean, ze0.t<? extends DisplayViewState>>() { // from class: com.tplink.iot.widget.camerapreview.DisplayPresenter$bindIntents$funcBtnVisibility$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends DisplayViewState> invoke(Boolean visible) {
                kotlin.jvm.internal.j.h(visible, "visible");
                return this.this$0.displayInteractor.c(visible.booleanValue());
            }
        };
        ze0.q qVarO02 = qVarG2.U0(new df0.l() { // from class: com.tplink.iot.widget.camerapreview.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return DisplayPresenter.B(lVar2, obj);
            }
        }).o0(bf0.a.a());
        ze0.q<I> qVarG3 = g(new c.InterfaceC0733c() { // from class: com.tplink.iot.widget.camerapreview.g
            @Override // t4.c.InterfaceC0733c
            public final ze0.q a(u4.b bVar) {
                return DisplayPresenter.C((m) bVar);
            }
        });
        final yf0.l<CameraPreviewInfo, ze0.t<? extends DisplayViewState>> lVar3 = new yf0.l<CameraPreviewInfo, ze0.t<? extends DisplayViewState>>() { // from class: com.tplink.iot.widget.camerapreview.DisplayPresenter$bindIntents$cameraPreviewInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends DisplayViewState> invoke(CameraPreviewInfo previewInfo) {
                kotlin.jvm.internal.j.h(previewInfo, "previewInfo");
                return this.this$0.displayInteractor.m(previewInfo);
            }
        };
        ze0.q qVarO03 = qVarG3.U0(new df0.l() { // from class: com.tplink.iot.widget.camerapreview.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return DisplayPresenter.D(lVar3, obj);
            }
        }).o0(bf0.a.a());
        ze0.q<I> qVarG4 = g(new c.InterfaceC0733c() { // from class: com.tplink.iot.widget.camerapreview.i
            @Override // t4.c.InterfaceC0733c
            public final ze0.q a(u4.b bVar) {
                return DisplayPresenter.E((m) bVar);
            }
        });
        final yf0.l<Boolean, ze0.t<? extends DisplayViewState>> lVar4 = new yf0.l<Boolean, ze0.t<? extends DisplayViewState>>() { // from class: com.tplink.iot.widget.camerapreview.DisplayPresenter$bindIntents$firmware$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends DisplayViewState> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.displayInteractor.e();
            }
        };
        ze0.q qVarJ0 = ze0.q.j0(qVarO0, qVarO02, qVarO03, qVarG4.U0(new df0.l() { // from class: com.tplink.iot.widget.camerapreview.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return DisplayPresenter.F(lVar4, obj);
            }
        }).o0(bf0.a.a()));
        DisplayViewState displayViewStateB = DisplayViewState.INSTANCE.e().B("initialViewState");
        final yf0.p<DisplayViewState, DisplayViewState, DisplayViewState> pVar = new yf0.p<DisplayViewState, DisplayViewState, DisplayViewState>() { // from class: com.tplink.iot.widget.camerapreview.DisplayPresenter$bindIntents$viewState$1
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final DisplayViewState mo6invoke(DisplayViewState t12, DisplayViewState t22) {
                kotlin.jvm.internal.j.h(t12, "t1");
                kotlin.jvm.internal.j.h(t22, "t2");
                DisplayViewState displayViewStateJ = this.this$0.J(t12, t22);
                DisplayInteractor displayInteractor = this.this$0.displayInteractor;
                kotlin.jvm.internal.j.g(displayViewStateJ, "this");
                displayInteractor.l(displayViewStateJ);
                return displayViewStateJ;
            }
        };
        i(qVarJ0.F0(displayViewStateB, new df0.c() { // from class: com.tplink.iot.widget.camerapreview.k
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return DisplayPresenter.G(pVar, (DisplayViewState) obj, obj2);
            }
        }), new c.d() { // from class: com.tplink.iot.widget.camerapreview.l
            @Override // t4.c.d
            public final void a(u4.b bVar, Object obj) {
                ((m) bVar).M7((DisplayViewState) obj);
            }
        });
    }

    @Override // t4.c, u4.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void a(m view) {
        kotlin.jvm.internal.j.h(view, "view");
        super.a(view);
        this.attachedView = view;
    }
}
