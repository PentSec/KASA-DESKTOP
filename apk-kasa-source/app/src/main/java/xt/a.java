package xt;

import cl0.o;
import cl0.s;
import com.tplink.iot.privacypolicy.network.bean.params.PrivacyCodeParams;
import com.tplink.iot.privacypolicy.network.bean.params.UpdateAgreementParams;
import com.tplink.iot.privacypolicy.network.bean.result.AgreementStatusListResult;
import ze0.q;

/* JADX INFO: compiled from: PrivacyPolicyApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    @o("{url}/v1/user-privacy/management/updateAgreementStatus")
    ze0.a a(@s(encoded = true, value = "url") String str, @cl0.a UpdateAgreementParams updateAgreementParams);

    @o("{url}/v1/user-privacy/management/getAgreementStatus")
    q<AgreementStatusListResult> b(@s(encoded = true, value = "url") String str, @cl0.a PrivacyCodeParams privacyCodeParams);
}
