package com.tplink.libiotcloud.repository;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import bq.u;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.account.params.AccountCommonConfigParams;
import com.tplink.iot.cloud.bean.account.result.AccountCommonConfigResult;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.common.IoTRequestBody;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.robot.ScheduleRule;
import com.tplink.iot.cloud.bean.robot.SignedUrl;
import com.tplink.iot.cloud.bean.robot.VoicePackages;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingMsgPushSettings;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleAwayMode;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleLightEffect;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleSchedule;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleTimer;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.params.SubThingAddListParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingCategoryScanParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingQuickSetupInfoListParams;
import com.tplink.iot.cloud.bean.thing.params.ThingBatchUnbindParams;
import com.tplink.iot.cloud.bean.thing.params.ThingCommonDeviceParams;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.params.ThingRuleDeleteParams;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.params.ThingShadowUpdateParams;
import com.tplink.iot.cloud.bean.thing.result.ControlledDeviceResult;
import com.tplink.iot.cloud.bean.thing.result.DetailReportsResult;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.OverallReportsResult;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.cloud.bean.thing.result.SubThingSettingResultListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingBatchUnbindResult;
import com.tplink.iot.cloud.bean.thing.result.ThingCommonDeviceResult;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.iot.cloud.bean.thing.result.ThingEventLogResult;
import com.tplink.iot.cloud.bean.thing.result.ThingFailResult;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataResult;
import com.tplink.iot.cloud.bean.thing.result.ThingPanoramaViewResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceResult;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceSyncResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowUpdateResult;
import com.tplink.iot.cloud.bean.thing.result.ThingSupportInfoResult;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.cloud.mqtt.MqttRepository;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import com.tplink.libiotcloud.bean.ThingModelCache;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libutility.enumerate.EnumDeviceType;
import df0.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.MultipartBody;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import yp.m;
import yp.p;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class ThingCloudRepository extends AbstractIoTCloudRepository implements u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p f65640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private yp.c f65641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MqttRepository f65642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private m f65643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private yp.a f65644n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Map<String, ThingDevice> f65645o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MutableLiveData<List<ThingDevice>> f65646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MutableLiveData<List<ThingInfo>> f65647q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map<String, io.reactivex.subjects.c<Long>> f65648r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map<String, io.reactivex.subjects.c<ThingServiceExecResult>> f65649s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Map<String, ThingModel> f65650t;

    class a implements df0.l<String, t<ThingNextEvent>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65651a;

        a(String str) {
            this.f65651a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<ThingNextEvent> apply(String str) throws Exception {
            return ThingCloudRepository.this.f65640j.Y0(str, this.f65651a).R0(jf0.a.c());
        }
    }

    class b implements df0.l<String, t<List<ThingNextEvent>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65653a;

        b(String str) {
            this.f65653a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<List<ThingNextEvent>> apply(String str) throws Exception {
            return ThingCloudRepository.this.f65640j.a1(str, this.f65653a).R0(jf0.a.c());
        }
    }

    class c implements df0.l<String, t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f65655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f65656b;

        class a implements df0.g<io.reactivex.disposables.b> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(io.reactivex.disposables.b bVar) throws Exception {
                for (String str : c.this.f65656b) {
                    c cVar = c.this;
                    ThingCloudRepository.this.h1(str, cVar.f65655a);
                }
                ThingCloudRepository.this.f1();
            }
        }

        c(boolean z11, List list) {
            this.f65655a = z11;
            this.f65656b = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(boolean z11, ThingCommonDeviceResult thingCommonDeviceResult) throws Exception {
            List<ThingFailResult> failThingList;
            if (thingCommonDeviceResult != null && (failThingList = thingCommonDeviceResult.getFailThingList()) != null && !failThingList.isEmpty()) {
                Iterator<ThingFailResult> it = failThingList.iterator();
                while (it.hasNext()) {
                    ThingCloudRepository.this.h1(it.next().getThingName(), !z11);
                }
            }
            ThingCloudRepository.this.f1();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean f(ThingCommonDeviceResult thingCommonDeviceResult) throws Exception {
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(List list, boolean z11, Throwable th2) throws Exception {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ThingCloudRepository.this.h1((String) it.next(), !z11);
            }
            ThingCloudRepository.this.f1();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public t<Boolean> apply(String str) throws Exception {
            q qVarH = ThingCloudRepository.this.l1(str, new ThingCommonDeviceParams(this.f65655a, this.f65656b)).H(new a());
            final boolean z11 = this.f65655a;
            q qVarI0 = qVarH.G(new df0.g() { // from class: com.tplink.libiotcloud.repository.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f65682a.e(z11, (ThingCommonDeviceResult) obj);
                }
            }).i0(new df0.l() { // from class: com.tplink.libiotcloud.repository.b
                @Override // df0.l
                public final Object apply(Object obj) {
                    return ThingCloudRepository.c.f((ThingCommonDeviceResult) obj);
                }
            });
            final List list = this.f65656b;
            final boolean z12 = this.f65655a;
            return qVarI0.E(new df0.g() { // from class: com.tplink.libiotcloud.repository.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f65684a.g(list, z12, (Throwable) obj);
                }
            });
        }
    }

    class d implements df0.l<String, t<ControlledDeviceResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65659a;

        d(String str) {
            this.f65659a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<ControlledDeviceResult> apply(String str) throws Exception {
            return ThingCloudRepository.this.f65640j.e0(str, this.f65659a).R0(jf0.a.c());
        }
    }

    class e implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingShadowUpdateResult f65661a;

        e(ThingShadowUpdateResult thingShadowUpdateResult) {
            this.f65661a = thingShadowUpdateResult;
        }

        @Override // df0.a
        public void run() throws Exception {
            ThingCloudRepository.this.f65648r.remove(this.f65661a.getRequestId());
        }
    }

    class f implements df0.l<Throwable, t<Long>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingShadowUpdateResult f65663a;

        class a implements df0.l<AsyncResult, t<Long>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<Long> apply(AsyncResult asyncResult) throws Exception {
                return asyncResult.getCode() == 0 ? q.K() : q.L(new IoTCloudException(asyncResult.getCode(), asyncResult.getMessage(), asyncResult.getData()));
            }
        }

        f(ThingShadowUpdateResult thingShadowUpdateResult) {
            this.f65663a = thingShadowUpdateResult;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Long> apply(Throwable th2) throws Exception {
            return th2 instanceof IoTCloudException ? q.L(th2) : ThingCloudRepository.this.X0(this.f65663a.getRequestId()).P(new a());
        }
    }

    class g implements df0.l<String, t<AsyncResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65666a;

        class a implements df0.l<String, t<AsyncResult>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f65668a;

            a(String str) {
                this.f65668a = str;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<AsyncResult> apply(String str) throws Exception {
                return ThingCloudRepository.this.f65641k.p1(this.f65668a, str).R0(jf0.a.c());
            }
        }

        g(String str) {
            this.f65666a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<AsyncResult> apply(String str) throws Exception {
            return q.h0(this.f65666a).P(new a(str));
        }
    }

    class h implements df0.l<String, t<PageListResult<ThingInfo>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingListPageParams f65670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65671b;

        class a implements df0.l<ThingListPageParams, t<PageListResult<ThingInfo>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f65673a;

            a(String str) {
                this.f65673a = str;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<PageListResult<ThingInfo>> apply(ThingListPageParams thingListPageParams) throws Exception {
                xc0.c.i(this.f65673a, h.this.f65670a.getPage(), h.this.f65670a.getPageSize(), h.this.f65671b);
                return ThingCloudRepository.this.f65640j.s0(this.f65673a, h.this.f65670a.getPage(), h.this.f65670a.getPageSize(), h.this.f65671b).R0(jf0.a.c());
            }
        }

        h(ThingListPageParams thingListPageParams, String str) {
            this.f65670a = thingListPageParams;
            this.f65671b = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<PageListResult<ThingInfo>> apply(String str) throws Exception {
            return q.h0(this.f65670a).P(new a(str));
        }
    }

    class i implements df0.g<ThingModel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65675a;

        i(String str) {
            this.f65675a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingModel thingModel) throws Exception {
            if (this.f65675a != null) {
                ThingCloudRepository.this.f65650t.put(this.f65675a, thingModel);
                ThingCloudRepository.this.e1();
            }
        }
    }

    class j implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65677a;

        j(String str) {
            this.f65677a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            ThingCloudRepository.this.b1(this.f65677a);
        }
    }

    class k implements df0.l<List<ThingBatchUnbindResult>, Boolean> {
        k() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(List<ThingBatchUnbindResult> list) throws Exception {
            return Boolean.TRUE;
        }
    }

    class l implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65680a;

        l(List list) {
            this.f65680a = list;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            ThingCloudRepository.this.c1(this.f65680a);
        }
    }

    public ThingCloudRepository(zp.a aVar) {
        super(aVar);
        this.f65645o = new ConcurrentHashMap();
        this.f65646p = new MutableLiveData<>();
        this.f65647q = new MutableLiveData<>();
        this.f65648r = new ConcurrentHashMap();
        this.f65649s = new ConcurrentHashMap();
        this.f65650t = new ConcurrentHashMap();
        this.f65640j = (p) aVar.p().w1(p.class);
        this.f65641k = (yp.c) aVar.p().w1(yp.c.class);
        this.f65642l = (MqttRepository) s7.b.a(aVar, MqttRepository.class);
        this.f65643m = (m) aVar.p().w1(m.class);
        this.f65644n = (yp.a) aVar.p().w1(yp.a.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<ThingServiceExecResult> A1(final ThingServiceResult thingServiceResult) {
        return q.h0(thingServiceResult).P(new df0.l() { // from class: v10.v0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91123a.W0((ThingServiceResult) obj);
            }
        }).c1(10L, TimeUnit.SECONDS).q0(new df0.l() { // from class: v10.w0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91126a.U0(thingServiceResult, (Throwable) obj);
            }
        }).A(new df0.a() { // from class: v10.j0
            @Override // df0.a
            public final void run() throws Exception {
                this.f91094a.V0(thingServiceResult);
            }
        });
    }

    private List<ThingDevice> C0(List<ThingInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<ThingInfo> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(J0(it.next()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<Long> D0(ThingShadowUpdateResult thingShadowUpdateResult) {
        return q.h0(thingShadowUpdateResult).P(new df0.l() { // from class: v10.l0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91099a.Q0((ThingShadowUpdateResult) obj);
            }
        }).c1(10L, TimeUnit.SECONDS).q0(new f(thingShadowUpdateResult)).A(new e(thingShadowUpdateResult));
    }

    private ThingDevice J0(ThingInfo thingInfo) {
        ThingDevice thingDevice = this.f65645o.get(thingInfo.getThingName());
        if (thingDevice != null) {
            thingDevice.setThingInfo(thingInfo);
        } else {
            thingDevice = new ThingDevice(thingInfo);
        }
        if (TextUtils.equals("plug.powerstrip.sub-bulb", thingDevice.getCategory())) {
            thingInfo.setDeviceType(EnumDeviceType.TAPO_BULB.getDeviceType());
        }
        return thingDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List K0(List list, List list2, ThingListPageParams thingListPageParams, PageListResult pageListResult) throws Exception {
        list.addAll(C0(pageListResult.getData()));
        list2.addAll(pageListResult.getData());
        thingListPageParams.setPage(thingListPageParams.getPage() + 1);
        if (list.size() < pageListResult.getTotal()) {
            xc0.c.B(list.size(), pageListResult.getTotal());
            throw new CloudException(-2, "DATA_RETRY");
        }
        this.f65645o.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThingDevice thingDevice = (ThingDevice) it.next();
            arrayList.add(thingDevice);
            arrayList2.add(thingDevice.getThingInfo());
            this.f65645o.put(thingDevice.getThingName(), thingDevice);
        }
        f1();
        this.f65647q.postValue(arrayList2);
        a1(arrayList2);
        xc0.c.A(arrayList2.size());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean L0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(Throwable th2) throws Exception {
        xc0.c.f(th2 == null ? "empty" : th2.getMessage());
        this.f65647q.postValue(new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List N0(List list, List list2, ThingListPageParams thingListPageParams, PageListResult pageListResult) throws Exception {
        list.addAll(C0(pageListResult.getData()));
        list2.addAll(pageListResult.getData());
        thingListPageParams.setPage(thingListPageParams.getPage() + 1);
        if (list2.size() < pageListResult.getTotal()) {
            throw new CloudException(-2, "DATA_RETRY");
        }
        this.f65645o.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThingDevice thingDevice = (ThingDevice) it.next();
            arrayList.add(thingDevice.getThingInfo());
            this.f65645o.put(thingDevice.getThingName(), thingDevice);
        }
        f1();
        a1(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean O0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P0(Throwable th2) throws Exception {
        xc0.c.h(th2 == null ? "" : th2.getMessage());
    }

    private q<List<ThingDevice>> Q(final ThingListPageParams thingListPageParams, String str) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        xc0.c.n();
        return w0(thingListPageParams, str).i0(new df0.l() { // from class: v10.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91104a.K0(arrayList2, arrayList, thingListPageParams, (PageListResult) obj);
            }
        }).B0(new n() { // from class: v10.p0
            @Override // df0.n
            public final boolean test(Object obj) {
                return ThingCloudRepository.L0((Throwable) obj);
            }
        }).E(new df0.g() { // from class: v10.q0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91111a.M0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Q0(ThingShadowUpdateResult thingShadowUpdateResult) throws Exception {
        String requestId = thingShadowUpdateResult.getRequestId();
        io.reactivex.subjects.c<Long> cVarRemove = this.f65648r.remove(requestId);
        if (cVarRemove == null) {
            cVarRemove = io.reactivex.subjects.a.x1();
            this.f65648r.put(requestId, cVarRemove);
        }
        return cVarRemove.K0(Long.valueOf(thingShadowUpdateResult.getVersion()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t R0(Throwable th2) throws Exception {
        return ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 404) ? q.h0(new ThingModel()) : q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t S0(String str, String str2) throws Exception {
        return this.f65641k.p1(str2, str).R0(jf0.a.c());
    }

    private q<List<ThingInfo>> T(final ThingListPageParams thingListPageParams, String str) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        return w0(thingListPageParams, str).R0(jf0.a.c()).i0(new df0.l() { // from class: v10.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91113a.N0(arrayList2, arrayList, thingListPageParams, (PageListResult) obj);
            }
        }).B0(new n() { // from class: v10.s0
            @Override // df0.n
            public final boolean test(Object obj) {
                return ThingCloudRepository.O0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t T0(AsyncResult asyncResult) throws Exception {
        qb0.a.q("ThingService", "getThingServiceExecCallback onErrorResumeNext asyncResult: " + xc0.b.k(asyncResult));
        return asyncResult.getCode() == 0 ? q.h0(new ThingServiceExecResult(asyncResult.getRequestId(), asyncResult.getData())) : q.L(new IoTCloudException(asyncResult.getCode(), asyncResult.getMessage(), asyncResult.getData()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t U0(ThingServiceResult thingServiceResult, Throwable th2) throws Exception {
        if (!(th2 instanceof IoTCloudException)) {
            return Z0(thingServiceResult.getRequestId()).P(new df0.l() { // from class: v10.m0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return ThingCloudRepository.T0((AsyncResult) obj);
                }
            });
        }
        qb0.a.q("ThingService", "getThingServiceExecCallback onErrorResumeNext throwable: " + th2);
        return q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(ThingServiceResult thingServiceResult) throws Exception {
        this.f65649s.remove(thingServiceResult.getRequestId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t W0(ThingServiceResult thingServiceResult) throws Exception {
        String requestId = thingServiceResult.getRequestId();
        io.reactivex.subjects.c<ThingServiceExecResult> cVar = this.f65649s.get(requestId);
        if (cVar != null) {
            return cVar;
        }
        io.reactivex.subjects.a aVarX1 = io.reactivex.subjects.a.x1();
        this.f65649s.put(requestId, aVarX1);
        return aVarX1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<AsyncResult> X0(String str) {
        return e().P(new g(str));
    }

    private q<ThingModel> Y0(String str, String str2) {
        return this.f65640j.h1(str, str2).R0(jf0.a.c()).q0(new df0.l() { // from class: v10.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ThingCloudRepository.R0((Throwable) obj);
            }
        }).G(new i(str2));
    }

    private q<AsyncResult> Z0(final String str) {
        return e().P(new df0.l() { // from class: v10.n0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91101a.S0(str, (String) obj);
            }
        });
    }

    private void a1(List<ThingInfo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (ThingInfo thingInfo : list) {
            String thingModelId = thingInfo.getThingModelId();
            if (!TextUtils.isEmpty(thingModelId) && !this.f65650t.containsKey(thingModelId) && !concurrentHashMap.containsKey(thingModelId)) {
                concurrentHashMap.put(thingModelId, thingInfo);
            }
        }
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        for (ThingInfo thingInfo2 : concurrentHashMap.values()) {
            Y0(thingInfo2.getAppServerUrl(), thingInfo2.getThingModelId()).R0(jf0.a.c()).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ThingModel> entry : this.f65650t.entrySet()) {
            arrayList.add(new ThingModelCache(entry.getKey(), entry.getValue()));
        }
        w10.d.m(ac0.a.h(this.f88749b.e().getCloudUserName()), arrayList, "thing_model_list_key_v2", "thing_model_list_key_v2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1() {
        this.f65646p.postValue(new ArrayList(this.f65645o.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1(String str, boolean z11) {
        ThingDevice thingDevice;
        if (TextUtils.isEmpty(str) || (thingDevice = this.f65645o.get(str)) == null) {
            return;
        }
        thingDevice.setCommonDevice(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<ThingCommonDeviceResult> l1(String str, ThingCommonDeviceParams thingCommonDeviceParams) {
        return this.f65640j.l1(str, thingCommonDeviceParams).R0(jf0.a.c());
    }

    public q<ThingRealTimeInfo> A0(String str, String str2) {
        return this.f65640j.p(str, str2).R0(jf0.a.c());
    }

    public q<ThingSetting> B0(String str, String str2) {
        return this.f65640j.a0(str, str2).R0(jf0.a.c());
    }

    public q<ThingRuleUpdateResult> D(String str, String str2, ThingRuleAwayMode thingRuleAwayMode) {
        return this.f65640j.c0(str, str2, thingRuleAwayMode).R0(jf0.a.c());
    }

    public q<ThingRuleUpdateResult> E(String str, String str2, ScheduleRule scheduleRule) {
        return this.f65643m.e(str, str2, scheduleRule).R0(jf0.a.c());
    }

    public q<ThingShadowListResult> E0(String str, String... strArr) {
        return this.f65640j.W0(str, strArr).R0(jf0.a.c());
    }

    public q<ThingRuleUpdateResult> F(String str, String str2, ThingRuleSchedule thingRuleSchedule) {
        return this.f65640j.A0(str, str2, thingRuleSchedule).R0(jf0.a.c());
    }

    public q<ThingSupportInfoResult> F0(String str, String str2, String str3) {
        return this.f65640j.G(str, str2, str3).R0(jf0.a.c());
    }

    public q<ThingRuleUpdateResult> G(String str, String str2, ThingRuleTimer thingRuleTimer) {
        return this.f65640j.S(str, str2, thingRuleTimer).R0(jf0.a.c());
    }

    public q<ThingUsage> G0(String str, String str2) {
        return this.f65640j.S0(str, str2).R0(jf0.a.c());
    }

    public q<Boolean> H(String str, List<String> list) {
        return this.f65640j.l0(str, new ThingBatchUnbindParams(list)).R0(jf0.a.c()).H(new l(list)).i0(new k());
    }

    public q<com.google.gson.h> H0(String str, String str2, IoTRequestBody ioTRequestBody) {
        return this.f65640j.Q(str, str2, ioTRequestBody).R0(jf0.a.c());
    }

    public ze0.a I(String str, String str2, SubThingCategoryScanParams subThingCategoryScanParams) {
        return this.f65640j.T0(str, str2, subThingCategoryScanParams).G(jf0.a.c());
    }

    public q<ThingRuleListResult<ThingRuleTimer>> I0(String str, String str2, int i11) {
        return this.f65640j.v(str, str2, i11).R0(jf0.a.c());
    }

    public ze0.a J(String str, String str2, SubThingAddListParams subThingAddListParams) {
        return this.f65640j.j(str, str2, subThingAddListParams).G(jf0.a.c());
    }

    public ze0.a K(String str, String str2) {
        return this.f65640j.J0(str, str2);
    }

    public ze0.a L(String str, String str2, ThingRuleDeleteParams thingRuleDeleteParams) {
        return this.f65640j.q1(str, str2, thingRuleDeleteParams).G(jf0.a.c());
    }

    public q<ThingServiceExecResult> M(String str, String str2, String str3, ThingServiceParams thingServiceParams) {
        this.f65642l.K(str3, this).R0(jf0.a.c()).L0();
        return this.f65640j.u0(str, str2, thingServiceParams).P(new df0.l() { // from class: v10.t0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91120a.A1((ThingServiceResult) obj);
            }
        }).R0(jf0.a.c());
    }

    public q<ThingServiceSyncResult> N(String str, String str2, ThingServiceParams thingServiceParams) {
        return this.f65640j.l(str, str2, thingServiceParams).R0(jf0.a.c());
    }

    public q<ThingHistoryDataReportResult> O(String str, String str2, String str3, ThingHistoryDataReportParams thingHistoryDataReportParams) {
        return this.f65640j.r0(str, str2, str3, thingHistoryDataReportParams);
    }

    public q<AccountCommonConfigResult> P(List<String> list) {
        return this.f65644n.m1(q10.a.i(), list);
    }

    public List<ThingDevice> R() {
        return new ArrayList(this.f65645o.values());
    }

    public q<List<ThingInfo>> S() {
        return T(new ThingListPageParams(0, 500), yc0.a.b());
    }

    public q<List<ThingDevice>> U() {
        xc0.g.e();
        return Q(new ThingListPageParams(0, 500), yc0.a.b());
    }

    public q<ThingRuleListResult<ThingRuleAwayMode>> V(String str, String str2, int i11) {
        return this.f65640j.o(str, str2, i11).R0(jf0.a.c());
    }

    public q<ControlledDeviceResult> W(String str) {
        return e().P(new d(str));
    }

    public q<FirmwareDownloadState> X(String str, String str2) {
        return this.f65640j.X(str, str2).R0(jf0.a.c());
    }

    public q<ThingHistoryDataResult> Y(String str, String str2, String str3, String str4, Long l11) {
        return this.f65640j.g1(str, str2, str3, str4, l11);
    }

    public q<ThingHistoryDataResult> Z(String str, String str2, String str3, String str4, Long l11, Integer num) {
        return this.f65640j.K(str, str2, str3, str4, l11, num).R0(jf0.a.c());
    }

    public q<ThingNextEvent> a0(String str) {
        xc0.g.b();
        return e().P(new a(str));
    }

    public q<ThingRuleListResult<ThingRuleLightEffect>> b0(String str, String str2, int i11) {
        return this.f65640j.z(str, str2, i11).R0(jf0.a.c());
    }

    public void b1(String str) {
        this.f65645o.remove(str);
        f1();
    }

    @Override // bq.u
    public void c(AsyncResult asyncResult) {
        boolean z11;
        io.reactivex.subjects.c<ThingServiceExecResult> cVarRemove = this.f65649s.remove(asyncResult.getRequestId());
        if (cVarRemove != null) {
            qb0.a.q("ThingCloud", "asyncResultArrived ThingServiceSubject process: " + xc0.b.k(asyncResult));
            if (asyncResult.getCode() == 0) {
                cVarRemove.onNext(new ThingServiceExecResult(asyncResult.getRequestId(), asyncResult.getData()));
                cVarRemove.onComplete();
            } else {
                cVarRemove.onError(new IoTCloudException(asyncResult.getCode(), asyncResult.getMessage(), asyncResult.getData()));
            }
            z11 = true;
        } else {
            z11 = false;
        }
        io.reactivex.subjects.c<Long> cVarRemove2 = this.f65648r.remove(asyncResult.getRequestId());
        if (cVarRemove2 == null) {
            if (z11) {
                qb0.a.q("ThingCloud", "asyncResultArrived: the AsyncResult has been consumed.");
                return;
            } else {
                cVarRemove2 = io.reactivex.subjects.a.x1();
                this.f65648r.put(asyncResult.getRequestId(), cVarRemove2);
            }
        }
        qb0.a.q("ThingCloud", "asyncResultArrived ThingShadowSubject process: " + xc0.b.k(asyncResult));
        if (asyncResult.getCode() == 0) {
            cVarRemove2.onComplete();
        } else {
            cVarRemove2.onError(new IoTCloudException(asyncResult.getCode(), asyncResult.getMessage(), asyncResult.getData()));
        }
    }

    public q<ThingMsgPushSettings> c0(String str, String str2, String str3) {
        return this.f65640j.V0(str, str2, str3).R0(jf0.a.c());
    }

    public void c1(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f65645o.remove(it.next());
        }
        qb0.a.f("ThingCloudRepository", "removeDeviceList thingDeviceMap after removed: " + xc0.b.k(this.f65645o.keySet()));
        f1();
    }

    @Override // p7.a
    protected void d() {
        super.d();
        this.f65648r.clear();
    }

    public q<NextEvent> d0(String str, String str2) {
        return this.f65640j.i0(str, str2).R0(jf0.a.c());
    }

    public void d1() {
        List<ThingModelCache> arrayList;
        try {
            arrayList = w10.d.e(ac0.a.h(this.f88749b.e().getCloudUserName()), "thing_model_list_key_v2", "thing_model_list_key_v2", ThingModelCache.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        this.f65650t.clear();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (ThingModelCache thingModelCache : arrayList) {
            if (thingModelCache != null && !TextUtils.isEmpty(thingModelCache.getThingModelId())) {
                this.f65650t.put(thingModelCache.getThingModelId(), thingModelCache.getThingModel());
            }
        }
    }

    public q<List<ThingNextEvent>> e0(String str) {
        return e().P(new b(str));
    }

    public q<ThingPanoramaViewResult> f0(String str, String str2) {
        return this.f65640j.O(str, str2);
    }

    public q<ThingRuleListResult<ScheduleRule>> g0(String str, String str2, int i11) {
        return this.f65643m.d(str, str2, i11).R0(jf0.a.c());
    }

    public ze0.a g1(AccountCommonConfigParams accountCommonConfigParams) {
        return this.f65644n.j1(q10.a.i(), accountCommonConfigParams);
    }

    public q<SignedUrl> h0(String str, String str2) {
        return this.f65643m.h(str, str2).R0(jf0.a.c());
    }

    public q<VoicePackages> i0(String str) {
        return this.f65643m.g(str).R0(jf0.a.c());
    }

    public q<SubThingSettingResultListResult> i1(String str, String str2, SubThingQuickSetupInfoListParams subThingQuickSetupInfoListParams) {
        return this.f65640j.E0(str, str2, subThingQuickSetupInfoListParams).R0(jf0.a.c());
    }

    public q<SubThingScanListResult> j0(String str, String str2) {
        return this.f65640j.z0(str, str2).R0(jf0.a.c());
    }

    public ze0.a j1(String str, String str2) {
        return this.f65640j.o1(str, str2).G(jf0.a.c()).o(new j(str2));
    }

    public q<ThingRuleListResult<ThingRuleSchedule>> k0(String str, String str2, int i11) {
        return this.f65640j.d(str, str2, i11).R0(jf0.a.c());
    }

    public q<ThingRuleUpdateResult> k1(String str, String str2, String str3, ThingRuleAwayMode thingRuleAwayMode) {
        return this.f65640j.w0(str, str2, str3, thingRuleAwayMode).R0(jf0.a.c());
    }

    public q<ThingRuleListResult<SmartControlScheduleRules>> l0(String str, String str2, int i11, String str3) {
        return this.f65640j.o0(str, str2, i11, str3).R0(jf0.a.c());
    }

    public q<DetailReportsResult> m0(String str, String str2, int i11, long j11) {
        return this.f65640j.x(str, str2, i11, j11).R0(jf0.a.c());
    }

    public q<Boolean> m1(List<String> list, boolean z11) {
        return (list == null || list.isEmpty()) ? q.h0(Boolean.FALSE) : e().P(new c(z11, list));
    }

    public q<OverallReportsResult> n0(String str, String str2, int i11, long j11) {
        return this.f65640j.U(str, str2, i11, j11).R0(jf0.a.c());
    }

    public q<ThingRuleUpdateResult> n1(String str, String str2, String str3, ThingRuleLightEffect thingRuleLightEffect) {
        return this.f65640j.E(str, str2, str3, thingRuleLightEffect).R0(jf0.a.c());
    }

    public q<ThingComponentResult> o0(String str, String str2) {
        return this.f65640j.R0(str, str2).R0(jf0.a.c());
    }

    public ze0.a o1(String str, String str2, ThingMsgPushSettings thingMsgPushSettings) {
        return this.f65640j.r(str, str2, thingMsgPushSettings).G(jf0.a.c());
    }

    public q<ThingDetail> p0(String str, String str2) {
        return this.f65640j.t1(str, str2).R0(jf0.a.c());
    }

    public q<ThingRuleUpdateResult> p1(String str, String str2, String str3, ScheduleRule scheduleRule) {
        return this.f65643m.f(str, str2, str3, scheduleRule).R0(jf0.a.c());
    }

    public ThingDevice q0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f65645o.get(str);
    }

    public q<ThingRuleUpdateResult> q1(String str, String str2, String str3, ThingRuleSchedule thingRuleSchedule) {
        return this.f65640j.p0(str, str2, str3, thingRuleSchedule).R0(jf0.a.c());
    }

    public MutableLiveData<List<ThingDevice>> r0() {
        return this.f65646p;
    }

    public q<ThingRuleUpdateResult> r1(String str, String str2, String str3, EditSchedule editSchedule) {
        return this.f65640j.v0(str, str2, str3, editSchedule).R0(jf0.a.c());
    }

    public q<ThingEventLogResult> s0(String str, String str2, Long l11, Long l12, int i11, String str3, String str4, String str5) {
        return this.f65640j.U0(str, str2, l11, l12, i11, str3, str4, str5).R0(jf0.a.c());
    }

    public q<com.google.gson.h> s1(String str, String str2, String str3, com.google.gson.h hVar) {
        return this.f65640j.L(str, str2, str3, hVar).R0(jf0.a.c());
    }

    public q<com.google.gson.h> t0(String str, String str2, String str3) {
        return this.f65640j.w(str, str2, str3).R0(jf0.a.c());
    }

    public ze0.a t1(String str, String str2, com.google.gson.h hVar) {
        return this.f65640j.Z0(str, str2, hVar).G(jf0.a.c());
    }

    public q<ThingFirmware> u0(String str, String str2) {
        return this.f65640j.b0(str, str2).R0(jf0.a.c());
    }

    public ze0.a u1(String str, String str2, Integer num, com.google.gson.h hVar) {
        return this.f65640j.C(str, str2, num, hVar).G(jf0.a.c());
    }

    public MutableLiveData<List<ThingInfo>> v0() {
        return this.f65647q;
    }

    public ze0.a v1(String str, String str2, ThingSetting thingSetting) {
        return this.f65640j.R(str, str2, thingSetting).G(jf0.a.c());
    }

    public q<PageListResult<ThingInfo>> w0(ThingListPageParams thingListPageParams, String str) {
        xc0.c.g(thingListPageParams.getPage(), thingListPageParams.getPageSize(), str);
        return e().P(new h(thingListPageParams, str)).E(new df0.g() { // from class: v10.u0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                ThingCloudRepository.P0((Throwable) obj);
            }
        });
    }

    public q<Long> w1(String str, String str2, String str3, ThingShadowUpdateParams thingShadowUpdateParams, IMqttMessageListener iMqttMessageListener) {
        this.f65642l.L(str3, this, str2, iMqttMessageListener).G(jf0.a.c()).C();
        return this.f65640j.u1(str, str2, thingShadowUpdateParams).P(new df0.l() { // from class: v10.k0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91097a.D0((ThingShadowUpdateResult) obj);
            }
        }).R0(jf0.a.c());
    }

    public ThingModel x0(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f65650t.get(str);
    }

    public q<ThingRuleUpdateResult> x1(String str, String str2, String str3, ThingRuleTimer thingRuleTimer) {
        return this.f65640j.f1(str, str2, str3, thingRuleTimer).R0(jf0.a.c());
    }

    public q<ThingModel> y0(String str, String str2) {
        ThingModel thingModel;
        return (str2 == null || (thingModel = this.f65650t.get(str2)) == null) ? Y0(str, str2) : q.h0(thingModel);
    }

    public ze0.a y1(String str, String str2) {
        return this.f65640j.P(str, str2).G(jf0.a.c());
    }

    public q<com.google.gson.h> z0(String str, String str2) {
        return this.f65640j.f0(str, str2).R0(jf0.a.c());
    }

    public ze0.a z1(String str, String str2, int i11, MultipartBody.Part part) {
        return this.f65640j.r1(str, str2, i11, part);
    }
}
