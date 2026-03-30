package com.tplink.libiotcloud.repository;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.cloudvideo.common.CloudVideoDevice;
import com.tplink.iot.cloud.bean.cloudvideo.common.HasVideoTime;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.cloud.bean.cloudvideo.params.CloudVideoShareParam;
import com.tplink.iot.cloud.bean.cloudvideo.params.DeviceVideoParams;
import com.tplink.iot.cloud.bean.cloudvideo.params.ModifySharePasswordParam;
import com.tplink.iot.cloud.bean.cloudvideo.params.UnbindDeviceParams;
import com.tplink.iot.cloud.bean.cloudvideo.result.CloudVideoPageListResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.CloudVideoShareResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.DeviceOrderListResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.DeviceVideoDateResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.DowngradeInfoResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.ModifyShareCodeResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.OrderPageListResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.TrialResult;
import com.tplink.libiotcloud.api.CloudVideoApiV2;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoDevicesResultV2;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoListParams;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.CountryCodeListResultV2;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceIdListResultV2;
import com.tplink.libiotcloud.bean.cloudvideo.OrderPlatform;
import com.tplink.libiotcloud.bean.cloudvideo.ReleaseCountryFeature;
import com.tplink.libiotcloud.bean.cloudvideo.TapoCareFeatureType;
import com.tplink.libiotcloud.bean.cloudvideo.TrialParamsV2;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import df0.n;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: loaded from: classes6.dex */
public class CloudVideoRepository extends AppUrlRepository {
    private io.reactivex.subjects.c<Boolean> A;
    private AtomicBoolean B;
    private CloudVideoShareResult C;
    protected final u<String, String> D;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CloudVideoApiV2 f65608n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<List<OrderInfo>> f65609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MutableLiveData<DeviceCloudProductV2> f65610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MutableLiveData<DowngradeInfoResult> f65611q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f65612r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<String, DeviceCloudProductV2> f65613s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MutableLiveData<List<DeviceCloudProductV2>> f65614t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<String> f65615u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<String> f65616v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<String> f65617w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List<CloudVideoDevice> f65618x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<String> f65619y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f65620z;

