package com.tplink.iot.viewmodel.cloudvideo;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.cloud.bean.cloudvideo.common.CloudVideoDevice;
import com.tplink.iot.cloud.bean.cloudvideo.common.HasVideoTime;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.cloud.bean.cloudvideo.params.CloudVideoShareParam;
import com.tplink.iot.cloud.bean.cloudvideo.params.ModifySharePasswordParam;
import com.tplink.iot.cloud.bean.cloudvideo.result.CloudVideoShareResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.DeviceVideoDateResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.TrialResult;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.dailysummary.network.DailySummaryRepository;
import com.tplink.iot.dailysummary.network.bean.common.Summary;
import com.tplink.iot.dailysummary.network.bean.result.RecentSummaryListResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryResult;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.enumerate.EnumDeviceStatus;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoDevicesResultV2;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType;
import com.tplink.libiotcloud.bean.cloudvideo.OrderPlatform;
import com.tplink.libiotcloud.bean.cloudvideo.ProductCategory;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.AccountInfoCache;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class CloudVideoViewModel extends AndroidViewModel {
    private MutableLiveData<Boolean> A;
    private MutableLiveData<CloudVideoShareResult> B;
    private MutableLiveData<p20.a<Boolean>> H;
    private final MutableLiveData<HashSet<EnumVideoEventType>> I;
    private ALCameraDevice L;
    private String M;
    public ObservableBoolean M1;
    private List<CloudVideoItem> P;
    private io.reactivex.disposables.a Q;
    public ObservableBoolean V1;
    public ObservableField<Boolean> V2;
    private io.reactivex.disposables.b W;
    private io.reactivex.disposables.b X;
    private String Y;
    private long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CloudVideoRepository f58000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DailySummaryRepository f58001b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ro.a f58002b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public ObservableBoolean f58003b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CameraSettingRepository f58004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CommonCameraRepository f58005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<List<CloudVideoV2>> f58006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SingleLiveEvent<xz.a> f58007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SingleLiveEvent<DeviceCloudProductV2> f58008g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58009i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final SimpleDateFormat f58010i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public ObservableBoolean f58011i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediatorLiveData<List<OrderInfo>> f58012k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<List<HasVideoTime>> f58013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MutableLiveData<List<HasVideoTime>> f58014p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private HashSet<EnumVideoEventType> f58015p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private String f58016p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public ObservableField<String> f58017p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58018q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MutableLiveData<Boolean> f58019r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MutableLiveData<Boolean> f58020s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MutableLiveData<Boolean> f58021v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private io.reactivex.disposables.b f58022v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public ObservableField<String> f58023v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MutableLiveData<p20.a<Boolean>> f58024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MutableLiveData<Boolean> f58025x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final AtomicBoolean f58026x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public ObservableField<String> f58027x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MutableLiveData<Boolean> f58028y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public ObservableBoolean f58029y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public ObservableField<String> f58030y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MutableLiveData<Boolean> f58031z;

    class a implements df0.g<Boolean> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            CloudVideoViewModel.this.B.postValue(CloudVideoViewModel.this.f58000a.D0());
        }
    }

    class b implements Observer<List<OrderInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<OrderInfo> list) {
            CloudVideoViewModel.this.f58012k.postValue(list);
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            CloudVideoViewModel.this.A.postValue(Boolean.FALSE);
        }
    }

    class d implements df0.g<io.reactivex.disposables.b> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            CloudVideoViewModel.this.A.postValue(Boolean.TRUE);
        }
    }

    class e implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58036a;

        e(boolean z11) {
            this.f58036a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            CloudVideoViewModel.this.f58007f.postValue(new xz.a(true, this.f58036a));
        }
    }

    class f implements df0.l<DeviceCloudProductV2, Boolean> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
            return Boolean.TRUE;
        }
    }

    class g implements df0.g<Throwable> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            CloudVideoViewModel.this.f58009i.postValue(Boolean.FALSE);
        }
    }

    class h implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f58040a;

        h(List list) {
            this.f58040a = list;
        }

        @Override // df0.a
        public void run() throws Exception {
            Iterator it = this.f58040a.iterator();
            while (it.hasNext()) {
                CloudVideoViewModel.this.P.remove((CloudVideoItem) it.next());
            }
            CloudVideoViewModel.this.f58009i.postValue(Boolean.TRUE);
        }
    }

    class i implements df0.g<Throwable> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            CloudVideoViewModel.this.Z = -1L;
            CloudVideoViewModel.this.f58008g.postValue(null);
        }
    }

    class j implements df0.g<DeviceCloudProductV2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58043a;

        class a implements df0.l<CameraComponent, ze0.t<Boolean>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CameraSettingRepository f58045a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ DeviceCloudProductV2 f58046b;

            /* JADX INFO: renamed from: com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel$j$a$a, reason: collision with other inner class name */
            class C0397a implements df0.c<SdCardStatus, Boolean, Boolean> {
                C0397a() {
                }

                @Override // df0.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Boolean apply(SdCardStatus sdCardStatus, Boolean bool) throws Exception {
                    AccountInfoCache accountInfo = a.this.f58045a.u0().getAccountInfo();
                    String username = accountInfo != null ? accountInfo.getUsername() : "";
                    a aVar = a.this;
                    if (!CloudVideoViewModel.this.v1(aVar.f58046b) || !CloudVideoViewModel.this.s1(sdCardStatus) || TextUtils.isEmpty(username) || "---".equals(username)) {
                        w10.c.p0(j.this.f58043a, true);
                    } else {
                        CloudVideoViewModel.this.f58024w.postValue(new p20.a(Boolean.TRUE));
                    }
                    return Boolean.TRUE;
                }
            }

            a(CameraSettingRepository cameraSettingRepository, DeviceCloudProductV2 deviceCloudProductV2) {
                this.f58045a = cameraSettingRepository;
                this.f58046b = deviceCloudProductV2;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<Boolean> apply(@NonNull CameraComponent cameraComponent) throws Exception {
                return ze0.q.m1(this.f58045a.y0(cameraComponent), (!cameraComponent.hasComponent(ComponentType.ACCOUNT) || com.tplink.iot.Utils.iot.m.S(ac0.a.h(j.this.f58043a))) ? ze0.q.h0(Boolean.FALSE) : this.f58045a.D0(), new C0397a());
            }
        }

        j(String str) {
            this.f58043a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
            CloudVideoViewModel.this.Z = deviceCloudProductV2.getEndTime();
            CloudVideoViewModel.this.f58008g.postValue(deviceCloudProductV2);
            CloudVideoViewModel.this.l2(deviceCloudProductV2);
            CommonCameraRepository commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(ac0.a.h(this.f58043a), CommonCameraRepository.class);
            CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(ac0.a.h(this.f58043a), CameraSettingRepository.class);
            ALCameraDevice cameraDevice = cameraSettingRepository.getIoTDeviceContext().getCameraDevice();
            if (cameraDevice == null || !cameraDevice.isNoRtspConstrain()) {
                commonCameraRepository.V1().P(new a(cameraSettingRepository, deviceCloudProductV2)).R0(jf0.a.c()).L0();
            }
        }
    }

    public CloudVideoViewModel(@NonNull Application application) {
        super(application);
        this.f58006e = new SingleLiveEvent<>();
        this.f58007f = new SingleLiveEvent<>();
        this.f58008g = new SingleLiveEvent<>();
        this.f58009i = new SingleLiveEvent<>();
        this.f58012k = new MediatorLiveData<>();
        this.f58013o = new MutableLiveData<>();
        this.f58014p = new MutableLiveData<>();
        this.f58018q = new MediatorLiveData<>();
        this.f58019r = new MutableLiveData<>();
        this.f58020s = new MutableLiveData<>();
        this.f58021v = new MutableLiveData<>();
        this.f58024w = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f58028y = new MutableLiveData<>(bool);
        this.f58031z = new MutableLiveData<>(bool);
        this.A = new MutableLiveData<>(bool);
        this.B = new MutableLiveData<>();
        this.H = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.P = Collections.synchronizedList(new ArrayList());
        this.Q = new io.reactivex.disposables.a();
        this.Z = 0L;
        this.f58015p0 = new HashSet<>();
        this.f58010i1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        this.f58016p1 = TimeZone.getDefault().getID();
        this.f58026x1 = new AtomicBoolean(false);
        this.f58029y1 = new ObservableBoolean(false);
        this.M1 = new ObservableBoolean(false);
        this.V1 = new ObservableBoolean(false);
        this.f58003b2 = new ObservableBoolean(false);
        this.f58011i2 = new ObservableBoolean(true);
        this.f58017p2 = new ObservableField<>();
        this.f58023v2 = new ObservableField<>();
        this.f58027x2 = new ObservableField<>();
        this.f58030y2 = new ObservableField<>();
        this.V2 = new ObservableField<>(bool);
        ro.b bVarK = ro.b.k(application);
        this.f58002b1 = bVarK;
        bVarK.a();
        zp.a aVarG = u10.a.g();
        this.Y = aVarG.e().getAccountId();
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(aVarG, CloudVideoRepository.class);
        this.f58000a = cloudVideoRepository;
        this.f58012k.addSource(cloudVideoRepository.A0(), new b());
        this.f58018q.addSource(this.f58000a.t0(), new Observer() { // from class: com.tplink.iot.viewmodel.cloudvideo.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f58070a.d2((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(yf0.l lVar, Throwable th2) throws Exception {
        lVar.invoke("");
        this.f58021v.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1() throws Exception {
        this.f58020s.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t C1(String str, Exception exc, CloudVideoDevicesResultV2 cloudVideoDevicesResultV2) throws Exception {
        List<CloudVideoDevice> deviceList = cloudVideoDevicesResultV2.getDeviceList();
        if (!com.tplink.iot.Utils.o.b(deviceList)) {
            for (int i11 = 0; i11 < deviceList.size(); i11++) {
                if (str.equals(deviceList.get(i11).getDeviceId())) {
                    CloudVideoDevice cloudVideoDevice = deviceList.get(i11);
                    TCDeviceBean tCDeviceBean = new TCDeviceBean();
                    tCDeviceBean.setDeviceId(cloudVideoDevice.getDeviceId());
                    tCDeviceBean.setDeviceType(cloudVideoDevice.getDeviceType());
                    tCDeviceBean.setOemId(cloudVideoDevice.getOemId());
                    tCDeviceBean.setDeviceHwVer(cloudVideoDevice.getHwVer());
                    tCDeviceBean.setHwId(cloudVideoDevice.getHwId());
                    tCDeviceBean.setStatus(cloudVideoDevice.getStatus() == 0 ? EnumDeviceStatus.STATUS_OFFLINE : EnumDeviceStatus.STATUS_ONLINE);
                    tCDeviceBean.setAlias(cloudVideoDevice.getAlias());
                    tCDeviceBean.setDeviceMac(cloudVideoDevice.getDeviceMac());
                    tCDeviceBean.setDeviceModel(cloudVideoDevice.getDeviceModel());
                    tCDeviceBean.setDeviceMac(cloudVideoDevice.getDeviceMac());
                    tCDeviceBean.setFwVer(Integer.toString(cloudVideoDevice.getFwVerNum()));
                    tCDeviceBean.setAppServerUrl(cloudVideoDevice.getAppServerUrl());
                    tCDeviceBean.setDeviceName(cloudVideoDevice.getDeviceName());
                    tCDeviceBean.setRole(cloudVideoDevice.getRole() == 0 ? EnumUserRole.ROLE_OWNER : EnumUserRole.ROLE_USER);
                    tCDeviceBean.setSameRegion(cloudVideoDevice.getSameRegion());
                    ALCameraDevice aLCameraDevice = new ALCameraDevice();
                    aLCameraDevice.setCloudIoTDevice(tCDeviceBean);
                    return ze0.q.h0(aLCameraDevice);
                }
            }
        }
        return ze0.q.L(exc);
    }

    private void C2(String str) {
        List<Long> listB = this.f58002b1.b(str);
        ArrayList arrayList = new ArrayList();
        if (listB != null) {
            for (Long l11 : listB) {
                if (l11 != null) {
                    HasVideoTime hasVideoTime = new HasVideoTime();
                    hasVideoTime.setUtcTime(l11.longValue());
                    hasVideoTime.setDeviceLocalTime(this.f58010i1.format(new Date(l11.longValue())));
                    arrayList.add(hasVideoTime);
                }
            }
        }
        this.f58014p.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean D1(Integer num) throws Exception {
        return !this.f58026x1.getAndSet(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t E1(Integer num) throws Exception {
        return this.f58001b.n0(T0(), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F1(Boolean bool) throws Exception {
        List<SummaryResult> listR0 = this.f58001b.R0(T0());
        if (com.tplink.iot.Utils.o.b(listR0)) {
            return;
        }
        int iMin = Math.min(listR0.size(), 3);
        for (int i11 = 0; i11 < iMin; i11++) {
            if (u1(listR0.get(i11))) {
                this.f58025x.postValue(Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G1(Throwable th2) throws Exception {
        qb0.a.g("CloudVideoViewModel", th2, "checkNewDailySummary failed", new Object[0]);
    }

    private ze0.q<Boolean> H0(String str) {
        long j11 = this.Z;
        return j11 == 0 ? J0(str).i0(new f()).t0(Boolean.TRUE) : j11 == -1 ? ze0.q.h0(Boolean.TRUE) : ze0.q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H1() throws Exception {
        this.f58026x1.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1(Throwable th2) throws Exception {
        qb0.a.g("CloudVideoViewModel", th2, "checkDeviceSupportDailySummary failed", new Object[0]);
        t0();
    }

    private ze0.q<DeviceCloudProductV2> J0(String str) {
        return this.f58000a.k0(str, com.tplink.iot.Utils.iot.m.r(ac0.a.h(str))).G(new j(str)).E(new i()).o0(bf0.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J1(Boolean bool) throws Exception {
        r2(true, false);
        if (D2()) {
            z2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(CloudVideoDevicesResultV2 cloudVideoDevicesResultV2) throws Exception {
        if (cloudVideoDevicesResultV2 == null || cloudVideoDevicesResultV2.getDeviceList() == null || cloudVideoDevicesResultV2.getDeviceList().size() <= 0) {
            return;
        }
        this.f58018q.postValue(Boolean.TRUE);
        r10.d.H0().w1(this.Y, true);
        com.tplink.iot.Utils.p.b().c((ArrayList) cloudVideoDevicesResultV2.getDeviceList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t L1(String str, ALCameraDevice aLCameraDevice, Boolean bool) throws Exception {
        return u0(str, aLCameraDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t M1(ALCameraDevice aLCameraDevice) throws Exception {
        if (aLCameraDevice != this.L) {
            this.L = aLCameraDevice;
            this.M = null;
        }
        return this.f58001b.a0(aLCameraDevice, this.M);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N1(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            q1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O1(Throwable th2) throws Exception {
        if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 27007) {
            h1();
        }
        qb0.a.g("CloudVideoViewModel", th2, "checkSupportDailySummary failed", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean P1(Boolean bool) throws Exception {
        return Boolean.valueOf(this.f58001b.t0(T0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Q1(CameraComponent cameraComponent) throws Exception {
        return this.f58004c.B0(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t R1(Boolean bool) throws Exception {
        String zoneId = this.f58004c.u0().getZoneId();
        if (TextUtils.isEmpty(zoneId)) {
            return ze0.q.L(new Exception("getDeviceTimezone failed: CameraSettingRepository getZoneId failed!"));
        }
        this.M = zoneId;
        return ze0.q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S1(String str, long j11, List list, DeviceVideoDateResult deviceVideoDateResult) throws Exception {
        if (deviceVideoDateResult == null || deviceVideoDateResult.getDateList() == null || deviceVideoDateResult.getDateList().size() == 0) {
            this.f58002b1.c(str, j11);
            t2(list);
            this.f58013o.postValue(list);
            return;
        }
        List<HasVideoTime> dateList = deviceVideoDateResult.getDateList();
        HasVideoTime hasVideoTime = dateList.get(0);
        n0(hasVideoTime);
        dateList.addAll(list);
        t2(dateList);
        ArrayList arrayList = new ArrayList();
        for (HasVideoTime hasVideoTime2 : dateList) {
            if (!arrayList.contains(Long.valueOf(hasVideoTime2.getUtcTime()))) {
                arrayList.add(Long.valueOf(hasVideoTime2.getUtcTime()));
            }
        }
        this.f58002b1.h(str, j11, this.f58016p1, arrayList, Long.valueOf(hasVideoTime.getUtcTime()), hasVideoTime.getDeviceLocalTime());
        qb0.a.d("CloudVideoListFragment", "updateHasVideoDate  deviceId:" + str + "|searchTimeStamp:" + j11 + "|mTimeZoneStr:" + this.f58016p1);
        this.f58013o.postValue(dateList);
    }

    @NonNull
    private String T0() {
        ALCameraDevice aLCameraDevice = this.L;
        return aLCameraDevice != null ? aLCameraDevice.getDeviceId() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T1(Throwable th2) throws Exception {
        this.f58013o.postValue(null);
        qb0.a.d("CloudVideoListFragment", "getHasVideoDate error:" + th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(io.reactivex.disposables.b bVar) throws Exception {
        this.f58020s.postValue(Boolean.TRUE);
    }

    private ze0.q<Boolean> V0() {
        if (TextUtils.isEmpty(T0())) {
            return ze0.q.h0(Boolean.FALSE);
        }
        if ((this.f58005d == null || this.f58004c == null) && !r1()) {
            return ze0.q.L(new Exception("getDeviceTimezone failed: None camera device info!"));
        }
        String zoneId = this.f58004c.u0().getZoneId();
        if (TextUtils.isEmpty(zoneId)) {
            ALCameraDevice aLCameraDevice = this.L;
            return (aLCameraDevice == null || aLCameraDevice.isDeviceOffLine()) ? ze0.q.L(new Exception("getDeviceTimezone failed: device offline")) : this.f58005d.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.j0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f58077a.Q1((CameraComponent) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.k0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f58079a.R1((Boolean) obj);
                }
            }).R0(jf0.a.c());
        }
        this.M = zoneId;
        return ze0.q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V1() throws Exception {
        this.f58020s.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CloudVideoV2 cloudVideoV2 = (CloudVideoV2) it.next();
            if (x1(cloudVideoV2)) {
                arrayList.add(cloudVideoV2);
            }
        }
        this.f58006e.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(Throwable th2) throws Exception {
        this.f58006e.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y1(RecentSummaryListResult recentSummaryListResult) throws Exception {
        List<SummaryResult> dateList = recentSummaryListResult.getDateList();
        if (dateList == null || dateList.size() <= 0) {
            r2(false, org.apache.commons.lang.b.d(this.f58031z.getValue()));
        } else {
            r2(true, false);
            SummaryManager.f24937a.j(this.L, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1(Throwable th2) throws Exception {
        qb0.a.g("CloudVideoViewModel", th2, "getRecentSummaryList failed", new Object[0]);
        r2(false, org.apache.commons.lang.b.d(this.f58031z.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a2(String str, long j11, List list, Boolean bool) throws Exception {
        ArrayList arrayList = new ArrayList();
        if (t1(str, this.Z)) {
            arrayList.add(new CloudVideoItem(new CloudVideoV2(), 0));
        }
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CloudVideoV2 cloudVideoV2 = (CloudVideoV2) it.next();
                if (x1(cloudVideoV2)) {
                    CloudVideoItem cloudVideoItem = new CloudVideoItem(cloudVideoV2, 1);
                    cloudVideoItem.setEventTypes(cloudVideoV2.getEventTypes());
                    cloudVideoItem.setDisplayTime(com.tplink.libbaseui.base.utils.a0.c(cloudVideoV2.getEventLocalTime()));
                    cloudVideoItem.setHasVideo();
                    arrayList.add(cloudVideoItem);
                }
            }
        }
        if (list == null || list.isEmpty()) {
            o2(str, j11);
        } else {
            this.f58002b1.f(str, j11);
            C2(str);
        }
        this.P.clear();
        this.P.addAll(arrayList);
        this.f58007f.postValue(new xz.a(false));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b2(Throwable th2) throws Exception {
        this.P.clear();
        this.f58007f.postValue(new xz.a(false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c2(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        boolean z11 = true;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CloudVideoV2 cloudVideoV2 = (CloudVideoV2) it.next();
                if (x1(cloudVideoV2)) {
                    CloudVideoItem cloudVideoItem = new CloudVideoItem(cloudVideoV2, 1);
                    cloudVideoItem.setEventTypes(cloudVideoV2.getEventTypes());
                    cloudVideoItem.setDisplayTime(com.tplink.libbaseui.base.utils.a0.c(cloudVideoV2.getEventLocalTime()));
                    cloudVideoItem.setHasVideo();
                    arrayList.add(cloudVideoItem);
                }
            }
        }
        this.P.addAll(arrayList);
        xz.a aVar = new xz.a(true);
        if (list != null && !list.isEmpty()) {
            z11 = false;
        }
        aVar.d(z11);
        this.f58007f.postValue(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(List list) {
        if (!yz.b.c()) {
            this.f58018q.postValue(Boolean.FALSE);
            return;
        }
        if (TextUtils.isEmpty(this.Y)) {
            return;
        }
        if (r10.d.H0().P(this.Y)) {
            this.f58018q.postValue(Boolean.TRUE);
            x0();
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this.f58000a.P0((DeviceCloudProductV2) it.next())) {
                this.f58018q.postValue(Boolean.TRUE);
                r10.d.H0().w1(this.Y, true);
                return;
            }
        }
        x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e2(io.reactivex.disposables.b bVar) throws Exception {
        this.f58020s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2(Throwable th2) throws Exception {
        this.f58021v.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g2() throws Exception {
        this.f58020s.postValue(Boolean.FALSE);
    }

    private void h1() {
        if (this.f58001b == null || TextUtils.isEmpty(T0())) {
            return;
        }
        this.f58001b.D0(T0(), 1, true).G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.f0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58067a.Y1((RecentSummaryListResult) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.g0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58069a.Z1((Throwable) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h2(OrderInfo orderInfo, OrderInfo orderInfo2) {
        if (orderInfo == null && orderInfo2 == null) {
            return 0;
        }
        if (orderInfo == null) {
            return 1;
        }
        if (orderInfo2 == null) {
            return -1;
        }
        long endTime = orderInfo.getEndTime() - orderInfo2.getEndTime();
        if (endTime > 0) {
            return 1;
        }
        return endTime < 0 ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int i2(HasVideoTime hasVideoTime, HasVideoTime hasVideoTime2) {
        if (hasVideoTime == null && hasVideoTime2 == null) {
            return 0;
        }
        if (hasVideoTime == null) {
            return 1;
        }
        if (hasVideoTime2 == null) {
            return -1;
        }
        long utcTime = hasVideoTime2.getUtcTime() - hasVideoTime.getUtcTime();
        if (utcTime > 0) {
            return 1;
        }
        return utcTime < 0 ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j2(Throwable th2) throws Exception {
        qb0.a.g("CloudVideoViewModel", th2, "updateDailySummaryInfo failed", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l2(DeviceCloudProductV2 deviceCloudProductV2) {
        if (!z0(deviceCloudProductV2)) {
            if (!y0(deviceCloudProductV2)) {
                this.f58003b2.set(false);
                this.V1.set(false);
                this.M1.set(true);
                this.f58029y1.set(false);
                return;
            }
            this.f58003b2.set(false);
            this.V1.set(true);
            this.M1.set(false);
            this.f58029y1.set(false);
            long remainTime = (((deviceCloudProductV2.getTrial().getRemainTime() / 1000) / 24) / 60) / 60;
            if (remainTime > 1) {
                this.f58030y2.set(getApplication().getString(R.string.tapo_care_trial_open_tip2, String.format(TimeModel.NUMBER_FORMAT, Long.valueOf(remainTime))));
                return;
            } else {
                this.f58030y2.set(getApplication().getString(R.string.tapo_care_trial_open_tip, String.format(TimeModel.NUMBER_FORMAT, Long.valueOf(remainTime))));
                return;
            }
        }
        if (OrderPlatform.REDEEM_CODE.equals(deviceCloudProductV2.getOrderPlatform())) {
            this.f58003b2.set(true);
            this.V1.set(false);
            this.M1.set(false);
            this.f58017p2.set(getApplication().getString(R.string.promo));
            this.f58029y1.set(false);
        } else if (ProductCategory.BASIC.equals(deviceCloudProductV2.getProductCategory())) {
            this.f58003b2.set(false);
            this.V1.set(false);
            this.M1.set(false);
            this.f58029y1.set(true);
            this.f58017p2.set(getApplication().getString(R.string.base));
            this.f58011i2.set(true);
        } else if (ProductCategory.PREMIUM.equals(deviceCloudProductV2.getProductCategory())) {
            this.f58003b2.set(false);
            this.V1.set(false);
            this.M1.set(false);
            this.f58029y1.set(true);
            this.f58017p2.set(getApplication().getString(R.string.premium));
            this.f58011i2.set(false);
        }
        if (deviceCloudProductV2.isAutoRenew()) {
            this.f58023v2.set(getApplication().getString(R.string.auto_renewal_date, com.tplink.libbaseui.base.utils.y.y(deviceCloudProductV2.getEndTime())));
        }
        long endTime = ((((deviceCloudProductV2.getEndTime() - deviceCloudProductV2.getTimestamp()) / 1000) / 24) / 60) / 60;
        if (endTime == 0) {
            endTime++;
        }
        if (endTime == 1) {
            this.V2.set(Boolean.TRUE);
        } else {
            this.V2.set(Boolean.FALSE);
        }
        this.f58027x2.set(String.valueOf(endTime));
    }

    private void n0(HasVideoTime hasVideoTime) {
        qb0.a.d("CloudVideoListFragment", "cal device timezone HasVideoTime: UtcTime=" + hasVideoTime.getUtcTime() + "|DeviceLocalTime=" + hasVideoTime.getDeviceLocalTime());
        long utcTime = hasVideoTime.getUtcTime();
        long jZ = com.tplink.libbaseui.base.utils.y.z(hasVideoTime.getDeviceLocalTime(), "GMT+00:00");
        qb0.a.d("CloudVideoListFragment", "cal device timezone : maxDeviceLocalTime=" + jZ);
        int i11 = (int) ((jZ - utcTime) / 3600000);
        if (i11 >= 0) {
            this.f58016p1 = "GMT+" + Math.abs(i11) + ":00";
        } else {
            this.f58016p1 = "GMT-" + Math.abs(i11) + ":00";
        }
        qb0.a.d("CloudVideoListFragment", "cal device timezone = " + this.f58016p1);
    }

    private void q1() {
        if (!this.f58001b.V0(T0())) {
            h1();
        } else if (r1()) {
            w0();
        } else {
            t0();
        }
    }

    private void r0() {
        io.reactivex.disposables.b bVar = this.W;
        if (bVar != null && !bVar.isDisposed()) {
            this.W.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.X;
        if (bVar2 == null || bVar2.isDisposed()) {
            return;
        }
        this.X.dispose();
    }

    private boolean r1() {
        this.f58005d = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(ac0.a.h(T0()), CommonCameraRepository.class);
        this.f58004c = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(ac0.a.h(T0()), CameraSettingRepository.class);
        CommonCameraRepository commonCameraRepository = this.f58005d;
        return (commonCameraRepository == null || commonCameraRepository.getIoTDeviceContext().getCameraDevice() == null) ? false : true;
    }

    private void r2(boolean z11, boolean z12) {
        qb0.a.d("CloudVideoViewModel", "showDailySummaryEntrance(" + z11 + ", " + z12 + ")");
        this.f58031z.postValue(Boolean.valueOf(z12));
        this.f58028y.postValue(Boolean.valueOf(z11));
        boolean zV0 = this.f58001b.V0(T0());
        if (z11 && !z12 && zV0) {
            v0();
        }
        this.f58001b.Z0(Boolean.valueOf(z11), T0());
        this.f58001b.Y0(Boolean.valueOf(z12), T0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s1(SdCardStatus sdCardStatus) {
        return sdCardStatus == SdCardStatus.NORMAL || sdCardStatus == SdCardStatus.FULL;
    }

    private void s2(List<OrderInfo> list) {
        Collections.sort(list, new Comparator() { // from class: com.tplink.iot.viewmodel.cloudvideo.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CloudVideoViewModel.h2((OrderInfo) obj, (OrderInfo) obj2);
            }
        });
    }

    private void t0() {
        DailySummaryRepository dailySummaryRepository = this.f58001b;
        if (dailySummaryRepository == null) {
            return;
        }
        if (dailySummaryRepository.t0(T0())) {
            r2(true, false);
        } else {
            h1();
        }
    }

    private boolean t1(String str, long j11) {
        DeviceCloudProductV2 value = this.f58008g.getValue();
        if (value == null) {
            return false;
        }
        TrialResult trial = value.getTrial();
        if ((trial != null && "active".equals(trial.getStatus())) || value.isAutoRenew() || j11 <= 0) {
            return false;
        }
        long timestamp = j11 - value.getTimestamp();
        if (timestamp >= 0 && timestamp <= 604800000) {
            return (timestamp <= 259200000 || timestamp >= 604800000) ? (timestamp <= 86400000 || timestamp >= 259200000) ? timestamp < 86400000 && !r10.d.H0().y0(str) : !r10.d.H0().A0(str) : !r10.d.H0().z0(str);
        }
        r10.d.H0().X1(str, false);
        r10.d.H0().Y1(str, false);
        r10.d.H0().Y1(str, false);
        return false;
    }

    private void t2(List<HasVideoTime> list) {
        Collections.sort(list, new Comparator() { // from class: com.tplink.iot.viewmodel.cloudvideo.o
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CloudVideoViewModel.i2((HasVideoTime) obj, (HasVideoTime) obj2);
            }
        });
    }

    private boolean u1(SummaryResult summaryResult) {
        Summary summary;
        return (summaryResult == null || summaryResult.getSummaryList() == null || summaryResult.getSummaryList().size() <= 0 || (summary = summaryResult.getSummaryList().get(0)) == null || summaryResult.getDate() == null || summary.getStatus() != 0 || w10.c.V(T0(), summaryResult.getDate()) || w10.c.W(T0(), summaryResult.getDate())) ? false : true;
    }

    private com.tplink.libbaseui.base.widget.calendar.a u2(Long l11, String str) {
        if (l11 == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone(str));
        calendar.setTimeInMillis(l11.longValue());
        return new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
    }

    private void v0() {
        if (this.f58001b == null || TextUtils.isEmpty(T0()) || this.f58025x == null) {
            return;
        }
        ze0.q.h0(1).N(new df0.n() { // from class: com.tplink.iot.viewmodel.cloudvideo.w
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f58102a.D1((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f58103a.E1((Integer) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58104a.F1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.z
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CloudVideoViewModel.G1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.cloudvideo.a0
            @Override // df0.a
            public final void run() throws Exception {
                this.f58056a.H1();
            }
        }).L0();
    }

    private void w0() {
        DailySummaryRepository dailySummaryRepository = this.f58001b;
        if (dailySummaryRepository == null) {
            return;
        }
        if (dailySummaryRepository.w0(T0())) {
            V0().G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.h0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f58071a.J1((Boolean) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.i0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f58073a.I1((Throwable) obj);
                }
            }).L0();
        } else if (this.f58001b.v0(T0())) {
            r2(true, true);
        } else {
            r2(false, org.apache.commons.lang.b.d(this.f58031z.getValue()));
        }
    }

    private void x0() {
        this.f58000a.r0().G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.p
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58088a.K1((CloudVideoDevicesResultV2) obj);
            }
        }).E(new bb.d()).L0();
    }

    private boolean x1(CloudVideoV2 cloudVideoV2) {
        if (cloudVideoV2 == null) {
            return false;
        }
        return (cloudVideoV2.getVideoThumbnails() != null && cloudVideoV2.getVideoThumbnails().size() > 0) || (cloudVideoV2.getPartCloudVideos() != null && cloudVideoV2.getPartCloudVideos().size() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(io.reactivex.disposables.b bVar) throws Exception {
        this.f58020s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(yf0.q qVar, Boolean bool) throws Exception {
        CloudVideoShareResult cloudVideoShareResultD0;
        if (!bool.booleanValue() || (cloudVideoShareResultD0 = this.f58000a.D0()) == null) {
            return;
        }
        qVar.invoke(cloudVideoShareResultD0.getShortUrl(), cloudVideoShareResultD0.getPassword(), Long.valueOf(cloudVideoShareResultD0.getExpireTtlSeconds()));
    }

    public void A0(final String str, final ALCameraDevice aLCameraDevice) {
        if (this.f58001b == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f58025x = this.f58001b.s0(str);
        this.f58028y.setValue(Boolean.valueOf(this.f58001b.G0(str)));
        this.f58031z.setValue(Boolean.valueOf(this.f58001b.u0(str)));
        this.f58001b.J0().P(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f58074a.L1(str, aLCameraDevice, (Boolean) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f58078a.M1((ALCameraDevice) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58080a.N1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58082a.O1((Throwable) obj);
            }
        }).H(new d()).A(new c()).o0(bf0.a.a()).L0();
    }

    public void A2(List<CloudVideoDevice> list) {
        com.tplink.iot.Utils.p.b().c((ArrayList) list);
    }

    public ze0.q<Boolean> B0() {
        return this.f58001b.a0(this.L, this.M).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f58093a.P1((Boolean) obj);
            }
        });
    }

    public void B2(String str) {
        if (this.Z <= 0) {
            return;
        }
        long jCurrentTimeMillis = this.Z - System.currentTimeMillis();
        if (jCurrentTimeMillis > 259200000 && jCurrentTimeMillis < 604800000) {
            r10.d.H0().X1(str, true);
            return;
        }
        if (jCurrentTimeMillis > 86400000 && jCurrentTimeMillis < 259200000) {
            r10.d.H0().Y1(str, true);
        } else if (jCurrentTimeMillis < 86400000) {
            r10.d.H0().W1(str, true);
        }
    }

    public void C0(String str, List<CloudVideoItem> list) {
        if (str == null || list == null) {
            this.f58009i.postValue(Boolean.FALSE);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CloudVideoItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCloudVideo().getUuid());
        }
        uo.z.J(ac0.a.h(str));
        this.f58000a.d0(str, arrayList).l(new h(list)).m(new g()).u(bf0.a.a()).C();
    }

    public void D0() {
        io.reactivex.disposables.b bVar = this.f58022v1;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f58022v1.dispose();
    }

    public boolean D2() {
        return 1 == this.f58001b.C0(T0());
    }

    public void E0(String str) {
        l2(this.f58000a.i0(str));
    }

    public ALCameraDevice F0() {
        return this.L;
    }

    public void G0(String str) {
        D0();
        this.f58022v1 = J0(str).L0();
    }

    public LiveData<DeviceCloudProductV2> I0() {
        return this.f58008g;
    }

    public LiveData<Boolean> K0() {
        return this.f58018q;
    }

    public List<CloudVideoItem> L0() {
        return this.P;
    }

    public LiveData<List<CloudVideoV2>> M0() {
        return this.f58006e;
    }

    public MutableLiveData<CloudVideoShareResult> N0() {
        return this.B;
    }

    public SingleLiveEvent<xz.a> O0() {
        return this.f58007f;
    }

    public MutableLiveData<p20.a<Boolean>> P0() {
        return this.f58024w;
    }

    public HashSet<EnumVideoEventType> Q0() {
        return this.f58015p0;
    }

    public SingleLiveEvent<Boolean> R0() {
        return this.f58009i;
    }

    public List<CloudVideoDevice> S0() {
        return com.tplink.iot.Utils.p.b().a();
    }

    public MutableLiveData<Boolean> U0() {
        return this.f58031z;
    }

    public MutableLiveData<HashSet<EnumVideoEventType>> W0() {
        return this.I;
    }

    public boolean X0(List<OrderInfo> list) {
        if (list == null) {
            return false;
        }
        for (OrderInfo orderInfo : list) {
            if (orderInfo != null && orderInfo.getTrial() == 0 && "active".equals(orderInfo.getStatus())) {
                return true;
            }
        }
        return false;
    }

    public void Y0(final String str) {
        String str2;
        String str3 = null;
        if (TextUtils.isEmpty(str)) {
            this.f58013o.postValue(null);
            qb0.a.d("CloudVideoListFragment", "getHasVideoDate: deviceId empty");
            return;
        }
        Long lE = this.f58002b1.e(str);
        if (this.f58002b1.g(str) != null) {
            this.f58016p1 = this.f58002b1.g(str);
            qb0.a.d("CloudVideoListFragment", "getCachedDeviceTimeZone  deviceId:" + str + "|mTimeZoneStr:" + this.f58016p1);
        }
        this.f58010i1.setTimeZone(TimeZone.getTimeZone(this.f58016p1));
        qb0.a.d("CloudVideoListFragment", "simpleDateFormat TimeZone  deviceId:" + str + "|mTimeZoneStr:" + this.f58016p1);
        List<Long> listB = this.f58002b1.b(str);
        final ArrayList arrayList = new ArrayList();
        if (listB != null) {
            for (Long l11 : listB) {
                if (l11 != null) {
                    HasVideoTime hasVideoTime = new HasVideoTime();
                    hasVideoTime.setUtcTime(l11.longValue());
                    hasVideoTime.setDeviceLocalTime(this.f58010i1.format(new Date(l11.longValue())));
                    arrayList.add(hasVideoTime);
                }
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (lE != null) {
            str3 = this.f58010i1.format(new Date(lE.longValue()));
            str2 = this.f58010i1.format(new Date(jCurrentTimeMillis));
        } else {
            str2 = null;
        }
        qb0.a.d("CloudVideoListFragment", "getHasVideoDateList  deviceId:" + str + "|mTimeZoneStr:" + this.f58016p1 + "|startDate:" + str3 + "|endDate:" + str2);
        this.f58000a.w0(str, str3, str2).G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.p0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58089a.S1(str, jCurrentTimeMillis, arrayList, (DeviceVideoDateResult) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.q0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58094a.T1((Throwable) obj);
            }
        }).o0(bf0.a.a()).L0();
    }

    public LiveData<List<HasVideoTime>> Z0() {
        return this.f58013o;
    }

    public MutableLiveData<Boolean> a1() {
        return this.f58020s;
    }

    public LiveData<List<HasVideoTime>> b1() {
        return this.f58014p;
    }

    public MutableLiveData<Boolean> c1() {
        return this.f58025x;
    }

    public LiveData<List<OrderInfo>> d1() {
        return this.f58012k;
    }

    public void e1() {
        this.f58000a.B0().H(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58068a.U1((io.reactivex.disposables.b) obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.viewmodel.cloudvideo.r
            @Override // df0.a
            public final void run() throws Exception {
                this.f58095a.V1();
            }
        }).o0(bf0.a.a()).L0();
    }

    public MutableLiveData<Boolean> f1() {
        return this.A;
    }

    public void g1(String str) {
        this.f58000a.C0(str, 3).G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.b0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58058a.W1((List) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58062a.X1((Throwable) obj);
            }
        }).o0(bf0.a.a()).L0();
    }

    public OrderInfo i1(List<OrderInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (OrderInfo orderInfo : list) {
            if (orderInfo != null && orderInfo.getTrial() == 0 && "active".equals(orderInfo.getStatus()) && !orderInfo.isAutoRenew()) {
                arrayList.add(orderInfo);
            }
        }
        if (arrayList.size() > 1) {
            s2(arrayList);
        }
        if (arrayList.size() >= 1) {
            return arrayList.get(0);
        }
        return null;
    }

    public MutableLiveData<Boolean> j1() {
        return this.f58028y;
    }

    public MutableLiveData<Boolean> k1() {
        DailySummaryRepository dailySummaryRepository = this.f58001b;
        if (dailySummaryRepository != null) {
            return dailySummaryRepository.M0();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k2(java.lang.String r9, java.lang.String r10, java.lang.String r11, boolean r12) {
        /*
            r8 = this;
            r8.r0()
            java.util.List<com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem> r0 = r8.P
            if (r0 == 0) goto L2a
            int r0 = r0.size()
            r1 = 1
            if (r0 < r1) goto L2a
            java.util.List<com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem> r2 = r8.P
            int r0 = r0 - r1
            java.lang.Object r0 = r2.get(r0)
            com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem r0 = (com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem) r0
            if (r0 == 0) goto L2a
            com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2 r0 = r0.getCloudVideo()
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.getEventLocalTime()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L2a
            goto L2c
        L2a:
            java.lang.String r0 = ""
        L2c:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L34
            r6 = r11
            goto L35
        L34:
            r6 = r0
        L35:
            if (r12 == 0) goto L3e
            java.util.List<com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem> r11 = r8.P
            if (r11 == 0) goto L3e
            r11.clear()
        L3e:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "loadMoreVideoList startTimeStr = "
            r11.append(r0)
            r11.append(r10)
            java.lang.String r0 = "   endTimeStr = "
            r11.append(r0)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "wwww"
            qb0.a.d(r0, r11)
            java.util.HashSet<com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType> r11 = r8.f58015p0
            java.lang.String r11 = zu.d.a(r11)
            com.tplink.libiotcloud.repository.CloudVideoRepository r2 = r8.f58000a
            r4 = 20
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 == 0) goto L6d
            r11 = 0
        L6d:
            r7 = r11
            r3 = r9
            r5 = r10
            ze0.q r9 = r2.p0(r3, r4, r5, r6, r7)
            com.tplink.iot.viewmodel.cloudvideo.i r10 = new com.tplink.iot.viewmodel.cloudvideo.i
            r10.<init>()
            ze0.q r9 = r9.G(r10)
            com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel$e r10 = new com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel$e
            r10.<init>(r12)
            ze0.q r9 = r9.E(r10)
            ze0.w r10 = bf0.a.a()
            ze0.q r9 = r9.o0(r10)
            io.reactivex.disposables.b r9 = r9.L0()
            r8.X = r9
            io.reactivex.disposables.a r10 = r8.Q
            r10.c(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel.k2(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public int l1(DeviceCloudProductV2 deviceCloudProductV2, boolean z11) {
        return this.f58000a.G0(deviceCloudProductV2, z11);
    }

    public String m1() {
        return this.f58016p1;
    }

    public boolean m2() {
        return !this.f58001b.t0(T0());
    }

    public MutableLiveData<Boolean> n1() {
        return this.f58019r;
    }

    public void n2(List<CloudVideoItem> list) {
        try {
            this.P.removeAll(list);
        } catch (Exception unused) {
            qb0.a.e("removeAll Exception");
        }
    }

    public boolean o0() {
        return System.currentTimeMillis() - w10.c.l() > 2592000000L;
    }

    public void o1(final String str, String str2, String str3, final long j11) {
        r0();
        String strA = zu.d.a(this.f58015p0);
        CloudVideoRepository cloudVideoRepository = this.f58000a;
        if (TextUtils.isEmpty(strA)) {
            strA = null;
        }
        io.reactivex.disposables.b bVarL0 = ze0.q.m1(cloudVideoRepository.p0(str, 20, str2, str3, strA), H0(str), new df0.c() { // from class: com.tplink.iot.viewmodel.cloudvideo.n0
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f58084a.a2(str, j11, (List) obj, (Boolean) obj2);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.o0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58087a.b2((Throwable) obj);
            }
        }).o0(bf0.a.a()).L0();
        this.W = bVarL0;
        this.Q.c(bVarL0);
    }

    public void o2(String str, long j11) {
        this.f58002b1.d(str, j11);
        C2(str);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.Q.e();
    }

    public boolean p0() {
        return System.currentTimeMillis() - w10.c.m() > 2592000000L;
    }

    public MutableLiveData<Boolean> p1() {
        return this.f58021v;
    }

    public void p2(HashSet<EnumVideoEventType> hashSet) {
        this.I.postValue(hashSet);
        this.f58015p0 = hashSet;
    }

    public boolean q0() {
        return System.currentTimeMillis() - w10.c.E() > 2592000000L;
    }

    public void q2(CloudVideoShareParam cloudVideoShareParam) {
        CloudVideoRepository cloudVideoRepository = this.f58000a;
        if (cloudVideoRepository == null) {
            return;
        }
        cloudVideoRepository.c0(cloudVideoShareParam).H(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.c0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58060a.e2((io.reactivex.disposables.b) obj);
            }
        }).G(new a()).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.l0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58081a.f2((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.cloudvideo.m0
            @Override // df0.a
            public final void run() throws Exception {
                this.f58083a.g2();
            }
        }).L0();
    }

    public void s0(boolean z11, @NonNull final yf0.q<? super String, ? super String, ? super Long, pf0.j> qVar, @NonNull final yf0.l<? super String, pf0.j> lVar) {
        if (this.f58000a.D0() == null) {
            return;
        }
        ModifySharePasswordParam modifySharePasswordParam = new ModifySharePasswordParam(this.f58000a.D0().getSharingId(), z11 ? com.tplink.iot.view.ipcamera.cloudvideo.b.e() : "");
        CloudVideoRepository cloudVideoRepository = this.f58000a;
        if (cloudVideoRepository == null) {
            return;
        }
        cloudVideoRepository.Y(modifySharePasswordParam).H(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.s
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58096a.y1((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58097a.z1(qVar, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.u
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58099a.A1(lVar, (Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.cloudvideo.v
            @Override // df0.a
            public final void run() throws Exception {
                this.f58101a.B1();
            }
        }).L0();
    }

    public ze0.q<ALCameraDevice> u0(final String str, ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice != null) {
            return ze0.q.h0(aLCameraDevice);
        }
        if (str.equals(T0())) {
            return ze0.q.h0(this.L);
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(ac0.a.h(str)).getCameraDevice();
        if (cameraDevice != null) {
            return ze0.q.h0(cameraDevice);
        }
        final Exception exc = new Exception("Don't find cloud video device with 'deviceId = " + str + "'");
        return this.f58000a.r0().P(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudVideoViewModel.C1(str, exc, (CloudVideoDevicesResultV2) obj);
            }
        });
    }

    public boolean v1(DeviceCloudProductV2 deviceCloudProductV2) {
        return this.f58000a.P0(deviceCloudProductV2);
    }

    public List<com.tplink.libbaseui.base.widget.calendar.a> v2(List<HasVideoTime> list, String str) {
        com.tplink.libbaseui.base.widget.calendar.a aVarU2;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (HasVideoTime hasVideoTime : list) {
                if (hasVideoTime != null) {
                    long jZ = com.tplink.libbaseui.base.utils.y.z(hasVideoTime.getDeviceLocalTime(), str);
                    if (jZ != -1 && (aVarU2 = u2(Long.valueOf(jZ), str)) != null) {
                        arrayList.add(aVarU2);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean w1(String str) {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        ALCameraDevice cameraDevice;
        if (str == null || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || (cameraDevice = tPCameraDeviceContextY0.getCameraDevice()) == null) {
            return true;
        }
        return cameraDevice.isUserRoleTypeDevice();
    }

    public void w2() {
        w10.c.u0(System.currentTimeMillis());
    }

    public void x2() {
        w10.c.v0(System.currentTimeMillis());
    }

    public boolean y0(DeviceCloudProductV2 deviceCloudProductV2) {
        return this.f58000a.a0(deviceCloudProductV2);
    }

    public void y2() {
        w10.c.Z0(System.currentTimeMillis());
    }

    public boolean z0(DeviceCloudProductV2 deviceCloudProductV2) {
        return this.f58000a.b0(deviceCloudProductV2);
    }

    public void z2() {
        this.f58001b.a0(this.L, this.M).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.r0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CloudVideoViewModel.j2((Throwable) obj);
            }
        }).L0();
    }
}
