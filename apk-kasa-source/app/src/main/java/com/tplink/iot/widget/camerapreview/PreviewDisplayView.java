package com.tplink.iot.widget.camerapreview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.hannesdorfmann.mosby3.mvi.layout.MviFrameLayout;
import com.tplink.iot.databinding.ViewPreviewDisplayBinding;
import com.tplink.iot.view.ipcamera.play.CameraUpdatingDialogFragment;
import com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libmediaapi.live.PreviewMediaAPI;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.LensMaskRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: PreviewDisplayView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0002B\u001a\u0012\u0006\u0010~\u001a\u00020\u0017\u0012\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u001a\u0010\f\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u0006\u0010\u0011\u001a\u00020\u0005J\b\u0010\u0012\u001a\u00020\u0005H\u0007J\b\u0010\u0013\u001a\u00020\u0005H\u0007J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019H\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001fH\u0016R\u0018\u0010$\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R.\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u00101\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010#\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u0010=\u001a\u0004\u0018\u00010\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001c0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001f0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010OR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\n0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010OR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010YR\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00020\n0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010OR\u001c\u0010d\u001a\b\u0012\u0004\u0012\u00020\n0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010OR\u0016\u0010g\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\n0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\n0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010OR\"\u0010p\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010\u0006\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010t\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010\u0006\u001a\u0004\br\u0010m\"\u0004\bs\u0010oR\"\u0010{\u001a\u00020u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010\u0011\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0014\u0010}\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u00104¨\u0006\u0083\u0001"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/PreviewDisplayView;", "Lcom/hannesdorfmann/mosby3/mvi/layout/MviFrameLayout;", "Lcom/tplink/iot/widget/camerapreview/m;", "Lcom/tplink/iot/widget/camerapreview/DisplayPresenter;", "Landroidx/lifecycle/LifecycleObserver;", "Lpf0/j;", "J", "", "deviceIdMD5", "H", "", "upgrade", "F", "D", "C", ExifInterface.LONGITUDE_EAST, "onDetachedFromWindow", "I", "onActivityStop", "onActivityResume", "s", "Landroid/view/ViewGroup;", "getParentView", "Landroid/content/Context;", "getContextForView", "Lze0/q;", "vf", "x5", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Ac", "getFirmwareIntent", "Lcom/tplink/iot/widget/camerapreview/n;", "viewState", "M7", "c", "Ljava/lang/String;", "lockMessage", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "d", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "getFirmwareManager", "()Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "firmwareManager", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "getIoTClientManager", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "ioTClientManager", "value", "f", "getDeviceIdMD5", "()Ljava/lang/String;", "setDeviceIdMD5", "(Ljava/lang/String;)V", "g", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "getPreviewInfo", "()Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "setPreviewInfo", "(Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;)V", "previewInfo", "Lio/reactivex/subjects/a;", "i", "Lio/reactivex/subjects/a;", "previewInfoSubject", "k", "Lcom/tplink/iot/widget/camerapreview/DisplayPresenter;", "displayPresenter", "Landroidx/lifecycle/LifecycleOwner;", "o", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lcom/tplink/iot/databinding/ViewPreviewDisplayBinding;", "p", "Lcom/tplink/iot/databinding/ViewPreviewDisplayBinding;", "binding", "Landroidx/lifecycle/MutableLiveData;", "q", "Landroidx/lifecycle/MutableLiveData;", "viewStateLiveData", "r", "Lcom/tplink/iot/widget/camerapreview/n;", "previousViewState", "previewCoverLiveData", "v", "previewCoverVisibilityLiveData", "Lio/reactivex/subjects/PublishSubject;", "w", "Lio/reactivex/subjects/PublishSubject;", "playSubject", "x", "funcBtnVisibilitySubject", "Lcom/tplink/iot/view/ipcamera/play/ForcedUpdateFwDialog;", "y", "Lcom/tplink/iot/view/ipcamera/play/ForcedUpdateFwDialog;", "forcedUpdateFwDialog", "z", "cameraLockedLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "cameraBatteryEmptyLiveData", "B", "Z", "uploadedTooManyUser", "liveTagLiveData", "speedTagLiveData", "", "L", "getPlayStartTimestamp", "()J", "setPlayStartTimestamp", "(J)V", "playStartTimestamp", "M", "getPlayEndTimestamp", "setPlayEndTimestamp", "playEndTimestamp", "", "P", "getConnectType", "()I", "setConnectType", "(I)V", "connectType", "getLogPrefix", "logPrefix", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreviewDisplayView extends MviFrameLayout<m, DisplayPresenter> implements LifecycleObserver, m {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private MutableLiveData<Boolean> cameraBatteryEmptyLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean uploadedTooManyUser;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> liveTagLiveData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> speedTagLiveData;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private long playStartTimestamp;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private long playEndTimestamp;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private int connectType;
    public Map<Integer, View> Q;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String lockMessage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final FirmwareManager firmwareManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager ioTClientManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private CameraPreviewInfo previewInfo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.subjects.a<CameraPreviewInfo> previewInfoSubject;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final DisplayPresenter displayPresenter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ViewPreviewDisplayBinding binding;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DisplayViewState> viewStateLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DisplayViewState previousViewState;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> previewCoverLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> previewCoverVisibilityLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<Boolean> playSubject;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<Boolean> funcBtnVisibilitySubject;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private ForcedUpdateFwDialog forcedUpdateFwDialog;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> cameraLockedLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreviewDisplayView(final Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(attrs, "attrs");
        this.Q = new LinkedHashMap();
        io.reactivex.subjects.a<CameraPreviewInfo> aVarX1 = io.reactivex.subjects.a.x1();
        kotlin.jvm.internal.j.g(aVarX1, "create()");
        this.previewInfoSubject = aVarX1;
        DisplayPresenter displayPresenter = new DisplayPresenter();
        this.displayPresenter = displayPresenter;
        MutableLiveData<DisplayViewState> mutableLiveData = new MutableLiveData<>();
        this.viewStateLiveData = mutableLiveData;
        this.previousViewState = DisplayViewState.INSTANCE.e();
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.previewCoverLiveData = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.previewCoverVisibilityLiveData = mutableLiveData3;
        PublishSubject<Boolean> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create()");
        this.playSubject = publishSubjectX1;
        PublishSubject<Boolean> publishSubjectX12 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX12, "create()");
        this.funcBtnVisibilitySubject = publishSubjectX12;
        Boolean bool = Boolean.FALSE;
        this.cameraLockedLiveData = new MutableLiveData<>(bool);
        this.cameraBatteryEmptyLiveData = new MutableLiveData<>(bool);
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>(bool);
        this.liveTagLiveData = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>(bool);
        this.speedTagLiveData = mutableLiveData5;
        this.connectType = -1;
        s7.a aVarA = s7.b.a(u10.a.g(), FirmwareManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(TPAppCloudContext…mwareManager::class.java)");
        this.firmwareManager = (FirmwareManager) aVarA;
        s7.a aVarA2 = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA2, "create(TPAppCloudContext…lientManager::class.java)");
        this.ioTClientManager = (TPIoTClientManager) aVarA2;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        this.lifecycleOwner = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.view_preview_display, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…view_display, this, true)");
        final ViewPreviewDisplayBinding viewPreviewDisplayBinding = (ViewPreviewDisplayBinding) viewDataBindingInflate;
        this.binding = viewPreviewDisplayBinding;
        viewPreviewDisplayBinding.setLifecycleOwner(lifecycleOwner);
        viewPreviewDisplayBinding.i(mutableLiveData);
        viewPreviewDisplayBinding.e(mutableLiveData2);
        viewPreviewDisplayBinding.f(mutableLiveData3);
        viewPreviewDisplayBinding.d(mutableLiveData4);
        viewPreviewDisplayBinding.h(mutableLiveData5);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.widget.camerapreview.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDisplayView.u(this.f63228a, context, viewPreviewDisplayBinding, view);
            }
        };
        viewPreviewDisplayBinding.f38743c.setOnClickListener(onClickListener);
        viewPreviewDisplayBinding.f38754s.setOnClickListener(onClickListener);
        viewPreviewDisplayBinding.f38751p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.camerapreview.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDisplayView.y(this.f63233a, context, view);
            }
        });
        viewPreviewDisplayBinding.f38749k.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.camerapreview.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDisplayView.z(this.f63235a, context, view);
            }
        });
        viewPreviewDisplayBinding.f38752q.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.camerapreview.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDisplayView.A(viewPreviewDisplayBinding, this, view);
            }
        });
        viewPreviewDisplayBinding.f38745e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.camerapreview.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDisplayView.B(this.f63239a, context, view);
            }
        });
        mutableLiveData.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.widget.camerapreview.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PreviewDisplayView.l(this.f63241a, (DisplayViewState) obj);
            }
        });
        displayPresenter.H().observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.widget.camerapreview.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PreviewDisplayView.m(this.f63242a, (x40.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void A(com.tplink.iot.databinding.ViewPreviewDisplayBinding r4, com.tplink.iot.widget.camerapreview.PreviewDisplayView r5, android.view.View r6) {
        /*
            java.lang.String r6 = "$this_run"
            kotlin.jvm.internal.j.h(r4, r6)
            java.lang.String r6 = "this$0"
            kotlin.jvm.internal.j.h(r5, r6)
            android.widget.ImageView r6 = r4.f38752q
            java.lang.Object r6 = r6.getTag()
            r0 = 2131236012(0x7f0814ac, float:1.8088234E38)
            r1 = 1
            r2 = 0
            if (r6 != 0) goto L2e
            java.lang.String r6 = r5.deviceIdMD5
            com.tplink.libmediaapi.live.PreviewMediaAPI.muteAudio(r6, r2)
            android.widget.ImageView r6 = r4.f38752q
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r6.setTag(r2)
            android.widget.ImageView r4 = r4.f38752q
            r4.setImageResource(r0)
            java.lang.String r4 = r5.deviceIdMD5
            uo.f.B(r4, r1)
            goto L6d
        L2e:
            android.widget.ImageView r6 = r4.f38752q
            java.lang.Object r6 = r6.getTag()
            boolean r6 = r6 instanceof java.lang.Boolean
            if (r6 == 0) goto L4c
            android.widget.ImageView r6 = r4.f38752q
            java.lang.Object r6 = r6.getTag()
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.j.f(r6, r3)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r1 = r2
        L4d:
            android.widget.ImageView r6 = r4.f38752q
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r6.setTag(r2)
            java.lang.String r6 = r5.deviceIdMD5
            r2 = r1 ^ 1
            com.tplink.libmediaapi.live.PreviewMediaAPI.muteAudio(r6, r2)
            android.widget.ImageView r4 = r4.f38752q
            if (r1 == 0) goto L62
            goto L65
        L62:
            r0 = 2131236014(0x7f0814ae, float:1.8088238E38)
        L65:
            r4.setImageResource(r0)
            java.lang.String r4 = r5.deviceIdMD5
            uo.f.B(r4, r1)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.camerapreview.PreviewDisplayView.A(com.tplink.iot.databinding.ViewPreviewDisplayBinding, com.tplink.iot.widget.camerapreview.PreviewDisplayView, android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(PreviewDisplayView this$0, Context context, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(context, "$context");
        if (kotlin.jvm.internal.j.c(this$0.cameraLockedLiveData.getValue(), Boolean.TRUE)) {
            com.tplink.iot.viewmodel.home.m.g((Activity) context, this$0.lockMessage);
        }
    }

    private final void C() {
        uo.f.q(this.deviceIdMD5);
    }

    private final void D() {
        uo.f.s(this.deviceIdMD5);
    }

    private final void E() {
        if (this.playStartTimestamp == 0) {
            return;
        }
        double d11 = (this.playEndTimestamp - r0) / 1000.0d;
        int connectType = PreviewMediaAPI.getConnectType(this.deviceIdMD5);
        if (connectType == -1) {
            connectType = this.connectType;
        }
        uo.f.v(this.deviceIdMD5, d11, com.tplink.iot.Utils.l.a(connectType));
        this.playStartTimestamp = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(String str, boolean z11) {
        Context context = getContext();
        kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type android.app.Activity");
        FirmwareUpdateNewIpcActivity.ih((Activity) context, str, z11);
        PreviewMediaAPI.destroyAllDisplayAndStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void H(String str) {
        if (this.forcedUpdateFwDialog == null) {
            this.forcedUpdateFwDialog = new ForcedUpdateFwDialog();
        }
        ForcedUpdateFwDialog forcedUpdateFwDialog = this.forcedUpdateFwDialog;
        boolean z11 = false;
        if (forcedUpdateFwDialog != null && forcedUpdateFwDialog.isAdded()) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        g20.m mVarY = this.firmwareManager.y(str);
        ForcedUpdateFwDialog forcedUpdateFwDialog2 = this.forcedUpdateFwDialog;
        kotlin.jvm.internal.j.e(forcedUpdateFwDialog2);
        forcedUpdateFwDialog2.Jc(mVarY != null ? mVarY.a() : "");
        ForcedUpdateFwDialog forcedUpdateFwDialog3 = this.forcedUpdateFwDialog;
        kotlin.jvm.internal.j.e(forcedUpdateFwDialog3);
        forcedUpdateFwDialog3.Pc(new a(str));
        ForcedUpdateFwDialog forcedUpdateFwDialog4 = this.forcedUpdateFwDialog;
        kotlin.jvm.internal.j.e(forcedUpdateFwDialog4);
        Context context = getContext();
        kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        forcedUpdateFwDialog4.show(((FragmentActivity) context).getSupportFragmentManager(), "");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void J() {
        /*
            Method dump skipped, instruction units count: 855
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.camerapreview.PreviewDisplayView.J():void");
    }

    private final String getLogPrefix() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(PreviewDisplayView this$0, DisplayViewState displayViewState) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (displayViewState == null) {
            return;
        }
        DisplayViewState value = this$0.viewStateLiveData.getValue();
        if ((value != null ? kotlin.jvm.internal.j.c(value.w(), Boolean.TRUE) : false) && !kotlin.jvm.internal.j.c(this$0.previousViewState.w(), Boolean.TRUE)) {
            System.out.println((Object) (this$0.getLogPrefix() + "->hide func btn when play"));
            PublishSubject<Boolean> publishSubject = this$0.funcBtnVisibilitySubject;
            Boolean bool = Boolean.FALSE;
            publishSubject.onNext(bool);
            this$0.previewCoverVisibilityLiveData.setValue(bool);
            qb0.a.d("PreviewLog", "viewStateLiveData===previewCoverVisibilityLiveData 1111");
        }
        DisplayViewState value2 = this$0.viewStateLiveData.getValue();
        if (value2 != null ? kotlin.jvm.internal.j.c(value2.q(), Boolean.TRUE) : false) {
            this$0.previewCoverVisibilityLiveData.setValue(Boolean.TRUE);
        }
        this$0.previousViewState = displayViewState;
        DisplayViewState value3 = this$0.viewStateLiveData.getValue();
        if (value3 != null ? kotlin.jvm.internal.j.c(value3.u(), Boolean.TRUE) : false) {
            Boolean boolU = this$0.previousViewState.u();
            Boolean bool2 = Boolean.TRUE;
            if (!kotlin.jvm.internal.j.c(boolU, bool2)) {
                this$0.playSubject.onNext(Boolean.FALSE);
                this$0.previewCoverVisibilityLiveData.setValue(bool2);
            }
        }
        this$0.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(final PreviewDisplayView this$0, x40.f fVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        final String str = (String) fVar.a();
        if (str != null) {
            z70.o.p(str, new h80.b() { // from class: com.tplink.iot.widget.camerapreview.z
                @Override // h80.b
                public final void a(Object obj) {
                    PreviewDisplayView.t(this.f63247a, str, (com.tplink.libtpmediaother.database.model.c) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(PreviewDisplayView this$0, String str, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.d("PreviewLog", "getPreviewEvent===deviceIdMd5=" + str + "; url=" + cVar.j() + "==visible=true");
        this$0.previewCoverLiveData.setValue(vv.d.a(cVar.j()));
        this$0.previewCoverVisibilityLiveData.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(final PreviewDisplayView this$0, final Context context, final ViewPreviewDisplayBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(context, "$context");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        Boolean value = this$0.cameraLockedLiveData.getValue();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.j.c(value, bool)) {
            com.tplink.iot.viewmodel.home.m.g((Activity) context, this$0.lockMessage);
            return;
        }
        DisplayViewState value2 = this$0.viewStateLiveData.getValue();
        if (value2 != null ? kotlin.jvm.internal.j.c(value2.s(), bool) : false) {
            com.tplink.libbaseui.base.utils.f0.F((Activity) context, R.string.tip_device_loading);
            return;
        }
        if (kotlin.jvm.internal.j.c(this$0.cameraBatteryEmptyLiveData.getValue(), bool)) {
            ew.e.g(context instanceof Activity ? (Activity) context : null, this$0.ioTClientManager.s1(this$0.deviceIdMD5));
            return;
        }
        DisplayViewState value3 = this$0.viewStateLiveData.getValue();
        if (value3 != null ? kotlin.jvm.internal.j.c(value3.u(), bool) : false) {
            this$0.H(this$0.deviceIdMD5);
            return;
        }
        String str = this$0.deviceIdMD5;
        if (str != null) {
            z70.o.p(str, new h80.b() { // from class: com.tplink.iot.widget.camerapreview.y
                @Override // h80.b
                public final void a(Object obj) {
                    PreviewDisplayView.v(this_run, this$0, context, (com.tplink.libtpmediaother.database.model.c) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(ViewPreviewDisplayBinding this_run, final PreviewDisplayView this$0, final Context context, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(context, "$context");
        String str = this$0.deviceIdMD5;
        kotlin.jvm.internal.j.e(str);
        Boolean value = ((LensMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(str), LensMaskRepository.class)).c0().getValue();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.j.c(value, bool)) {
            new TPMaterialDialogV2.Builder(context).setMessage(R.string.kasa_camera_preview_display_offline_msg).o(R.string.kasa_camera_preview_display_offline_btn, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.widget.camerapreview.q
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view) {
                    PreviewDisplayView.w(context, this$0, view);
                }
            }).l(R.string.tapo_care_trial_cancel_not_now, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
            return;
        }
        System.out.println((Object) (this$0.getLogPrefix() + "->cameraPlayBtn clicked"));
        DisplayViewState value2 = this$0.viewStateLiveData.getValue();
        boolean z11 = !(value2 != null ? kotlin.jvm.internal.j.c(value2.w(), bool) : false);
        this$0.playSubject.onNext(Boolean.valueOf(z11));
        if (this_run.f38752q.getTag() == null) {
            PreviewMediaAPI.muteAudio(this$0.deviceIdMD5, true);
            this_run.f38752q.setTag(Boolean.FALSE);
        } else if (this_run.f38752q.getTag() instanceof Boolean) {
            String str2 = this$0.deviceIdMD5;
            kotlin.jvm.internal.j.f(this_run.f38752q.getTag(), "null cannot be cast to non-null type kotlin.Boolean");
            PreviewMediaAPI.muteAudio(str2, !((Boolean) r2).booleanValue());
        }
        if (z11) {
            this$0.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(Context context, PreviewDisplayView this$0, View view) {
        kotlin.jvm.internal.j.h(context, "$context");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        context.startActivity(new Intent(context, (Class<?>) VideoPlayActivity.class).putExtra("device_id_md5", this$0.deviceIdMD5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(PreviewDisplayView this$0, Context context, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(context, "$context");
        DisplayViewState value = this$0.viewStateLiveData.getValue();
        if (value != null ? kotlin.jvm.internal.j.c(value.y(), Boolean.TRUE) : false) {
            new CameraUpdatingDialogFragment().show(((FragmentActivity) context).getSupportFragmentManager(), "UpdatingDialog");
            return;
        }
        DisplayViewState value2 = this$0.viewStateLiveData.getValue();
        if (value2 != null ? kotlin.jvm.internal.j.c(value2.w(), Boolean.TRUE) : false) {
            System.out.println((Object) (this$0.getLogPrefix() + "->previewCover clicked"));
            this$0.funcBtnVisibilitySubject.onNext(Boolean.valueOf(this$0.binding.f38743c.getVisibility() != 0));
            return;
        }
        if (this$0.binding.f38750o.getVisibility() == 0) {
            System.out.println((Object) (this$0.getLogPrefix() + "->item offline clicked"));
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            BaseALIoTDevice baseALIoTDeviceS1 = this$0.ioTClientManager.s1(this$0.deviceIdMD5);
            if (baseALIoTDeviceS1 != null) {
                com.tplink.iot.viewmodel.home.m.k(fragmentActivity, baseALIoTDeviceS1.getDeviceId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(PreviewDisplayView this$0, Context context, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(context, "$context");
        this$0.C();
        DisplayViewState value = this$0.viewStateLiveData.getValue();
        if (value != null ? kotlin.jvm.internal.j.c(value.s(), Boolean.TRUE) : false) {
            com.tplink.libbaseui.base.utils.f0.F((Activity) context, R.string.tip_device_loading);
            return;
        }
        Boolean value2 = this$0.cameraBatteryEmptyLiveData.getValue();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.j.c(value2, bool)) {
            ew.e.g(context instanceof Activity ? (Activity) context : null, this$0.ioTClientManager.s1(this$0.deviceIdMD5));
            return;
        }
        DisplayViewState value3 = this$0.viewStateLiveData.getValue();
        if (value3 != null ? kotlin.jvm.internal.j.c(value3.u(), bool) : false) {
            this$0.H(this$0.deviceIdMD5);
            return;
        }
        PreviewMediaAPI.allDisplayScreenshotPreview();
        PreviewMediaAPI.destroyAllDisplayAndStreamExcept(this$0.deviceIdMD5);
        context.startActivity(new Intent(context, (Class<?>) VideoPlayActivity.class).putExtra("device_id_md5", this$0.deviceIdMD5));
    }

    @Override // com.tplink.iot.widget.camerapreview.m
    public ze0.q<CameraPreviewInfo> Ac() {
        return this.previewInfoSubject;
    }

    public final void I() {
        this.playSubject.onNext(Boolean.FALSE);
    }

    @Override // com.tplink.iot.widget.camerapreview.m
    public void M7(DisplayViewState viewState) {
        Boolean boolW;
        kotlin.jvm.internal.j.h(viewState, "viewState");
        DisplayViewState value = this.viewStateLiveData.getValue();
        boolean zBooleanValue = (value == null || (boolW = value.w()) == null) ? false : boolW.booleanValue();
        Boolean boolW2 = viewState.w();
        if (zBooleanValue != (boolW2 != null ? boolW2.booleanValue() : false)) {
            DisplayViewState value2 = this.viewStateLiveData.getValue();
            if (value2 != null ? kotlin.jvm.internal.j.c(value2.w(), Boolean.TRUE) : false) {
                this.playStartTimestamp = System.currentTimeMillis();
                this.connectType = PreviewMediaAPI.getConnectType(this.deviceIdMD5);
            } else {
                this.playEndTimestamp = System.currentTimeMillis();
                E();
            }
        }
        this.viewStateLiveData.setValue(viewState);
        System.out.println((Object) (getLogPrefix() + ' ' + viewState));
    }

    public final int getConnectType() {
        return this.connectType;
    }

    @Override // com.tplink.iot.widget.camerapreview.m
    public Context getContextForView() {
        Context context = getContext();
        kotlin.jvm.internal.j.g(context, "context");
        return context;
    }

    public final String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    @Override // com.tplink.iot.widget.camerapreview.m
    public ze0.q<Boolean> getFirmwareIntent() {
        ze0.q<Boolean> qVarH0 = ze0.q.h0(Boolean.TRUE);
        kotlin.jvm.internal.j.g(qVarH0, "just(true)");
        return qVarH0;
    }

    public final FirmwareManager getFirmwareManager() {
        return this.firmwareManager;
    }

    public final TPIoTClientManager getIoTClientManager() {
        return this.ioTClientManager;
    }

    @Override // com.tplink.iot.widget.camerapreview.m
    public ViewGroup getParentView() {
        FrameLayout frameLayout = this.binding.f38748i;
        kotlin.jvm.internal.j.g(frameLayout, "binding.liveSurfaceView");
        return frameLayout;
    }

    public final long getPlayEndTimestamp() {
        return this.playEndTimestamp;
    }

    public final long getPlayStartTimestamp() {
        return this.playStartTimestamp;
    }

    public final CameraPreviewInfo getPreviewInfo() {
        return this.previewInfo;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onActivityResume() {
        ze0.q<Long> qVarO0 = ze0.q.f1(500L, TimeUnit.MILLISECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final PreviewDisplayView$onActivityResume$disposable$1 previewDisplayView$onActivityResume$disposable$1 = new PreviewDisplayView$onActivityResume$disposable$1(this);
        qVarO0.M0(new df0.g() { // from class: com.tplink.iot.widget.camerapreview.x
            @Override // df0.g
            public final void accept(Object obj) {
                PreviewDisplayView.G(previewDisplayView$onActivityResume$disposable$1, obj);
            }
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStop() {
        this.playSubject.onNext(Boolean.FALSE);
        this.previewCoverVisibilityLiveData.setValue(Boolean.TRUE);
        this.playEndTimestamp = System.currentTimeMillis();
        E();
    }

    @Override // com.hannesdorfmann.mosby3.mvi.layout.MviFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.playSubject.onNext(Boolean.FALSE);
        this.binding.f38748i.setVisibility(4);
        PreviewMediaAPI.commitNatStatistics(this.deviceIdMD5);
    }

    @Override // s4.f
    /* JADX INFO: renamed from: s, reason: from getter and merged with bridge method [inline-methods] */
    public DisplayPresenter i1() {
        return this.displayPresenter;
    }

    public final void setConnectType(int i11) {
        this.connectType = i11;
    }

    public final void setDeviceIdMD5(String str) {
        if (kotlin.jvm.internal.j.c(this.deviceIdMD5, str)) {
            return;
        }
        this.deviceIdMD5 = str;
        this.displayPresenter.I(str);
        J();
    }

    public final void setPlayEndTimestamp(long j11) {
        this.playEndTimestamp = j11;
    }

    public final void setPlayStartTimestamp(long j11) {
        this.playStartTimestamp = j11;
    }

    public final void setPreviewInfo(CameraPreviewInfo cameraPreviewInfo) {
        if (kotlin.jvm.internal.j.c(this.previewInfo, cameraPreviewInfo)) {
            return;
        }
        this.previewInfo = cameraPreviewInfo;
        if (cameraPreviewInfo != null) {
            if (!cameraPreviewInfo.getOnline()) {
                this.playSubject.onNext(Boolean.FALSE);
            }
            this.previewInfoSubject.onNext(cameraPreviewInfo);
        }
    }

    @Override // com.tplink.iot.widget.camerapreview.m
    public ze0.q<Boolean> vf() {
        return this.playSubject;
    }

    @Override // com.tplink.iot.widget.camerapreview.m
    public ze0.q<Boolean> x5() {
        return this.funcBtnVisibilitySubject;
    }

    /* JADX INFO: compiled from: PreviewDisplayView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/widget/camerapreview/PreviewDisplayView$a", "Lcom/tplink/iot/view/ipcamera/play/ForcedUpdateFwDialog$a;", "Lpf0/j;", "a", "c", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ForcedUpdateFwDialog.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f63192b;

        a(String str) {
            this.f63192b = str;
        }

        @Override // com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog.a
        public void b() {
            PreviewDisplayView.this.F(this.f63192b, false);
        }

        @Override // com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog.a
        public void c() {
            PreviewDisplayView.this.F(this.f63192b, true);
        }

        @Override // com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog.a
        public void a() {
        }
    }
}
