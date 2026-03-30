package m7;

import cl0.o;
import cl0.s;
import com.tplink.cloud.bean.account.params.AccountStatusAndUrlParams;
import com.tplink.cloud.bean.account.params.CheckMFACodeParams;
import com.tplink.cloud.bean.account.params.CheckPasswordParams;
import com.tplink.cloud.bean.account.params.CloudUserEmailParams;
import com.tplink.cloud.bean.account.params.CloudUserParams;
import com.tplink.cloud.bean.account.params.LoginV2Params;
import com.tplink.cloud.bean.account.params.ModifyCloudPasswordParams;
import com.tplink.cloud.bean.account.params.RegisterV2Params;
import com.tplink.cloud.bean.account.params.TopicSubscriptionParams;
import com.tplink.cloud.bean.account.params.UpdateAccountInfoParams;
import com.tplink.cloud.bean.account.params.UpdateTopicSubscriptionParams;
import com.tplink.cloud.bean.account.result.AccountStatusAndUrlResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.account.result.RegisterV2Result;
import com.tplink.cloud.bean.account.result.TopicSubscriptionResult;
import com.tplink.cloud.bean.common.CloudResult;
import ze0.q;

/* JADX INFO: compiled from: AccountV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/modifyCloudPassword")
    q<CloudResult<Void>> a(@s(encoded = true, value = "url") String str, @cl0.a ModifyCloudPasswordParams modifyCloudPasswordParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getTopicSubscription")
    q<CloudResult<TopicSubscriptionResult>> b(@s(encoded = true, value = "url") String str, @cl0.a TopicSubscriptionParams topicSubscriptionParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/updateTopicSubscription")
    q<CloudResult<Void>> c(@s(encoded = true, value = "url") String str, @cl0.a UpdateTopicSubscriptionParams updateTopicSubscriptionParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/getAccountInfo")
    q<CloudResult<CloudUserResult>> d(@s(encoded = true, value = "url") String str, @cl0.a CloudUserParams cloudUserParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/login")
    q<CloudResult<Void>> e(@s(encoded = true, value = "url") String str, @cl0.a CloudUserParams cloudUserParams);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("{url}/api/v2/account/resendRegEmail")
    q<CloudResult<Void>> f(@s(encoded = true, value = "url") String str, @cl0.a CloudUserEmailParams cloudUserEmailParams);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("/api/v2/account/getAccountStatusAndUrl")
    q<CloudResult<AccountStatusAndUrlResult>> g(@cl0.a AccountStatusAndUrlParams accountStatusAndUrlParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/logout")
    q<CloudResult<Void>> h(@s(encoded = true, value = "url") String str, @cl0.a CloudUserParams cloudUserParams);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("{url}/api/v2/account/login")
    q<CloudResult<LoginV2Result>> i(@s(encoded = true, value = "url") String str, @cl0.a LoginV2Params loginV2Params);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/checkMFACodeAndLogin")
    q<CloudResult<LoginV2Result>> j(@s(encoded = true, value = "url") String str, @cl0.a CheckMFACodeParams checkMFACodeParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/account/updateAccountInfo")
    q<CloudResult<Void>> k(@s(encoded = true, value = "url") String str, @cl0.a UpdateAccountInfoParams updateAccountInfoParams);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("{url}/api/v2/account/getResetPasswordEmail")
    q<CloudResult<Void>> l(@s(encoded = true, value = "url") String str, @cl0.a CloudUserEmailParams cloudUserEmailParams);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("{url}/api/v2/account/register")
    q<CloudResult<RegisterV2Result>> m(@s(encoded = true, value = "url") String str, @cl0.a RegisterV2Params registerV2Params);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("{url}/api/v2/account/checkPassword")
    q<CloudResult<CheckPasswordV2Result>> n(@s(encoded = true, value = "url") String str, @cl0.a CheckPasswordParams checkPasswordParams);
}
