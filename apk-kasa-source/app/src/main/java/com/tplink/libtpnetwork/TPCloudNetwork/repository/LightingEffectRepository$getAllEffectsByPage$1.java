package com.tplink.libtpnetwork.TPCloudNetwork.repository;

import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LightingEffectRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "it", "Lze0/t;", "", "Lcom/google/gson/h;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/String;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class LightingEffectRepository$getAllEffectsByPage$1 extends Lambda implements yf0.l<String, ze0.t<? extends List<? extends com.google.gson.h>>> {
    final /* synthetic */ ThingListPageParams $params;
    final /* synthetic */ yf0.p<String, ThingListPageParams, ze0.q<PageListResult<com.google.gson.h>>> $request;
    final /* synthetic */ List<com.google.gson.h> $tempEffectList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LightingEffectRepository$getAllEffectsByPage$1(yf0.p<? super String, ? super ThingListPageParams, ? extends ze0.q<PageListResult<com.google.gson.h>>> pVar, ThingListPageParams thingListPageParams, List<com.google.gson.h> list) {
        super(1);
        this.$request = pVar;
        this.$params = thingListPageParams;
        this.$tempEffectList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    @Override // yf0.l
    public final ze0.t<? extends List<com.google.gson.h>> invoke(String it) {
        kotlin.jvm.internal.j.h(it, "it");
        ze0.q<PageListResult<com.google.gson.h>> qVarMo6invoke = this.$request.mo6invoke(it, this.$params);
        final List<com.google.gson.h> list = this.$tempEffectList;
        final ThingListPageParams thingListPageParams = this.$params;
        final yf0.l<PageListResult<com.google.gson.h>, List<? extends com.google.gson.h>> lVar = new yf0.l<PageListResult<com.google.gson.h>, List<? extends com.google.gson.h>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getAllEffectsByPage$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final List<com.google.gson.h> invoke(PageListResult<com.google.gson.h> pageResult) throws CloudException {
                kotlin.jvm.internal.j.h(pageResult, "pageResult");
                if (pageResult.getTotal() == 0) {
                    return kotlin.collections.r.i();
                }
                List<com.google.gson.h> data = pageResult.getData();
                if (!(data == null || data.isEmpty())) {
                    List<com.google.gson.h> list2 = list;
                    List<com.google.gson.h> data2 = pageResult.getData();
                    kotlin.jvm.internal.j.g(data2, "pageResult.data");
                    list2.addAll(data2);
                }
                if (list.size() >= pageResult.getTotal()) {
                    return list;
                }
                ThingListPageParams thingListPageParams2 = thingListPageParams;
                thingListPageParams2.setPage(thingListPageParams2.getPage() + 1);
                throw new CloudException(-2, "retry_get_data");
            }
        };
        ze0.q<R> qVarI0 = qVarMo6invoke.i0(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository$getAllEffectsByPage$1.c(lVar, obj);
            }
        });
        final AnonymousClass2 anonymousClass2 = new yf0.l<Throwable, Boolean>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getAllEffectsByPage$1.2
            /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
            @Override // yf0.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Boolean invoke(java.lang.Throwable r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "t"
                    kotlin.jvm.internal.j.h(r3, r0)
                    boolean r0 = r3 instanceof com.tplink.cloud.define.CloudException
                    if (r0 == 0) goto L20
                    com.tplink.cloud.define.CloudException r3 = (com.tplink.cloud.define.CloudException) r3
                    java.lang.String r0 = r3.getMsg()
                    java.lang.String r1 = "retry_get_data"
                    boolean r0 = kotlin.jvm.internal.j.c(r0, r1)
                    if (r0 == 0) goto L20
                    int r3 = r3.getErrCode()
                    r0 = -2
                    if (r3 != r0) goto L20
                    r3 = 1
                    goto L21
                L20:
                    r3 = 0
                L21:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getAllEffectsByPage$1.AnonymousClass2.invoke(java.lang.Throwable):java.lang.Boolean");
            }
        };
        return qVarI0.B0(new df0.n() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.z
            @Override // df0.n
            public final boolean test(Object obj) {
                return LightingEffectRepository$getAllEffectsByPage$1.d(anonymousClass2, obj);
            }
        });
    }
}
