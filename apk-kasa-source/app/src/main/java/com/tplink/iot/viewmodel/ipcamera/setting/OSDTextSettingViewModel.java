package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.OsdRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.OsdInfoCache;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: OSDTextSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b8\u00109J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\n \r*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n \r*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070!8\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070!8\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010%R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102¨\u0006:"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/OSDTextSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "text", "D", "", "u", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "a", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "mDeiceIDMD5", "Lcom/tplink/libtapocameraapi/repo/CommonCameraRepository;", "c", "Lcom/tplink/libtapocameraapi/repo/CommonCameraRepository;", "mCommonCameraRepository", "Lcom/tplink/libtapocameraapi/repo/OsdRepository;", "d", "Lcom/tplink/libtapocameraapi/repo/OsdRepository;", "mOsdRepository", "Lcom/tplink/libtapocameranetwork/model/OsdInfoCache;", "e", "Lcom/tplink/libtapocameranetwork/model/OsdInfoCache;", "mCache", "Lio/reactivex/disposables/a;", "f", "Lio/reactivex/disposables/a;", "disposable", "Landroidx/lifecycle/MutableLiveData;", "g", "Landroidx/lifecycle/MutableLiveData;", "z", "()Landroidx/lifecycle/MutableLiveData;", "textLiveData", "i", "w", "finishLiveData", "k", "v", "errorLiveData", "o", "y", "loadingLiveData", "Landroidx/databinding/ObservableBoolean;", "p", "Landroidx/databinding/ObservableBoolean;", "isSupportOsdLogo", "q", "batCamOsdComponent", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OSDTextSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext cameraDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeiceIDMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CommonCameraRepository mCommonCameraRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OsdRepository mOsdRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private OsdInfoCache mCache;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.a disposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> textLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> finishLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> errorLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> loadingLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean isSupportOsdLogo;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean batCamOsdComponent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSDTextSettingViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        this.cameraDeviceContext = cameraDeviceContext;
        String deviceIdMD5 = cameraDeviceContext.getDeviceIdMD5();
        this.mDeiceIDMD5 = deviceIdMD5;
        this.mCommonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CommonCameraRepository.class);
        OsdRepository osdRepository = (OsdRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, OsdRepository.class);
        this.mOsdRepository = osdRepository;
        this.mCache = osdRepository.getOsdInfoCache();
        this.disposable = new io.reactivex.disposables.a();
        this.textLiveData = new MutableLiveData<>(this.mCache.getName());
        this.finishLiveData = new MutableLiveData<>();
        this.errorLiveData = new MutableLiveData<>();
        this.loadingLiveData = new MutableLiveData<>();
        this.isSupportOsdLogo = new ObservableBoolean(false);
        this.batCamOsdComponent = new ObservableBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void A() {
        io.reactivex.disposables.a aVar = this.disposable;
        ze0.q<CameraComponent> qVarV1 = this.mCommonCameraRepository.V1();
        final yf0.l<CameraComponent, pf0.j> lVar = new yf0.l<CameraComponent, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.OSDTextSettingViewModel$init$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CameraComponent cameraComponent) {
                invoke2(cameraComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CameraComponent cameraComponent) {
                this.this$0.batCamOsdComponent.set(cameraComponent.hasComponent(ComponentType.BAT_CAM_OSD));
                this.this$0.isSupportOsdLogo.set(cameraComponent.isSupportOsdLogo());
            }
        };
        df0.g<? super CameraComponent> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.fe
            @Override // df0.g
            public final void accept(Object obj) {
                OSDTextSettingViewModel.B(lVar, obj);
            }
        };
        final OSDTextSettingViewModel$init$2 oSDTextSettingViewModel$init$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.OSDTextSettingViewModel$init$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        aVar.c(qVarV1.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ge
            @Override // df0.g
            public final void accept(Object obj) {
                OSDTextSettingViewModel.C(oSDTextSettingViewModel$init$2, obj);
            }
        }));
    }

    public final void D(final String text) {
        kotlin.jvm.internal.j.h(text, "text");
        final OsdInfoCache osdInfoCache = this.mCache;
        OsdRepository mOsdRepository = this.mOsdRepository;
        if (mOsdRepository != null) {
            kotlin.jvm.internal.j.g(mOsdRepository, "mOsdRepository");
            this.loadingLiveData.postValue(Boolean.TRUE);
            io.reactivex.disposables.a aVar = this.disposable;
            boolean z11 = this.batCamOsdComponent.get();
            OptionSwitch enable = osdInfoCache.getEnable();
            OptionSwitch optionSwitch = OptionSwitch.ON;
            ze0.q<Boolean> qVarT = mOsdRepository.T(z11, enable == optionSwitch, osdInfoCache.getTextEnable() == optionSwitch, text, this.isSupportOsdLogo.get());
            final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.OSDTextSettingViewModel$save$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    osdInfoCache.setName(text);
                    this.y().postValue(Boolean.FALSE);
                    this.w().postValue(Boolean.TRUE);
                }
            };
            df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.he
                @Override // df0.g
                public final void accept(Object obj) {
                    OSDTextSettingViewModel.E(lVar, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.OSDTextSettingViewModel$save$1$1$2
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
                    this.this$0.y().postValue(Boolean.FALSE);
                    this.this$0.v().postValue(Boolean.TRUE);
                }
            };
            aVar.c(qVarT.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ie
                @Override // df0.g
                public final void accept(Object obj) {
                    OSDTextSettingViewModel.F(lVar2, obj);
                }
            }));
        }
    }

    public final boolean u(String text) {
        kotlin.jvm.internal.j.h(text, "text");
        String str = this.batCamOsdComponent.get() ? "1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ- :,_" : "1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ- ";
        int length = text.length();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            String strSubstring = text.substring(i11, i12);
            kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            if (!StringsKt__StringsKt.F(str, strSubstring, false, 2, null)) {
                return false;
            }
            i11 = i12;
        }
        return true;
    }

    public final MutableLiveData<Boolean> v() {
        return this.errorLiveData;
    }

    public final MutableLiveData<Boolean> w() {
        return this.finishLiveData;
    }

    public final MutableLiveData<Boolean> y() {
        return this.loadingLiveData;
    }

    public final MutableLiveData<String> z() {
        return this.textLiveData;
    }
}
