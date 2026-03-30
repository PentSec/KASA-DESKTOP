package com.tplink.libtpnetwork.robotnetwork.net.repo;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.thing.params.ThingRuleDeleteParams;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.iot.cloud.enumerate.ThingRuleType;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.ScheduleRuleParams;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetScheduleRulesParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetScheduleRulesResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RemoveIdParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RemoveScheduleRulesParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRuleResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: RobotScheduleRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001c\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0002J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0002J\u0016\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002J\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u000fJ\u0006\u0010\u0013\u001a\u00020\u0012J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0003\u001a\u00020\u0006J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0003\u001a\u00020\u0006J\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u00042\u0006\u0010\u0003\u001a\u00020\u0017J\u0010\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006."}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotScheduleRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/params/ScheduleRuleParams;", "params", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/result/ThingRuleListResult;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "N2", "Lcom/tplink/iot/cloud/bean/thing/result/ThingRuleUpdateResult;", "x2", "D2", "", "schedules", "Lpf0/j;", "Q2", "Landroidx/lifecycle/LiveData;", "", "P2", "", "F2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRuleResult;", "t2", "z2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetScheduleRulesParams;", "G2", "", "id", "Lze0/a;", "R2", "Landroidx/lifecycle/MutableLiveData;", "o", "Landroidx/lifecycle/MutableLiveData;", "schedulesLiveData", "", "p", "Ljava/util/Map;", "scheduleRuleMap", "q", "I", "scheduleMaxCountLimit", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "r", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleRepository extends RobotRepository {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<ScheduleRule>> schedulesLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Map<String, ScheduleRule> scheduleRuleMap;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int scheduleMaxCountLimit;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Integer.valueOf(((ScheduleRule) t11).getSMin()), Integer.valueOf(((ScheduleRule) t12).getSMin()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotScheduleRepository(TPRobotDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.schedulesLiveData = new MutableLiveData<>();
        this.scheduleRuleMap = new LinkedHashMap();
        this.scheduleMaxCountLimit = 20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t A2(RobotScheduleRepository this$0, ScheduleRule params, Throwable throwable) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(params, "$params");
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        ze0.q<ThingRuleUpdateResult> qVarD2 = this$0.D2(params);
        final RobotScheduleRepository$editScheduleRule$1$1 robotScheduleRepository$editScheduleRule$1$1 = new yf0.l<ThingRuleUpdateResult, ScheduleRuleResult>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$editScheduleRule$1$1
            @Override // yf0.l
            public final ScheduleRuleResult invoke(ThingRuleUpdateResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return new ScheduleRuleResult(it.getId(), it.getConflictId());
            }
        };
        return qVarD2.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y4
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.B2(robotScheduleRepository$editScheduleRule$1$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduleRuleResult B2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ScheduleRuleResult) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.q<ThingRuleUpdateResult> D2(final ScheduleRule params) {
        ze0.q qVarH0 = ze0.q.h0(params);
        final yf0.l<ScheduleRule, ze0.t<? extends ThingRuleUpdateResult>> lVar = new yf0.l<ScheduleRule, ze0.t<? extends ThingRuleUpdateResult>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$editScheduleRulesFromThing$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends ThingRuleUpdateResult> invoke(ScheduleRule it) {
                kotlin.jvm.internal.j.h(it, "it");
                RobotScheduleRepository robotScheduleRepository = this.this$0;
                return robotScheduleRepository.f70843b.p1(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotScheduleRepository).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName(), params.getId(), params.toCloudModel());
            }
        };
        ze0.q<ThingRuleUpdateResult> qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z4
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.E2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun editSchedule…        )\n        }\n    }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t E2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t J2(RobotScheduleRepository this$0, GetScheduleRulesParams params, Throwable throwable) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(params, "$params");
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        ze0.q<ThingRuleListResult<ScheduleRule>> qVarN2 = this$0.N2(new ScheduleRuleParams(params.getStartIndex()));
        final RobotScheduleRepository$getScheduleRules$1$1 robotScheduleRepository$getScheduleRules$1$1 = new yf0.l<ThingRuleListResult<ScheduleRule>, GetScheduleRulesResult>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$getScheduleRules$1$1
            @Override // yf0.l
            public final GetScheduleRulesResult invoke(ThingRuleListResult<ScheduleRule> it) {
                kotlin.jvm.internal.j.h(it, "it");
                boolean zIsEnable = it.isEnable();
                int maxCount = it.getMaxCount();
                int startIndex = it.getStartIndex();
                int sum = it.getSum();
                List<ScheduleRule> ruleList = it.getRuleList();
                kotlin.jvm.internal.j.g(ruleList, "it.ruleList");
                return new GetScheduleRulesResult(zIsEnable, maxCount, startIndex, sum, ruleList);
            }
        };
        return qVarN2.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.K2(robotScheduleRepository$getScheduleRules$1$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetScheduleRulesResult K2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (GetScheduleRulesResult) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List M2(ArrayList tempScheduleRules, GetScheduleRulesParams params, GetScheduleRulesResult result) throws CloudException {
        kotlin.jvm.internal.j.h(tempScheduleRules, "$tempScheduleRules");
        kotlin.jvm.internal.j.h(params, "$params");
        kotlin.jvm.internal.j.h(result, "result");
        int sum = result.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        if (tempScheduleRules.size() >= sum) {
            return tempScheduleRules;
        }
        List<ScheduleRule> ruleList = result.getRuleList();
        if (!(ruleList == null || ruleList.isEmpty())) {
            tempScheduleRules.addAll(ruleList);
        }
        if (tempScheduleRules.size() >= sum) {
            return tempScheduleRules;
        }
        params.setStartIndex(tempScheduleRules.size());
        throw new CloudException(-2, "retry_get_data");
    }

    private final ze0.q<ThingRuleListResult<ScheduleRule>> N2(ScheduleRuleParams params) {
        ze0.q qVarH0 = ze0.q.h0(params);
        final RobotScheduleRepository$getScheduleRulesFromThing$1 robotScheduleRepository$getScheduleRulesFromThing$1 = new RobotScheduleRepository$getScheduleRulesFromThing$1(this, params);
        ze0.q<ThingRuleListResult<ScheduleRule>> qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.O2(robotScheduleRepository$getScheduleRulesFromThing$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun getScheduleR…        }\n        }\n    }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t O2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q2(Collection<ScheduleRule> collection) {
        this.schedulesLiveData.postValue(CollectionsKt___CollectionsKt.i0(collection, new b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e S2(RobotScheduleRepository this$0, String str, Throwable th2) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return this$0.tryRemote(th2) ? this$0.f70843b.L(((TPRobotDeviceContext) this$0.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this$0.mThingContext).getThingName(), new ThingRuleDeleteParams(false, ThingRuleType.SCHEDULE, kotlin.collections.q.d(str))) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(RobotScheduleRepository this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.q.d(this$0.scheduleRuleMap).remove(str);
        this$0.Q2(this$0.scheduleRuleMap.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t u2(RobotScheduleRepository this$0, ScheduleRule params, Throwable throwable) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(params, "$params");
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        ze0.q<ThingRuleUpdateResult> qVarX2 = this$0.x2(params);
        final RobotScheduleRepository$addScheduleRule$1$1 robotScheduleRepository$addScheduleRule$1$1 = new yf0.l<ThingRuleUpdateResult, ScheduleRuleResult>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$addScheduleRule$1$1
            @Override // yf0.l
            public final ScheduleRuleResult invoke(ThingRuleUpdateResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return new ScheduleRuleResult(it.getId(), it.getConflictId());
            }
        };
        return qVarX2.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u4
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.v2(robotScheduleRepository$addScheduleRule$1$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduleRuleResult v2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ScheduleRuleResult) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.q<ThingRuleUpdateResult> x2(final ScheduleRule params) {
        ze0.q qVarH0 = ze0.q.h0(params);
        final yf0.l<ScheduleRule, ze0.t<? extends ThingRuleUpdateResult>> lVar = new yf0.l<ScheduleRule, ze0.t<? extends ThingRuleUpdateResult>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$addScheduleRuleFromThing$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends ThingRuleUpdateResult> invoke(ScheduleRule it) {
                kotlin.jvm.internal.j.h(it, "it");
                RobotScheduleRepository robotScheduleRepository = this.this$0;
                return robotScheduleRepository.f70843b.E(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotScheduleRepository).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName(), params.toCloudModel());
            }
        };
        ze0.q<ThingRuleUpdateResult> qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.y2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun addScheduleR…        )\n        }\n    }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t y2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: F2, reason: from getter */
    public final int getScheduleMaxCountLimit() {
        return this.scheduleMaxCountLimit;
    }

    public final ze0.q<List<ScheduleRule>> G2(final GetScheduleRulesParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        final ArrayList arrayList = new ArrayList();
        ze0.q qVarQ0 = q0(new Request(Method.GET_SCHEDULE_RULES, params), GetScheduleRulesResult.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).R0(jf0.a.c()).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s4
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.J2(this.f71030a, params, (Throwable) obj);
            }
        });
        final yf0.l<GetScheduleRulesResult, pf0.j> lVar = new yf0.l<GetScheduleRulesResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$getScheduleRules$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(GetScheduleRulesResult getScheduleRulesResult) {
                invoke2(getScheduleRulesResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GetScheduleRulesResult getScheduleRulesResult) {
                if (getScheduleRulesResult.getScheduleRuleMaxCount() > 0) {
                    this.this$0.scheduleMaxCountLimit = getScheduleRulesResult.getScheduleRuleMaxCount();
                }
            }
        };
        ze0.q qVarI0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleRepository.L2(lVar, obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.M2(arrayList, params, (GetScheduleRulesResult) obj);
            }
        });
        final RobotScheduleRepository$getScheduleRules$4 robotScheduleRepository$getScheduleRules$4 = new yf0.l<Throwable, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$getScheduleRules$4
            /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
            @Override // yf0.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Boolean invoke(java.lang.Throwable r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "throwable"
                    kotlin.jvm.internal.j.h(r3, r0)
                    boolean r0 = r3 instanceof com.tplink.cloud.define.CloudException
                    if (r0 == 0) goto L20
                    com.tplink.cloud.define.CloudException r3 = (com.tplink.cloud.define.CloudException) r3
                    int r0 = r3.getErrCode()
                    r1 = -2
                    if (r1 != r0) goto L20
                    java.lang.String r0 = "retry_get_data"
                    java.lang.String r3 = r3.getMsg()
                    boolean r3 = kotlin.jvm.internal.j.c(r0, r3)
                    if (r3 == 0) goto L20
                    r3 = 1
                    goto L21
                L20:
                    r3 = 0
                L21:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$getScheduleRules$4.invoke(java.lang.Throwable):java.lang.Boolean");
            }
        };
        ze0.q qVarB0 = qVarI0.B0(new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d5
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotScheduleRepository.H2(robotScheduleRepository$getScheduleRules$4, obj);
            }
        });
        final yf0.l<List<? extends ScheduleRule>, pf0.j> lVar2 = new yf0.l<List<? extends ScheduleRule>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$getScheduleRules$5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ScheduleRule> list) {
                invoke2((List<ScheduleRule>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ScheduleRule> it) {
                this.this$0.scheduleRuleMap.clear();
                List<ScheduleRule> list = it;
                if (!(list == null || list.isEmpty())) {
                    kotlin.jvm.internal.j.g(it, "it");
                    RobotScheduleRepository robotScheduleRepository = this.this$0;
                    for (ScheduleRule scheduleRule : it) {
                        if (!TextUtils.isEmpty(scheduleRule.getId())) {
                            Map map = robotScheduleRepository.scheduleRuleMap;
                            String id2 = scheduleRule.getId();
                            kotlin.jvm.internal.j.e(id2);
                            map.put(id2, scheduleRule);
                        }
                    }
                }
                RobotScheduleRepository robotScheduleRepository2 = this.this$0;
                robotScheduleRepository2.Q2(robotScheduleRepository2.scheduleRuleMap.values());
            }
        };
        ze0.q<List<ScheduleRule>> qVarO0 = qVarB0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleRepository.I2(lVar2, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getScheduleRules(par…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final LiveData<List<ScheduleRule>> P2() {
        return this.schedulesLiveData;
    }

    public final ze0.a R2(final String id2) {
        ze0.a aVarL = q0(new Request(Method.REMOVE_SCHEDULE_RULES, new RemoveScheduleRulesParams(false, kotlin.collections.q.d(new RemoveIdParams(id2)))), Void.class, EnumRobotTransportType.LOCAL).k(e90.g.j()).R0(jf0.a.c()).b0().x(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v4
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.S2(this.f71061a, id2, (Throwable) obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.w4
            @Override // df0.a
            public final void run() {
                RobotScheduleRepository.T2(this.f71068a, id2);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$removeScheduleRule$3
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
                RobotScheduleRepository robotScheduleRepository = this.this$0;
                robotScheduleRepository.Q2(robotScheduleRepository.scheduleRuleMap.values());
            }
        };
        ze0.a aVarU = aVarL.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleRepository.U2(lVar, obj);
            }
        }).u(bf0.a.a());
        kotlin.jvm.internal.j.g(aVarU, "fun removeScheduleRule(i…ulers.mainThread())\n    }");
        return aVarU;
    }

    public final ze0.q<ScheduleRuleResult> t2(final ScheduleRule params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarQ0 = q0(new Request(Method.ADD_SCHEDULE_RULE, params), ScheduleRuleResult.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).R0(jf0.a.c()).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.u2(this.f70951a, params, (Throwable) obj);
            }
        });
        final yf0.l<ScheduleRuleResult, pf0.j> lVar = new yf0.l<ScheduleRuleResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$addScheduleRule$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScheduleRuleResult scheduleRuleResult) {
                invoke2(scheduleRuleResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScheduleRuleResult scheduleRuleResult) {
                if (TextUtils.isEmpty(scheduleRuleResult != null ? scheduleRuleResult.getId() : null)) {
                    return;
                }
                params.setId(scheduleRuleResult.getId());
                Map map = this.scheduleRuleMap;
                String id2 = scheduleRuleResult.getId();
                kotlin.jvm.internal.j.e(id2);
                map.put(id2, params);
                RobotScheduleRepository robotScheduleRepository = this;
                robotScheduleRepository.Q2(robotScheduleRepository.scheduleRuleMap.values());
            }
        };
        ze0.q<ScheduleRuleResult> qVarO0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleRepository.w2(lVar, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun addScheduleRule(para…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<ScheduleRuleResult> z2(final ScheduleRule params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarQ0 = q0(new Request(Method.EDIT_SCHEDULE_RULE, params), ScheduleRuleResult.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).R0(jf0.a.c()).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository.A2(this.f70922a, params, (Throwable) obj);
            }
        });
        final yf0.l<ScheduleRuleResult, pf0.j> lVar = new yf0.l<ScheduleRuleResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$editScheduleRule$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScheduleRuleResult scheduleRuleResult) {
                invoke2(scheduleRuleResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScheduleRuleResult scheduleRuleResult) {
                if (TextUtils.isEmpty(params.getId())) {
                    return;
                }
                Map map = this.scheduleRuleMap;
                String id2 = params.getId();
                kotlin.jvm.internal.j.e(id2);
                map.put(id2, params);
                RobotScheduleRepository robotScheduleRepository = this;
                robotScheduleRepository.Q2(robotScheduleRepository.scheduleRuleMap.values());
            }
        };
        ze0.q<ScheduleRuleResult> qVarO0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleRepository.C2(lVar, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun editScheduleRule(par…ulers.mainThread())\n    }");
        return qVarO0;
    }
}
