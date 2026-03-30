package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.cloud.bean.push.params.NotificationMsgIdListParams;
import com.tplink.cloud.bean.push.params.NotificationMsgTypeListParams;
import com.tplink.cloud.bean.push.params.NotificationParams;
import com.tplink.cloud.bean.push.params.PushInfoParams;
import com.tplink.cloud.bean.push.params.SilentModeGetParams;
import com.tplink.cloud.bean.push.params.SubscribeItemParams;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import com.tplink.cloud.bean.push.result.SilentModeRuleListResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.push.params.IoTSubscribeMsgParams;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libiotcloud.bean.SubscribeItemBean;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.subscribe.PostPushInfoCache;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import g80.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import ze0.s;

/* JADX INFO: loaded from: classes6.dex */
public class TCMessagePushRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m7.e f70577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private yp.j f70578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<SubscribeItemBean> f70579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f70580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MutableLiveData<SilentModeRule> f70581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private PostPushInfoCache f70582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<String> f70583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<String> f70584q;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TCMessagePushRepository.this.S();
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() {
            TCMessagePushRepository.this.S();
        }
    }

    class c implements s<Boolean> {

        class a implements df0.g<Throwable> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ze0.r f70588a;

            a(ze0.r rVar) {
                this.f70588a = rVar;
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                this.f70588a.onError(th2);
            }
        }

        class b implements df0.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ze0.r f70590a;

            b(ze0.r rVar) {
                this.f70590a = rVar;
            }

            @Override // df0.a
            public void run() throws Exception {
                this.f70590a.onNext(Boolean.TRUE);
                this.f70590a.onComplete();
            }
        }

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e b(String str) throws Exception {
            TCMessagePushRepository tCMessagePushRepository = TCMessagePushRepository.this;
            return tCMessagePushRepository.u(str, tCMessagePushRepository.t()).G(jf0.a.c());
        }

        @Override // ze0.s
        public void subscribe(ze0.r<Boolean> rVar) throws Exception {
            TCMessagePushRepository.this.e().T(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.q
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70658a.b((String) obj);
                }
            }).G(jf0.a.c()).l(new b(rVar)).m(new a(rVar)).C();
        }
    }

    class d implements df0.n<Throwable> {
        d() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "retry_get_data".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class e implements df0.l<NotificationMsgListResult, List<NotificationMsgBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NotificationParams f70594b;

        e(List list, NotificationParams notificationParams) {
            this.f70593a = list;
            this.f70594b = notificationParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<NotificationMsgBean> apply(NotificationMsgListResult notificationMsgListResult) throws Exception {
            if (notificationMsgListResult == null) {
                throw new CloudException(-1, "");
            }
            int total = notificationMsgListResult.getTotal();
            if (this.f70593a.size() >= total) {
                Collections.reverse(this.f70593a);
                return this.f70593a;
            }
            List<NotificationMsgBean> notifications = notificationMsgListResult.getNotifications();
            if (notifications != null && !notifications.isEmpty()) {
                this.f70593a.addAll(notifications);
            }
            if (this.f70593a.size() >= total || !notificationMsgListResult.isHasNextPage()) {
                Collections.reverse(this.f70593a);
                return this.f70593a;
            }
            this.f70594b.setIndex(this.f70593a.size());
            throw new CloudException(-2, "retry_get_data");
        }
    }

    class f implements df0.l<CloudResult<NotificationMsgListResult>, NotificationMsgListResult> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NotificationMsgListResult apply(CloudResult<NotificationMsgListResult> cloudResult) throws Exception {
            return cloudResult.getResult();
        }
    }

    class g implements df0.l<CloudResult<Void>, Boolean> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<Void> cloudResult) throws Exception {
            return Boolean.valueOf(cloudResult.getErrorCode() == 0);
        }
    }

    class h implements df0.l<m10.a, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f70598a;

        h(AtomicBoolean atomicBoolean) {
            this.f70598a = atomicBoolean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() throws Exception {
            TCMessagePushRepository.this.Q();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(m10.a aVar) throws Exception {
            String strE = aVar.e();
            String strL = u10.a.l();
            String string = Locale.getDefault().toString();
            String strC = aVar.c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (TextUtils.isEmpty(strE) || TextUtils.isEmpty(strL)) {
                this.f70598a.set(false);
                return ze0.a.e();
            }
            if (TCMessagePushRepository.this.f70582o == null) {
                TCMessagePushRepository.this.f70582o = new PostPushInfoCache();
            }
            if (!TCMessagePushRepository.this.f70582o.isInfoChanged(strL, strE, string, strC, jCurrentTimeMillis)) {
                this.f70598a.set(false);
                return ze0.a.e();
            }
            TCMessagePushRepository.this.f70582o.updatePostPushInfo(strL, strE, string, strC, jCurrentTimeMillis);
            this.f70598a.set(true);
            qb0.a.d("TCMessagePushRepository", "postPushInfo change and real request");
            return TCMessagePushRepository.this.O("ANDROID", aVar.d(), aVar.a(), strE, aVar.b(), Locale.getDefault().toString(), aVar.i()).l(new df0.a() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.r
                @Override // df0.a
                public final void run() throws Exception {
                    this.f70659a.c();
                }
            });
        }
    }

    class i implements df0.l<Boolean, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f70601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f70602c;

        i(List list, AtomicBoolean atomicBoolean, List list2) {
            this.f70600a = list;
            this.f70601b = atomicBoolean;
            this.f70602c = list2;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(Boolean bool) throws Exception {
            if (TCMessagePushRepository.this.D(this.f70600a)) {
                TCMessagePushRepository.this.f70584q.clear();
                TCMessagePushRepository.this.f70584q.addAll(this.f70600a);
                if (!j80.c.a()) {
                    ((CloudVideoRepository) s7.b.c(u10.a.g()).a(CloudVideoRepository.class)).E0().L0();
                }
            }
            if (TextUtils.isEmpty(TCMessagePushRepository.this.f70582o.getDeviecToken()) || this.f70601b.get()) {
                TCMessagePushRepository.this.a0().L0();
            }
            if (!TextUtils.isEmpty(TCMessagePushRepository.this.f70582o.getDeviecToken()) && !this.f70601b.get() && !TCMessagePushRepository.this.H(this.f70602c)) {
                return ze0.a.e();
            }
            TCMessagePushRepository.this.f70583p.clear();
            TCMessagePushRepository.this.f70583p.addAll(this.f70602c);
            return TCMessagePushRepository.this.W(this.f70602c);
        }
    }

    public TCMessagePushRepository(zp.a aVar) {
        super(aVar);
        this.f70579l = new ArrayList();
        this.f70580m = true;
        this.f70581n = new MutableLiveData<>();
        this.f70583p = new ArrayList();
        this.f70584q = new ArrayList();
        this.f70577j = (m7.e) aVar.i().w1(m7.e.class);
        this.f70578k = (yp.j) aVar.p().w1(yp.j.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean D(List<String> list) {
        if (list == null) {
            return false;
        }
        return (list.size() == this.f70584q.size() && list.containsAll(this.f70584q) && this.f70584q.containsAll(list)) ? false : true;
    }

    private boolean F(String str, List<SubscribeItemBean> list) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        Iterator<SubscribeItemBean> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getDeviceId())) {
                return true;
            }
        }
        return false;
    }

    private ze0.a G(List<String> list, List<String> list2, AtomicBoolean atomicBoolean) {
        return ze0.q.h0(Boolean.TRUE).T(new i(list2, atomicBoolean, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H(List<String> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        return (list.size() == this.f70583p.size() && list.containsAll(this.f70583p) && this.f70583p.containsAll(list)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean I(CloudResult cloudResult) throws Exception {
        if (cloudResult.getErrorCode() == 0) {
            SilentModeRuleListResult silentModeRuleListResult = (SilentModeRuleListResult) cloudResult.getResult();
            if (silentModeRuleListResult.getRules() != null && !silentModeRuleListResult.getRules().isEmpty()) {
                SilentModeRule silentModeRule = silentModeRuleListResult.getRules().get(0);
                silentModeRule.setZoneId(silentModeRuleListResult.getZoneId());
                qb0.a.d("msgDotDisturb", "get=" + silentModeRule.getStatus());
                this.f70581n.postValue(silentModeRule);
                R(silentModeRule);
            }
        }
        return Boolean.valueOf(cloudResult.getErrorCode() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(SilentModeRule silentModeRule, io.reactivex.disposables.b bVar) throws Exception {
        this.f70581n.postValue(silentModeRule);
        R(silentModeRule);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean K(CloudResult cloudResult) throws Exception {
        return Boolean.valueOf(cloudResult.getErrorCode() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e L(String str) throws Exception {
        return u(str, t()).G(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() throws Throwable {
        String cloudUserName;
        TCAccountBean tCAccountBeanE = this.f88749b.e();
        if (tCAccountBeanE == null || (cloudUserName = tCAccountBeanE.getCloudUserName()) == null || cloudUserName.isEmpty() || this.f70582o == null) {
            return;
        }
        w10.d.m(cloudUserName + "_" + cloudUserName, this.f70582o, "subscribed_postpushinfo", "subscribed_postpushinfo");
    }

    private void T(List<String> list, List<SubscribeItemBean> list2) {
        synchronized (this.f70579l) {
            List<SubscribeItemBean> arrayList = new ArrayList<>();
            for (SubscribeItemBean subscribeItemBean : this.f70579l) {
                if (list.contains(subscribeItemBean.getDeviceId())) {
                    arrayList.add(subscribeItemBean);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : list) {
                if (str != null && !str.isEmpty() && !F(str, arrayList)) {
                    arrayList2.add(new SubscribeItemBean(str));
                }
            }
            arrayList.addAll(arrayList2);
            for (SubscribeItemBean subscribeItemBean2 : list2) {
                Iterator<SubscribeItemBean> it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        SubscribeItemBean next = it.next();
                        if (next.getDeviceId().equals(subscribeItemBean2.getDeviceId())) {
                            next.setDeviceSubscribeOffBit(subscribeItemBean2.getDeviceSubscribeOffBit());
                            break;
                        }
                    }
                }
            }
            this.f70579l.clear();
            this.f70579l.addAll(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IoTSubscribeMsgParams t() {
        IoTSubscribeMsgParams ioTSubscribeMsgParams;
        synchronized (this.f70579l) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (SubscribeItemBean subscribeItemBean : this.f70579l) {
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(subscribeItemBean.getDeviceId()));
                boolean zIsSubDevice = baseALIoTDeviceW0.isSubDevice();
                String deviceType = baseALIoTDeviceW0.getDeviceType();
                if (zIsSubDevice) {
                    arrayList2.add(new SubscribeItemParams(subscribeItemBean.getDeviceId(), subscribeItemBean.toSubscribeList(deviceType)));
                } else {
                    arrayList.add(new SubscribeItemParams(subscribeItemBean.getDeviceId(), subscribeItemBean.toSubscribeList(deviceType)));
                }
            }
            ioTSubscribeMsgParams = new IoTSubscribeMsgParams(arrayList, arrayList2);
        }
        return ioTSubscribeMsgParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.a u(String str, IoTSubscribeMsgParams ioTSubscribeMsgParams) {
        return !TextUtils.isEmpty(r10.d.H0().j0()) ? this.f70578k.M0(str, ioTSubscribeMsgParams) : ze0.a.e();
    }

    private ze0.q<NotificationMsgListResult> z(NotificationParams notificationParams) {
        return this.f70577j.c(this.f88749b.g(), notificationParams).R0(jf0.a.c()).i0(new f());
    }

    public ze0.q<Boolean> A(SilentModeGetParams silentModeGetParams) {
        return this.f70577j.g(this.f88749b.g(), silentModeGetParams).R0(jf0.a.c()).i0(new df0.l() { // from class: f80.r2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75858a.I((CloudResult) obj);
            }
        });
    }

    public MutableLiveData<SilentModeRule> B() {
        return this.f70581n;
    }

    public List<SubscribeItemBean> C() {
        ArrayList arrayList;
        synchronized (this.f70579l) {
            arrayList = new ArrayList();
            Iterator<SubscribeItemBean> it = this.f70579l.iterator();
            while (it.hasNext()) {
                arrayList.add((SubscribeItemBean) w10.a.a(it.next()));
            }
        }
        return arrayList;
    }

    public boolean E() {
        Object obj = this.f70577j;
        return !(obj instanceof l7.a) || ((l7.a) obj).x1();
    }

    public void M() {
        synchronized (this.f70579l) {
            TCAccountBean tCAccountBeanE = this.f88749b.e();
            if (tCAccountBeanE == null) {
                return;
            }
            String cloudUserName = tCAccountBeanE.getCloudUserName();
            if (cloudUserName != null && !cloudUserName.isEmpty()) {
                this.f70579l.clear();
                List listE = w10.d.e(cloudUserName + "_" + cloudUserName, "subscribed", "subscribedInfoList", SubscribeItemBean.class);
                if (listE != null && !listE.isEmpty()) {
                    this.f70579l.addAll(listE);
                }
                if (this.f70580m) {
                    this.f70580m = false;
                    if (!w10.c.M()) {
                        w10.c.K0();
                        boolean zIsEmpty = this.f70579l.isEmpty();
                        for (SubscribeItemBean subscribeItemBean : this.f70579l) {
                            if (subscribeItemBean.isSubscribeNewFirmwareOld()) {
                                zIsEmpty = true;
                            }
                            if (!subscribeItemBean.isSubscribeCameraMotionOld()) {
                                subscribeItemBean.removeSubscribeFunc(EnumMsgSubscribeType.CAMERA_MOTION);
                            }
                        }
                        w10.c.e1(zIsEmpty);
                    }
                }
                SilentModeRule silentModeRule = (SilentModeRule) w10.d.d(cloudUserName + "_" + cloudUserName, "not_disturb_rule", "not_disturb_rule", SilentModeRule.class);
                if (silentModeRule != null) {
                    this.f70581n.postValue(silentModeRule);
                }
                this.f70582o = (PostPushInfoCache) w10.d.d(cloudUserName + "_" + cloudUserName, "subscribed_postpushinfo", "subscribed_postpushinfo", PostPushInfoCache.class);
            }
        }
    }

    public void N(String str, int i11, String str2, String str3, String str4, String str5, String str6) {
        O(str, i11, str2, str3, str4, str5, str6).G(jf0.a.c()).C();
    }

    public ze0.a O(String str, int i11, String str2, String str3, String str4, String str5, String str6) {
        xc0.g.d();
        return this.f70577j.d(this.f88749b.g(), new PushInfoParams(str, i11, str2, str3, str4, str5, str6, true)).b0();
    }

    public void P(int i11, String str, String str2, String str3, String str4) {
        if (E()) {
            N("ANDROID", i11, str, str2, str3, t.d(), str4);
        }
    }

    public void R(SilentModeRule silentModeRule) throws Throwable {
        String cloudUserName;
        TCAccountBean tCAccountBeanE = this.f88749b.e();
        if (tCAccountBeanE == null || (cloudUserName = tCAccountBeanE.getCloudUserName()) == null || cloudUserName.isEmpty()) {
            return;
        }
        w10.d.m(cloudUserName + "_" + cloudUserName, silentModeRule, "not_disturb_rule", "not_disturb_rule");
    }

    public void S() {
        synchronized (this.f70579l) {
            TCAccountBean tCAccountBeanE = this.f88749b.e();
            if (tCAccountBeanE == null) {
                return;
            }
            String cloudUserName = tCAccountBeanE.getCloudUserName();
            if (cloudUserName != null && !cloudUserName.isEmpty()) {
                w10.d.m(cloudUserName + "_" + cloudUserName, this.f70579l, "subscribed", "subscribedInfoList");
            }
        }
    }

    public ze0.q<Boolean> U(final SilentModeRule silentModeRule) {
        if (silentModeRule.getExcludeDevices() == null) {
            silentModeRule.setExcludeDevices(new ArrayList());
        }
        return this.f70577j.e(this.f88749b.g(), silentModeRule).R0(jf0.a.c()).H(new df0.g() { // from class: f80.s2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75864a.J(silentModeRule, (io.reactivex.disposables.b) obj);
            }
        }).i0(new df0.l() { // from class: f80.t2
            @Override // df0.l
            public final Object apply(Object obj) {
                return TCMessagePushRepository.K((CloudResult) obj);
            }
        }).t0(Boolean.FALSE);
    }

    public void V(m10.a aVar, List<TCDeviceBean> list, List<ThingDevice> list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (TCDeviceBean tCDeviceBean : list) {
                if (tCDeviceBean != null && tCDeviceBean.getDeviceId() != null) {
                    arrayList.add(tCDeviceBean.getDeviceId());
                    if (tCDeviceBean.isTapoCamera() || tCDeviceBean.isKasaCamera()) {
                        arrayList2.add(tCDeviceBean.getDeviceId());
                    }
                }
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            for (ThingDevice thingDevice : list2) {
                if (thingDevice != null && thingDevice.getThingName() != null) {
                    if (!arrayList.contains(thingDevice.getThingName())) {
                        arrayList.add(thingDevice.getThingName());
                    }
                    if (thingDevice.isTapoCamera() || thingDevice.isKasaCamera()) {
                        if (!arrayList2.contains(thingDevice.getThingName())) {
                            arrayList2.add(thingDevice.getThingName());
                        }
                    }
                }
            }
        }
        if (aVar == null) {
            aVar = new m10.a();
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ze0.q.h0(aVar).T(new h(atomicBoolean)).c(G(arrayList, arrayList2, atomicBoolean)).G(jf0.a.c()).C();
    }

    public ze0.a W(List<String> list) {
        ArrayList arrayList = new ArrayList();
        List<SubscribeItemBean> listC = C();
        if (listC.size() == 0) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new SubscribeItemBean(it.next()));
            }
        } else {
            arrayList.addAll(listC);
        }
        return X(list, arrayList);
    }

    public ze0.a X(List<String> list, List<SubscribeItemBean> list2) {
        T(list, list2);
        return e().T(new df0.l() { // from class: f80.u2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75880a.L((String) obj);
            }
        }).G(jf0.a.c()).v().k(new a());
    }

    public ze0.q<Boolean> Y(String str, SubscribeItemBean subscribeItemBean) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        synchronized (this.f70579l) {
            Iterator<SubscribeItemBean> it = this.f70579l.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().getDeviceId());
            }
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
            arrayList = new ArrayList(this.f70579l);
            Iterator<SubscribeItemBean> it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (it2.next().getDeviceId().equals(str)) {
                    it2.remove();
                    break;
                }
            }
            arrayList.add(subscribeItemBean);
        }
        T(arrayList2, arrayList);
        return ze0.q.o(new c()).t0(Boolean.TRUE).R0(jf0.a.c()).A(new b());
    }

    public ze0.q<Boolean> Z(UnsubscribeMsgParams unsubscribeMsgParams) {
        return this.f70577j.a(this.f88749b.g(), unsubscribeMsgParams).i0(new g()).R0(jf0.a.c());
    }

    public ze0.q<Boolean> a0() {
        SilentModeRule value = this.f70581n.getValue();
        String id2 = TimeZone.getDefault().getID();
        String strL = u10.a.l();
        if (value == null || value.getStatus() == null || (TextUtils.equals(id2, value.getZoneId()) && TextUtils.equals(value.getLoginToken(), strL))) {
            return ze0.q.h0(Boolean.TRUE);
        }
        value.setZoneId(id2);
        value.setLoginToken(strL);
        return U(value);
    }

    public ze0.a v(NotificationMsgTypeListParams notificationMsgTypeListParams) {
        return this.f70577j.b(this.f88749b.g(), notificationMsgTypeListParams).b0().G(jf0.a.c());
    }

    public ze0.a w(NotificationMsgIdListParams notificationMsgIdListParams) {
        return this.f70577j.f(this.f88749b.g(), notificationMsgIdListParams).b0().G(jf0.a.c());
    }

    public ze0.q<List<NotificationMsgBean>> x(NotificationParams notificationParams) {
        ArrayList arrayList = new ArrayList();
        notificationParams.setIndex(0);
        return z(notificationParams).i0(new e(arrayList, notificationParams)).B0(new d());
    }

    public SubscribeItemBean y(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (SubscribeItemBean subscribeItemBean : C()) {
            if (str.equals(subscribeItemBean.getDeviceId())) {
                return subscribeItemBean;
            }
        }
        return null;
    }
}
