package com.tplink.iot.privacypolicy.repository;

import com.tplink.iot.privacypolicy.network.bean.common.AgreementStatus;
import com.tplink.iot.privacypolicy.network.bean.params.PrivacyCodeParams;
import com.tplink.iot.privacypolicy.network.bean.params.UpdateAgreementParams;
import com.tplink.iot.privacypolicy.network.bean.result.AgreementStatusListResult;
import com.tplink.libiotcloud.repository.AppUrlRepository;
import com.tplink.libtpnetwork.enumerate.PrivacyType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.e;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TapoCarePrivacyPolicyRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0007\u001a\u00020\u0006J\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rJ\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R0\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0017j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "Lcom/tplink/libiotcloud/repository/AppUrlRepository;", "Lcom/tplink/iot/privacypolicy/network/bean/result/AgreementStatusListResult;", "result", "", "q", "Lcom/tplink/libtpnetwork/enumerate/PrivacyType;", "privacyType", "", "p", "(Lcom/tplink/libtpnetwork/enumerate/PrivacyType;)Ljava/lang/Integer;", "Lze0/q;", "l", "", "privacyTypes", "m", "agree", "Lze0/a;", "r", "Lxt/a;", "n", "Lxt/a;", "mPrivacyPolicyApi", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "o", "Ljava/util/HashMap;", "mAgreementStatusMap", "Lzp/a;", "accountContext", "<init>", "(Lzp/a;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoCarePrivacyPolicyRepository extends AppUrlRepository {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final xt.a mPrivacyPolicyApi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final HashMap<PrivacyType, Integer> mAgreementStatusMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoCarePrivacyPolicyRepository(zp.a accountContext) {
        super(accountContext);
        j.h(accountContext, "accountContext");
        this.mAgreementStatusMap = new HashMap<>();
        Object objW1 = accountContext.p().w1(xt.a.class);
        j.g(objW1, "accountContext.ioTCloudC…acyPolicyApi::class.java)");
        this.mPrivacyPolicyApi = (xt.a) objW1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t n(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(AgreementStatusListResult result) {
        List<AgreementStatus> statusList = result.getStatusList();
        if (statusList == null) {
            return true;
        }
        for (AgreementStatus agreementStatus : statusList) {
            PrivacyType privacyTypeA = PrivacyType.INSTANCE.a(agreementStatus.getPrivacyCode());
            if (privacyTypeA != null) {
                this.mAgreementStatusMap.put(privacyTypeA, Integer.valueOf(agreementStatus.getStatus()));
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e s(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (e) tmp0.invoke(obj);
    }

    public final q<Boolean> l(PrivacyType privacyType) {
        j.h(privacyType, "privacyType");
        return m(kotlin.collections.q.d(privacyType));
    }

    public final q<Boolean> m(List<? extends PrivacyType> privacyTypes) {
        j.h(privacyTypes, "privacyTypes");
        final PrivacyCodeParams privacyCodeParams = new PrivacyCodeParams();
        int[] iArr = new int[privacyTypes.size()];
        Iterator<? extends PrivacyType> it = privacyTypes.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().getPrivacyCode();
            i11++;
        }
        privacyCodeParams.setPrivacyCodes(iArr);
        q<String> qVarR0 = f().R0(jf0.a.c());
        final l<String, t<? extends AgreementStatusListResult>> lVar = new l<String, t<? extends AgreementStatusListResult>>() { // from class: com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository$getAgreementStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends AgreementStatusListResult> invoke(String it2) {
                j.h(it2, "it");
                return this.this$0.mPrivacyPolicyApi.b(it2, privacyCodeParams);
            }
        };
        q<R> qVarP = qVarR0.P(new df0.l() { // from class: com.tplink.iot.privacypolicy.repository.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return TapoCarePrivacyPolicyRepository.n(lVar, obj);
            }
        });
        final l<AgreementStatusListResult, Boolean> lVar2 = new l<AgreementStatusListResult, Boolean>() { // from class: com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository$getAgreementStatus$2
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(AgreementStatusListResult result) {
                j.h(result, "result");
                return Boolean.valueOf(this.this$0.q(result));
            }
        };
        q<Boolean> qVarO0 = qVarP.i0(new df0.l() { // from class: com.tplink.iot.privacypolicy.repository.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return TapoCarePrivacyPolicyRepository.o(lVar2, obj);
            }
        }).o0(bf0.a.a());
        j.g(qVarO0, "fun getAgreementStatus(p…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final Integer p(PrivacyType privacyType) {
        j.h(privacyType, "privacyType");
        return this.mAgreementStatusMap.get(privacyType);
    }

    public final ze0.a r(PrivacyType privacyType, boolean agree) {
        j.h(privacyType, "privacyType");
        final UpdateAgreementParams updateAgreementParams = new UpdateAgreementParams();
        updateAgreementParams.setPrivacyCode(privacyType.getPrivacyCode());
        updateAgreementParams.setAgree(Boolean.valueOf(agree));
        q<String> qVarR0 = f().R0(jf0.a.c());
        final l<String, e> lVar = new l<String, e>() { // from class: com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository$updateAgreementStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final e invoke(String it) {
                j.h(it, "it");
                return this.this$0.mPrivacyPolicyApi.a(it, updateAgreementParams);
            }
        };
        ze0.a aVarU = qVarR0.T(new df0.l() { // from class: com.tplink.iot.privacypolicy.repository.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return TapoCarePrivacyPolicyRepository.s(lVar, obj);
            }
        }).u(bf0.a.a());
        j.g(aVarU, "fun updateAgreementStatu…ulers.mainThread())\n    }");
        return aVarU;
    }
}
