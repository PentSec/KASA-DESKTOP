package com.tplink.iot.viewmodel.ipcamera.setting.video;

import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import java.util.ArrayList;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: SmartHLVideoQualityViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010N\u001a\u00020M\u0012\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0002J\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0006R\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\n \u0012*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010,\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R#\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.040-8\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R#\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.040-8\u0006¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u00102R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\b0-8\u0006¢\u0006\f\n\u0004\b;\u00100\u001a\u0004\b<\u00102R\u0017\u0010C\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\"\u0010H\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010@\u001a\u0004\bE\u0010B\"\u0004\bF\u0010GR\"\u0010L\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010@\u001a\u0004\bJ\u0010B\"\u0004\bK\u0010G¨\u0006S"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/video/SmartHLVideoQualityViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "resolutionType", "Lpf0/j;", "G", "", "drawableRes", "Landroid/graphics/drawable/Drawable;", "t", "B", "Lcom/tplink/libtpappcommonmedia/bean/stream/BitStreamType;", "bitStreamType", "y", "L", "H", "w", "Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "liveVideoRepository", "", "b", "Ljava/lang/String;", "deviceIdMD5", "c", "model", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "d", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "device", "Ljava/util/ArrayList;", "e", "Ljava/util/ArrayList;", "v", "()Ljava/util/ArrayList;", "hlQualityList", "f", "Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "z", "()Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "setSelectResolutionType", "(Lcom/tplink/libtapocameranetwork/model/ResolutionType;)V", "selectResolutionType", "Landroidx/lifecycle/MutableLiveData;", "", "g", "Landroidx/lifecycle/MutableLiveData;", "D", "()Landroidx/lifecycle/MutableLiveData;", "isLoading", "Lp20/a;", "i", "getSetResultEvent", "setResultEvent", "k", "u", "failedEvent", "o", "s", "displayDetailDrawable", "Landroidx/databinding/ObservableBoolean;", "p", "Landroidx/databinding/ObservableBoolean;", ExifInterface.LONGITUDE_EAST, "()Landroidx/databinding/ObservableBoolean;", "isSmartHqLqMode", "q", "F", "setSupportHdr", "(Landroidx/databinding/ObservableBoolean;)V", "isSupportHdr", "r", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "setVideoHdrSwitch", "videoHdrSwitch", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartHLVideoQualityViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LiveVideoRepository liveVideoRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String model;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ALCameraDevice device;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<ResolutionType> hlQualityList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ResolutionType selectResolutionType;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isLoading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> setResultEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> failedEvent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Drawable> displayDetailDrawable;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSmartHqLqMode;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean isSupportHdr;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean videoHdrSwitch;

    /* JADX INFO: compiled from: SmartHLVideoQualityViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61579a;

        static {
            int[] iArr = new int[ResolutionType.values().length];
            try {
                iArr[ResolutionType.HD_2_5K.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResolutionType.HD_5M.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ResolutionType.HD_4M.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ResolutionType.HD_3M.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ResolutionType.HD_1080P.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ResolutionType.HD_960P.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ResolutionType.HD_720P.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ResolutionType.VGA_360P.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f61579a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartHLVideoQualityViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        this.liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(cameraDeviceContext, LiveVideoRepository.class);
        this.deviceIdMD5 = cameraDeviceContext.getDeviceIdMD5();
        ALCameraDevice cameraDevice = cameraDeviceContext.getCameraDevice();
        this.model = cameraDevice != null ? cameraDevice.getModel() : null;
        this.device = cameraDeviceContext.getCameraDevice();
        this.hlQualityList = new ArrayList<>();
        this.isLoading = new MutableLiveData<>();
        this.setResultEvent = new MutableLiveData<>();
        this.failedEvent = new MutableLiveData<>();
        this.displayDetailDrawable = new MutableLiveData<>();
        this.isSmartHqLqMode = new ObservableBoolean(false);
        this.isSupportHdr = new ObservableBoolean(false);
        this.videoHdrSwitch = new ObservableBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(SmartHLVideoQualityViewModel this$0, BitStreamType streamType) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (streamType == null) {
            streamType = n40.a.b(this$0.deviceIdMD5);
        }
        kotlin.jvm.internal.j.g(streamType, "streamType");
        this$0.L(this$0.y(streamType));
    }

    private final void G(ResolutionType resolutionType) {
        this.selectResolutionType = resolutionType;
        if (this.hlQualityList.size() == 2) {
            if (resolutionType == this.hlQualityList.get(0)) {
                n40.a.e(this.deviceIdMD5, BitStreamType.MAIN_HD);
            } else if (resolutionType == this.hlQualityList.get(1)) {
                n40.a.e(this.deviceIdMD5, BitStreamType.MINOR_VGA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(SmartHLVideoQualityViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    private final Drawable t(@DrawableRes int drawableRes) {
        return ContextCompat.getDrawable(getApplication(), drawableRes);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final ObservableBoolean getVideoHdrSwitch() {
        return this.videoHdrSwitch;
    }

    public final void B() {
        this.isSmartHqLqMode.set(n40.a.c(this.deviceIdMD5));
        ResolutionType resolutionTypeM = this.liveVideoRepository.M();
        if (resolutionTypeM != null) {
            this.hlQualityList.add(resolutionTypeM);
        }
        ResolutionType resolutionTypeN = this.liveVideoRepository.N();
        if (resolutionTypeN != null) {
            this.hlQualityList.add(resolutionTypeN);
        }
        n40.a.a(this.deviceIdMD5, new w70.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.a
            @Override // w70.a
            public final void a(Object obj) {
                SmartHLVideoQualityViewModel.C(this.f61600a, (BitStreamType) obj);
            }
        });
        this.isSupportHdr.set(this.liveVideoRepository.Y());
        this.videoHdrSwitch.set(this.liveVideoRepository.V());
    }

    public final MutableLiveData<Boolean> D() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final ObservableBoolean getIsSmartHqLqMode() {
        return this.isSmartHqLqMode;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final ObservableBoolean getIsSupportHdr() {
        return this.isSupportHdr;
    }

    public final void H() {
        q<Boolean> qVarN0 = this.liveVideoRepository.n0(this.videoHdrSwitch.get());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.SmartHLVideoQualityViewModel$setHdr$1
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
                this.this$0.D().postValue(Boolean.TRUE);
            }
        };
        q<Boolean> qVarH = qVarN0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.b
            @Override // df0.g
            public final void accept(Object obj) {
                SmartHLVideoQualityViewModel.I(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.SmartHLVideoQualityViewModel$setHdr$2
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
                this.this$0.u().postValue(new p20.a<>(Boolean.TRUE));
                this.this$0.getVideoHdrSwitch().set(!this.this$0.getVideoHdrSwitch().get());
            }
        };
        qVarH.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.c
            @Override // df0.g
            public final void accept(Object obj) {
                SmartHLVideoQualityViewModel.J(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.d
            @Override // df0.a
            public final void run() {
                SmartHLVideoQualityViewModel.K(this.f61603a);
            }
        }).L0();
    }

    public final void L(ResolutionType resolutionType) {
        if (this.hlQualityList != null) {
            switch (resolutionType == null ? -1 : a.f61579a[resolutionType.ordinal()]) {
                case 1:
                    this.displayDetailDrawable.setValue(t(R.drawable.video_quality_4mp));
                    break;
                case 2:
                    this.displayDetailDrawable.setValue(t(R.drawable.video_quality_4mp));
                    break;
                case 3:
                    this.displayDetailDrawable.setValue(t(R.drawable.video_quality_4mp));
                    break;
                case 4:
                    this.displayDetailDrawable.setValue(t(R.drawable.video_quality_3mp));
                    break;
                case 5:
                    this.displayDetailDrawable.setValue(t(R.drawable.video_quality_1080));
                    break;
                case 6:
                    this.displayDetailDrawable.setValue(t(R.drawable.video_quality_720));
                    break;
                case 7:
                    this.displayDetailDrawable.setValue(t(R.drawable.video_quality_720));
                    break;
                case 8:
                    this.displayDetailDrawable.setValue(t(R.mipmap.video_quality_360));
                    break;
                default:
                    BitStreamType bitStreamTypeB = n40.a.b(this.deviceIdMD5);
                    kotlin.jvm.internal.j.g(bitStreamTypeB, "getDefaultBitStreamType(deviceIdMD5)");
                    if (bitStreamTypeB != BitStreamType.MAIN_HD) {
                        this.displayDetailDrawable.setValue(t(R.drawable.video_quality_720));
                    } else {
                        this.displayDetailDrawable.setValue(t(R.drawable.video_quality_4mp));
                    }
                    break;
            }
            G(resolutionType);
        }
    }

    public final MutableLiveData<Drawable> s() {
        return this.displayDetailDrawable;
    }

    public final MutableLiveData<p20.a<Boolean>> u() {
        return this.failedEvent;
    }

    public final ArrayList<ResolutionType> v() {
        return this.hlQualityList;
    }

    public final int w() {
        ALCameraDevice aLCameraDevice = this.device;
        return (aLCameraDevice != null && aLCameraDevice.isCamera() && this.device.getCameraComponent().hasBatteryComponent()) ? R.string.video_quality_battery_introduce : R.string.video_quality_introduction;
    }

    public final ResolutionType y(BitStreamType bitStreamType) {
        kotlin.jvm.internal.j.h(bitStreamType, "bitStreamType");
        if (BitStreamType.MAIN_HD == bitStreamType) {
            ResolutionType resolutionTypeM = this.liveVideoRepository.M();
            kotlin.jvm.internal.j.g(resolutionTypeM, "{\n            liveVideoR…VideoResolution\n        }");
            return resolutionTypeM;
        }
        ResolutionType resolutionTypeN = this.liveVideoRepository.N();
        kotlin.jvm.internal.j.g(resolutionTypeN, "{\n            liveVideoR…VideoResolution\n        }");
        return resolutionTypeN;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final ResolutionType getSelectResolutionType() {
        return this.selectResolutionType;
    }
}
