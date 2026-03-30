package com.tplink.iot.viewmodel.smart.taskdevice.hub;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bg0.d;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import com.tplink.libtapocameranetwork.model.camerahub.SirenVolume;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import df0.g;
import fg0.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: CameraHubControlViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b;\u0010<J\u0018\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J1\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u0006J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0014R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0!8\u0006¢\u0006\f\n\u0004\b2\u0010$\u001a\u0004\b3\u0010&R\u0011\u00108\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/iot/viewmodel/smart/taskdevice/hub/CameraHubControlViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "", "types", "s", "Lpf0/j;", "C", "sirenType", "volume", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "D", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "w", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusParams;", "params", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;", "B", "Lcom/tplink/iot/cloud/bean/thing/params/ThingServiceParams;", "q", "r", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "a", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "mCameraDeviceContext", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "b", "Lbg0/d;", "t", "()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "mSettingRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "c", "Landroidx/lifecycle/LiveData;", "z", "()Landroidx/lifecycle/LiveData;", "sirenTypeListLiveData", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "d", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "u", "()Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "sirenConfig", "Landroidx/lifecycle/MutableLiveData;", "e", "Landroidx/lifecycle/MutableLiveData;", "mSirenConfigLiveData", "f", "v", "sirenConfigLiveData", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "isDeviceOnline", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubControlViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f62310g = {m.h(new PropertyReference1Impl(CameraHubControlViewModel.class, "mSettingRepository", "getMSettingRepository()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext mCameraDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d mSettingRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SirenTypeList> sirenTypeListLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SirenConfig sirenConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SirenConfig> mSirenConfigLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SirenConfig> sirenConfigLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/smart/taskdevice/hub/CameraHubControlViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, CameraHubSettingRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CameraHubSettingRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(TPCameraDeviceContext tPCameraDeviceContext) {
            ?? B = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CameraHubSettingRepository.class);
            kotlin.jvm.internal.j.g(B, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = B;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraHubSettingRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubControlViewModel(Application application, TPCameraDeviceContext mCameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(mCameraDeviceContext, "mCameraDeviceContext");
        this.mCameraDeviceContext = mCameraDeviceContext;
        this.mSettingRepository = new a(mCameraDeviceContext);
        LiveData<SirenTypeList> liveDataP0 = t().P0();
        this.sirenTypeListLiveData = liveDataP0;
        SirenTypeList value = liveDataP0.getValue();
        SirenConfig sirenConfig = new SirenConfig(s(value != null ? value.getSirenTypeList() : null), SirenVolume.HIGH.getValue(), 300);
        this.sirenConfig = sirenConfig;
        MutableLiveData<SirenConfig> mutableLiveData = new MutableLiveData<>(sirenConfig);
        this.mSirenConfigLiveData = mutableLiveData;
        this.sirenConfigLiveData = mutableLiveData;
    }

    private final void C() {
        this.mSirenConfigLiveData.postValue(this.sirenConfig);
    }

    public static /* synthetic */ void E(CameraHubControlViewModel cameraHubControlViewModel, String str, String str2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            num = null;
        }
        cameraHubControlViewModel.D(str, str2, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String s(List<String> types) {
        Object next;
        if (types != null) {
            Iterator<T> it = types.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.j.c((String) next, "Doorbell Ring 1")) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return str;
            }
        }
        String str2 = types != null ? (String) CollectionsKt___CollectionsKt.N(types) : null;
        return str2 == null ? "Doorbell Ring 1" : str2;
    }

    private final CameraHubSettingRepository t() {
        return (CameraHubSettingRepository) this.mSettingRepository.getValue(this, f62310g[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final boolean A() {
        ALCameraDevice ioTDevice = this.mCameraDeviceContext.getIoTDevice();
        return ioTDevice != null && ioTDevice.isOnline();
    }

    public final q<SetSirenStatusResult> B(SirenStatusParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return t().S0(params);
    }

    public final void D(String sirenType, String volume, Integer duration) {
        if (sirenType != null) {
            this.sirenConfig.setSirenType(sirenType);
        }
        if (volume != null) {
            this.sirenConfig.setVolume(volume);
        }
        if (duration != null) {
            this.sirenConfig.setDuration(duration.intValue());
        }
        C();
    }

    public final ThingServiceParams q() {
        String str;
        List<String> sirenTypeList;
        com.google.gson.j jVar = new com.google.gson.j();
        SirenTypeList value = this.sirenTypeListLiveData.getValue();
        if (value == null || (sirenTypeList = value.getSirenTypeList()) == null || (str = (String) CollectionsKt___CollectionsKt.N(sirenTypeList)) == null) {
            str = "";
        }
        jVar.r("type", str);
        jVar.r("volume", AlarmVolume.MUTE.getValue());
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, 0);
        return new ThingServiceParams("ring", jVar);
    }

    public final ThingServiceParams r() {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", this.sirenConfig.getSirenType());
        jVar.r("volume", this.sirenConfig.getVolume());
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(this.sirenConfig.getDuration()));
        return new ThingServiceParams("ring", jVar);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final SirenConfig getSirenConfig() {
        return this.sirenConfig;
    }

    public final LiveData<SirenConfig> v() {
        return this.sirenConfigLiveData;
    }

    public final void w() {
        if (t().P0().getValue() == null) {
            q<SirenTypeList> qVarM0 = t().M0();
            final l<SirenTypeList, pf0.j> lVar = new l<SirenTypeList, pf0.j>() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.hub.CameraHubControlViewModel$getSirenTypeList$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(SirenTypeList sirenTypeList) {
                    invoke2(sirenTypeList);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SirenTypeList sirenTypeList) {
                    if (this.this$0.getSirenConfig().getSirenType().length() == 0) {
                        this.this$0.getSirenConfig().setSirenType(this.this$0.s(sirenTypeList.getSirenTypeList()));
                    }
                }
            };
            qVarM0.G(new g() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.hub.a
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraHubControlViewModel.y(lVar, obj);
                }
            }).L0();
        }
    }

    public final LiveData<SirenTypeList> z() {
        return this.sirenTypeListLiveData;
    }
}
