package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleIdParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetCustomCleanRuleInfoResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCustomCleanRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b/\u00100J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0014\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\tJ\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR'\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R'\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R'\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "", "mapId", "ruleId", "", "z2", "(Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "Lze0/q;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "u2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetCustomCleanRuleInfoResult;", "ruleInfoResult", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "q2", "ruleData", "", "add", "Lze0/a;", "j2", "m2", "idList", "Lpf0/j;", "B2", "t2", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "o", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "mDeviceContext", "", "p", "Lpf0/f;", "x2", "()Ljava/util/Map;", "mCacheCustomCleanRuleDataMap", "Landroidx/lifecycle/MutableLiveData;", "q", "y2", "()Landroidx/lifecycle/MutableLiveData;", "mSortedCustomCleanConfigListLiveData", "Landroidx/lifecycle/LiveData;", "r", "A2", "()Landroidx/lifecycle/LiveData;", "sortedCustomCleanRuleInfoListLiveData", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "s", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanRepository extends RobotRepository {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext mDeviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCacheCustomCleanRuleDataMap;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSortedCustomCleanConfigListLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f sortedCustomCleanRuleInfoListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotCustomCleanRepository(TPRobotDeviceContext mDeviceContext) {
        super(mDeviceContext);
        kotlin.jvm.internal.j.h(mDeviceContext, "mDeviceContext");
        this.mDeviceContext = mDeviceContext;
        this.mCacheCustomCleanRuleDataMap = kotlin.b.b(new yf0.a<Map<String, CustomCleanRuleData>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$mCacheCustomCleanRuleDataMap$2
            @Override // yf0.a
            public final Map<String, CustomCleanRuleData> invoke() {
                return new LinkedHashMap();
            }
        });
        this.mSortedCustomCleanConfigListLiveData = kotlin.b.b(new yf0.a<MutableLiveData<List<? extends CustomCleanRuleInfo>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$mSortedCustomCleanConfigListLiveData$2
            @Override // yf0.a
            public final MutableLiveData<List<? extends CustomCleanRuleInfo>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.sortedCustomCleanRuleInfoListLiveData = kotlin.b.b(new yf0.a<MutableLiveData<List<? extends CustomCleanRuleInfo>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$sortedCustomCleanRuleInfoListLiveData$2
            {
                super(0);
            }

            @Override // yf0.a
            public final MutableLiveData<List<? extends CustomCleanRuleInfo>> invoke() {
                return this.this$0.y2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e k2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t n2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e o2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomCleanRuleData r2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (CustomCleanRuleData) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, CustomCleanRuleData> x2() {
        return (Map) this.mCacheCustomCleanRuleDataMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<CustomCleanRuleInfo>> y2() {
        return (MutableLiveData) this.mSortedCustomCleanConfigListLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String z2(Integer mapId, Integer ruleId) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mapId);
        sb2.append(StringUtil.COMMA);
        sb2.append(ruleId);
        return sb2.toString();
    }

    public final LiveData<List<CustomCleanRuleInfo>> A2() {
        return (LiveData) this.sortedCustomCleanRuleInfoListLiveData.getValue();
    }

    public final void B2(List<String> idList) {
        Object next;
        kotlin.jvm.internal.j.h(idList, "idList");
        List<CustomCleanRuleInfo> value = A2().getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : idList) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (kotlin.jvm.internal.j.c(String.valueOf(((CustomCleanRuleInfo) next).getId()), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                CustomCleanRuleInfo customCleanRuleInfo = (CustomCleanRuleInfo) next;
                if (customCleanRuleInfo != null) {
                    arrayList.add(customCleanRuleInfo);
                }
            }
            y2().postValue(arrayList);
        }
    }

    public final List<CustomCleanRuleInfo> C2(GetCustomCleanRuleInfoResult ruleInfoResult) {
        List<CustomCleanRuleInfo> value;
        Object next;
        if ((ruleInfoResult == null || (value = ruleInfoResult.getCustomRuleList()) == null) && (value = A2().getValue()) == null) {
            value = kotlin.collections.r.i();
        }
        y2().postValue(value);
        ArrayList arrayList = new ArrayList();
        for (String str : x2().keySet()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                CustomCleanRuleInfo customCleanRuleInfo = (CustomCleanRuleInfo) next;
                if (kotlin.jvm.internal.j.c(str, z2(customCleanRuleInfo.getMapId(), Integer.valueOf(customCleanRuleInfo.getId())))) {
                    break;
                }
            }
            if (((CustomCleanRuleInfo) next) == null) {
                arrayList.add(str);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            x2().remove((String) it2.next());
        }
        return value;
    }

    public final ze0.a j2(final CustomCleanRuleData ruleData, final boolean add) {
        kotlin.jvm.internal.j.h(ruleData, "ruleData");
        ze0.q qVarK = p0(new Request(Method.ADD_CUSTOMIZATION_RULE, ruleData), Void.class).k(e90.g.j());
        final yf0.l<Response<Void>, ze0.e> lVar = new yf0.l<Response<Void>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$addCustomCleanRule$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.x2().put(this.this$0.z2(ruleData.getMapId(), ruleData.getId()), ruleData);
                return add ? this.this$0.u2().b0() : ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCustomCleanRepository.k2(lVar, obj);
            }
        });
        final RobotCustomCleanRepository$addCustomCleanRule$2 robotCustomCleanRepository$addCustomCleanRule$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$addCustomCleanRule$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotCustomCleanRepository", th2, "addCustomCleanRule() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanRepository.l2(robotCustomCleanRepository$addCustomCleanRule$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun addCustomCleanRule(r…led\")\n            }\n    }");
        return aVarM;
    }

    public final ze0.a m2(final int mapId, final int ruleId) {
        ze0.q qVarK = p0(new Request(Method.DEL_CUSTOMIZATION_RULE, new CustomCleanRuleIdParams(mapId, ruleId)), Void.class).k(e90.g.j());
        final yf0.l<Response<Void>, ze0.t<? extends List<? extends CustomCleanRuleInfo>>> lVar = new yf0.l<Response<Void>, ze0.t<? extends List<? extends CustomCleanRuleInfo>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$deleteCustomCleanRule$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends List<CustomCleanRuleInfo>> invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.x2().remove(this.this$0.z2(Integer.valueOf(mapId), Integer.valueOf(ruleId)));
                return this.this$0.u2();
            }
        };
        ze0.q qVarP = qVarK.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCustomCleanRepository.n2(lVar, obj);
            }
        });
        final RobotCustomCleanRepository$deleteCustomCleanRule$2 robotCustomCleanRepository$deleteCustomCleanRule$2 = new yf0.l<List<? extends CustomCleanRuleInfo>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$deleteCustomCleanRule$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ ze0.e invoke(List<? extends CustomCleanRuleInfo> list) {
                return invoke2((List<CustomCleanRuleInfo>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final ze0.e invoke2(List<CustomCleanRuleInfo> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarP.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCustomCleanRepository.o2(robotCustomCleanRepository$deleteCustomCleanRule$2, obj);
            }
        });
        final RobotCustomCleanRepository$deleteCustomCleanRule$3 robotCustomCleanRepository$deleteCustomCleanRule$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$deleteCustomCleanRule$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotCustomCleanRepository", th2, "deleteCustomCleanRule() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanRepository.p2(robotCustomCleanRepository$deleteCustomCleanRule$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun deleteCustomCleanRul…led\")\n            }\n    }");
        return aVarM;
    }

    public final ze0.q<CustomCleanRuleData> q2(final int mapId, final int ruleId) {
        ze0.q qVarK = p0(new Request(Method.GET_CUSTOMIZATION_RULE_DATA, new CustomCleanRuleIdParams(mapId, ruleId)), CustomCleanRuleData.class).k(e90.g.g());
        final yf0.l<CustomCleanRuleData, CustomCleanRuleData> lVar = new yf0.l<CustomCleanRuleData, CustomCleanRuleData>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$getCustomCleanRuleData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final CustomCleanRuleData invoke(CustomCleanRuleData it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.x2().put(this.this$0.z2(Integer.valueOf(mapId), Integer.valueOf(ruleId)), it);
                return it;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCustomCleanRepository.r2(lVar, obj);
            }
        });
        final RobotCustomCleanRepository$getCustomCleanRuleData$2 robotCustomCleanRepository$getCustomCleanRuleData$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$getCustomCleanRuleData$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotCustomCleanRepository", th2, "getCustomCleanRuleData() failed", new Object[0]);
            }
        };
        ze0.q<CustomCleanRuleData> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanRepository.s2(robotCustomCleanRepository$getCustomCleanRuleData$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getCustomCleanRuleDa…led\")\n            }\n    }");
        return qVarE;
    }

    public final CustomCleanRuleData t2(int mapId, int ruleId) {
        return x2().get(z2(Integer.valueOf(mapId), Integer.valueOf(ruleId)));
    }

    public final ze0.q<List<CustomCleanRuleInfo>> u2() {
        ze0.q qVarK = p0(new Request(Method.GET_CUSTOMIZATION_RULES_INFO, (Object) null), GetCustomCleanRuleInfoResult.class).k(e90.g.g());
        final yf0.l<GetCustomCleanRuleInfoResult, List<? extends CustomCleanRuleInfo>> lVar = new yf0.l<GetCustomCleanRuleInfoResult, List<? extends CustomCleanRuleInfo>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$getCustomCleanRuleInfoList$1
            {
                super(1);
            }

            @Override // yf0.l
            public final List<CustomCleanRuleInfo> invoke(GetCustomCleanRuleInfoResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.C2(it);
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCustomCleanRepository.v2(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository$getCustomCleanRuleInfoList$2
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
                List<CustomCleanRuleInfo> value = this.this$0.A2().getValue();
                if (value == null) {
                    value = kotlin.collections.r.i();
                }
                this.this$0.y2().postValue(value);
                qb0.a.g("RobotCustomCleanRepository", th2, "getCustomCleanRuleInfoList() failed", new Object[0]);
            }
        };
        ze0.q<List<CustomCleanRuleInfo>> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanRepository.w2(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getCustomCleanRuleIn…led\")\n            }\n    }");
        return qVarE;
    }
}
