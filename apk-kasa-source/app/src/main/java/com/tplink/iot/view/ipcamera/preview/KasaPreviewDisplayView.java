package com.tplink.iot.view.ipcamera.preview;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.iot.databinding.ViewPreviewKasaDisplayBinding;
import com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView;
import com.tplink.iot.widget.camerapreview.DisplayViewState;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaPreviewDisplayView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010N\u001a\u0004\u0018\u00010M¢\u0006\u0004\bO\u0010PB\u001d\b\u0016\u0012\b\u0010N\u001a\u0004\u0018\u00010M\u0012\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bO\u0010SB%\b\u0016\u0012\b\u0010N\u001a\u0004\u0018\u00010M\u0012\b\u0010R\u001a\u0004\u0018\u00010Q\u0012\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bO\u0010VJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0002H\u0016J\u0012\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0019\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016R\u001c\u0010!\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR.\u0010L\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010D8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006W"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/KasaPreviewDisplayView;", "Lcom/tplink/hellotp/features/device/camera/livestream/LiveStreamComponentView;", "Lpf0/j;", "y1", "", "Y0", "q1", "L0", "p1", "visible", "Lze0/q;", "Lcom/tplink/iot/widget/camerapreview/n;", "J0", "U0", "e1", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "M", ExifInterface.LONGITUDE_EAST, "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "r1", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "ka", "B1", "Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "streamType", "N", "", "kotlin.jvm.PlatformType", "v", "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/LifecycleOwner;", "w", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lcom/tplink/iot/databinding/ViewPreviewKasaDisplayBinding;", "x", "Lcom/tplink/iot/databinding/ViewPreviewKasaDisplayBinding;", "binding", "y", "Lcom/tplinkra/iot/devices/DeviceContext;", "kasaDeviceContext", "Ldw/a;", "z", "Ldw/a;", "getPreviewDisplayViewInteract", "()Ldw/a;", "setPreviewDisplayViewInteract", "(Ldw/a;)V", "previewDisplayViewInteract", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/lifecycle/MutableLiveData;", "viewStateLiveData", "B", "Lcom/tplink/iot/widget/camerapreview/n;", "previousViewState", "Lio/reactivex/subjects/PublishSubject;", "H", "Lio/reactivex/subjects/PublishSubject;", "funcBtnVisibilitySubject", "Lli/d;", "I", "Lli/d;", "snapListener", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "value", "L", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "getPreviewInfo", "()Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "setPreviewInfo", "(Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;)V", "previewInfo", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaPreviewDisplayView extends LiveStreamComponentView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<DisplayViewState> viewStateLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private DisplayViewState previousViewState;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final PublishSubject<Boolean> funcBtnVisibilitySubject;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final li.d snapListener;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private CameraPreviewInfo previewInfo;
    public Map<Integer, View> M = new LinkedHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final ViewPreviewKasaDisplayBinding binding;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private DeviceContext kasaDeviceContext;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private dw.a previewDisplayViewInteract;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView$3, reason: invalid class name */
    /* JADX INFO: compiled from: KasaPreviewDisplayView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass3 extends Lambda implements yf0.l<Boolean, pf0.j> {
        AnonymousClass3() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(yf0.l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(yf0.l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(KasaPreviewDisplayView this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            System.out.println((Object) (this$0.TAG + "-> changeFuncBtnVisibility complete"));
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
            invoke2(bool);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Boolean it) {
            System.out.println((Object) (KasaPreviewDisplayView.this.TAG + "-> funcBtnVisibilitySubject next"));
            KasaPreviewDisplayView kasaPreviewDisplayView = KasaPreviewDisplayView.this;
            kotlin.jvm.internal.j.g(it, "it");
            ze0.q qVarJ0 = kasaPreviewDisplayView.J0(it.booleanValue());
            final KasaPreviewDisplayView kasaPreviewDisplayView2 = KasaPreviewDisplayView.this;
            final yf0.l<DisplayViewState, pf0.j> lVar = new yf0.l<DisplayViewState, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView.3.1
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
                    System.out.println((Object) (kasaPreviewDisplayView2.TAG + "-> changeFuncBtnVisibility next"));
                    kasaPreviewDisplayView2.viewStateLiveData.postValue(displayViewState.z(kasaPreviewDisplayView2.previousViewState));
                }
            };
            ze0.q qVarG = qVarJ0.G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.r0
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaPreviewDisplayView.AnonymousClass3.d(lVar, obj);
                }
            });
            final KasaPreviewDisplayView kasaPreviewDisplayView3 = KasaPreviewDisplayView.this;
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView.3.2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    System.out.println((Object) (kasaPreviewDisplayView3.TAG + "-> changeFuncBtnVisibility error"));
                }
            };
            ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.s0
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaPreviewDisplayView.AnonymousClass3.e(lVar2, obj);
                }
            });
            final KasaPreviewDisplayView kasaPreviewDisplayView4 = KasaPreviewDisplayView.this;
            qVarE.B(new df0.a() { // from class: com.tplink.iot.view.ipcamera.preview.t0
                @Override // df0.a
                public final void run() {
                    KasaPreviewDisplayView.AnonymousClass3.f(kasaPreviewDisplayView4);
                }
            }).L0();
        }
    }

    public KasaPreviewDisplayView(Context context) {
        super(context);
        this.TAG = KasaPreviewDisplayView.class.getSimpleName();
        Object context2 = getContext();
        kotlin.jvm.internal.j.f(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context2;
        this.lifecycleOwner = lifecycleOwner;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.view_preview_kasa_display, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…kasa_display, this, true)");
        final ViewPreviewKasaDisplayBinding viewPreviewKasaDisplayBinding = (ViewPreviewKasaDisplayBinding) viewDataBindingInflate;
        this.binding = viewPreviewKasaDisplayBinding;
        MutableLiveData<DisplayViewState> mutableLiveData = new MutableLiveData<>();
        this.viewStateLiveData = mutableLiveData;
        this.previousViewState = DisplayViewState.INSTANCE.e();
        PublishSubject<Boolean> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create()");
        this.funcBtnVisibilitySubject = publishSubjectX1;
        this.snapListener = new a();
        viewPreviewKasaDisplayBinding.setLifecycleOwner(lifecycleOwner);
        viewPreviewKasaDisplayBinding.e(mutableLiveData);
        viewPreviewKasaDisplayBinding.d(Boolean.valueOf(r10.d.H0().J0()));
        viewPreviewKasaDisplayBinding.f38762c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.g1(this.f52927a, viewPreviewKasaDisplayBinding, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38772r.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.h1(this.f52931a, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38774v.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.j1(viewPreviewKasaDisplayBinding, this, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38770p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.n1(this.f52938a, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38765f.setClipToOutline(true);
        mutableLiveData.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaPreviewDisplayView.i0(this.f52940a, (DisplayViewState) obj);
            }
        });
        ze0.q<Boolean> qVarR0 = publishSubjectX1.R0(bf0.a.a());
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        ze0.q<Boolean> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.n0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaPreviewDisplayView.n0(anonymousClass3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                System.out.println((Object) (KasaPreviewDisplayView.this.TAG + "-> funcBtnVisibilitySubject error"));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.o0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaPreviewDisplayView.r0(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.view.ipcamera.preview.p0
            @Override // df0.a
            public final void run() {
                KasaPreviewDisplayView.s0(this.f53158a);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<DisplayViewState> J0(boolean visible) {
        if (!visible) {
            ze0.q<DisplayViewState> qVarH0 = ze0.q.h0(DisplayViewState.INSTANCE.d().B("HideFuncBtn"));
            kotlin.jvm.internal.j.g(qVarH0, "just(DisplayViewState.Hi…().setTag(\"HideFuncBtn\"))");
            return qVarH0;
        }
        DisplayViewState.Companion companion = DisplayViewState.INSTANCE;
        ze0.q<DisplayViewState> qVarL = ze0.q.l(ze0.q.h0(companion.l().B("ShowFuncBtn")), ze0.q.h0(companion.d().B("HideFuncBtn after 5s")).q(5L, TimeUnit.SECONDS));
        kotlin.jvm.internal.j.g(qVarL, "concat(\n                …ECONDS)\n                )");
        return qVarL;
    }

    private final void L0() {
        LiveMediaAPI.destroyAllDisplayAndStream();
        ab0.x.P0().D0();
        dw.a aVar = this.previewDisplayViewInteract;
        if (aVar != null) {
            aVar.j(true);
        }
        CameraPreviewInfo cameraPreviewInfo = this.previewInfo;
        if (cameraPreviewInfo != null) {
            Context context = getContext();
            kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type android.app.Activity");
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(cameraPreviewInfo.getDeviceIdMD5());
            kotlin.jvm.internal.j.f(baseALIoTDeviceW0, "null cannot be cast to non-null type com.tplink.libkasanetwork.bean.ALKasaDevice");
            y00.a.a((Activity) context, (ALKasaDevice) baseALIoTDeviceW0);
        }
    }

    private final boolean U0() {
        DisplayViewState value = this.viewStateLiveData.getValue();
        if (!(value != null ? kotlin.jvm.internal.j.c(value.w(), Boolean.TRUE) : false)) {
            DisplayViewState value2 = this.viewStateLiveData.getValue();
            if (!(value2 != null ? kotlin.jvm.internal.j.c(value2.v(), Boolean.FALSE) : false) && e1()) {
                return false;
            }
        }
        return true;
    }

    private final boolean Y0() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.kasaDeviceContext, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    private final boolean e1() {
        li.c cVarA = x7.i.u().p().a();
        DeviceContext deviceContext = this.kasaDeviceContext;
        li.a aVarJ = cVarA.j(deviceContext != null ? deviceContext.getDeviceId() : null);
        return (aVarJ == null || TextUtils.isEmpty(aVarJ.c())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(KasaPreviewDisplayView this$0, ViewPreviewKasaDisplayBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        DeviceContext deviceContext = this$0.kasaDeviceContext;
        if (deviceContext != null) {
            DisplayViewState value = this$0.viewStateLiveData.getValue();
            if (value != null ? kotlin.jvm.internal.j.c(value.w(), Boolean.TRUE) : false) {
                this$0.E();
            } else if (this$0.Y0()) {
                this$0.q1();
            } else {
                this$0.M(deviceContext);
            }
            if (this_run.f38774v.getTag() == null) {
                this$0.K(true);
                this_run.f38774v.setTag(Boolean.FALSE);
            } else if (this_run.f38774v.getTag() instanceof Boolean) {
                kotlin.jvm.internal.j.f(this_run.f38774v.getTag(), "null cannot be cast to non-null type kotlin.Boolean");
                this$0.K(!((Boolean) r3).booleanValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(KasaPreviewDisplayView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DisplayViewState value = this$0.viewStateLiveData.getValue();
        if (value != null ? kotlin.jvm.internal.j.c(value.w(), Boolean.TRUE) : false) {
            System.out.println((Object) (this$0.TAG + "-> previewCover clicked"));
            this$0.funcBtnVisibilitySubject.onNext(Boolean.valueOf(this$0.binding.f38762c.getVisibility() != 0));
            return;
        }
        if (this$0.binding.f38771q.getVisibility() == 0) {
            System.out.println((Object) (this$0.TAG + "->item offline clicked"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(KasaPreviewDisplayView this$0, DisplayViewState displayViewState) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (displayViewState == null) {
            return;
        }
        this$0.previousViewState = displayViewState;
        DisplayViewState value = this$0.viewStateLiveData.getValue();
        if ((value != null ? kotlin.jvm.internal.j.c(value.w(), Boolean.TRUE) : false) && !kotlin.jvm.internal.j.c(this$0.previousViewState.w(), Boolean.TRUE)) {
            System.out.println((Object) (this$0.TAG + "-> hide func btn when play"));
            this$0.funcBtnVisibilitySubject.onNext(Boolean.FALSE);
        }
        this$0.y1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(ViewPreviewKasaDisplayBinding this_run, KasaPreviewDisplayView this$0, View view) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = false;
        if (this_run.f38774v.getTag() == null) {
            this$0.K(false);
            this_run.f38774v.setTag(Boolean.TRUE);
            this_run.f38774v.setImageResource(2131236012);
            return;
        }
        if (this_run.f38774v.getTag() instanceof Boolean) {
            Object tag = this_run.f38774v.getTag();
            kotlin.jvm.internal.j.f(tag, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) tag).booleanValue()) {
                z11 = true;
            }
        }
        this_run.f38774v.setTag(Boolean.valueOf(z11));
        this$0.K(!z11);
        this_run.f38774v.setImageResource(z11 ? 2131236012 : 2131236014);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n1(KasaPreviewDisplayView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.L0();
    }

    private final void p1() {
        DeviceContext deviceContext = this.kasaDeviceContext;
        if (deviceContext != null) {
            qo.f.e(deviceContext, this.snapListener);
        }
    }

    private final void q1() {
        new TPMaterialDialogV2.Builder(getContext()).setMessage(R.string.kasa_camera_preview_display_offline_msg).o(R.string.kasa_camera_preview_display_offline_btn, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.preview.q0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaPreviewDisplayView.w1(this.f53162a, view);
            }
        }).l(R.string.tapo_care_trial_cancel_not_now, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(KasaPreviewDisplayView this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        System.out.println((Object) (this$0.TAG + "-> funcBtnVisibilitySubject complete"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w1(KasaPreviewDisplayView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y1() {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView.y1():void");
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, za.f
    public void B1(MediaStreamResponse mediaStreamResponse) {
        super.B1(mediaStreamResponse);
        MutableLiveData<DisplayViewState> mutableLiveData = this.viewStateLiveData;
        DisplayViewState.Companion companion = DisplayViewState.INSTANCE;
        Exception exception = mediaStreamResponse != null ? mediaStreamResponse.getException() : null;
        if (exception == null) {
            exception = new Exception("Unknown exception");
        }
        mutableLiveData.setValue(companion.b(exception).z(this.previousViewState));
        y1();
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView
    public void E() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.TAG);
        sb2.append(" -> stopStream ");
        DeviceContext deviceContext = this.kasaDeviceContext;
        sb2.append(deviceContext != null ? deviceContext.getDeviceAlias() : null);
        System.out.println((Object) sb2.toString());
        super.E();
        this.viewStateLiveData.setValue(DisplayViewState.INSTANCE.h().B("pausePlay").z(this.previousViewState));
        this.binding.f38765f.setVisibility(4);
        y1();
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView
    public void M(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.TAG);
        sb2.append(" -> startStream ");
        DeviceContext deviceContext2 = this.kasaDeviceContext;
        sb2.append(deviceContext2 != null ? deviceContext2.getDeviceAlias() : null);
        System.out.println((Object) sb2.toString());
        super.M(deviceContext);
        this.viewStateLiveData.setValue(DisplayViewState.INSTANCE.f().B("playPreLoading").z(this.previousViewState));
        this.binding.f38765f.setVisibility(0);
        y1();
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView
    public void N(DeviceContext deviceContext, StreamType streamType) {
        TextureView textureView;
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(streamType, "streamType");
        if (getPresenter() != 0) {
            StreamType streamType2 = StreamType.VIDEO;
            if (streamType2 == streamType && (textureView = this.f12616e) != null) {
                if (textureView.getVisibility() != 0) {
                    this.f12616e.setVisibility(0);
                }
                ((ya.a) getPresenter()).S1(deviceContext, this.f12616e, streamType2);
            } else {
                StreamType streamType3 = StreamType.AUDIO;
                if (streamType3 != streamType || this.f12616e == null) {
                    return;
                }
                ((ya.a) getPresenter()).S1(deviceContext, this.f12616e, streamType3);
            }
        }
    }

    public final dw.a getPreviewDisplayViewInteract() {
        return this.previewDisplayViewInteract;
    }

    public final CameraPreviewInfo getPreviewInfo() {
        return this.previewInfo;
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, za.f
    public void ka(MediaData mediaData) {
        super.ka(mediaData);
        DisplayViewState value = this.viewStateLiveData.getValue();
        if (value != null ? kotlin.jvm.internal.j.c(value.t(), Boolean.TRUE) : false) {
            if ((mediaData != null ? mediaData.getStreamType() : null) == StreamType.VIDEO) {
                System.out.println((Object) (this.TAG + " -> onMediaRendered first get video type"));
                this.viewStateLiveData.setValue(DisplayViewState.INSTANCE.i().B("hideLoadingView").z(this.previousViewState));
                y1();
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, za.f
    public void r1(MediaStreamResponse mediaStreamResponse) {
        super.r1(mediaStreamResponse);
        p1();
    }

    public final void setPreviewDisplayViewInteract(dw.a aVar) {
        this.previewDisplayViewInteract = aVar;
    }

    public final void setPreviewInfo(CameraPreviewInfo cameraPreviewInfo) {
        if (kotlin.jvm.internal.j.c(this.previewInfo, cameraPreviewInfo)) {
            return;
        }
        this.previewInfo = cameraPreviewInfo;
        if (cameraPreviewInfo == null) {
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(cameraPreviewInfo.getDeviceIdMD5());
        kotlin.jvm.internal.j.f(baseALIoTDeviceW0, "null cannot be cast to non-null type com.tplink.libkasanetwork.bean.ALKasaDevice");
        this.kasaDeviceContext = ((ALKasaDevice) baseALIoTDeviceW0).getLocalIoTDevice();
        this.viewStateLiveData.setValue((cameraPreviewInfo.getOnline() ? DisplayViewState.INSTANCE.k(cameraPreviewInfo.getName(), cameraPreviewInfo.getInfo(), Boolean.valueOf(cameraPreviewInfo.getInitialing())).B("device info") : DisplayViewState.INSTANCE.j(cameraPreviewInfo.getName(), cameraPreviewInfo.getInfo(), Boolean.valueOf(cameraPreviewInfo.getInitialing())).B("device info")).z(this.previousViewState));
        if (!e1()) {
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("INVALID SNAP LOAD... ");
            DeviceContext deviceContext = this.kasaDeviceContext;
            sb2.append(deviceContext != null ? deviceContext.getDeviceAlias() : null);
            qb0.a.d(str, sb2.toString());
            p1();
        }
        y1();
    }

    /* JADX INFO: compiled from: KasaPreviewDisplayView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/KasaPreviewDisplayView$a", "Lli/d;", "", "url", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements li.d {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(KasaPreviewDisplayView this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.y1();
        }

        @Override // li.d
        public void a(String str) {
            final KasaPreviewDisplayView kasaPreviewDisplayView = KasaPreviewDisplayView.this;
            kasaPreviewDisplayView.post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.u0
                @Override // java.lang.Runnable
                public final void run() {
                    KasaPreviewDisplayView.a.d(kasaPreviewDisplayView);
                }
            });
        }

        @Override // li.d
        public void b() {
        }
    }

    public KasaPreviewDisplayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = KasaPreviewDisplayView.class.getSimpleName();
        Object context2 = getContext();
        kotlin.jvm.internal.j.f(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context2;
        this.lifecycleOwner = lifecycleOwner;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.view_preview_kasa_display, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…kasa_display, this, true)");
        final ViewPreviewKasaDisplayBinding viewPreviewKasaDisplayBinding = (ViewPreviewKasaDisplayBinding) viewDataBindingInflate;
        this.binding = viewPreviewKasaDisplayBinding;
        MutableLiveData<DisplayViewState> mutableLiveData = new MutableLiveData<>();
        this.viewStateLiveData = mutableLiveData;
        this.previousViewState = DisplayViewState.INSTANCE.e();
        PublishSubject<Boolean> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create()");
        this.funcBtnVisibilitySubject = publishSubjectX1;
        this.snapListener = new a();
        viewPreviewKasaDisplayBinding.setLifecycleOwner(lifecycleOwner);
        viewPreviewKasaDisplayBinding.e(mutableLiveData);
        viewPreviewKasaDisplayBinding.d(Boolean.valueOf(r10.d.H0().J0()));
        viewPreviewKasaDisplayBinding.f38762c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.g1(this.f52927a, viewPreviewKasaDisplayBinding, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38772r.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.h1(this.f52931a, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38774v.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.j1(viewPreviewKasaDisplayBinding, this, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38770p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.n1(this.f52938a, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38765f.setClipToOutline(true);
        mutableLiveData.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaPreviewDisplayView.i0(this.f52940a, (DisplayViewState) obj);
            }
        });
        ze0.q<Boolean> qVarR0 = publishSubjectX1.R0(bf0.a.a());
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        ze0.q<Boolean> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.n0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaPreviewDisplayView.n0(anonymousClass3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                System.out.println((Object) (KasaPreviewDisplayView.this.TAG + "-> funcBtnVisibilitySubject error"));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.o0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaPreviewDisplayView.r0(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.view.ipcamera.preview.p0
            @Override // df0.a
            public final void run() {
                KasaPreviewDisplayView.s0(this.f53158a);
            }
        }).L0();
    }

    public KasaPreviewDisplayView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.TAG = KasaPreviewDisplayView.class.getSimpleName();
        Object context2 = getContext();
        kotlin.jvm.internal.j.f(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context2;
        this.lifecycleOwner = lifecycleOwner;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.view_preview_kasa_display, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…kasa_display, this, true)");
        final ViewPreviewKasaDisplayBinding viewPreviewKasaDisplayBinding = (ViewPreviewKasaDisplayBinding) viewDataBindingInflate;
        this.binding = viewPreviewKasaDisplayBinding;
        MutableLiveData<DisplayViewState> mutableLiveData = new MutableLiveData<>();
        this.viewStateLiveData = mutableLiveData;
        this.previousViewState = DisplayViewState.INSTANCE.e();
        PublishSubject<Boolean> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create()");
        this.funcBtnVisibilitySubject = publishSubjectX1;
        this.snapListener = new a();
        viewPreviewKasaDisplayBinding.setLifecycleOwner(lifecycleOwner);
        viewPreviewKasaDisplayBinding.e(mutableLiveData);
        viewPreviewKasaDisplayBinding.d(Boolean.valueOf(r10.d.H0().J0()));
        viewPreviewKasaDisplayBinding.f38762c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.g1(this.f52927a, viewPreviewKasaDisplayBinding, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38772r.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.h1(this.f52931a, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38774v.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.j1(viewPreviewKasaDisplayBinding, this, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38770p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaPreviewDisplayView.n1(this.f52938a, view);
            }
        });
        viewPreviewKasaDisplayBinding.f38765f.setClipToOutline(true);
        mutableLiveData.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaPreviewDisplayView.i0(this.f52940a, (DisplayViewState) obj);
            }
        });
        ze0.q<Boolean> qVarR0 = publishSubjectX1.R0(bf0.a.a());
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        ze0.q<Boolean> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.n0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaPreviewDisplayView.n0(anonymousClass3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                System.out.println((Object) (KasaPreviewDisplayView.this.TAG + "-> funcBtnVisibilitySubject error"));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.o0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaPreviewDisplayView.r0(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.view.ipcamera.preview.p0
            @Override // df0.a
            public final void run() {
                KasaPreviewDisplayView.s0(this.f53158a);
            }
        }).L0();
    }
}
