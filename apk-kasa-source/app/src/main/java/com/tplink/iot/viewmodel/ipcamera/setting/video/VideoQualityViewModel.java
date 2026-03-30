package com.tplink.iot.viewmodel.ipcamera.setting.video;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameraapi.repo.ResolutionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.SettingsData;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.text.StringsKt__StringsKt;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: VideoQualityViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010_\u001a\u00020^\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b`\u0010aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\t\u001a\u00020\u0004J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0001\u0010\u000b\u001a\u00020\nJ\b\u0010\u000e\u001a\u00020\u0004H\u0014R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR#\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0 0\u00198\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001eR#\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020*0\u00198\u0006¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010\u001eR\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0006¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u001eR\u001c\u00103\u001a\n 1*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0015R\u001c\u00107\u001a\n 1*\u0004\u0018\u000104048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010;\u001a\n 1*\u0004\u0018\u000108088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010?\u001a\n 1*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR:\u0010G\u001a(\u0012\f\u0012\n 1*\u0004\u0018\u00010\u00020\u0002\u0018\u0001 1*\u0012\u0012\f\u0012\n 1*\u0004\u0018\u00010\u00020\u0002\u0018\u00010*0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010]\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010T\u001a\u0004\b[\u0010V\"\u0004\b\\\u0010X¨\u0006b"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/video/VideoQualityViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "resolutionType", "Lpf0/j;", "X", "Y", "targetResolutionType", "R", "M", "", "drawableRes", "Landroid/graphics/drawable/Drawable;", "D", "onCleared", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "a", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "", "b", "Ljava/lang/String;", "H", "()Ljava/lang/String;", "tag", "Landroidx/lifecycle/MutableLiveData;", "", "c", "Landroidx/lifecycle/MutableLiveData;", "J", "()Landroidx/lifecycle/MutableLiveData;", "isLoading", "Lp20/a;", "d", "G", "setResultEvent", "e", "C", "displayDetailDrawable", "f", "getConfigChanged", "configChanged", "", "g", "F", "resolutionTypesLiveData", "i", ExifInterface.LONGITUDE_EAST, "originResolutionTypeLiveData", "kotlin.jvm.PlatformType", "k", "mDeiceIDMD5", "Lcom/tplink/libtapocameraapi/repo/ResolutionRepository;", "o", "Lcom/tplink/libtapocameraapi/repo/ResolutionRepository;", "mResolutionRepository", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "p", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "mCameraSettingRepository", "Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "q", "Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "liveVideoRepository", "Lio/reactivex/disposables/a;", "r", "Lio/reactivex/disposables/a;", "compositeDisposable", "", "s", "Ljava/util/List;", "resolutionTypes", "v", "Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "originalResolutionType", "Landroidx/databinding/ObservableField;", "w", "Landroidx/databinding/ObservableField;", "resolution", "x", "Z", "originalHDRStatus", "Landroidx/databinding/ObservableBoolean;", "y", "Landroidx/databinding/ObservableBoolean;", "K", "()Landroidx/databinding/ObservableBoolean;", "setSupportHdr", "(Landroidx/databinding/ObservableBoolean;)V", "isSupportHdr", "z", "I", "setVideoHdrSwitch", "videoHdrSwitch", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VideoQualityViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext cameraDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isLoading;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> setResultEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Drawable> displayDetailDrawable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> configChanged;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<ResolutionType>> resolutionTypesLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ResolutionType> originResolutionTypeLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String mDeiceIDMD5;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ResolutionRepository mResolutionRepository;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final CameraSettingRepository mCameraSettingRepository;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveVideoRepository liveVideoRepository;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final List<ResolutionType> resolutionTypes;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final ResolutionType originalResolutionType;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private ObservableField<ResolutionType> resolution;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean originalHDRStatus;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean isSupportHdr;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean videoHdrSwitch;

    /* JADX INFO: compiled from: VideoQualityViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61599a;

        static {
            int[] iArr = new int[ResolutionType.values().length];
            try {
                iArr[ResolutionType.HD_4M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResolutionType.HD_5M.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ResolutionType.HD_3M.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ResolutionType.HD_1080P.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ResolutionType.HD_720P.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ResolutionType.VGA_360P.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f61599a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoQualityViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        List<ResolutionType> resolutionTypes;
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        this.cameraDeviceContext = cameraDeviceContext;
        String simpleName = VideoQualityViewModel.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "VideoQualityViewModel::class.java.simpleName");
        this.tag = simpleName;
        this.isLoading = new MutableLiveData<>();
        this.setResultEvent = new MutableLiveData<>();
        this.displayDetailDrawable = new MutableLiveData<>();
        this.configChanged = new MutableLiveData<>();
        MutableLiveData<List<ResolutionType>> mutableLiveData = new MutableLiveData<>();
        this.resolutionTypesLiveData = mutableLiveData;
        MutableLiveData<ResolutionType> mutableLiveData2 = new MutableLiveData<>();
        this.originResolutionTypeLiveData = mutableLiveData2;
        String deviceIdMD5 = cameraDeviceContext.getDeviceIdMD5();
        this.mDeiceIDMD5 = deviceIdMD5;
        this.mResolutionRepository = (ResolutionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, ResolutionRepository.class);
        CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        this.mCameraSettingRepository = cameraSettingRepository;
        LiveVideoRepository liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, LiveVideoRepository.class);
        this.liveVideoRepository = liveVideoRepository;
        this.compositeDisposable = new io.reactivex.disposables.a();
        SettingsData settingsDataU0 = cameraSettingRepository.u0();
        if (settingsDataU0 == null || (resolutionTypes = settingsDataU0.getResolutionTypes()) == null) {
            resolutionTypes = null;
        } else {
            v.w(resolutionTypes, new Comparator() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return VideoQualityViewModel.L((ResolutionType) obj, (ResolutionType) obj2);
                }
            });
        }
        this.resolutionTypes = resolutionTypes;
        SettingsData settingsDataU02 = cameraSettingRepository.u0();
        ResolutionType resolutionType = settingsDataU02 != null ? settingsDataU02.getResolutionType() : null;
        this.originalResolutionType = resolutionType;
        this.resolution = new ObservableField<>();
        this.originalHDRStatus = liveVideoRepository.V();
        this.isSupportHdr = new ObservableBoolean(false);
        this.videoHdrSwitch = new ObservableBoolean(false);
        if (resolutionTypes != null) {
            mutableLiveData.postValue(resolutionTypes);
        }
        if (resolutionType != null) {
            mutableLiveData2.postValue(resolutionType);
            this.resolution.set(resolutionType);
        }
        this.isSupportHdr.set(liveVideoRepository.Y());
        this.videoHdrSwitch.set(liveVideoRepository.V());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int L(ResolutionType resolutionType, ResolutionType resolutionType2) {
        if (Integer.parseInt((String) StringsKt__StringsKt.m0(resolutionType.getValue(), new String[]{"*"}, false, 0, 6, null).get(0)) < Integer.parseInt((String) StringsKt__StringsKt.m0(resolutionType2.getValue(), new String[]{"*"}, false, 0, 6, null).get(0))) {
            return 1;
        }
        return Integer.parseInt((String) StringsKt__StringsKt.m0(resolutionType.getValue(), new String[]{"*"}, false, 0, 6, null).get(0)) > Integer.parseInt((String) StringsKt__StringsKt.m0(resolutionType2.getValue(), new String[]{"*"}, false, 0, 6, null).get(0)) ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(VideoQualityViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Drawable> C() {
        return this.displayDetailDrawable;
    }

    public final Drawable D(@DrawableRes int drawableRes) {
        return ContextCompat.getDrawable(getApplication(), drawableRes);
    }

    public final MutableLiveData<ResolutionType> E() {
        return this.originResolutionTypeLiveData;
    }

    public final MutableLiveData<List<ResolutionType>> F() {
        return this.resolutionTypesLiveData;
    }

    public final MutableLiveData<p20.a<Boolean>> G() {
        return this.setResultEvent;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final ObservableBoolean getVideoHdrSwitch() {
        return this.videoHdrSwitch;
    }

    public final MutableLiveData<Boolean> J() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final ObservableBoolean getIsSupportHdr() {
        return this.isSupportHdr;
    }

    public final void M() {
        q<Boolean> qVarN0 = this.liveVideoRepository.n0(this.videoHdrSwitch.get());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setHdr$1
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
                this.this$0.J().postValue(Boolean.TRUE);
            }
        };
        q<Boolean> qVarH = qVarN0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.k
            @Override // df0.g
            public final void accept(Object obj) {
                VideoQualityViewModel.N(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setHdr$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.G().postValue(new p20.a<>(Boolean.TRUE));
            }
        };
        q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.l
            @Override // df0.g
            public final void accept(Object obj) {
                VideoQualityViewModel.O(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setHdr$3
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
                this.this$0.G().postValue(new p20.a<>(Boolean.FALSE));
                this.this$0.getVideoHdrSwitch().set(!this.this$0.getVideoHdrSwitch().get());
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.m
            @Override // df0.g
            public final void accept(Object obj) {
                VideoQualityViewModel.P(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.n
            @Override // df0.a
            public final void run() {
                VideoQualityViewModel.Q(this.f61612a);
            }
        }).L0();
    }

    public final void R(final ResolutionType resolutionType) {
        if (resolutionType != null) {
            Boolean value = this.configChanged.getValue();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.j.c(value, bool)) {
                this.setResultEvent.postValue(new p20.a<>(bool));
                return;
            }
            if (!this.isSupportHdr.get()) {
                q<Boolean> qVarB = this.mResolutionRepository.B(resolutionType);
                final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setResolution$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                        invoke2(bool2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Boolean bool2) {
                        this.this$0.mCameraSettingRepository.u0().setResolutionType(resolutionType);
                        this.this$0.G().postValue(new p20.a<>(Boolean.TRUE));
                    }
                };
                df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.f
                    @Override // df0.g
                    public final void accept(Object obj) {
                        VideoQualityViewModel.T(lVar, obj);
                    }
                };
                final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setResolution$1$2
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
                        this.this$0.G().postValue(new p20.a<>(Boolean.FALSE));
                        qb0.a.f(this.this$0.getTag(), Log.getStackTraceString(th2));
                    }
                };
                this.compositeDisposable.c(qVarB.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.g
                    @Override // df0.g
                    public final void accept(Object obj) {
                        VideoQualityViewModel.U(lVar2, obj);
                    }
                }));
                return;
            }
            if (this.originalResolutionType == this.resolution.get()) {
                M();
                return;
            }
            q<Boolean> qVarB2 = this.mResolutionRepository.B(resolutionType);
            final VideoQualityViewModel$setResolution$1$4 videoQualityViewModel$setResolution$1$4 = new VideoQualityViewModel$setResolution$1$4(this);
            q<R> qVarP = qVarB2.P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.h
                @Override // df0.l
                public final Object apply(Object obj) {
                    return VideoQualityViewModel.V(videoQualityViewModel$setResolution$1$4, obj);
                }
            });
            final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setResolution$1$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                    invoke2(bool2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean bool2) {
                    this.this$0.mCameraSettingRepository.u0().setResolutionType(resolutionType);
                    this.this$0.G().postValue(new p20.a<>(Boolean.TRUE));
                }
            };
            df0.g gVar2 = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.i
                @Override // df0.g
                public final void accept(Object obj) {
                    VideoQualityViewModel.W(lVar3, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setResolution$1$6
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
                    this.this$0.G().postValue(new p20.a<>(Boolean.FALSE));
                    qb0.a.f(this.this$0.getTag(), Log.getStackTraceString(th2));
                }
            };
            this.compositeDisposable.c(qVarP.N0(gVar2, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.j
                @Override // df0.g
                public final void accept(Object obj) {
                    VideoQualityViewModel.S(lVar4, obj);
                }
            }));
        }
    }

    public final void X(ResolutionType resolutionType) {
        kotlin.jvm.internal.j.h(resolutionType, "resolutionType");
        if (this.resolutionTypes != null) {
            switch (a.f61599a[resolutionType.ordinal()]) {
                case 1:
                    this.displayDetailDrawable.setValue(D(R.drawable.video_quality_4mp));
                    break;
                case 2:
                    this.displayDetailDrawable.setValue(D(R.drawable.video_quality_4mp));
                    break;
                case 3:
                    this.displayDetailDrawable.setValue(D(R.drawable.video_quality_3mp));
                    break;
                case 4:
                    this.displayDetailDrawable.setValue(D(R.drawable.video_quality_1080));
                    break;
                case 5:
                    this.displayDetailDrawable.setValue(D(R.drawable.video_quality_720));
                    break;
                case 6:
                    this.displayDetailDrawable.setValue(D(R.mipmap.video_quality_360));
                    break;
                default:
                    this.displayDetailDrawable.setValue((this.resolutionTypes.size() < 1 || this.resolutionTypes.get(0) != ResolutionType.HD_3M) ? D(R.drawable.video_quality_1080) : D(R.drawable.video_quality_3mp));
                    break;
            }
            this.resolution.set(resolutionType);
            this.configChanged.setValue(Boolean.valueOf(resolutionType != this.originalResolutionType));
        }
    }

    public final void Y() {
        this.configChanged.setValue(Boolean.valueOf(this.videoHdrSwitch.get() != this.originalHDRStatus));
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.e();
    }
}
