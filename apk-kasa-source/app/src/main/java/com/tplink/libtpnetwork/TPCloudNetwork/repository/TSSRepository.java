package com.tplink.libtpnetwork.TPCloudNetwork.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeListResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: TSSRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\u00020\u0001:\u0002:;B\u000f\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013J\u0006\u0010\u0015\u001a\u00020\u0002J\u0016\u0010\u0017\u001a\u00020\u00022\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013J\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0010J\u000e\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0010R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u00060\u001fR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!RT\u0010(\u001aB\u0012\f\u0012\n $*\u0004\u0018\u00010\u00100\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00040\u0004 $* \u0012\f\u0012\n $*\u0004\u0018\u00010\u00100\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00040\u0004\u0018\u00010%0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00130)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R%\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00130-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00130)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R%\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00130-8\u0006¢\u0006\f\n\u0004\b\u0015\u0010/\u001a\u0004\b4\u00101¨\u0006<"}, d2 = {"Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository;", "Ls7/a;", "Lpf0/j;", "u", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "provisioneeInfo", "", "s", "Lze0/q;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeListResult;", "p", "Lcom/tplink/cloud/bean/device/params/DeviceProvisioneeNotifyParams;", "params", "Ljava/lang/Void;", "t", "", "deviceId", "n", "", "o", "k", "provisionees", "w", "deviceIdMD5", "j", "v", "Lm7/c;", "e", "Lm7/c;", "mDeviceApi", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository$a;", "f", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository$a;", "mCacheManager", "", "kotlin.jvm.PlatformType", "", "g", "Ljava/util/Map;", "mProvisioneeInfoMap", "Landroidx/lifecycle/MutableLiveData;", "h", "Landroidx/lifecycle/MutableLiveData;", "mAllProvisioneeInfoListLiveData", "Landroidx/lifecycle/LiveData;", "i", "Landroidx/lifecycle/LiveData;", "l", "()Landroidx/lifecycle/LiveData;", "allProvisioneeInfoListLiveData", "mNewProvisioneeInfoListLiveData", "m", "newProvisioneeInfoListLiveData", "Ln7/b;", "accountContext", "<init>", "(Ln7/b;)V", "a", "b", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSRepository extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m7.c mDeviceApi;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final a mCacheManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Map<String, DeviceProvisioneeInfoResult> mProvisioneeInfoMap;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<DeviceProvisioneeInfoResult>> mAllProvisioneeInfoListLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<DeviceProvisioneeInfoResult>> allProvisioneeInfoListLiveData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<DeviceProvisioneeInfoResult>> mNewProvisioneeInfoListLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<DeviceProvisioneeInfoResult>> newProvisioneeInfoListLiveData;

    /* JADX INFO: compiled from: TSSRepository.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u0006R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository$a;", "", "", "deviceIdMD5", "", "b", "Lpf0/j;", "a", "c", "e", "d", "Ljava/lang/String;", "CONSUMED_PROVISIONEE_DEVICE_ID_MD5_LIST_KEY", "", "Ljava/util/List;", "mConsumedDeviceIdMD5s", "<init>", "(Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String CONSUMED_PROVISIONEE_DEVICE_ID_MD5_LIST_KEY = "TSS.consumed_provisionee_device_id_md5_list";

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<String> mConsumedDeviceIdMD5s = new ArrayList();

        public a() {
        }

        public final void a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            if (this.mConsumedDeviceIdMD5s.contains(deviceIdMD5)) {
                return;
            }
            this.mConsumedDeviceIdMD5s.add(deviceIdMD5);
            e();
        }

        public final boolean b(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            return this.mConsumedDeviceIdMD5s.contains(deviceIdMD5);
        }

        public final void c(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            if (this.mConsumedDeviceIdMD5s.remove(deviceIdMD5)) {
                e();
            }
        }

        public final void d() {
            Collection<? extends String> arrayList;
            String cloudUserName = ((s7.a) TSSRepository.this).f88749b.e().getCloudUserName();
            if (cloudUserName == null || cloudUserName.length() == 0) {
                return;
            }
            String strA = g80.w.a(cloudUserName);
            try {
                String str = this.CONSUMED_PROVISIONEE_DEVICE_ID_MD5_LIST_KEY;
                arrayList = yb0.a.c(strA, str, str, String.class);
                kotlin.jvm.internal.j.g(arrayList, "{\n                TPSeri…          )\n            }");
            } catch (Exception unused) {
                arrayList = new ArrayList<>();
            }
            this.mConsumedDeviceIdMD5s.clear();
            this.mConsumedDeviceIdMD5s.addAll(arrayList);
            qb0.a.f("TSS_Log", "CacheManager#restoreConsumedProvisioneeInfoListCache: " + arrayList);
        }

        public final void e() {
            String cloudUserName = ((s7.a) TSSRepository.this).f88749b.e().getCloudUserName();
            if (cloudUserName == null || cloudUserName.length() == 0) {
                return;
            }
            String strA = g80.w.a(cloudUserName);
            List<String> list = this.mConsumedDeviceIdMD5s;
            String str = this.CONSUMED_PROVISIONEE_DEVICE_ID_MD5_LIST_KEY;
            yb0.a.j(strA, list, str, str);
            qb0.a.f("TSS_Log", "CacheManager#saveConsumedProvisioneeInfoListCache: " + this.mConsumedDeviceIdMD5s);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TSSRepository(n7.b accountContext) {
        super(accountContext);
        kotlin.jvm.internal.j.h(accountContext, "accountContext");
        Object objW1 = accountContext.i().w1(m7.c.class);
        kotlin.jvm.internal.j.g(objW1, "accountContext.cloudClie…(DeviceV2Api::class.java)");
        this.mDeviceApi = (m7.c) objW1;
        a aVar = new a();
        this.mCacheManager = aVar;
        this.mProvisioneeInfoMap = Collections.synchronizedMap(new LinkedHashMap());
        MutableLiveData<List<DeviceProvisioneeInfoResult>> mutableLiveData = new MutableLiveData<>();
        this.mAllProvisioneeInfoListLiveData = mutableLiveData;
        this.allProvisioneeInfoListLiveData = mutableLiveData;
        MutableLiveData<List<DeviceProvisioneeInfoResult>> mutableLiveData2 = new MutableLiveData<>();
        this.mNewProvisioneeInfoListLiveData = mutableLiveData2;
        this.newProvisioneeInfoListLiveData = mutableLiveData2;
        aVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean s(DeviceProvisioneeInfoResult provisioneeInfo) {
        return this.mCacheManager.b(g80.w.a(provisioneeInfo.getDeviceId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        Map<String, DeviceProvisioneeInfoResult> mProvisioneeInfoMap = this.mProvisioneeInfoMap;
        kotlin.jvm.internal.j.g(mProvisioneeInfoMap, "mProvisioneeInfoMap");
        if (!(!mProvisioneeInfoMap.isEmpty())) {
            this.mAllProvisioneeInfoListLiveData.postValue(Collections.emptyList());
            this.mNewProvisioneeInfoListLiveData.postValue(Collections.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, DeviceProvisioneeInfoResult> mProvisioneeInfoMap2 = this.mProvisioneeInfoMap;
        kotlin.jvm.internal.j.g(mProvisioneeInfoMap2, "mProvisioneeInfoMap");
        Iterator<Map.Entry<String, DeviceProvisioneeInfoResult>> it = mProvisioneeInfoMap2.entrySet().iterator();
        while (it.hasNext()) {
            DeviceProvisioneeInfoResult info = it.next().getValue();
            kotlin.jvm.internal.j.g(info, "info");
            if (!s(info)) {
                arrayList.add(info);
            }
        }
        this.mAllProvisioneeInfoListLiveData.postValue(CollectionsKt___CollectionsKt.o0(this.mProvisioneeInfoMap.values()));
        this.mNewProvisioneeInfoListLiveData.postValue(arrayList);
        qb0.a.d("TSS_Log", "postProvisioneeInfoList allProvisionees: " + g80.l.h(this.mProvisioneeInfoMap.values()));
        qb0.a.d("TSS_Log", "postProvisioneeInfoList newProvisionees: " + g80.l.h(arrayList));
    }

    public final void j(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.mCacheManager.a(deviceIdMD5);
    }

    public final void k() {
        this.mProvisioneeInfoMap.clear();
        u();
    }

    public final LiveData<List<DeviceProvisioneeInfoResult>> l() {
        return this.allProvisioneeInfoListLiveData;
    }

    public final LiveData<List<DeviceProvisioneeInfoResult>> m() {
        return this.newProvisioneeInfoListLiveData;
    }

    public final DeviceProvisioneeInfoResult n(String deviceId) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        return this.mProvisioneeInfoMap.get(deviceId);
    }

    public final List<DeviceProvisioneeInfoResult> o() {
        return CollectionsKt___CollectionsKt.o0(this.mProvisioneeInfoMap.values());
    }

    public final ze0.q<CloudResult<DeviceProvisioneeListResult>> p() {
        qb0.a.d("TSS_Log", "getProvisioneesForTSS Account Server Url: " + this.f88749b.g());
        ze0.q<CloudResult<DeviceProvisioneeListResult>> qVarR0 = this.mDeviceApi.d(this.f88749b.g()).R0(jf0.a.c());
        final yf0.l<CloudResult<DeviceProvisioneeListResult>, pf0.j> lVar = new yf0.l<CloudResult<DeviceProvisioneeListResult>, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.TSSRepository$getProvisioneesForTSS$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudResult<DeviceProvisioneeListResult> cloudResult) {
                invoke2(cloudResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudResult<DeviceProvisioneeListResult> cloudResult) {
                this.this$0.mProvisioneeInfoMap.clear();
                TSSRepository tSSRepository = this.this$0;
                DeviceProvisioneeListResult result = cloudResult.getResult();
                tSSRepository.w(result != null ? result.getProvisionees() : null);
                this.this$0.u();
            }
        };
        ze0.q<CloudResult<DeviceProvisioneeListResult>> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.b0
            @Override // df0.g
            public final void accept(Object obj) {
                TSSRepository.q(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.TSSRepository$getProvisioneesForTSS$3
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
                this.this$0.k();
            }
        };
        ze0.q<CloudResult<DeviceProvisioneeListResult>> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.c0
            @Override // df0.g
            public final void accept(Object obj) {
                TSSRepository.r(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getProvisioneesForTS…che()\n            }\n    }");
        return qVarE;
    }

    public final ze0.q<CloudResult<Void>> t(DeviceProvisioneeNotifyParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        qb0.a.d("TSS_Log", "notifyProvisioneeForTSS Account Server Url: " + this.f88749b.g());
        ze0.q<CloudResult<Void>> qVarR0 = this.mDeviceApi.c(this.f88749b.g(), params).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "mDeviceApi.notifyDeviceF…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final void v(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.mCacheManager.c(deviceIdMD5);
    }

    public final void w(List<? extends DeviceProvisioneeInfoResult> list) {
        List<? extends DeviceProvisioneeInfoResult> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (DeviceProvisioneeInfoResult deviceProvisioneeInfoResult : list) {
            Map<String, DeviceProvisioneeInfoResult> mProvisioneeInfoMap = this.mProvisioneeInfoMap;
            kotlin.jvm.internal.j.g(mProvisioneeInfoMap, "mProvisioneeInfoMap");
            mProvisioneeInfoMap.put(deviceProvisioneeInfoResult.getDeviceId(), deviceProvisioneeInfoResult);
        }
    }
}
