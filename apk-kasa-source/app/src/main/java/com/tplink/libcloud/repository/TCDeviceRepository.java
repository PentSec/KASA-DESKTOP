package com.tplink.libcloud.repository;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceConfigInfoParams;
import com.tplink.cloud.bean.device.params.DeviceConfigInfoUploadParams;
import com.tplink.cloud.bean.device.params.DeviceFeatureParams;
import com.tplink.cloud.bean.device.params.DeviceInfoParams;
import com.tplink.cloud.bean.device.params.DeviceListPageParams;
import com.tplink.cloud.bean.device.params.DeviceUnbindParams;
import com.tplink.cloud.bean.device.params.DeviceUserNumberLimitParams;
import com.tplink.cloud.bean.device.result.DeviceConfigInfoListResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.cloud.bean.device.result.DeviceListPageResult;
import com.tplink.cloud.bean.device.result.DeviceUnbindFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceUserNumberLimitListResult;
import com.tplink.cloud.bean.device.result.DeviceUserNumberLimitResult;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import com.tplink.cloud.bean.share.params.ShareBlacklistParams;
import com.tplink.cloud.bean.share.params.ShareBlacklistUpdateParams;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemUpdateResult;
import com.tplink.cloud.bean.share.result.ShareBlacklistResult;
import com.tplink.cloud.bean.share.result.ShareBlacklistUpdateResult;
import com.tplink.cloud.bean.webservice.params.WebServiceInfoParams;
import com.tplink.cloud.bean.webservice.result.DeviceAvatarResult;
import com.tplink.cloud.bean.webservice.result.WebServiceInfoResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class TCDeviceRepository extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m7.c f65497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m7.j f65498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m7.k f65499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m7.d f65500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, TCDeviceBean> f65501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MutableLiveData<List<TCDeviceBean>> f65502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<List<ShareBlacklistItemResult>> f65503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<ShareBlacklistItemResult> f65504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap<EnumDeviceType, Integer> f65505m;

    class a implements df0.l<Throwable, TCDeviceBean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TCDeviceBean f65506a;

        a(TCDeviceBean tCDeviceBean) {
            this.f65506a = tCDeviceBean;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TCDeviceBean apply(Throwable th2) throws Exception {
            th2.printStackTrace();
            return this.f65506a;
        }
    }

    class a0 implements df0.l<List<TCDeviceBean>, ze0.t<List<TCDeviceBean>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65508a;

        a0(List list) {
            this.f65508a = list;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<List<TCDeviceBean>> apply(List<TCDeviceBean> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f65508a);
            arrayList.addAll(list);
            return ze0.q.h0(arrayList);
        }
    }

    class b implements df0.l<DeviceInfoResult, TCDeviceBean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TCDeviceBean apply(DeviceInfoResult deviceInfoResult) throws Exception {
            return new TCDeviceBean(deviceInfoResult);
        }
    }

    class b0 implements df0.l<TCDeviceBean, ze0.t<TCDeviceBean>> {
        b0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<TCDeviceBean> apply(TCDeviceBean tCDeviceBean) throws Exception {
            return TCDeviceRepository.this.W(tCDeviceBean);
        }
    }

    class c implements df0.l<CloudResult<DeviceInfoResult>, DeviceInfoResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65512a;

        c(String str) {
            this.f65512a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceInfoResult apply(CloudResult<DeviceInfoResult> cloudResult) throws Exception {
            TCDeviceRepository.this.X(this.f65512a, cloudResult.getResult());
            return cloudResult.getResult();
        }
    }

    class d implements df0.l<CloudResult<DeviceInfoResult>, DeviceInfoResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65514a;

        d(String str) {
            this.f65514a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceInfoResult apply(CloudResult<DeviceInfoResult> cloudResult) throws Exception {
            TCDeviceRepository.this.X(this.f65514a, cloudResult.getResult());
            return cloudResult.getResult();
        }
    }

    class e implements df0.l<String, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f65516a;

        e(Map map) {
            this.f65516a = map;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(String str) throws Exception {
            return TCDeviceRepository.this.O(str, (List) this.f65516a.get(str)).t0(Boolean.FALSE);
        }
    }

    class f implements df0.l<CloudResult<DeviceUnbindFeatureResult>, Boolean> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<DeviceUnbindFeatureResult> cloudResult) throws Exception {
            return Boolean.TRUE;
        }
    }

    class g implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65519a;

        g(List list) {
            this.f65519a = list;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            TCDeviceRepository.this.Q(this.f65519a);
        }
    }

    class h implements df0.n<Throwable> {
        h() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            return (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -2;
        }
    }

    class i implements df0.l<DeviceListPageResult, List<TCDeviceBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceListPageParams f65523b;

        i(List list, DeviceListPageParams deviceListPageParams) {
            this.f65522a = list;
            this.f65523b = deviceListPageParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<TCDeviceBean> apply(DeviceListPageResult deviceListPageResult) throws Exception {
            this.f65522a.addAll(TCDeviceRepository.this.I(deviceListPageResult));
            DeviceListPageParams deviceListPageParams = this.f65523b;
            deviceListPageParams.setIndex(deviceListPageParams.getIndex() + this.f65523b.getLimit());
            if (this.f65523b.getIndex() > this.f65522a.size()) {
                return this.f65522a;
            }
            throw new CloudException(-2, "");
        }
    }

    class j implements df0.l<CloudResult<DeviceListPageResult>, DeviceListPageResult> {
        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceListPageResult apply(CloudResult<DeviceListPageResult> cloudResult) throws Exception {
            return cloudResult.getResult();
        }
    }

    class k implements df0.g<List<ShareBlacklistItemResult>> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<ShareBlacklistItemResult> list) throws Exception {
            TCDeviceRepository.this.f65504l.clear();
            if (list != null && !list.isEmpty()) {
                TCDeviceRepository.this.f65504l.addAll(list);
            }
            TCDeviceRepository.this.f65503k.postValue(TCDeviceRepository.this.f65504l);
        }
    }

    class l implements df0.n<Throwable> {
        l() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (cloudException.getErrCode() == -2 && "retry_get_data".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class m implements df0.l<CloudResult<ShareBlacklistResult>, List<ShareBlacklistItemResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ShareBlacklistParams f65529b;

        m(List list, ShareBlacklistParams shareBlacklistParams) {
            this.f65528a = list;
            this.f65529b = shareBlacklistParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ShareBlacklistItemResult> apply(CloudResult<ShareBlacklistResult> cloudResult) throws Exception {
            ShareBlacklistResult result = cloudResult.getResult();
            if (result == null) {
                throw new CloudException(-1, "");
            }
            if (result.getTotal() == 0) {
                return new ArrayList();
            }
            if (this.f65528a.size() >= result.getTotal()) {
                return this.f65528a;
            }
            List<ShareBlacklistItemResult> blackList = result.getBlackList();
            if (blackList != null && !blackList.isEmpty()) {
                this.f65528a.addAll(blackList);
            }
            if (this.f65528a.size() >= result.getTotal()) {
                return this.f65528a;
            }
            this.f65529b.setIndex(this.f65528a.size());
            throw new CloudException(-2, "retry_get_data");
        }
    }

    class o implements df0.l<CloudResult<ShareBlacklistUpdateResult>, Boolean> {
        o() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<ShareBlacklistUpdateResult> cloudResult) throws Exception {
            ShareBlacklistUpdateResult result = cloudResult.getResult();
            if (result == null) {
                throw new CloudException(-1, "");
            }
            List<ShareBlacklistItemUpdateResult> updateList = result.getUpdateList();
            if (updateList == null || updateList.isEmpty()) {
                throw new CloudException(-1, "");
            }
            if (updateList.get(0).getErrorCode() == 0) {
                return Boolean.TRUE;
            }
            throw new CloudException(updateList.get(0).getErrorCode(), "");
        }
    }

    class p implements df0.l<CloudResult<ShareBlacklistUpdateResult>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShareBlacklistUpdateParams f65533a;

        p(ShareBlacklistUpdateParams shareBlacklistUpdateParams) {
            this.f65533a = shareBlacklistUpdateParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<ShareBlacklistUpdateResult> cloudResult) throws Exception {
            ShareBlacklistUpdateResult result = cloudResult.getResult();
            if (result == null) {
                throw new CloudException(-1, "");
            }
            List<ShareBlacklistItemUpdateResult> updateList = result.getUpdateList();
            if (updateList == null || updateList.isEmpty()) {
                throw new CloudException(-1, "");
            }
            if (updateList.get(0).getErrorCode() != 0) {
                throw new CloudException(updateList.get(0).getErrorCode(), "");
            }
            Iterator it = TCDeviceRepository.this.f65504l.iterator();
            for (String str : this.f65533a.getBlackList()) {
                while (it.hasNext()) {
                    if (TextUtils.equals(((ShareBlacklistItemResult) it.next()).getEmail(), str)) {
                        it.remove();
                    }
                }
            }
            TCDeviceRepository.this.f65503k.postValue(TCDeviceRepository.this.f65504l);
            return Boolean.TRUE;
        }
    }

    class q implements df0.l<CloudResult<DeviceConfigInfoListResult>, DeviceConfigInfoListResult> {
        q() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceConfigInfoListResult apply(CloudResult<DeviceConfigInfoListResult> cloudResult) throws Exception {
            return cloudResult.getResult();
        }
    }

    class r implements df0.l<CloudResult<DeviceAvatarResult>, DeviceAvatarResult> {
        r() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceAvatarResult apply(CloudResult<DeviceAvatarResult> cloudResult) throws Exception {
            return cloudResult.getResult();
        }
    }

    class s implements df0.l<List<TCDeviceBean>, List<TCDeviceBean>> {
        s() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<TCDeviceBean> apply(List<TCDeviceBean> list) throws Exception {
            TCDeviceRepository.this.V(list);
            TCDeviceRepository.this.S();
            if (list != null) {
                list.size();
            }
            return list;
        }
    }

    class t implements df0.l<CloudResult<WebServiceInfoResult>, ze0.t<CloudResult<DeviceAvatarResult>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f65539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65540c;

        t(String str, byte[] bArr, String str2) {
            this.f65538a = str;
            this.f65539b = bArr;
            this.f65540c = str2;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<CloudResult<DeviceAvatarResult>> apply(CloudResult<WebServiceInfoResult> cloudResult) throws Exception {
            String str = cloudResult.getResult().getServiceUrls().get("device.avatar");
            if (str == null) {
                return ze0.q.L(new CloudException(-1, null));
            }
            return TCDeviceRepository.this.f65499g.i(str + "/res/uploadDeviceAvatar", this.f65540c, MultipartBody.Part.createFormData("attachment", "avatar.png", RequestBody.create(MediaType.get(this.f65538a), this.f65539b)));
        }
    }

    class u implements df0.l<CloudResult<WebServiceInfoResult>, ze0.t<CloudResult<Void>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f65545d;

        u(String str, String str2, String str3, String str4) {
            this.f65542a = str;
            this.f65543b = str2;
            this.f65544c = str3;
            this.f65545d = str4;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<CloudResult<Void>> apply(CloudResult<WebServiceInfoResult> cloudResult) throws Exception {
            String str = cloudResult.getResult().getServiceUrls().get("device.config");
            if (str == null) {
                return ze0.q.L(new CloudException(-1, null));
            }
            return TCDeviceRepository.this.f65499g.d(str + "/res/uploadDeviceConfigInfo", new DeviceConfigInfoUploadParams(this.f65542a, this.f65543b, this.f65544c, this.f65545d));
        }
    }

    class v implements df0.l<CloudResult<Void>, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65547a;

        v(String str) {
            this.f65547a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(CloudResult<Void> cloudResult) throws Exception {
            TCDeviceRepository.this.P(this.f65547a);
            return ze0.q.h0(this.f65547a);
        }
    }

    class w implements df0.l<CloudResult<FirmwareListResult>, FirmwareListResult> {
        w() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FirmwareListResult apply(CloudResult<FirmwareListResult> cloudResult) throws Exception {
            return cloudResult.getResult();
        }
    }

    class x implements df0.g<CloudResult<DeviceUserNumberLimitListResult>> {
        x() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudResult<DeviceUserNumberLimitListResult> cloudResult) throws Exception {
            TCDeviceRepository.this.Y(cloudResult);
        }
    }

    class y implements df0.g<List<TCDeviceBean>> {
        y() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<TCDeviceBean> list) throws Exception {
            Iterator it = TCDeviceRepository.this.f65501i.entrySet().iterator();
            while (it.hasNext()) {
                if (((TCDeviceBean) ((Map.Entry) it.next()).getValue()).isCameraObject()) {
                    it.remove();
                }
            }
            for (TCDeviceBean tCDeviceBean : list) {
                if (tCDeviceBean.isCameraObject()) {
                    TCDeviceRepository.this.f65501i.put(tCDeviceBean.getDeviceId(), tCDeviceBean);
                }
            }
            TCDeviceRepository.this.S();
        }
    }

    class z implements df0.l<List<TCDeviceBean>, ze0.t<List<TCDeviceBean>>> {
        z() {
        }

        @Override // df0.l
        @SuppressLint({"CheckResult"})
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<List<TCDeviceBean>> apply(List<TCDeviceBean> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (TCDeviceBean tCDeviceBean : list) {
                if (!tCDeviceBean.isTapoCamera() || tCDeviceBean.isSameRegion()) {
                    arrayList2.add(tCDeviceBean);
                } else {
                    arrayList.add(tCDeviceBean);
                }
            }
            return arrayList.isEmpty() ? ze0.q.h0(arrayList2) : TCDeviceRepository.this.z(arrayList, arrayList2);
        }
    }

    public TCDeviceRepository(n7.b bVar) {
        super(bVar);
        this.f65501i = new HashMap();
        this.f65502j = new MutableLiveData<>();
        this.f65503k = new MutableLiveData<>();
        this.f65504l = new ArrayList();
        this.f65505m = new HashMap<>();
        this.f65497e = (m7.c) bVar.i().w1(m7.c.class);
        this.f65498f = (m7.j) bVar.i().w1(m7.j.class);
        this.f65499g = (m7.k) bVar.i().w1(m7.k.class);
        this.f65500h = (m7.d) bVar.i().w1(m7.d.class);
        this.f65505m.put(EnumDeviceType.TAPO_PLUG, 8);
        this.f65505m.put(EnumDeviceType.TAPO_REMODEL_KASA_PLUG, 8);
        this.f65505m.put(EnumDeviceType.TAPO_BULB, 8);
        this.f65505m.put(EnumDeviceType.TAPO_SWITCH, 8);
        this.f65505m.put(EnumDeviceType.TAPO_REMODEL_KASA_SWITCH, 8);
        this.f65505m.put(EnumDeviceType.TAPO_HUB, 8);
        this.f65505m.put(EnumDeviceType.TAPO_CAMERA, 2);
        this.f65505m.put(EnumDeviceType.TAPO_DOORBELL, 2);
        this.f65505m.put(EnumDeviceType.ROBOVAC, 5);
    }

    private ze0.q<DeviceListPageResult> E(DeviceListPageParams deviceListPageParams) {
        return this.f65497e.f(this.f88749b.g(), deviceListPageParams).i0(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<TCDeviceBean> I(DeviceListPageResult deviceListPageResult) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceInfoResult> it = deviceListPageResult.getDeviceList().iterator();
        while (it.hasNext()) {
            arrayList.add(new TCDeviceBean(it.next()));
        }
        return arrayList;
    }

    private ze0.q<List<ShareBlacklistItemResult>> J(ShareBlacklistParams shareBlacklistParams) {
        return this.f65498f.b(this.f88749b.g(), shareBlacklistParams).R0(jf0.a.c()).i0(new m(new ArrayList(), shareBlacklistParams)).B0(new l());
    }

    private Map<String, List<String>> M(List<String> list) {
        HashMap map = new HashMap();
        for (String str : list) {
            TCDeviceBean tCDeviceBean = this.f65501i.get(str);
            if (tCDeviceBean != null && tCDeviceBean.getAppServerUrl() != null) {
                String appServerUrl = tCDeviceBean.getAppServerUrl();
                if (!TextUtils.isEmpty(appServerUrl)) {
                    List list2 = (List) map.get(appServerUrl);
                    if (list2 != null) {
                        list2.add(str);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        map.put(appServerUrl, arrayList);
                    }
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> O(String str, List<String> list) {
        return this.f65497e.a(str, new DeviceFeatureParams(this.f88749b.e().getCloudUserName(), list)).R0(jf0.a.c()).H(new g(list)).i0(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(String str) {
        this.f65501i.remove(str);
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f65501i.remove(it.next());
        }
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        this.f65502j.postValue(new ArrayList(this.f65501i.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(List<TCDeviceBean> list) {
        this.f65501i.clear();
        for (TCDeviceBean tCDeviceBean : list) {
            this.f65501i.put(tCDeviceBean.getDeviceId(), tCDeviceBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<TCDeviceBean> W(TCDeviceBean tCDeviceBean) {
        return D(tCDeviceBean.getAppServerUrl(), tCDeviceBean.getDeviceId()).i0(new b()).s0(new a(tCDeviceBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(String str, DeviceInfoResult deviceInfoResult) {
        this.f65501i.put(str, new TCDeviceBean(deviceInfoResult));
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(CloudResult<DeviceUserNumberLimitListResult> cloudResult) {
        DeviceUserNumberLimitListResult result;
        List<DeviceUserNumberLimitResult> userNumberLimitList;
        if (cloudResult == null || cloudResult.getErrorCode() != 0 || (result = cloudResult.getResult()) == null || (userNumberLimitList = result.getUserNumberLimitList()) == null) {
            return;
        }
        for (DeviceUserNumberLimitResult deviceUserNumberLimitResult : userNumberLimitList) {
            String deviceType = deviceUserNumberLimitResult.getDeviceType();
            int userNumberLimit = deviceUserNumberLimitResult.getUserNumberLimit();
            if (deviceType != null && userNumberLimit > 0) {
                this.f65505m.put(EnumDeviceType.fromType(deviceType), Integer.valueOf(userNumberLimit));
            }
        }
    }

    private ze0.q<CloudResult<DeviceUserNumberLimitListResult>> u(DeviceUserNumberLimitParams deviceUserNumberLimitParams) {
        return this.f65497e.b(this.f88749b.g(), deviceUserNumberLimitParams).R0(jf0.a.c()).G(new x());
    }

    private ze0.q<List<TCDeviceBean>> w(DeviceListPageParams deviceListPageParams) {
        return E(deviceListPageParams).i0(new i(new ArrayList(), deviceListPageParams)).B0(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.t<List<TCDeviceBean>> z(List<TCDeviceBean> list, List<TCDeviceBean> list2) {
        return ze0.q.a0(list).P(new b0()).i1().k(new a0(list2));
    }

    public ze0.q<List<TCDeviceBean>> A() {
        return x(EnumDeviceType.TAPO_CAMERA.getDeviceType(), EnumDeviceType.TAPO_DOORBELL.getDeviceType(), EnumDeviceType.TAPO_HUB.getDeviceType()).G(new y());
    }

    public ze0.q<DeviceConfigInfoListResult> B(List<String> list) {
        return this.f65497e.e(this.f88749b.g(), new DeviceConfigInfoParams(list, true)).i0(new q());
    }

    public ze0.q<DeviceInfoResult> C(String str) {
        return this.f65497e.h(this.f88749b.g(), new DeviceInfoParams(str)).i0(new d(str));
    }

    public ze0.q<DeviceInfoResult> D(String str, String str2) {
        return this.f65497e.h(str, new DeviceInfoParams(str2)).i0(new c(str2));
    }

    public ze0.q<FirmwareListResult> F(FirmwareInfoParams firmwareInfoParams) {
        return this.f65500h.a(this.f88749b.g(), firmwareInfoParams).i0(new w());
    }

    public MutableLiveData<List<TCDeviceBean>> G() {
        return this.f65502j;
    }

    public int H(String str) {
        EnumDeviceType enumDeviceTypeFromType;
        Integer num;
        if (str == null || (num = this.f65505m.get((enumDeviceTypeFromType = EnumDeviceType.fromType(str)))) == null) {
            return 8;
        }
        int iIntValue = num.intValue();
        return iIntValue > 0 ? iIntValue : yc0.c.i(enumDeviceTypeFromType) ? 2 : 8;
    }

    public List<ShareBlacklistItemResult> K() {
        return this.f65504l;
    }

    public MutableLiveData<List<ShareBlacklistItemResult>> L() {
        return this.f65503k;
    }

    public boolean N() {
        Object obj = this.f65497e;
        return !(obj instanceof l7.a) || ((l7.a) obj).x1();
    }

    public ze0.q<Boolean> R(ShareBlacklistUpdateParams shareBlacklistUpdateParams) {
        return this.f65498f.a(this.f88749b.g(), shareBlacklistUpdateParams).R0(jf0.a.c()).i0(new p(shareBlacklistUpdateParams));
    }

    public ze0.q<Boolean> T(List<String> list) {
        Map<String, List<String>> mapM = M(list);
        return !mapM.isEmpty() ? ze0.q.a0(mapM.keySet()).R0(jf0.a.c()).P(new e(mapM)) : ze0.q.h0(Boolean.TRUE);
    }

    public ze0.q<String> U(String str, String str2, String str3) {
        return this.f65497e.g(str, new DeviceUnbindParams(str2, str3)).P(new v(str2));
    }

    public ze0.q<DeviceAvatarResult> Z(String str, String str2, byte[] bArr) {
        return this.f65499g.f(this.f88749b.g(), new WebServiceInfoParams(Collections.singletonList("device.avatar"))).P(new t(str2, bArr, str)).i0(new r());
    }

    public ze0.a a0(String str, String str2, String str3, String str4) {
        return this.f65499g.f(this.f88749b.g(), new WebServiceInfoParams(Collections.singletonList("device.config"))).P(new u(str2, str, str3, str4)).b0();
    }

    public ze0.q<Boolean> s(ShareBlacklistUpdateParams shareBlacklistUpdateParams) {
        return this.f65498f.c(this.f88749b.g(), shareBlacklistUpdateParams).R0(jf0.a.c()).i0(new o()).E(new n());
    }

    public ze0.a t() {
        DeviceUserNumberLimitParams deviceUserNumberLimitParams = new DeviceUserNumberLimitParams();
        deviceUserNumberLimitParams.setDeviceTypeList(Arrays.asList(yc0.a.a()));
        return u(deviceUserNumberLimitParams).b0();
    }

    public ze0.q<List<TCDeviceBean>> v() {
        xc0.c.m();
        return x(yc0.a.a()).i0(new s());
    }

    public ze0.q<List<TCDeviceBean>> x(String... strArr) {
        return w(new DeviceListPageParams((String) null, 0, 20, strArr)).P(new z());
    }

    public ze0.q<List<ShareBlacklistItemResult>> y() {
        return J(new ShareBlacklistParams(0, 20)).G(new k());
    }

    class n implements df0.g<Throwable> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
        }
    }
}
