package com.tplink.libtapoiotapi.repository.base;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleAwayMode;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleSchedule;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleTimer;
import com.tplink.iot.cloud.bean.thing.params.ThingRuleDeleteParams;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.iot.cloud.enumerate.ThingRuleType;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RuleRemoveParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.ScheduleRuleParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AntiTheftRuleResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CountdownRuleResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoSetResult;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class IoTCommonFeatureRepository extends ThingBaseRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<List<ThingRuleSchedule>> f66882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, ThingRuleSchedule> f66883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f66884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<ThingRuleAwayMode> f66885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<ThingRuleTimer> f66886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<Integer> f66887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<LedInfoBean> f66888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LedInfoBean f66889h;

    class a implements df0.g<LedInfoBean> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(LedInfoBean ledInfoBean) throws Exception {
            IoTCommonFeatureRepository.this.f66888g.postValue(ledInfoBean);
        }
    }

    class b implements df0.l<com.google.gson.h, LedInfoBean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LedInfoBean apply(com.google.gson.h hVar) throws Exception {
            return (LedInfoBean) xc0.b.a(hVar, LedInfoBean.class);
        }
    }

    public IoTCommonFeatureRepository(ThingContext thingContext) {
        super(thingContext);
        this.f66882a = new MutableLiveData<>();
        this.f66883b = new LinkedHashMap();
        this.f66884c = 20;
        this.f66885d = new MutableLiveData<>();
        this.f66886e = new MutableLiveData<>();
        this.f66887f = new MutableLiveData<>();
        this.f66888g = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e A1(boolean z11, List list, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.L(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), new ThingRuleDeleteParams(z11, ThingRuleType.SCHEDULE, list)) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f66883b.remove((String) it.next());
        }
        this.f66882a.postValue(new ArrayList(this.f66883b.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C1(Throwable th2) throws Exception {
        this.f66882a.postValue(new ArrayList(this.f66883b.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean D1(LedInfoBean ledInfoBean, com.google.gson.h hVar) throws Exception {
        LedInfoSetResult ledInfoSetResult = (LedInfoSetResult) xc0.b.a(hVar, LedInfoSetResult.class);
        if (ledInfoSetResult != null) {
            ledInfoBean.setLedStatus(Boolean.valueOf(ledInfoSetResult.isLedStatus()));
            if (TextUtils.equals(ledInfoBean.getLedRule(), "sunrise_sunset") && ledInfoSetResult.getNightMode() != null) {
                ledInfoBean.getNightMode().setStartTime(ledInfoSetResult.getNightMode().getStartTime());
                ledInfoBean.getNightMode().setEndTime(ledInfoSetResult.getNightMode().getEndTime());
            }
            this.f66888g.postValue(ledInfoBean);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E1(Throwable th2) throws Exception {
        LedInfoBean value;
        if (IoTTransportException.isCancelException(th2) || (value = this.f66888g.getValue()) == null) {
            return;
        }
        value.updateLedInfoParams(this.f66889h);
        this.f66888g.postValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F1(LedInfoBean ledInfoBean, io.reactivex.disposables.b bVar) throws Exception {
        if (this.f66888g.getValue() != null) {
            this.f66889h = this.f66888g.getValue();
            this.f66888g.postValue(ledInfoBean);
        }
    }

    private ze0.q<List<ThingRuleSchedule>> G0(final ScheduleRuleParams scheduleRuleParams) {
        final ArrayList arrayList = new ArrayList();
        return S0(scheduleRuleParams).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66991a.o1(arrayList, scheduleRuleParams, (ScheduleRuleResult) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.base.t
            @Override // df0.n
            public final boolean test(Object obj) {
                return IoTCommonFeatureRepository.p1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t G1(Object obj, Throwable th2) throws Exception {
        return tryRemote(th2) ? updateThingFeature(EnumFeatureType.LED_MODE.getName(), obj) : ze0.q.L(th2);
    }

    private ze0.q<List<ThingRuleSchedule>> H0(final ScheduleRuleParams scheduleRuleParams) {
        final ArrayList arrayList = new ArrayList();
        return T0(scheduleRuleParams).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66906a.q1(arrayList, scheduleRuleParams, (ThingRuleListResult) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.base.d0
            @Override // df0.n
            public final boolean test(Object obj) {
                return IoTCommonFeatureRepository.r1((Throwable) obj);
            }
        });
    }

    private ze0.q<ScheduleRuleResult> S0(ScheduleRuleParams scheduleRuleParams) {
        return postRequest("get_schedule_rules", scheduleRuleParams, ScheduleRuleResult.class);
    }

    private ze0.q<ThingRuleListResult<ThingRuleSchedule>> T0(final ScheduleRuleParams scheduleRuleParams) {
        return ze0.q.h0(scheduleRuleParams).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66919a.z1(scheduleRuleParams, (ScheduleRuleParams) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t X0(ThingRuleAwayMode thingRuleAwayMode, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.D(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleAwayMode) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0(ThingRuleAwayMode thingRuleAwayMode, ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        if (thingRuleUpdateResult.getId() != null) {
            thingRuleAwayMode.setId(thingRuleUpdateResult.getId());
            RuleTimeType startTimeType = thingRuleAwayMode.getStartTimeType();
            RuleTimeType ruleTimeType = RuleTimeType.SUNRISE;
            if (startTimeType == ruleTimeType || thingRuleAwayMode.getStartTimeType() == RuleTimeType.SUNSET) {
                thingRuleAwayMode.setStartTimeMin(thingRuleUpdateResult.getStartMin());
            }
            if (thingRuleAwayMode.getEndTimeType() == ruleTimeType || thingRuleAwayMode.getEndTimeType() == RuleTimeType.SUNSET) {
                thingRuleAwayMode.setEndTimeMin(thingRuleUpdateResult.getEndMin());
            }
            this.f66885d.postValue(thingRuleAwayMode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Z0(ThingRuleTimer thingRuleTimer, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.G(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleTimer) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(ThingRuleTimer thingRuleTimer, ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        if (thingRuleUpdateResult.getId() != null) {
            thingRuleTimer.setId(thingRuleUpdateResult.getId());
            this.f66887f.postValue(Integer.valueOf(((int) (System.currentTimeMillis() / 1000)) + thingRuleTimer.getDelay()));
            this.f66886e.postValue(thingRuleTimer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t b1(ThingRuleSchedule thingRuleSchedule, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.F(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleSchedule) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1(ThingRuleSchedule thingRuleSchedule, ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        thingRuleSchedule.setId(thingRuleUpdateResult.getId());
        if (thingRuleSchedule.getStartTimeType() == RuleTimeType.SUNRISE || thingRuleSchedule.getStartTimeType() == RuleTimeType.SUNSET) {
            thingRuleSchedule.setStartTimeMin(thingRuleUpdateResult.getStartMin());
        }
        this.f66883b.put(thingRuleSchedule.getId(), thingRuleSchedule);
        this.f66882a.postValue(new ArrayList(this.f66883b.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t d1(ThingRuleAwayMode thingRuleAwayMode, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.k1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleAwayMode.getId(), thingRuleAwayMode) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(ThingRuleAwayMode thingRuleAwayMode, ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        RuleTimeType startTimeType = thingRuleAwayMode.getStartTimeType();
        RuleTimeType ruleTimeType = RuleTimeType.SUNRISE;
        if (startTimeType == ruleTimeType || thingRuleAwayMode.getStartTimeType() == RuleTimeType.SUNSET) {
            thingRuleAwayMode.setStartTimeMin(thingRuleUpdateResult.getStartMin());
        }
        if (thingRuleAwayMode.getEndTimeType() == ruleTimeType || thingRuleAwayMode.getEndTimeType() == RuleTimeType.SUNSET) {
            thingRuleAwayMode.setEndTimeMin(thingRuleUpdateResult.getEndMin());
        }
        this.f66885d.postValue(thingRuleAwayMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean f1(ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t g1(ThingRuleTimer thingRuleTimer, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.x1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleTimer.getId(), thingRuleTimer).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return IoTCommonFeatureRepository.f1((ThingRuleUpdateResult) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h1(ThingRuleTimer thingRuleTimer, Boolean bool) throws Exception {
        this.f66887f.postValue(Integer.valueOf(((int) (System.currentTimeMillis() / 1000)) + thingRuleTimer.getDelay()));
        this.f66886e.postValue(thingRuleTimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t i1(ThingRuleSchedule thingRuleSchedule, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.q1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleSchedule.getId(), thingRuleSchedule) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(ThingRuleSchedule thingRuleSchedule, ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        if (thingRuleSchedule.getStartTimeType() == RuleTimeType.SUNRISE || thingRuleSchedule.getStartTimeType() == RuleTimeType.SUNSET) {
            thingRuleSchedule.setStartTimeMin(thingRuleUpdateResult.getStartMin());
        }
        this.f66883b.put(thingRuleSchedule.getId(), thingRuleSchedule);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1(Throwable th2) throws Exception {
        this.f66882a.postValue(new ArrayList(this.f66883b.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(ThingRuleSchedule thingRuleSchedule, ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        if (thingRuleSchedule.getStartTimeType() == RuleTimeType.SUNRISE || thingRuleSchedule.getStartTimeType() == RuleTimeType.SUNSET) {
            thingRuleSchedule.setStartTimeMin(thingRuleUpdateResult.getStartMin());
        }
        this.f66883b.put(thingRuleSchedule.getId(), thingRuleSchedule);
        this.f66882a.postValue(new ArrayList(this.f66883b.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1(Throwable th2) throws Exception {
        this.f66882a.postValue(new ArrayList(this.f66883b.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t n1(ThingRuleSchedule thingRuleSchedule, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.q1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleSchedule.getId(), thingRuleSchedule) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List o1(List list, ScheduleRuleParams scheduleRuleParams, ScheduleRuleResult scheduleRuleResult) throws Exception {
        if (scheduleRuleResult == null) {
            throw new IoTException(-1, "");
        }
        if (scheduleRuleResult.getMaxCount() > 0) {
            this.f66884c = scheduleRuleResult.getMaxCount();
        }
        int sum = scheduleRuleResult.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List<ThingRuleSchedule> ruleList = scheduleRuleResult.getRuleList();
        if (ruleList != null && !ruleList.isEmpty()) {
            list.addAll(ruleList);
        }
        if (list.size() >= sum) {
            return list;
        }
        scheduleRuleParams.setStartIndex(list.size());
        throw new CloudException(-2, "retry_get_data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean p1(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (-2 == cloudException.getErrCode() && "retry_get_data".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List q1(List list, ScheduleRuleParams scheduleRuleParams, ThingRuleListResult thingRuleListResult) throws Exception {
        if (thingRuleListResult == null) {
            throw new IoTException(-1, "");
        }
        if (thingRuleListResult.getMaxCount() > 0) {
            this.f66884c = thingRuleListResult.getMaxCount();
        }
        int sum = thingRuleListResult.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List ruleList = thingRuleListResult.getRuleList();
        if (ruleList != null && !ruleList.isEmpty()) {
            list.addAll(ruleList);
        }
        if (list.size() >= sum) {
            return list;
        }
        scheduleRuleParams.setStartIndex(list.size());
        throw new CloudException(-2, "retry_get_data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean r1(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (-2 == cloudException.getErrCode() && "retry_get_data".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t s1(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.V(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), 0).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return new AntiTheftRuleResult((ThingRuleListResult) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(ThingRuleListResult thingRuleListResult) throws Exception {
        this.f66885d.postValue((thingRuleListResult == null || thingRuleListResult.getRuleList() == null || thingRuleListResult.getRuleList().size() <= 0) ? null : (ThingRuleAwayMode) thingRuleListResult.getRuleList().get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t u1(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.I0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), 0).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return new CountdownRuleResult((ThingRuleListResult) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1(ThingRuleListResult thingRuleListResult) throws Exception {
        ThingRuleTimer thingRuleTimer = (thingRuleListResult == null || thingRuleListResult.getRuleList() == null || thingRuleListResult.getRuleList().size() <= 0) ? null : (ThingRuleTimer) thingRuleListResult.getRuleList().get(0);
        if (thingRuleListResult == null || !thingRuleListResult.isEnable() || thingRuleTimer == null || !thingRuleTimer.isEnable()) {
            this.f66887f.postValue(0);
        } else {
            this.f66887f.postValue(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + ((long) thingRuleTimer.getRemain()))));
        }
        this.f66886e.postValue(thingRuleTimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t w1(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.LED_MODE.getName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t x1(Throwable th2) throws Exception {
        return tryRemote(th2) ? H0(new ScheduleRuleParams(0)) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(List list) throws Exception {
        this.f66883b.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThingRuleSchedule thingRuleSchedule = (ThingRuleSchedule) it.next();
            if (!TextUtils.isEmpty(thingRuleSchedule.getId())) {
                this.f66883b.put(thingRuleSchedule.getId(), thingRuleSchedule);
            }
        }
        this.f66882a.postValue(new ArrayList(this.f66883b.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t z1(ScheduleRuleParams scheduleRuleParams, ScheduleRuleParams scheduleRuleParams2) throws Exception {
        return this.mThingCloudRepository.k0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), scheduleRuleParams.getStartIndex());
    }

    public ze0.q<ThingRuleUpdateResult> A0(final ThingRuleTimer thingRuleTimer) {
        return postRequest("add_countdown_rule", thingRuleTimer, ThingRuleUpdateResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67018a.Z0(thingRuleTimer, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.f0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66925a.a1(thingRuleTimer, (ThingRuleUpdateResult) obj);
            }
        });
    }

    public ze0.q<ThingRuleUpdateResult> B0(final ThingRuleSchedule thingRuleSchedule) {
        return postRequest("add_schedule_rule", thingRuleSchedule, ThingRuleUpdateResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66965a.b1(thingRuleSchedule, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.p
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66972a.c1(thingRuleSchedule, (ThingRuleUpdateResult) obj);
            }
        });
    }

    public ze0.q<ThingRuleUpdateResult> C0(final ThingRuleAwayMode thingRuleAwayMode) {
        return postRequest("edit_antitheft_rule", thingRuleAwayMode, ThingRuleUpdateResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66901a.d1(thingRuleAwayMode, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66904a.e1(thingRuleAwayMode, (ThingRuleUpdateResult) obj);
            }
        });
    }

    public ze0.q<Boolean> D0(final ThingRuleTimer thingRuleTimer) {
        return postRequest("edit_countdown_rule", thingRuleTimer, Boolean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66979a.g1(thingRuleTimer, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.r
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66983a.h1(thingRuleTimer, (Boolean) obj);
            }
        });
    }

    public ze0.q<ThingRuleUpdateResult> E0(final ThingRuleSchedule thingRuleSchedule) {
        return postRequest("edit_schedule_rule", thingRuleSchedule, ThingRuleUpdateResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67015a.i1(thingRuleSchedule, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67021a.j1(thingRuleSchedule, (ThingRuleUpdateResult) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67025a.k1((Throwable) obj);
            }
        });
    }

    public ze0.q<ThingRuleUpdateResult> F0(final ThingRuleSchedule thingRuleSchedule) {
        return postRequest("edit_schedule_rule", thingRuleSchedule, ThingRuleUpdateResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66930a.n1(thingRuleSchedule, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.h0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66936a.l1(thingRuleSchedule, (ThingRuleUpdateResult) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.i0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66940a.m1((Throwable) obj);
            }
        });
    }

    public ze0.a H1(final boolean z11, final List<String> list) {
        return postRequest("remove_schedule_rules", new RuleRemoveParams(z11, list), Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66922a.A1(z11, list, (Throwable) obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.base.g
            @Override // df0.a
            public final void run() throws Exception {
                this.f66928a.B1(list);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66935a.C1((Throwable) obj);
            }
        });
    }

    public LiveData<ThingRuleAwayMode> I0() {
        return this.f66885d;
    }

    public ze0.q<Boolean> I1(final LedInfoBean ledInfoBean) {
        return J1(ledInfoBean).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66947a.D1(ledInfoBean, (com.google.gson.h) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66955a.E1((Throwable) obj);
            }
        }).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66960a.F1(ledInfoBean, (io.reactivex.disposables.b) obj);
            }
        });
    }

    public ze0.q<AntiTheftRuleResult> J0() {
        return postRequest("get_antitheft_rules", AntiTheftRuleResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66897a.s1((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66951a.t1((ThingRuleListResult) obj);
            }
        });
    }

    protected <T> ze0.q<com.google.gson.h> J1(final T t11) {
        return postRequest("set_led_info", t11, com.google.gson.h.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67027a.G1(t11, (Throwable) obj);
            }
        });
    }

    public LiveData<ThingRuleTimer> K0() {
        return this.f66886e;
    }

    public ze0.q<CountdownRuleResult> L0() {
        return postRequest("get_countdown_rules", CountdownRuleResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66944a.u1((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66949a.v1((ThingRuleListResult) obj);
            }
        });
    }

    public ze0.q<LedInfoBean> M0() {
        return N0().i0(new b()).G(new a());
    }

    protected ze0.q<com.google.gson.h> N0() {
        return postRequest("get_led_info", null, com.google.gson.h.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.l0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66952a.w1((Throwable) obj);
            }
        });
    }

    public LiveData<LedInfoBean> O0() {
        return this.f66888g;
    }

    public int P0() {
        return this.f66884c;
    }

    public LiveData<List<ThingRuleSchedule>> Q0() {
        return this.f66882a;
    }

    public ze0.q<List<ThingRuleSchedule>> R0() {
        return G0(new ScheduleRuleParams(0)).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66939a.x1((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66943a.y1((List) obj);
            }
        });
    }

    public LiveData<Integer> U0() {
        return this.f66887f;
    }

    public boolean V0() {
        return this.f66885d.getValue() != null && this.f66885d.getValue().isEnable();
    }

    public boolean W0() {
        ThingRuleTimer value = this.f66886e.getValue();
        Integer value2 = this.f66887f.getValue();
        return value != null && value.isEnable() && value2 != null && ((long) value2.intValue()) > System.currentTimeMillis() / 1000;
    }

    public ze0.q<ThingRuleUpdateResult> z0(final ThingRuleAwayMode thingRuleAwayMode) {
        return postRequest("add_antitheft_rule", thingRuleAwayMode, ThingRuleUpdateResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66914a.X0(thingRuleAwayMode, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66917a.Y0(thingRuleAwayMode, (ThingRuleUpdateResult) obj);
            }
        });
    }
}
