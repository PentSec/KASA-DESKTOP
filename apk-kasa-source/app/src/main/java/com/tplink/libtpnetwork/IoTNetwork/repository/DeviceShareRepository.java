package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.text.TextUtils;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.share.common.LaunchFailBean;
import com.tplink.iot.cloud.bean.share.device.DeviceOwnerInfoResult;
import com.tplink.iot.cloud.bean.share.device.DeviceUserInfoResult;
import com.tplink.iot.cloud.bean.share.device.DeviceUserListResult;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUserRoleListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUserRoleParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUsersParams;
import com.tplink.iot.cloud.bean.share.params.UserAccountBean;
import com.tplink.iot.cloud.bean.share.result.DeviceShareActionHandleListResult;
import com.tplink.iot.cloud.bean.share.result.DeviceShareLaunchResult;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceListResult;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceResult;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceOwnerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ICEDataFromCloudPCResult;
import com.tplink.libtpnetwork.IoTNetwork.repository.DeviceShareRepository;
import com.tplinkra.iot.ErrorConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceShareRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.n f70272j;

    class a implements df0.l<String, t<Integer>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceShareListParams f70273a;

        /* JADX INFO: renamed from: com.tplink.libtpnetwork.IoTNetwork.repository.DeviceShareRepository$a$a, reason: collision with other inner class name */
        class C0419a implements df0.l<DeviceShareLaunchResult, Integer> {
            C0419a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer apply(DeviceShareLaunchResult deviceShareLaunchResult) throws Exception {
                boolean z11;
                ICEDataFromCloudPCResult iCEDataFromCloudPCResult;
                if (deviceShareLaunchResult == null || deviceShareLaunchResult.getFailList() == null || deviceShareLaunchResult.getFailList().size() <= 0) {
                    z11 = true;
                } else {
                    for (LaunchFailBean launchFailBean : deviceShareLaunchResult.getFailList()) {
                        if (launchFailBean.getCode() == 12301 && (iCEDataFromCloudPCResult = (ICEDataFromCloudPCResult) xc0.b.a(launchFailBean.getData(), ICEDataFromCloudPCResult.class)) != null) {
                            int codeFromPC = iCEDataFromCloudPCResult.getCodeFromPC();
                            if (codeFromPC == -20618) {
                                return Integer.valueOf(ErrorConstants.APP_USER_ACCOUNT_NOT_FOUND);
                            }
                            if (codeFromPC == -20508) {
                                return Integer.valueOf(ErrorConstants.APP_DEVICE_ASSOCIATION_LIMIT_EXCEEDED);
                            }
                        }
                    }
                    z11 = false;
                }
                return z11 ? 0 : -1;
            }
        }

        a(DeviceShareListParams deviceShareListParams) {
            this.f70273a = deviceShareListParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Integer> apply(String str) throws Exception {
            return DeviceShareRepository.this.f70272j.k(str, this.f70273a).R0(jf0.a.c()).i0(new C0419a()).t0(-1);
        }
    }

    class b implements df0.l<String, t<DeviceShareActionHandleListResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceShareActionListParams f70276a;

        b(DeviceShareActionListParams deviceShareActionListParams) {
            this.f70276a = deviceShareActionListParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<DeviceShareActionHandleListResult> apply(String str) throws Exception {
            return DeviceShareRepository.this.f70272j.t0(str, this.f70276a).R0(jf0.a.c());
        }
    }

    class c implements df0.l<String, t<ShareDeviceListResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingListPageParams f70278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f70280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f70281d;

        c(ThingListPageParams thingListPageParams, String str, String str2, String str3) {
            this.f70278a = thingListPageParams;
            this.f70279b = str;
            this.f70280c = str2;
            this.f70281d = str3;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<ShareDeviceListResult> apply(String str) throws Exception {
            return DeviceShareRepository.this.f70272j.H(str, this.f70278a.getPage(), this.f70278a.getPageSize(), this.f70279b, this.f70280c, this.f70281d).R0(jf0.a.c());
        }
    }

    class d implements df0.l<String, t<DeviceUserListResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f70284b;

        class a implements df0.g<DeviceUserListResult> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(DeviceUserListResult deviceUserListResult) throws Exception {
                d dVar = d.this;
                DeviceShareRepository.this.I(dVar.f70283a, deviceUserListResult);
            }
        }

        d(String str, boolean z11) {
            this.f70283a = str;
            this.f70284b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<DeviceUserListResult> apply(String str) throws Exception {
            return DeviceShareRepository.this.f70272j.k1(str, this.f70283a, this.f70284b).R0(jf0.a.c()).G(new a());
        }
    }

    class e implements df0.l<String, t<DeviceOwnerInfoResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f70288b;

        class a implements df0.g<DeviceOwnerInfoResult> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(DeviceOwnerInfoResult deviceOwnerInfoResult) throws Exception {
                e eVar = e.this;
                DeviceShareRepository.this.H(eVar.f70287a, deviceOwnerInfoResult);
            }
        }

        e(String str, boolean z11) {
            this.f70287a = str;
            this.f70288b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<DeviceOwnerInfoResult> apply(String str) throws Exception {
            return DeviceShareRepository.this.f70272j.Y(str, this.f70287a, this.f70288b).R0(jf0.a.c()).G(new a());
        }
    }

    class f implements df0.l<BaseALIoTDevice, t<Boolean>> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Boolean> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            if (!(baseALIoTDevice instanceof ALKasaDevice)) {
                if (baseALIoTDevice.isUserRoleTypeDevice()) {
                    DeviceShareRepository.this.u(baseALIoTDevice.getDeviceId(), baseALIoTDevice.isTapoSubDevice()).L0();
                } else {
                    DeviceShareRepository.this.v(baseALIoTDevice.getDeviceId(), baseALIoTDevice.isTapoSubDevice()).L0();
                }
            }
            return ze0.q.h0(Boolean.TRUE);
        }
    }

    class g implements df0.l<List<BaseALIoTDevice>, t<BaseALIoTDevice>> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<BaseALIoTDevice> apply(List<BaseALIoTDevice> list) throws Exception {
            return ze0.q.a0(list);
        }
    }

    public DeviceShareRepository(zp.a aVar) {
        super(aVar);
        this.f70272j = (yp.n) aVar.p().w1(yp.n.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ io.reactivex.disposables.b A(final String str, final DeviceUsersParams deviceUsersParams, String str2) throws Exception {
        return this.f70272j.q(str2, str, deviceUsersParams).G(jf0.a.c()).l(new df0.a() { // from class: f80.q
            @Override // df0.a
            public final void run() throws Exception {
                this.f75847a.z(deviceUsersParams, str);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ io.reactivex.disposables.b B(DeviceUserRoleListParams deviceUserRoleListParams, String str) throws Exception {
        return this.f70272j.I(str, deviceUserRoleListParams).G(jf0.a.c()).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List C(List list, ThingListPageParams thingListPageParams, ShareDeviceListResult shareDeviceListResult) throws Exception {
        list.addAll(shareDeviceListResult.getData());
        thingListPageParams.setPage(thingListPageParams.getPage() + 1);
        if (list.size() >= shareDeviceListResult.getTotal()) {
            return list;
        }
        throw new CloudException(-2, "DATA_RETRY");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean D(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    private void F() {
        ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).b3();
    }

    private void G(String str, List<String> list) {
        BaseALIoTDevice baseALIoTDeviceT;
        DeviceManagerInfoBean deviceManagerInfo;
        if (list == null || list.isEmpty() || str == null || str.isEmpty() || (baseALIoTDeviceT = t(str)) == null || (deviceManagerInfo = baseALIoTDeviceT.getDeviceManagerInfo()) == null || deviceManagerInfo.getUserInfo() == null || deviceManagerInfo.getUserInfo().isEmpty()) {
            return;
        }
        Iterator<TCDeviceUserInfoBean> it = deviceManagerInfo.getUserInfo().iterator();
        while (it.hasNext()) {
            TCDeviceUserInfoBean next = it.next();
            if (next != null && list.contains(next.getCloudUserName())) {
                it.remove();
            }
        }
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(String str, DeviceOwnerInfoResult deviceOwnerInfoResult) {
        BaseALIoTDevice baseALIoTDeviceT;
        if (TextUtils.isEmpty(str) || (baseALIoTDeviceT = t(str)) == null) {
            return;
        }
        DeviceManagerInfoBean deviceManagerInfo = baseALIoTDeviceT.getDeviceManagerInfo();
        if (deviceManagerInfo == null) {
            deviceManagerInfo = new DeviceManagerInfoBean();
            baseALIoTDeviceT.setDeviceManagerInfo(deviceManagerInfo);
        }
        deviceManagerInfo.setOwnerInfo(new TCDeviceOwnerInfoBean(deviceOwnerInfoResult));
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(String str, DeviceUserListResult deviceUserListResult) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceUserInfoResult> it = deviceUserListResult.getUserList().iterator();
        while (it.hasNext()) {
            arrayList.add(new TCDeviceUserInfoBean(it.next()));
        }
        BaseALIoTDevice baseALIoTDeviceT = t(str);
        if (baseALIoTDeviceT != null) {
            DeviceManagerInfoBean deviceManagerInfo = baseALIoTDeviceT.getDeviceManagerInfo();
            if (deviceManagerInfo == null) {
                deviceManagerInfo = new DeviceManagerInfoBean();
                baseALIoTDeviceT.setDeviceManagerInfo(deviceManagerInfo);
            }
            List<TCDeviceUserInfoBean> userInfo = deviceManagerInfo.getUserInfo();
            if (userInfo == null) {
                userInfo = new ArrayList<>();
                deviceManagerInfo.setUserInfo(userInfo);
            }
            userInfo.clear();
            userInfo.addAll(arrayList);
            F();
        }
    }

    private ze0.q<List<ShareDeviceResult>> s(final ThingListPageParams thingListPageParams, String str, String str2, String str3) {
        final ArrayList arrayList = new ArrayList();
        return x(thingListPageParams, str, str2, str3).i0(new df0.l() { // from class: f80.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return DeviceShareRepository.C(arrayList, thingListPageParams, (ShareDeviceListResult) obj);
            }
        }).B0(new df0.n() { // from class: f80.n
            @Override // df0.n
            public final boolean test(Object obj) {
                return DeviceShareRepository.D((Throwable) obj);
            }
        });
    }

    private BaseALIoTDevice t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return TPIoTClientManager.W0(ac0.a.h(str));
    }

    private ze0.q<ShareDeviceListResult> x(ThingListPageParams thingListPageParams, String str, String str2, String str3) {
        return e().P(new c(thingListPageParams, str, str2, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(DeviceUsersParams deviceUsersParams, String str) throws Exception {
        List<UserAccountBean> userAccountList = deviceUsersParams.getUserAccountList();
        ArrayList arrayList = new ArrayList();
        if (userAccountList != null && !userAccountList.isEmpty()) {
            Iterator<UserAccountBean> it = userAccountList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getUserAccount());
            }
        }
        G(str, arrayList);
    }

    public ze0.q<Integer> E(DeviceShareListParams deviceShareListParams) {
        return e().P(new a(deviceShareListParams));
    }

    public ze0.a k(List<DeviceUserRoleParams> list) {
        String email = this.f88749b.e().getEmail();
        if (email == null || email.isEmpty()) {
            email = this.f88749b.e().getCloudUserName();
        }
        return p(new DeviceUserRoleListParams(email, list));
    }

    public ze0.a o(final String str, final DeviceUsersParams deviceUsersParams) {
        return e().i0(new df0.l() { // from class: f80.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75838a.A(str, deviceUsersParams, (String) obj);
            }
        }).b0();
    }

    public ze0.a p(final DeviceUserRoleListParams deviceUserRoleListParams) {
        return e().i0(new df0.l() { // from class: f80.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75833a.B(deviceUserRoleListParams, (String) obj);
            }
        }).b0();
    }

    public ze0.q<Boolean> q() {
        List<BaseALIoTDevice> value = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).Q0().getValue();
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (baseALIoTDevice.isHasThingOrCloudDevice()) {
                arrayList.add(baseALIoTDevice);
            }
        }
        return w(arrayList);
    }

    public ze0.q<List<ShareDeviceResult>> r(String str, String str2, String str3) {
        return s(new ThingListPageParams(0, 20), str, str2, str3);
    }

    public ze0.q<DeviceOwnerInfoResult> u(String str, boolean z11) {
        return e().P(new e(str, z11));
    }

    public ze0.q<DeviceUserListResult> v(String str, boolean z11) {
        return e().P(new d(str, z11));
    }

    public ze0.q<Boolean> w(List<BaseALIoTDevice> list) {
        return ze0.q.h0(list).P(new g()).P(new f());
    }

    public ze0.q<DeviceShareActionHandleListResult> y(DeviceShareActionListParams deviceShareActionListParams) {
        return e().P(new b(deviceShareActionListParams));
    }
}
