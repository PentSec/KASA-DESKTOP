package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.DetectionSettingRepository;
import com.tplink.libtapocameraapi.repo.LdcDianoseSettingRepository;
import com.tplink.libtapocameraapi.repo.SdCardRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.AllDetectionsSetting;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.HardDiskInfo;
import com.tplink.libtapocameranetwork.model.MultiChildCameraSDCardInfos;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SDCardFormatStatus;
import com.tplink.libtapocameranetwork.model.SdCardFormatProgress;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.SingleChildCameraSDCardInfo;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes5.dex */
public class StoreManageViewModel extends AndroidViewModel {
    private io.reactivex.disposables.a A;
    public MutableLiveData<Integer> B;
    private int H;
    private final DeviceModel I;
    public MutableLiveData<p20.a<Boolean>> L;
    public MutableLiveData<p20.a<String>> M;
    public Float M1;
    public final MutableLiveData<p20.a<String>> P;
    public final MutableLiveData<Boolean> Q;
    public Float V1;
    public final MutableLiveData<p20.a<Boolean>> W;
    private TPCameraDeviceContext X;
    private String Y;

    @Nullable
    private final CameraSettingRepository Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f60285b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final SdCardRepository f60286b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private RecordPlanInfo f60287b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f60288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f60289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f60290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f60291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f60292g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableField<String> f60293i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final CommonCameraRepository f60294i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public boolean f60295i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableField<String> f60296k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableInt f60297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<String> f60298p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private final CameraHubSettingRepository f60299p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final DetectionSettingRepository f60300p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f60301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f60302r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableBoolean f60303s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableField<Drawable> f60304v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private LdcDianoseSettingRepository f60305v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableField<SdCardStatus> f60306w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f60307x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public boolean f60308x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f60309y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public boolean f60310y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f60311z;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            StoreManageViewModel.this.f60284a.set(false);
        }
    }

    class b implements df0.l<Response<RecordPlanInfo>, ze0.q<Response>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60313a;

        b(boolean z11) {
            this.f60313a = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.q<Response> apply(@NonNull Response<RecordPlanInfo> response) throws Exception {
            RecordPlanInfo result = response.getResult();
            result.setEnabled(OptionSwitch.fromBoolean(this.f60313a).getRaw());
            return StoreManageViewModel.this.f60286b1.U(result);
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            StoreManageViewModel storeManageViewModel = StoreManageViewModel.this;
            storeManageViewModel.P.postValue(new p20.a<>(storeManageViewModel.getApplication().getString(R.string.general_failed)));
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            StoreManageViewModel.this.f60284a.set(false);
        }
    }

    class e implements df0.l<Response<RecordPlanInfo>, ze0.t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SdCardRepository f60317a;

        e(SdCardRepository sdCardRepository) {
            this.f60317a = sdCardRepository;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<?> apply(Response<RecordPlanInfo> response) throws Exception {
            RecordPlanInfo result = response.getResult();
            if (StoreManageViewModel.this.f60306w.get() != SdCardStatus.FULL || !OptionSwitch.isOn(result.getEnabled()) || StoreManageViewModel.this.f60302r.get()) {
                return ze0.q.h0(Boolean.FALSE);
            }
            result.setEnabled(OptionSwitch.OFF.getRaw());
            return this.f60317a.U(result);
        }
    }

    class f implements df0.l<CameraComponent, ze0.t<? extends Boolean>> {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean c(AllDetectionsSetting allDetectionsSetting) throws Exception {
            return Boolean.TRUE;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends Boolean> apply(CameraComponent cameraComponent) throws Exception {
            return StoreManageViewModel.this.f60300p1.X1(cameraComponent).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.yg
                @Override // df0.l
                public final Object apply(Object obj) {
                    return StoreManageViewModel.f.c((AllDetectionsSetting) obj);
                }
            });
        }
    }

    class g implements df0.l<CameraComponent, ze0.t<Boolean>> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(@NonNull CameraComponent cameraComponent) throws Exception {
            return cameraComponent.hasComponent(ComponentType.DIAGNOSE) ? StoreManageViewModel.this.f60305v1.b0(false) : ze0.q.h0(Boolean.FALSE);
        }
    }

    class h implements df0.a {
        h() {
        }

        @Override // df0.a
        public void run() throws Exception {
            StoreManageViewModel.this.f60284a.set(false);
        }
    }

    class i implements df0.g<Response<MultiChildCameraSDCardInfos>> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Response<MultiChildCameraSDCardInfos> response) throws Exception {
            if (response != null) {
                StoreManageViewModel storeManageViewModel = StoreManageViewModel.this;
                storeManageViewModel.f60295i2 = true;
                storeManageViewModel.f60286b1.f66173b.postValue(response.getResult());
                StoreManageViewModel.this.F0(response.getResult());
            }
        }
    }

    class j implements df0.a {
        j() {
        }

        @Override // df0.a
        public void run() throws Exception {
            StoreManageViewModel.this.f60284a.set(false);
        }
    }

    class k implements df0.g<Throwable> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            StoreManageViewModel storeManageViewModel = StoreManageViewModel.this;
            storeManageViewModel.P.postValue(new p20.a<>(storeManageViewModel.getApplication().getString(R.string.general_failed)));
        }
    }

    class l implements df0.g<Throwable> {
        l() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            StoreManageViewModel storeManageViewModel = StoreManageViewModel.this;
            storeManageViewModel.P.postValue(new p20.a<>(storeManageViewModel.getApplication().getString(R.string.general_failed)));
        }
    }

    class m implements df0.g<Response<EmptyMap>> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Response<EmptyMap> response) throws Exception {
            StoreManageViewModel.this.f60286b1.f66174c.postValue("0 KB");
        }
    }

    class n implements df0.a {
        n() {
        }

        @Override // df0.a
        public void run() throws Exception {
            StoreManageViewModel.this.f60284a.set(false);
        }
    }

    class o implements df0.g<Throwable> {
        o() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            StoreManageViewModel storeManageViewModel = StoreManageViewModel.this;
            storeManageViewModel.P.postValue(new p20.a<>(storeManageViewModel.getApplication().getString(R.string.general_failed)));
        }
    }

    public StoreManageViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        boolean z11 = false;
        this.f60284a = new ObservableBoolean(false);
        this.f60285b = ContextCompat.getDrawable(getApplication(), 2131235574);
        this.f60288c = ContextCompat.getDrawable(getApplication(), 2131235573);
        this.f60289d = ContextCompat.getDrawable(getApplication(), R.drawable.sd_loop);
        this.f60290e = ContextCompat.getDrawable(getApplication(), R.drawable.sd_unformatted);
        this.f60291f = ContextCompat.getDrawable(getApplication(), 2131235578);
        this.f60292g = ContextCompat.getDrawable(getApplication(), 2131235572);
        this.f60293i = new ObservableField<>();
        this.f60296k = new ObservableField<>();
        this.f60297o = new ObservableInt();
        this.f60298p = new ObservableField<>();
        this.f60301q = new ObservableBoolean(false);
        this.f60302r = new ObservableBoolean(false);
        this.f60303s = new ObservableBoolean(true);
        this.f60304v = new ObservableField<>();
        this.f60306w = new ObservableField<>();
        this.f60307x = new ObservableBoolean();
        this.f60309y = new ObservableBoolean(false);
        this.f60311z = new ObservableBoolean(true);
        this.A = new io.reactivex.disposables.a();
        this.B = new MutableLiveData<>();
        this.H = 0;
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>(Boolean.FALSE);
        this.W = new MediatorLiveData();
        Float fValueOf = Float.valueOf(0.0f);
        this.M1 = fValueOf;
        this.V1 = fValueOf;
        this.f60295i2 = false;
        this.X = tPCameraDeviceContext;
        this.Y = tPCameraDeviceContext.getDeviceIdMD5();
        if (tPCameraDeviceContext.getIoTDevice() != null && tPCameraDeviceContext.getIoTDevice().isCameraHub()) {
            z11 = true;
        }
        this.f60308x1 = z11;
        this.f60310y1 = tPCameraDeviceContext.isSubDevice();
        if (this.f60308x1) {
            this.Z = null;
            this.f60299p0 = (CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.Y, CameraHubSettingRepository.class);
        } else {
            this.Z = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.Y, CameraSettingRepository.class);
            this.f60299p0 = null;
        }
        this.f60286b1 = (SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.Y, SdCardRepository.class);
        this.f60294i1 = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.Y, CommonCameraRepository.class);
        this.f60300p1 = (DetectionSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.Y, DetectionSettingRepository.class);
        this.I = tPCameraDeviceContext.getIoTDevice() != null ? DeviceModel.fromValue(tPCameraDeviceContext.getIoTDevice().getDeviceModel()) : DeviceModel.CAMERA_C100;
        this.f60305v1 = (LdcDianoseSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.Y, LdcDianoseSettingRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(boolean z11, Throwable th2) throws Exception {
        SdCardInfoCache sdCardInfoCacheA0 = a0();
        if (sdCardInfoCacheA0 != null) {
            sdCardInfoCacheA0.setLoopEnable(!z11);
        }
        this.P.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        this.f60302r.notifyChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60284a.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0() throws Exception {
        this.f60284a.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0(Throwable th2) throws Exception {
        this.P.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0(MultiChildCameraSDCardInfos multiChildCameraSDCardInfos) {
        for (SingleChildCameraSDCardInfo singleChildCameraSDCardInfo : multiChildCameraSDCardInfos.getDeviceList()) {
            ((SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(ac0.a.h(singleChildCameraSDCardInfo.getDeviceId()), SdCardRepository.class)).f66174c.postValue(singleChildCameraSDCardInfo.getUsedSpace());
        }
    }

    private void M0(@NonNull SdCardInfoCache sdCardInfoCache) {
        String totalSpace = sdCardInfoCache.getTotalSpace();
        String usedSpace = sdCardInfoCache.getUsedSpace();
        if (this.f60302r.get()) {
            this.f60298p.set(getApplication().getString(R.string.setting_loop_enable) + MqttTopic.TOPIC_LEVEL_SEPARATOR + totalSpace);
            return;
        }
        this.f60298p.set(usedSpace + MqttTopic.TOPIC_LEVEL_SEPARATOR + totalSpace);
    }

    @Nullable
    private SdCardInfoCache a0() {
        CameraHubSettingRepository cameraHubSettingRepository = this.f60299p0;
        if (cameraHubSettingRepository != null) {
            return cameraHubSettingRepository.getSettingsData().getSdCardInfoCache();
        }
        CameraSettingRepository cameraSettingRepository = this.Z;
        if (cameraSettingRepository != null) {
            return cameraSettingRepository.u0().getSdCardInfoCache();
        }
        return null;
    }

    private void f0() {
        SdCardInfoCache sdCardInfoCacheA0 = a0();
        if (sdCardInfoCacheA0 != null) {
            this.M1 = Float.valueOf(SdCardRepository.Q(sdCardInfoCacheA0.getTotalSpace()));
            this.V1 = Float.valueOf(SdCardRepository.Q(sdCardInfoCacheA0.getFreeSpace()));
        }
        if (sdCardInfoCacheA0 != null) {
            this.f60309y.set("dilatant_suspect".equals(sdCardInfoCacheA0.getDetectStatus()));
            this.f60306w.set(sdCardInfoCacheA0.getStatus());
            this.f60311z.set(SdCardStatus.OFFLINE.equals(this.f60306w.get()));
            if (this.f60309y.get()) {
                this.f60304v.set(this.f60292g);
                String totalSpace = sdCardInfoCacheA0.getTotalSpace();
                String usedSpace = sdCardInfoCacheA0.getUsedSpace();
                qb0.a.f("SDCardManage", "total space:" + totalSpace);
                qb0.a.f("SDCardManage", "used space:" + usedSpace);
                this.f60307x.set(false);
                this.f60302r.set(false);
                M0(sdCardInfoCacheA0);
            } else if (SdCardStatus.UNFORMATTED.equals(this.f60306w.get())) {
                this.W.postValue(new p20.a<>(Boolean.TRUE));
                this.f60293i.set(getApplication().getString(R.string.setting_storage_unformatted));
                this.f60296k.set(getApplication().getString(R.string.setting_storage_unformatted_tips));
                this.f60298p.set(getApplication().getString(R.string.setting_no_data));
                this.f60304v.set(this.f60290e);
                this.f60307x.set(false);
            } else if (SdCardStatus.ABNORMAL.equals(this.f60306w.get())) {
                this.f60293i.set(getApplication().getString(R.string.setting_storage_unidentified));
                this.f60296k.set(getApplication().getString(R.string.setting_storage_unidentified_message));
                this.f60298p.set(getApplication().getString(R.string.setting_no_data));
                this.f60304v.set(this.f60291f);
                this.f60307x.set(false);
            } else {
                String totalSpace2 = sdCardInfoCacheA0.getTotalSpace();
                String usedSpace2 = sdCardInfoCacheA0.getUsedSpace();
                qb0.a.f("SDCardManage", "total space:" + totalSpace2);
                qb0.a.f("SDCardManage", "used space:" + usedSpace2);
                this.f60307x.set(true);
                this.f60297o.set(this.f60286b1.F(usedSpace2, totalSpace2));
                if (TextUtils.equals(totalSpace2, usedSpace2)) {
                    this.f60306w.set(SdCardStatus.FULL);
                }
                qb0.a.f("SDCardManage", "currentStatus: " + this.f60306w.get());
                if (SdCardStatus.NORMAL.equals(this.f60306w.get())) {
                    if (TextUtils.equals(sdCardInfoCacheA0.getFreeSpace(), "0B")) {
                        this.f60293i.set(getApplication().getString(R.string.setting_storage_not_enough_storage));
                        this.f60296k.set(getApplication().getString(R.string.setting_storage_lack_message));
                        this.f60304v.set(this.f60288c);
                    } else {
                        this.f60293i.set(getApplication().getString(R.string.device_setting_good));
                        this.f60296k.set(null);
                        this.f60304v.set(this.f60285b);
                    }
                } else if (SdCardStatus.FULL.equals(this.f60306w.get())) {
                    this.f60293i.set(getApplication().getString(R.string.setting_storage_not_enough_storage));
                    this.f60296k.set(getApplication().getString(R.string.setting_storage_lack_message));
                    this.f60304v.set(this.f60288c);
                } else if (SdCardStatus.FORMATTING.equals(this.f60306w.get())) {
                    this.f60296k.set(getApplication().getString(R.string.device_setting_formatting));
                    this.f60301q.set(true);
                    this.B.postValue(0);
                    Z();
                } else if (SdCardStatus.INSUFFICIENT.equals(this.f60306w.get())) {
                    this.f60304v.set(this.f60288c);
                }
                if (this.f60302r.get()) {
                    this.f60304v.set(this.f60289d);
                    this.f60293i.set(getApplication().getString(R.string.setting_loop_enable));
                    this.f60296k.set(null);
                }
                M0(sdCardInfoCacheA0);
            }
        }
        if (this.f60311z.get()) {
            H0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60284a.set(true);
        this.A.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0() throws Exception {
        this.f60284a.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Boolean bool) throws Exception {
        qb0.a.f("SDCardManage", "Format request success, try to get format process:");
        this.f60301q.set(true);
        SdCardInfoCache sdCardInfoCacheA0 = a0();
        if (sdCardInfoCacheA0 != null) {
            sdCardInfoCacheA0.setStatus(SdCardStatus.FORMATTING);
        }
        Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(Throwable th2) throws Exception {
        qb0.a.f("SDCardManage", "Format request failed");
        this.L.postValue(new p20.a<>(Boolean.FALSE));
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(Response response) throws Exception {
        qb0.a.f("SDCardManage", "Format request success, try to get format process:");
        h0(this.f60308x1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(Throwable th2) throws Exception {
        this.P.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(Throwable th2) throws Exception {
        qb0.a.f("SDCardManage", "Get process failed");
        this.L.postValue(new p20.a<>(Boolean.FALSE));
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q0() throws Exception {
        return this.H >= 100 || !this.f60301q.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(SdCardFormatProgress sdCardFormatProgress) throws Exception {
        if (SDCardFormatStatus.FAILED == SDCardFormatStatus.fromString(sdCardFormatProgress.getResult())) {
            qb0.a.f("SDCardManage", "Get failed status");
            this.L.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        int i11 = Integer.parseInt(sdCardFormatProgress.getPercent());
        this.H = i11;
        this.B.postValue(Integer.valueOf(i11));
        qb0.a.f("SDCardManage", "progress =======>" + this.H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean s0(HardDiskInfo hardDiskInfo, Response response, Boolean bool) throws Exception {
        this.f60287b2 = (RecordPlanInfo) response.getResult();
        return Boolean.valueOf(SdCardStatus.FULL.getRaw().equals(hardDiskInfo.getStatus()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t t0(Boolean bool) throws Exception {
        if (!bool.booleanValue() || this.f60302r.get()) {
            this.Q.postValue(Boolean.FALSE);
            return ze0.q.h0(Boolean.TRUE);
        }
        this.f60287b2.setEnabled(OptionSwitch.OFF.getRaw());
        this.Q.postValue(Boolean.TRUE);
        return this.f60286b1.U(this.f60287b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(Throwable th2) throws Exception {
        this.P.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0() throws Exception {
        this.f60284a.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t w0(CameraComponent cameraComponent) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (ComponentBean componentBean : cameraComponent.getComponentList()) {
            if (ComponentType.SD_CARD.getComponentName().equals(componentBean.getName())) {
                arrayList.add(componentBean);
            } else if (ComponentType.RECORD.getComponentName().equals(componentBean.getName())) {
                arrayList.add(componentBean);
            } else if (ComponentType.HUB_RECORD.getComponentName().equals(componentBean.getName())) {
                arrayList.add(componentBean);
            }
        }
        CameraHubSettingRepository cameraHubSettingRepository = this.f60299p0;
        if (cameraHubSettingRepository != null) {
            return cameraHubSettingRepository.y0(new CameraComponent(arrayList));
        }
        CameraSettingRepository cameraSettingRepository = this.Z;
        return cameraSettingRepository != null ? cameraSettingRepository.B0(new CameraComponent(arrayList)) : ze0.q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60284a.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0() throws Exception {
        this.f60284a.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(boolean z11, Boolean bool) throws Exception {
        SdCardInfoCache sdCardInfoCacheA0 = a0();
        if (sdCardInfoCacheA0 != null) {
            sdCardInfoCacheA0.setLoopEnable(z11);
        }
        d0();
    }

    public ze0.q<Boolean> G0() {
        return this.f60294i1.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pg
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f61379a.w0((CameraComponent) obj);
            }
        });
    }

    public void H0(boolean z11) {
        if (this.f60308x1) {
            qo.c.f(this.Y, z11);
            return;
        }
        ALCameraDevice ioTDevice = this.X.getIoTDevice();
        if (ioTDevice != null) {
            qo.c.f(ioTDevice.getParentDeviceIDMD5(), z11);
        }
    }

    public void I0(String str) {
        this.Y = str;
    }

    public void J0(final boolean z11) {
        this.A.c(this.f60286b1.T(z11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.kg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61231a.x0((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.lg
            @Override // df0.a
            public final void run() throws Exception {
                this.f61249a.y0();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.mg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61269a.z0(z11, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.og
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61310a.A0(z11, (Throwable) obj);
            }
        }));
    }

    @SuppressLint({"CheckResult"})
    public void K0(boolean z11) {
        this.f60284a.set(true);
        RecordPlanInfo recordPlanInfo = this.f60287b2;
        if (recordPlanInfo == null) {
            this.f60286b1.G().P(new b(z11)).A(new a()).E(new o()).L0();
        } else {
            recordPlanInfo.setEnabled(OptionSwitch.fromBoolean(z11).getRaw());
            this.f60286b1.U(this.f60287b2).A(new d()).E(new c()).L0();
        }
        if (!z11 || this.Z == null) {
            return;
        }
        n20.w wVarC1 = CameraSettingRepository.C1(this.f60287b2);
        if (this.Z.H0(wVarC1) && this.Z.K0(wVarC1)) {
            this.M.postValue(new p20.a<>("both"));
            return;
        }
        if (this.Z.H0(wVarC1)) {
            this.M.postValue(new p20.a<>("detect"));
        } else if (this.Z.K0(wVarC1)) {
            this.M.postValue(new p20.a<>("record"));
        } else {
            this.M.postValue(new p20.a<>("empty"));
        }
    }

    public void L0() {
        int i11 = c0() ? 2 : 1;
        CameraSettingRepository cameraSettingRepository = this.Z;
        this.A.c(cameraSettingRepository.E1(cameraSettingRepository.z0(i11)).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.gg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61143a.B0((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.hg
            @Override // df0.a
            public final void run() throws Exception {
                this.f61163a.C0();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ig
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                StoreManageViewModel.D0((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.jg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61208a.E0((Throwable) obj);
            }
        }));
    }

    public void P(String str) {
        this.f60284a.set(true);
        this.f60286b1.S(str).A(new n()).G(new m()).E(new l()).L0();
    }

    public ze0.q<Boolean> Q() {
        CameraSettingRepository cameraSettingRepository = this.Z;
        return cameraSettingRepository != null ? cameraSettingRepository.F1(false).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.vg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61565a.j0((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.wg
            @Override // df0.a
            public final void run() throws Exception {
                this.f61631a.k0();
            }
        }).E(new bb.d()) : ze0.q.h0(Boolean.FALSE);
    }

    public void R() {
        this.A.dispose();
        this.A.e();
        this.A = new io.reactivex.disposables.a();
    }

    public void S() {
        this.B.postValue(0);
        this.A.c(this.f60286b1.E().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.eg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60967a.l0((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.fg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60986a.m0((Throwable) obj);
            }
        }));
    }

    public void T(String str) {
        this.f60284a.set(true);
        this.A.c(this.f60286b1.S(str).A(new h()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.xg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61650a.n0((Response) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.dg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60951a.o0((Throwable) obj);
            }
        }));
    }

    public boolean U() {
        if (this.f60308x1) {
            return qo.c.d(this.Y);
        }
        ALCameraDevice ioTDevice = this.X.getIoTDevice();
        if (ioTDevice != null) {
            return qo.c.d(ioTDevice.getParentDeviceIDMD5());
        }
        return true;
    }

    public MutableLiveData<MultiChildCameraSDCardInfos> V() {
        return this.f60286b1.f66173b;
    }

    public String W() {
        return this.Y;
    }

    @NonNull
    public DeviceModel X() {
        return this.I;
    }

    public MutableLiveData<Boolean> Y(String str) {
        return ((SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, SdCardRepository.class)).f66175d;
    }

    public void Z() {
        this.A.c(this.f60286b1.J().R0(jf0.a.c()).q(1L, TimeUnit.SECONDS).w0(new df0.e() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.sg
            @Override // df0.e
            public final boolean a() {
                return this.f61487a.q0();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.tg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61532a.r0((SdCardFormatProgress) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ug
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61551a.p0((Throwable) obj);
            }
        }));
    }

    public MutableLiveData<String> b0(String str) {
        return ((SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, SdCardRepository.class)).f66174c;
    }

    public boolean c0() {
        CameraSettingRepository cameraSettingRepository = this.Z;
        if (cameraSettingRepository != null) {
            return cameraSettingRepository.I0();
        }
        return false;
    }

    public void d0() {
        SdCardInfoCache sdCardInfoCacheA0 = a0();
        if (sdCardInfoCacheA0 != null) {
            this.f60302r.set(sdCardInfoCacheA0.getLoopEnable());
        }
        this.f60303s.set(true);
        f0();
    }

    public void e0(String str) {
        SdCardRepository sdCardRepository = (SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, SdCardRepository.class);
        sdCardRepository.G().R0(jf0.a.c()).P(new e(sdCardRepository)).E(new bb.d()).o0(bf0.a.a()).L0();
    }

    @SuppressLint({"CheckResult"})
    public void g0() {
        this.f60284a.set(true);
        ze0.q.n1(this.f60286b1.H(), this.f60286b1.G(), this.f60294i1.V1().P(new f()), new df0.h() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.cg
            @Override // df0.h
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.f60879a.s0((HardDiskInfo) obj, (Response) obj2, (Boolean) obj3);
            }
        }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ng
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f61290a.t0((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61449a.u0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.rg
            @Override // df0.a
            public final void run() throws Exception {
                this.f61469a.v0();
            }
        }).o0(jf0.a.c()).R0(bf0.a.a()).L0();
    }

    @SuppressLint({"CheckResult"})
    public void h0(boolean z11) {
        if (this.f60311z.get()) {
            this.f60295i2 = false;
            this.f60284a.set(false);
        } else {
            this.f60295i2 = false;
            this.f60284a.set(true);
            this.f60286b1.I(z11 ? null : com.tplink.iot.Utils.iot.m.o(this.Y)).E(new k()).A(new j()).M0(new i());
        }
    }

    public ze0.q<Boolean> i0() {
        return this.f60294i1.V1().P(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D0(Boolean bool) throws Exception {
    }
}
