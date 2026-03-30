package com.tplink.libtpnetwork.TPCloudNetwork.repository;

import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LightingEffectRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "url", "Lcom/tplink/libiotcloud/bean/ThingListPageParams;", "pageParams", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/common/PageListResult;", "Lcom/google/gson/h;", "invoke", "(Ljava/lang/String;Lcom/tplink/libiotcloud/bean/ThingListPageParams;)Lze0/q;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class LightingEffectRepository$getAllPredefinedEffectsByPage$1 extends Lambda implements yf0.p<String, ThingListPageParams, ze0.q<PageListResult<com.google.gson.h>>> {
    final /* synthetic */ LightingEffectRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightingEffectRepository$getAllPredefinedEffectsByPage$1(LightingEffectRepository lightingEffectRepository) {
        super(2);
        this.this$0 = lightingEffectRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final ze0.q<PageListResult<com.google.gson.h>> mo6invoke(final String url, ThingListPageParams pageParams) {
        kotlin.jvm.internal.j.h(url, "url");
        kotlin.jvm.internal.j.h(pageParams, "pageParams");
        ze0.q qVarH0 = ze0.q.h0(pageParams);
        final LightingEffectRepository lightingEffectRepository = this.this$0;
        final yf0.l<ThingListPageParams, ze0.t<? extends PageListResult<com.google.gson.h>>> lVar = new yf0.l<ThingListPageParams, ze0.t<? extends PageListResult<com.google.gson.h>>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getAllPredefinedEffectsByPage$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends PageListResult<com.google.gson.h>> invoke(ThingListPageParams it) {
                kotlin.jvm.internal.j.h(it, "it");
                return lightingEffectRepository.G0(url, it.getPage(), it.getPageSize(), null, LightingEffectRepository.f70672t);
            }
        };
        ze0.q<PageListResult<com.google.gson.h>> qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository$getAllPredefinedEffectsByPage$1.b(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun getAllPredef…        }\n        }\n    }");
        return qVarP;
    }
}
