package m7;

import cl0.o;
import cl0.s;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.params.ChangeMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.CheckOldMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.GetNewMfaEmailCodeParams;
import com.tplink.cloud.bean.mfa.params.MfaDisableParams;
import com.tplink.cloud.bean.mfa.params.MfaEnableParams;
import com.tplink.cloud.bean.mfa.params.TerminalInfoListByPageParams;
import com.tplink.cloud.bean.mfa.params.TerminalParams;
import com.tplink.cloud.bean.mfa.params.TrustCandidateListParams;
import com.tplink.cloud.bean.mfa.params.TrustedTerminalRemoveParams;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfoResult;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfoListByPageResult;
import ze0.q;

/* JADX INFO: compiled from: MultiFactorAuthApi.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f {
    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getEmailVC4EnableMFA")
    q<CloudResult<Void>> a(@s(encoded = true, value = "url") String str, @cl0.a TerminalParams terminalParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getMFAFeatureStatus")
    q<CloudResult<MfaResult>> b(@s(encoded = true, value = "url") String str);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getCandidateTerminalInfoList")
    q<CloudResult<CandidateTerminalInfoResult>> c(@s(encoded = true, value = "url") String str, @cl0.a TerminalParams terminalParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/trustCandidateTerminalList")
    q<CloudResult<Void>> d(@s(encoded = true, value = "url") String str, @cl0.a TrustCandidateListParams trustCandidateListParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getEmailVC4TerminalMFA")
    q<CloudResult<Void>> e(@s(encoded = true, value = "url") String str, @cl0.a TerminalParams terminalParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/removeTrustedTerminalList")
    q<CloudResult<Void>> f(@s(encoded = true, value = "url") String str, @cl0.a TrustedTerminalRemoveParams trustedTerminalRemoveParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/checkOldMFAEmailVC")
    q<CloudResult<CheckOldMFAEmailResult>> g(@s(encoded = true, value = "url") String str, @cl0.a CheckOldMfaEmailParams checkOldMfaEmailParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/secureDisableMFA")
    q<CloudResult<Void>> h(@s(encoded = true, value = "url") String str, @cl0.a MfaDisableParams mfaDisableParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getNewMFAEmailVC")
    q<CloudResult<Void>> i(@s(encoded = true, value = "url") String str, @cl0.a GetNewMfaEmailCodeParams getNewMfaEmailCodeParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/changeMFAEmail")
    q<CloudResult<Void>> j(@s(encoded = true, value = "url") String str, @cl0.a ChangeMfaEmailParams changeMfaEmailParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getPushVC4TerminalMFA")
    q<CloudResult<Void>> k(@s(encoded = true, value = "url") String str, @cl0.a TerminalParams terminalParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getOldMFAEmailVC")
    q<CloudResult<Void>> l(@s(encoded = true, value = "url") String str, @cl0.a TerminalParams terminalParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getEmailVC4DisableMFA")
    q<CloudResult<Void>> m(@s(encoded = true, value = "url") String str, @cl0.a TerminalParams terminalParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getTerminalInfoListByPage")
    q<CloudResult<TerminalInfoListByPageResult>> n(@s(encoded = true, value = "url") String str, @cl0.a TerminalInfoListByPageParams terminalInfoListByPageParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/enableMFA")
    q<CloudResult<Void>> o(@s(encoded = true, value = "url") String str, @cl0.a MfaEnableParams mfaEnableParams);
}