    class a implements df0.g<CountryCodeListResultV2> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CountryCodeListResultV2 countryCodeListResultV2) throws Exception {
            CloudVideoRepository.this.H1(countryCodeListResultV2);
            CloudVideoRepository.this.C1();
        }
    }

    class b implements df0.l<CloudVideoShareResult, Boolean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudVideoShareResult cloudVideoShareResult) throws Exception {
            if (cloudVideoShareResult == null) {
                return Boolean.FALSE;
            }
            CloudVideoRepository.this.C = cloudVideoShareResult;
            return Boolean.TRUE;
        }
    }

    class c implements df0.l<String, t<CloudVideoShareResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CloudVideoShareParam f65623a;

        c(CloudVideoShareParam cloudVideoShareParam) {
            this.f65623a = cloudVideoShareParam;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<CloudVideoShareResult> apply(String str) throws Exception {
            return CloudVideoRepository.this.f65608n.createCloudVideoShareUrl(str, this.f65623a);
        }
    }

    class d implements df0.l<ModifyShareCodeResult, Boolean> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(ModifyShareCodeResult modifyShareCodeResult) throws Exception {
            if (modifyShareCodeResult == null) {
                return Boolean.FALSE;
            }
            if (CloudVideoRepository.this.C != null) {
                CloudVideoRepository.this.C.setPassword(modifyShareCodeResult.getPassword());
            }
            return Boolean.TRUE;
        }
    }

    class e implements df0.l<CloudVideoPageListResult<CloudVideoV2>, List<CloudVideoV2>> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<CloudVideoV2> apply(CloudVideoPageListResult<CloudVideoV2> cloudVideoPageListResult) throws Exception {
            if (cloudVideoPageListResult == null) {
                throw new IoTException(-1, "");
            }
            List<CloudVideoV2> index = cloudVideoPageListResult.getIndex();
            return (index == null || index.isEmpty()) ? new ArrayList() : index;
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            CloudVideoRepository.this.f65609o.postValue(null);
            CloudVideoRepository.this.f65612r = false;
        }
    }

    class g implements df0.g<List<OrderInfo>> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<OrderInfo> list) throws Exception {
            CloudVideoRepository.this.f65609o.postValue(list);
            CloudVideoRepository cloudVideoRepository = CloudVideoRepository.this;
            cloudVideoRepository.f65612r = cloudVideoRepository.H0(list);
        }
    }

    class h implements n<Throwable> {
        h() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "DATA_RETRY".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class i implements df0.l<OrderPageListResult<OrderInfo>, List<OrderInfo>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloudVideoListParams f65631b;

        i(List list, CloudVideoListParams cloudVideoListParams) {
            this.f65630a = list;
            this.f65631b = cloudVideoListParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<OrderInfo> apply(OrderPageListResult<OrderInfo> orderPageListResult) throws Exception {
            if (orderPageListResult == null) {
                throw new IoTException(-1, "");
            }
            long total = orderPageListResult.getTotal();
            if (total == 0) {
                return new ArrayList();
            }
            if (this.f65630a.size() >= total) {
                return this.f65630a;
            }
            List<OrderInfo> orderList = orderPageListResult.getOrderList();
            if (orderList != null && !orderList.isEmpty()) {
                this.f65630a.addAll(orderList);
            }
            if (this.f65630a.size() >= total || orderList == null || orderList.isEmpty()) {
                return this.f65630a;
            }
            this.f65631b.setPage(orderPageListResult.getPage() + 1);
            throw new CloudException(-2, "DATA_RETRY");
        }
    }

    class j implements df0.g<List<DeviceCloudProductV2>> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<DeviceCloudProductV2> list) throws Exception {
            CloudVideoRepository.this.F1(list);
            CloudVideoRepository.this.D1();
        }
    }

    class k implements n<Throwable> {
        k() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "DATA_RETRY".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class l implements df0.l<DeviceOrderListResult<DeviceCloudProductV2>, List<DeviceCloudProductV2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloudVideoListParams f65636b;

        l(List list, CloudVideoListParams cloudVideoListParams) {
            this.f65635a = list;
            this.f65636b = cloudVideoListParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<DeviceCloudProductV2> apply(DeviceOrderListResult<DeviceCloudProductV2> deviceOrderListResult) throws Exception {
            if (deviceOrderListResult == null) {
                throw new IoTException(-1, "");
            }
            long total = deviceOrderListResult.getTotal();
            if (total == 0) {
                return new ArrayList();
            }
            if (this.f65635a.size() >= total) {
                return this.f65635a;
            }
            List<DeviceCloudProductV2> deviceList = deviceOrderListResult.getDeviceList();
            if (deviceList != null && !deviceList.isEmpty()) {
                this.f65635a.addAll(deviceList);
            }
            if (this.f65635a.size() >= total) {
                return this.f65635a;
            }
            this.f65636b.setPage(deviceOrderListResult.getPage() + 1);
            throw new CloudException(-2, "DATA_RETRY");
        }
    }

    class m implements df0.g<Throwable> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.e("getTapoCareServiceCountryList doOnError");
        }
    }

    public CloudVideoRepository(zp.a aVar) {
        super(aVar);
        this.f65609o = new MutableLiveData<>();
        this.f65610p = new MutableLiveData<>();
        this.f65611q = new MutableLiveData<>();
        this.f65612r = false;
        this.f65613s = new ConcurrentHashMap();
        this.f65614t = new MutableLiveData<>();
        this.f65615u = new ArrayList();
        this.f65616v = new ArrayList();
        this.f65617w = new ArrayList();
        this.f65618x = new ArrayList();
        this.f65619y = Collections.synchronizedList(new ArrayList());
        this.f65620z = false;
        this.A = PublishSubject.x1().v1();
        this.B = new AtomicBoolean(false);
        this.D = new u() { // from class: v10.f0
            @Override // ze0.u
            public final ze0.t a(ze0.q qVar) {
                return this.f91082a.x1(qVar);
            }
        };
        this.f65608n = (CloudVideoApiV2) aVar.p().w1(CloudVideoApiV2.class);
    }

    private void B1(String str, DeviceCloudProductV2 deviceCloudProductV2) {
        yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), deviceCloudProductV2, "key_device_cloud_product", ac0.a.h(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1() {
        if (this.f65615u == null) {
            return;
        }
        yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), this.f65615u, "key_support_care_region_list", "key_support_care_region_list");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D1() {
        this.f65614t.postValue(new ArrayList(this.f65613s.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F1(List<DeviceCloudProductV2> list) {
        this.f65613s.clear();
        for (DeviceCloudProductV2 deviceCloudProductV2 : list) {
            String strH = ac0.a.h(deviceCloudProductV2.getDeviceId());
            this.f65613s.put(strH, deviceCloudProductV2);
            w10.e.q(strH, deviceCloudProductV2);
        }
    }

    private void G1(List<CloudVideoDevice> list) {
        this.f65618x.clear();
        this.f65618x.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H0(List<OrderInfo> list) {
        if (list == null) {
            return false;
        }
        for (OrderInfo orderInfo : list) {
            if ("active".equals(orderInfo.getStatus()) && OrderPlatform.ANDROID_IAP.equals(orderInfo.getOrderPlatform())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1(CountryCodeListResultV2 countryCodeListResultV2) {
        if (countryCodeListResultV2 == null || countryCodeListResultV2.getFeatureReleaseCountriesList() == null || countryCodeListResultV2.getFeatureReleaseCountriesList().isEmpty()) {
            this.f65615u.clear();
            this.f65616v.clear();
            this.f65617w.clear();
            return;
        }
        List<ReleaseCountryFeature> featureReleaseCountriesList = countryCodeListResultV2.getFeatureReleaseCountriesList();
        this.f65615u.clear();
        this.f65616v.clear();
        this.f65617w.clear();
        for (ReleaseCountryFeature releaseCountryFeature : featureReleaseCountriesList) {
            if (TapoCareFeatureType.TAPOCARE_PAYMENT.equals(releaseCountryFeature.getFeatureName())) {
                this.f65615u.addAll(releaseCountryFeature.getCountryCodeList());
            }
            if (TapoCareFeatureType.TAPOCARE_PROMOTIONAL_CODE.equals(releaseCountryFeature.getFeatureName())) {
                this.f65616v.addAll(releaseCountryFeature.getCountryCodeList());
            }
            if (TapoCareFeatureType.TAPOCARE_BASIC_PRODUCT.equals(releaseCountryFeature.getFeatureName())) {
                this.f65617w.addAll(releaseCountryFeature.getCountryCodeList());
            }
        }
    }

    private boolean J0(String str) {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = u10.a.g();
        if (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) {
            return false;
        }
        String countryCode = tCAccountBeanE.getCountryCode();
        if (TextUtils.isEmpty(countryCode)) {
            qb0.a.e("isAccountCountryCodeFeature=" + str + " countryCode is empty");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (TapoCareFeatureType.TAPOCARE_PAYMENT.equals(str)) {
            arrayList.addAll(this.f65615u);
        } else if (TapoCareFeatureType.TAPOCARE_PROMOTIONAL_CODE.equals(str)) {
            arrayList.addAll(this.f65616v);
        } else if (TapoCareFeatureType.TAPOCARE_BASIC_PRODUCT.equals(str)) {
            arrayList.addAll(this.f65617w);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (countryCode.equalsIgnoreCase((String) it.next())) {
                qb0.a.e("isAccountCountryCodeFeature=" + str + " countryCode contain ok");
                return true;
            }
        }
        qb0.a.e("isAccountCountryCodeFeature=" + str + " countryCode not contain:" + countryCode);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t R0(ModifySharePasswordParam modifySharePasswordParam, String str) throws Exception {
        return this.f65608n.changeCloudVideoSharePassword(str, modifySharePasswordParam);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ io.reactivex.disposables.b S0(String str, List list, String str2) throws Exception {
        return this.f65608n.deleteCloudVideos(str2, new DeviceVideoParams(str, list)).G(jf0.a.c()).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.a T0(List list, String str) throws Exception {
        UnbindDeviceParams unbindDeviceParams = new UnbindDeviceParams();
        unbindDeviceParams.setUnbindDeviceIdList(list);
        return this.f65608n.deleteDeviceProductList(str, unbindDeviceParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean U0(Integer num) throws Exception {
        return !this.B.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t V0(Integer num) throws Exception {
        this.B.set(true);
        return s0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(Boolean bool) throws Exception {
        this.B.set(false);
        this.A.onNext(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(Throwable th2) throws Exception {
        this.B.set(false);
        this.A.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Y0(String str) throws Exception {
        return this.f65608n.getCareServiceCountryList(str).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Z0(String str, String str2, String str3) throws Exception {
        return this.f65608n.getCloudProduct(str3, str, str2).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(String str, DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
        this.f65610p.postValue(deviceCloudProductV2);
        if (!TextUtils.isEmpty(str)) {
            this.f65613s.put(ac0.a.h(str), deviceCloudProductV2);
        }
        B1(str, deviceCloudProductV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(Throwable th2) throws Exception {
        this.f65610p.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t c1(String str, CloudVideoListParams cloudVideoListParams, String str2) throws Exception {
        return this.f65608n.getAllHasCloudProductDevices(str2, str, cloudVideoListParams.getPage(), 20, "SMART.IPCAMERA").R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t d1(String str, CloudVideoListParams cloudVideoListParams, int i11, String str2, String str3, String str4, String str5, String str6, String str7) throws Exception {
        return this.f65608n.getCloudVideos(str7, str, cloudVideoListParams.getPage(), i11, str2, str3, str4, str5, str6).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t e1(String str, String str2, String str3) throws Exception {
        return this.f65608n.getCloudVideoByUUID(str3, str, str2).R0(jf0.a.c());
    }

    @SuppressLint({"CheckResult"})
    private void f0() {
        q.h0(1).R0(jf0.a.e()).N(new n() { // from class: v10.u
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f91121a.U0((Integer) obj);
            }
        }).P(new df0.l() { // from class: v10.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91122a.V0((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: v10.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91128a.W0((Boolean) obj);
            }
        }, new df0.g() { // from class: v10.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91129a.X0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(CloudVideoDevicesResultV2 cloudVideoDevicesResultV2) throws Exception {
        if (cloudVideoDevicesResultV2 != null) {
            G1(cloudVideoDevicesResultV2.getDeviceList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t g1(String str) throws Exception {
        return this.f65608n.getCloudVideoDevices(str).G(new df0.g() { // from class: v10.o
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91103a.f1((CloudVideoDevicesResultV2) obj);
            }
        }).E(new bb.d()).R0(jf0.a.c());
    }

    private q<List<DeviceCloudProductV2>> h0(String str) {
        return m0(new CloudVideoListParams(0), str).G(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t h1(CountryCodeListResultV2 countryCodeListResultV2) throws Exception {
        return (countryCodeListResultV2 == null || countryCodeListResultV2.getFeatureReleaseCountriesList() == null) ? q.L(new Exception("getTapoCareServiceCountryList fail")) : q.h0(Boolean.TRUE);
    }

    private q<CountryCodeListResultV2> j0() {
        return f().P(new df0.l() { // from class: v10.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91086a.Y0((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(DowngradeInfoResult downgradeInfoResult) throws Exception {
        if (downgradeInfoResult != null) {
            this.f65611q.postValue(downgradeInfoResult);
        }
    }

    private q<DeviceOrderListResult<DeviceCloudProductV2>> l0(final CloudVideoListParams cloudVideoListParams, final String str) {
        return f().k(this.D).P(new df0.l() { // from class: v10.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91054a.c1(str, cloudVideoListParams, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t l1(String str) throws Exception {
        return this.f65608n.getDowngradeInfo(str).R0(jf0.a.c()).G(new df0.g() { // from class: v10.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91100a.j1((DowngradeInfoResult) obj);
            }
        }).E(new df0.g() { // from class: v10.n
            @Override // df0.g
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    private q<List<DeviceCloudProductV2>> m0(CloudVideoListParams cloudVideoListParams, String str) {
        return l0(cloudVideoListParams, str).i0(new l(new ArrayList(), cloudVideoListParams)).B0(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t m1(String str, String str2, String str3, String str4) throws Exception {
        return this.f65608n.getHasVideoDateList(str4, str, str2, str3).R0(jf0.a.c());
    }

    private q<CloudVideoPageListResult<CloudVideoV2>> n0(final CloudVideoListParams cloudVideoListParams, final String str, final int i11, final String str2, final String str3, final String str4, final String str5, final String str6) {
        return f().k(this.D).P(new df0.l() { // from class: v10.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91064a.d1(str, cloudVideoListParams, i11, str2, str3, str4, str5, str6, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t n1(String str, CloudVideoListParams cloudVideoListParams, String str2) throws Exception {
        return this.f65608n.getOrders(str2, str, cloudVideoListParams.getPage(), 20).R0(jf0.a.c());
    }

    private q<List<CloudVideoV2>> o0(CloudVideoListParams cloudVideoListParams, String str, int i11, String str2, String str3, String str4, String str5, String str6) {
        return n0(cloudVideoListParams, str, i11, str2, str3, str4, str5, str6).i0(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List o1(CloudVideoPageListResult cloudVideoPageListResult) throws Exception {
        return (cloudVideoPageListResult == null || cloudVideoPageListResult.getIndex() == null) ? new ArrayList() : cloudVideoPageListResult.getIndex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t p1(String str, int i11, String str2) throws Exception {
        return this.f65608n.getRecentCloudVideo(str2, str, i11, NotificationMsgParam.MessageQueryDirection.DESC).i0(new df0.l() { // from class: v10.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudVideoRepository.o1((CloudVideoPageListResult) obj);
            }
        }).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(DeviceIdListResultV2 deviceIdListResultV2) throws Exception {
        this.f65619y.clear();
        if (deviceIdListResultV2.getSupportedDeviceIdList() != null) {
            for (DeviceIdListResultV2.DeviceParams deviceParams : deviceIdListResultV2.getSupportedDeviceIdList()) {
                if (deviceParams != null) {
                    this.f65619y.add(deviceParams.getDeviceId());
                }
            }
        }
        this.f65620z = !this.f65619y.isEmpty();
    }

    private q<Boolean> s0() {
        return F0().P(new df0.l() { // from class: v10.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudVideoRepository.h1((CountryCodeListResultV2) obj);
            }
        }).E(new df0.g() { // from class: v10.a0
            @Override // df0.g
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        }).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t s1(String str) throws Exception {
        return this.f65608n.getSupportedDeviceIdList(str, "SMART.IPCAMERA").R0(jf0.a.c()).G(new df0.g() { // from class: v10.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91087a.q1((DeviceIdListResultV2) obj);
            }
        }).E(new df0.g() { // from class: v10.i
            @Override // df0.g
            public final void accept(Object obj) {
                qb0.a.e("getSupportedDeviceIdList fail");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(io.reactivex.disposables.b bVar) throws Exception {
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t u1(Boolean bool) throws Exception {
        if (bool != null && !bool.booleanValue()) {
            return q.L(new Exception("tapocare url empty!!"));
        }
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return q.h0(Boolean.valueOf(bool.booleanValue() && L0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t v1(String str, Boolean bool) throws Exception {
        return bool.booleanValue() ? q.h0(str) : q.L(new Exception("CountryCode not support"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t w1(final String str) throws Exception {
        return Z().P(new df0.l() { // from class: v10.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudVideoRepository.v1(str, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t x1(q qVar) {
        return qVar.P(new df0.l() { // from class: v10.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91076a.w1((String) obj);
            }
        });
    }

    private q<OrderPageListResult<OrderInfo>> y0(final CloudVideoListParams cloudVideoListParams, final String str) {
        return f().k(this.D).P(new df0.l() { // from class: v10.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91061a.n1(str, cloudVideoListParams, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t y1(String str, String str2, String str3) throws Exception {
        TrialParamsV2 trialParamsV2 = new TrialParamsV2();
        trialParamsV2.setDeviceId(str);
        trialParamsV2.setDeviceType(str2);
        return this.f65608n.enableTrial(str3, trialParamsV2).R0(jf0.a.c());
    }

    private q<List<OrderInfo>> z0(CloudVideoListParams cloudVideoListParams, String str) {
        return y0(cloudVideoListParams, str).i0(new i(new ArrayList(), cloudVideoListParams)).B0(new h()).G(new g()).E(new f());
    }

    private q<Boolean> z1() {
        return this.A.W0(1L).H(new df0.g() { // from class: v10.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91110a.t1((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: v10.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91112a.u1((Boolean) obj);
            }
        });
    }

    public MutableLiveData<List<OrderInfo>> A0() {
        return this.f65609o;
    }

    public void A1() {
        List arrayList;
        try {
            arrayList = yb0.a.c(ac0.a.h(this.f88749b.e().getCloudUserName()), "key_support_care_region_list", "key_support_care_region_list", String.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f65615u.clear();
        this.f65615u.addAll(arrayList);
    }

    public q<List<OrderInfo>> B0() {
        xc0.g.c();
        return z0(new CloudVideoListParams(0), u10.a.g().e().getAccountId());
    }

    public q<List<CloudVideoV2>> C0(final String str, final int i11) {
        return f().k(this.D).P(new df0.l() { // from class: v10.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91117a.p1(str, i11, (String) obj);
            }
        });
    }

    public CloudVideoShareResult D0() {
        return this.C;
    }

    public q<DeviceIdListResultV2> E0() {
        return f().k(this.D).P(new df0.l() { // from class: v10.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91098a.s1((String) obj);
            }
        });
    }

    public q<TrialResult> E1(final String str, final String str2) {
        return f().k(this.D).P(new df0.l() { // from class: v10.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91091a.y1(str, str2, (String) obj);
            }
        });
    }

    public q<CountryCodeListResultV2> F0() {
        return j0().G(new a()).E(new m());
    }

    public int G0(DeviceCloudProductV2 deviceCloudProductV2, boolean z11) {
        if (deviceCloudProductV2 == null) {
            return -1;
        }
        if (!deviceCloudProductV2.getTrialQualified() || z11) {
            return P0(deviceCloudProductV2) ? 2 : 3;
        }
        return 1;
    }

    public boolean I0() {
        return J0(TapoCareFeatureType.TAPOCARE_BASIC_PRODUCT);
    }

    public boolean K0() {
        return J0(TapoCareFeatureType.TAPOCARE_PROMOTIONAL_CODE);
    }

    public boolean L0() {
        return J0(TapoCareFeatureType.TAPOCARE_PAYMENT);
    }

    public boolean M0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f65619y.contains(str);
    }

    public boolean N0() {
        return this.f65612r;
    }

    public boolean O0() {
        return this.f65620z;
    }

    public boolean P0(DeviceCloudProductV2 deviceCloudProductV2) {
        if (deviceCloudProductV2 != null) {
            return b0(deviceCloudProductV2) || a0(deviceCloudProductV2);
        }
        return false;
    }

    public boolean Q0(String str) {
        DeviceCloudProductV2 deviceCloudProductV2;
        if (str == null || (deviceCloudProductV2 = this.f65613s.get(str)) == null) {
            return false;
        }
        return P0(deviceCloudProductV2);
    }

    public q<Boolean> Y(final ModifySharePasswordParam modifySharePasswordParam) {
        return f().k(this.D).P(new df0.l() { // from class: v10.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91108a.R0(modifySharePasswordParam, (String) obj);
            }
        }).i0(new d()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public q<Boolean> Z() {
        return !this.f65615u.isEmpty() ? L0() ? q.h0(Boolean.TRUE) : q.h0(Boolean.FALSE) : z1();
    }

    public boolean a0(DeviceCloudProductV2 deviceCloudProductV2) {
        if (deviceCloudProductV2 == null) {
            return false;
        }
        if (("kasacare-v3".equalsIgnoreCase(deviceCloudProductV2.getSubscriptionCloudType()) || "kasacare-v2".equalsIgnoreCase(deviceCloudProductV2.getSubscriptionCloudType())) && "canceled".equalsIgnoreCase(deviceCloudProductV2.getStatus())) {
            return true;
        }
        if (deviceCloudProductV2.getTrial() == null || deviceCloudProductV2.getTrial().getStatus() == null) {
            return false;
        }
        return deviceCloudProductV2.getTrial().getStatus().equals("active");
    }

    public boolean b0(DeviceCloudProductV2 deviceCloudProductV2) {
        if (deviceCloudProductV2 == null || deviceCloudProductV2.getOrderId() == null || deviceCloudProductV2.getStatus() == null) {
            return false;
        }
        return deviceCloudProductV2.getStatus().equals("active");
    }

    public q<Boolean> c0(CloudVideoShareParam cloudVideoShareParam) {
        return f().k(this.D).P(new c(cloudVideoShareParam)).i0(new b()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    @Override // p7.a
    protected void d() {
        super.d();
        qb0.a.e(" CloudVideo onCleared");
    }

    public ze0.a d0(final String str, final List<String> list) {
        return f().k(this.D).i0(new df0.l() { // from class: v10.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91088a.S0(str, list, (String) obj);
            }
        }).b0();
    }

    public ze0.a e0(final List<String> list) {
        return f().k(this.D).i0(new df0.l() { // from class: v10.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91124a.T0(list, (String) obj);
            }
        }).b0();
    }

    public q<List<DeviceCloudProductV2>> g0() {
        return h0(u10.a.g().e().getAccountId());
    }

    public DeviceCloudProductV2 i0(String str) {
        return (DeviceCloudProductV2) yb0.a.b(ac0.a.h(this.f88749b.e().getCloudUserName()), "key_device_cloud_product", ac0.a.h(str), DeviceCloudProductV2.class);
    }

    public q<DeviceCloudProductV2> k0(final String str, final String str2) {
        return f().k(this.D).P(new df0.l() { // from class: v10.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91073a.Z0(str, str2, (String) obj);
            }
        }).G(new df0.g() { // from class: v10.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91077a.a1(str, (DeviceCloudProductV2) obj);
            }
        }).E(new df0.g() { // from class: v10.e0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91080a.b1((Throwable) obj);
            }
        });
    }

    public q<List<CloudVideoV2>> p0(String str, int i11, String str2, String str3, String str4) {
        return o0(new CloudVideoListParams(0), str, i11, NotificationMsgParam.MessageQueryDirection.DESC, null, str2, str3, str4);
    }

    public q<CloudVideoV2> q0(final String str, final String str2) {
        return f().k(this.D).P(new df0.l() { // from class: v10.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91083a.e1(str, str2, (String) obj);
            }
        });
    }

    public q<CloudVideoDevicesResultV2> r0() {
        return f().k(this.D).P(new df0.l() { // from class: v10.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91081a.g1((String) obj);
            }
        });
    }

    public MutableLiveData<List<DeviceCloudProductV2>> t0() {
        return this.f65614t;
    }

    public q<DowngradeInfoResult> u0() {
        return f().k(this.D).P(new df0.l() { // from class: v10.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91079a.l1((String) obj);
            }
        });
    }

    public MutableLiveData<DowngradeInfoResult> v0() {
        this.f65611q.setValue(null);
        return this.f65611q;
    }

    public q<DeviceVideoDateResult<HasVideoTime>> w0(final String str, final String str2, final String str3) {
        return f().k(this.D).P(new df0.l() { // from class: v10.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91057a.m1(str, str2, str3, (String) obj);
            }
        });
    }

    @Nullable
    public DeviceCloudProductV2 x0(String str) {
        if (this.f65610p.getValue() != null && TextUtils.equals(this.f65610p.getValue().getDeviceId(), str)) {
            return this.f65610p.getValue();
        }
        return null;
    }
}
