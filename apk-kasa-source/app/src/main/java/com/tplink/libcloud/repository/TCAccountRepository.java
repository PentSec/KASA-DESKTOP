package com.tplink.libcloud.repository;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.account.params.AccountStatusAndUrlParams;
import com.tplink.cloud.bean.account.params.CheckMFACodeParams;
import com.tplink.cloud.bean.account.params.CheckPasswordParams;
import com.tplink.cloud.bean.account.params.CloudUserEmailParams;
import com.tplink.cloud.bean.account.params.CloudUserParams;
import com.tplink.cloud.bean.account.params.LoginV2Params;
import com.tplink.cloud.bean.account.params.ModifyCloudPasswordParams;
import com.tplink.cloud.bean.account.params.RegisterV2Params;
import com.tplink.cloud.bean.account.params.TerminalBindParam;
import com.tplink.cloud.bean.account.params.TopicSubscriptionParams;
import com.tplink.cloud.bean.account.params.UpdateAccountInfoParams;
import com.tplink.cloud.bean.account.params.UpdateTopicSubscriptionParams;
import com.tplink.cloud.bean.account.result.AccountStatusAndUrlResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.account.result.TopicSubscriptionResult;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.TerminalInfoQueryType;
import com.tplink.cloud.bean.mfa.params.ChangeMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.CheckOldMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.GetNewMfaEmailCodeParams;
import com.tplink.cloud.bean.mfa.params.MfaDisableParams;
import com.tplink.cloud.bean.mfa.params.MfaEnableParams;
import com.tplink.cloud.bean.mfa.params.TerminalInfoListByPageParams;
import com.tplink.cloud.bean.mfa.params.TerminalParams;
import com.tplink.cloud.bean.mfa.params.TrustCandidateListParams;
import com.tplink.cloud.bean.mfa.params.TrustedTerminalRemoveParams;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfoResult;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.cloud.bean.mfa.result.TerminalInfoListByPageResult;
import com.tplink.cloud.bean.webservice.VersionConfigBean;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.params.MultiVersionConfigParams;
import com.tplink.cloud.bean.webservice.params.WebServiceInfoParams;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlResult;
import com.tplink.cloud.bean.webservice.result.MultiVersionConfigResult;
import com.tplink.cloud.bean.webservice.result.WebServiceInfoResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.libcloud.bean.CloudConfigMFA;
import com.tplink.libcloud.exception.CloudAccountV2Exception;
import com.tplink.libcloud.utils.SingleLiveEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class TCAccountRepository extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m7.a f65380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m7.k f65381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m7.f f65382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r10.d f65383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<TCAccountBean> f65384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SingleLiveEvent<TCAccountBean> f65385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SingleLiveEvent<TCAccountBean> f65386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MutableLiveData<r10.b<Boolean>> f65387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<TerminalInfo> f65388m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<TerminalInfo> f65389n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MutableLiveData<List<TerminalInfo>> f65390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableLiveData<List<TerminalInfo>> f65391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MutableLiveData<r10.b<Boolean>> f65392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final MutableLiveData<String> f65393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final MutableLiveData<Integer> f65394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f65395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f65396u;

    class a implements df0.l<Boolean, ze0.e> {

        /* JADX INFO: renamed from: com.tplink.libcloud.repository.TCAccountRepository$a$a, reason: collision with other inner class name */
        class C0404a implements df0.a {
            C0404a() {
            }

            @Override // df0.a
            public void run() throws Exception {
                TCAccountRepository.this.T0();
            }
        }

        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(Boolean bool) throws Exception {
            if (!bool.booleanValue()) {
                return ze0.a.q(new C0404a());
            }
            TCAccountRepository tCAccountRepository = TCAccountRepository.this;
            return tCAccountRepository.S0(tCAccountRepository.d0().getCloudUserName());
        }
    }

    class a0 implements df0.l<CloudResult<LoginV2Result>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65408b;

        a0(String str, String str2) {
            this.f65407a = str;
            this.f65408b = str2;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<LoginV2Result> cloudResult) throws Exception {
            qb0.a.f("login", xc0.b.i(cloudResult));
            if (cloudResult.getErrorCode() != 0) {
                throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
            }
            LoginV2Result result = cloudResult.getResult();
            int iD = r10.a.d(result.getErrorCode());
            if (iD == 0) {
                TCAccountRepository.this.p1(this.f65407a, this.f65408b, result);
                TCAccountRepository.this.Z();
                return Boolean.TRUE;
            }
            if (iD != -20212) {
                throw new CloudAccountV2Exception(result);
            }
            String appServerUrl = result.getAppServerUrl();
            TCAccountRepository.this.f65383h.h1(this.f65407a, appServerUrl);
            ((s7.a) TCAccountRepository.this).f88749b.m(appServerUrl);
            TCAccountRepository.this.f0().C(appServerUrl);
            throw new CloudAccountV2Exception(result);
        }
    }

    class b implements df0.l<CloudResult<AccountStatusAndUrlResult>, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65410a;

        b(String str) {
            this.f65410a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer apply(CloudResult<AccountStatusAndUrlResult> cloudResult) throws Exception {
            TCAccountRepository.this.r1(this.f65410a, cloudResult.getResult().getStatus());
            if (!TextUtils.isEmpty(cloudResult.getResult().getAppServerUrl())) {
                TCAccountRepository.this.d1(this.f65410a, cloudResult.getResult().getAppServerUrl());
            }
            return Integer.valueOf(cloudResult.getResult().getStatus());
        }
    }

    class b0 implements df0.l<List<CandidateTerminalInfo>, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f65415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f65416e;

        class a implements df0.l<CloudResult<Void>, ze0.e> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.e apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
                ArrayList arrayList = new ArrayList();
                for (CandidateTerminalInfo candidateTerminalInfo : b0.this.f65416e) {
                    TerminalInfo terminalInfo = new TerminalInfo();
                    terminalInfo.setTerminalUUID(candidateTerminalInfo.getTerminalUUID());
                    terminalInfo.setTerminalName(candidateTerminalInfo.getTerminalName());
                    terminalInfo.setTerminalMeta(candidateTerminalInfo.getTerminalMeta());
                    terminalInfo.setAppType(b0.this.f65414c);
                    terminalInfo.setLastLoginTimestamp(candidateTerminalInfo.getLastLoginTimestamp());
                    terminalInfo.setTerminalBound(true);
                    arrayList.add(terminalInfo);
                }
                TCAccountRepository.this.f65388m.addAll(arrayList);
                TCAccountRepository.this.f65390o.postValue(TCAccountRepository.this.f65388m);
                return ze0.a.e();
            }
        }

        b0(String str, String str2, String str3, String str4, List list) {
            this.f65412a = str;
            this.f65413b = str2;
            this.f65414c = str3;
            this.f65415d = str4;
            this.f65416e = list;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull List<CandidateTerminalInfo> list) throws Exception {
            if (list.size() == 0) {
                return ze0.a.e();
            }
            TrustCandidateListParams trustCandidateListParams = new TrustCandidateListParams();
            trustCandidateListParams.setCloudUserName(this.f65412a);
            trustCandidateListParams.setCloudPassword(this.f65413b);
            trustCandidateListParams.setAppType(this.f65414c);
            trustCandidateListParams.setTerminalUUID(this.f65415d);
            ArrayList arrayList = new ArrayList();
            for (CandidateTerminalInfo candidateTerminalInfo : this.f65416e) {
                if (!candidateTerminalInfo.getTerminalUUID().equals(this.f65415d)) {
                    arrayList.add(candidateTerminalInfo.getTerminalUUID());
                }
            }
            trustCandidateListParams.setTrustedTerminalList(arrayList);
            return TCAccountRepository.this.f65382g.d(((s7.a) TCAccountRepository.this).f88749b.h(), trustCandidateListParams).T(new a());
        }
    }

    class c implements df0.l<CloudResult<AccountStatusAndUrlResult>, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65419a;

        c(String str) {
            this.f65419a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer apply(CloudResult<AccountStatusAndUrlResult> cloudResult) throws Exception {
            if (!TextUtils.isEmpty(cloudResult.getResult().getAppServerUrl())) {
                TCAccountRepository.this.d1(this.f65419a, cloudResult.getResult().getAppServerUrl());
            }
            return Integer.valueOf(cloudResult.getResult().getStatus());
        }
    }

    class c0 implements df0.l<CloudResult<Void>, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65421a;

        c0(String str) {
            this.f65421a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
            Iterator it = TCAccountRepository.this.f65388m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TerminalInfo terminalInfo = (TerminalInfo) it.next();
                if (terminalInfo.getTerminalUUID().equals(this.f65421a)) {
                    TCAccountRepository.this.f65388m.remove(terminalInfo);
                    TCAccountRepository.this.f65390o.postValue(TCAccountRepository.this.f65388m);
                    break;
                }
            }
            return ze0.a.e();
        }
    }

    class d implements df0.l<CloudResult<Void>, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65423a;

        d(String str) {
            this.f65423a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            TCAccountRepository.this.q1(this.f65423a);
            return ze0.a.e();
        }
    }

    class d0 implements df0.l<CloudResult<Void>, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65425a;

        d0(String str) {
            this.f65425a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
            Iterator it = TCAccountRepository.this.f65388m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TerminalInfo terminalInfo = (TerminalInfo) it.next();
                if (terminalInfo.getTerminalUUID().equals(this.f65425a)) {
                    TCAccountRepository.this.f65388m.remove(terminalInfo);
                    TCAccountRepository.this.f65390o.postValue(TCAccountRepository.this.f65388m);
                    break;
                }
            }
            Iterator it2 = TCAccountRepository.this.f65389n.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                TerminalInfo terminalInfo2 = (TerminalInfo) it2.next();
                if (terminalInfo2.getTerminalUUID().equals(this.f65425a)) {
                    terminalInfo2.setTerminalBound(false);
                    TCAccountRepository.this.f65391p.postValue(TCAccountRepository.this.f65389n);
                    break;
                }
            }
            return ze0.a.e();
        }
    }

    class e implements df0.l<CloudResult<Void>, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65427a;

        e(String str) {
            this.f65427a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            TCAccountRepository.this.n1(this.f65427a);
            return ze0.a.e();
        }
    }

    class e0 implements df0.l<CloudResult<MultiVersionConfigResult>, ze0.e> {
        e0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<MultiVersionConfigResult> cloudResult) throws Exception {
            VersionConfigBean versionConfigBean = cloudResult.getResult().getConfigs().get(0);
            qb0.a.d("2FAAA", "getMultiVersionConfigComplete httpsUrl = " + versionConfigBean.getHttpsUrl() + "\nhttpUrl = " + versionConfigBean.getUrl());
            String httpsUrl = !TextUtils.isEmpty(versionConfigBean.getHttpsUrl()) ? versionConfigBean.getHttpsUrl() : versionConfigBean.getUrl();
            if (TextUtils.isEmpty(httpsUrl)) {
                TCAccountRepository.this.f65392q.postValue(new r10.b(Boolean.valueOf(TCAccountRepository.this.f65383h.A(TCAccountRepository.this.d0().getCloudUserName()))));
            } else {
                String strA = r10.c.a(httpsUrl);
                qb0.a.d("2FAAA", "downloadString = " + strA);
                if (TextUtils.isEmpty(strA)) {
                    TCAccountRepository.this.f65392q.postValue(new r10.b(Boolean.FALSE));
                } else {
                    TCAccountRepository.this.f65383h.d1(TCAccountRepository.this.d0().getCloudUserName(), strA);
                    CloudConfigMFA cloudConfigMFA = (CloudConfigMFA) xc0.b.b(strA, CloudConfigMFA.class);
                    TCAccountRepository.this.f65383h.f1(TCAccountRepository.this.d0().getCloudUserName(), versionConfigBean.getVersion());
                    TCAccountRepository.this.f65383h.l1(TCAccountRepository.this.d0().getCloudUserName(), versionConfigBean.getName());
                    TCAccountRepository.this.f65383h.e1(TCAccountRepository.this.d0().getCloudUserName(), !cloudConfigMFA.getSummary().getRollback().booleanValue());
                    TCAccountRepository.this.f65392q.postValue(new r10.b(Boolean.valueOf(!cloudConfigMFA.getSummary().getRollback().booleanValue())));
                }
            }
            return ze0.a.e();
        }
    }

    class f implements df0.l<CloudResult<Void>, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65430a;

        f(String str) {
            this.f65430a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            TCAccountRepository.this.j1(this.f65430a);
            return ze0.a.e();
        }
    }

    class f0 implements df0.l<CloudResult<MultiVersionConfigResult>, Boolean> {
        f0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(@NonNull CloudResult<MultiVersionConfigResult> cloudResult) throws Exception {
            VersionConfigBean versionConfigBean = cloudResult.getResult().getConfigs().get(0);
            qb0.a.d("2FA", "getMultiVersionConfig httpsUrl = " + versionConfigBean.getHttpsUrl() + "\nhttpUrl = " + versionConfigBean.getUrl());
            String httpsUrl = !TextUtils.isEmpty(versionConfigBean.getHttpsUrl()) ? versionConfigBean.getHttpsUrl() : versionConfigBean.getUrl();
            if (TextUtils.isEmpty(httpsUrl)) {
                return Boolean.valueOf(TCAccountRepository.this.f65383h.A(TCAccountRepository.this.d0().getCloudUserName()));
            }
            String strA = r10.c.a(httpsUrl);
            qb0.a.d("2FA", "downloadString = " + strA);
            if (TextUtils.isEmpty(strA)) {
                return Boolean.FALSE;
            }
            TCAccountRepository.this.f65383h.d1(TCAccountRepository.this.d0().getCloudUserName(), strA);
            CloudConfigMFA cloudConfigMFA = (CloudConfigMFA) xc0.b.b(strA, CloudConfigMFA.class);
            TCAccountRepository.this.f65383h.f1(TCAccountRepository.this.d0().getCloudUserName(), versionConfigBean.getVersion());
            TCAccountRepository.this.f65383h.l1(TCAccountRepository.this.d0().getCloudUserName(), versionConfigBean.getName());
            TCAccountRepository.this.f65383h.e1(TCAccountRepository.this.d0().getCloudUserName(), !cloudConfigMFA.getSummary().getRollback().booleanValue());
            return Boolean.valueOf(!cloudConfigMFA.getSummary().getRollback().booleanValue());
        }
    }

    class g implements df0.l<CloudResult<CloudUserResult>, CloudUserResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65433a;

        g(String str) {
            this.f65433a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudUserResult apply(CloudResult<CloudUserResult> cloudResult) throws Exception {
            TCAccountRepository.this.o1(this.f65433a, cloudResult.getResult());
            return cloudResult.getResult();
        }
    }

    class g0 implements df0.l<CloudResult<Void>, ze0.e> {
        g0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
            return ze0.a.e();
        }
    }

    class h implements df0.l<CloudResult<CheckPasswordV2Result>, CheckPasswordV2Result> {
        h() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckPasswordV2Result apply(CloudResult<CheckPasswordV2Result> cloudResult) throws Exception {
            qb0.a.f("login_checkPwd", xc0.b.i(cloudResult));
            return cloudResult.getResult();
        }
    }

    class h0 implements df0.l<CloudResult<CheckOldMFAEmailResult>, CheckOldMFAEmailResult> {
        h0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckOldMFAEmailResult apply(@NonNull CloudResult<CheckOldMFAEmailResult> cloudResult) throws Exception {
            return cloudResult.getResult();
        }
    }

    class i implements df0.l<CloudResult<TopicSubscriptionResult>, TopicSubscriptionResult> {
        i() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicSubscriptionResult apply(CloudResult<TopicSubscriptionResult> cloudResult) throws Exception {
            return cloudResult.getResult();
        }
    }

    class i0 implements df0.l<CloudResult<Void>, Boolean> {
        i0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<Void> cloudResult) throws Exception {
            TCAccountRepository.this.m1(EnumAccountStatus.ACCOUNT_STATUS_NORMAL);
            return Boolean.TRUE;
        }
    }

    class j implements df0.l<CloudResult<Void>, ze0.e> {
        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            return ze0.a.e();
        }
    }

    class j0 implements df0.l<CloudResult<Void>, ze0.e> {
        j0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
            return ze0.a.e();
        }
    }

    class k implements df0.l<CloudResult<AccountAvatarResult>, AccountAvatarResult> {
        k() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccountAvatarResult apply(CloudResult<AccountAvatarResult> cloudResult) throws Exception {
            TCAccountRepository.this.l1(cloudResult.getResult());
            return cloudResult.getResult();
        }
    }

    class k0 implements df0.l<CloudResult<Void>, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65443a;

        k0(String str) {
            this.f65443a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
            TCAccountRepository.this.f65393r.postValue(this.f65443a);
            return ze0.a.e();
        }
    }

    class l implements df0.l<CloudResult<WebServiceInfoResult>, ze0.t<CloudResult<AccountAvatarResult>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f65446b;

        l(String str, byte[] bArr) {
            this.f65445a = str;
            this.f65446b = bArr;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<CloudResult<AccountAvatarResult>> apply(CloudResult<WebServiceInfoResult> cloudResult) throws Exception {
            String str = cloudResult.getResult().getServiceUrls().get("account.avatar");
            if (str == null) {
                return ze0.q.L(new CloudException(-1, null));
            }
            return TCAccountRepository.this.f65381f.a(str + "/res/uploadAccountAvatar", MultipartBody.Part.createFormData("attachment", "avatar.png", RequestBody.create(MediaType.get(this.f65445a), this.f65446b)));
        }
    }

    class l0 implements df0.l<Throwable, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TCAccountBean f65448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f65451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f65452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f65453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f65454g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f65455i;

        l0(TCAccountBean tCAccountBean, String str, String str2, String str3, String str4, String str5, String str6, boolean z11) {
            this.f65448a = tCAccountBean;
            this.f65449b = str;
            this.f65450c = str2;
            this.f65451d = str3;
            this.f65452e = str4;
            this.f65453f = str5;
            this.f65454g = str6;
            this.f65455i = z11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        
            if (r0 != (-20651)) goto L17;
         */
        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public ze0.t<java.lang.Boolean> apply(java.lang.Throwable r12) throws java.lang.Exception {
            /*
                r11 = this;
                boolean r0 = r12 instanceof com.tplink.cloud.define.CloudException
                java.lang.String r1 = "login"
                if (r0 == 0) goto L56
                r0 = r12
                com.tplink.cloud.define.CloudException r0 = (com.tplink.cloud.define.CloudException) r0
                int r0 = r0.getErrCode()
                r2 = -20675(0xffffffffffffaf3d, float:NaN)
                if (r0 == r2) goto L3a
                r2 = -20212(0xffffffffffffb10c, float:NaN)
                if (r0 == r2) goto L1e
                r2 = -20652(0xffffffffffffaf54, float:NaN)
                if (r0 == r2) goto L3a
                r2 = -20651(0xffffffffffffaf55, float:NaN)
                if (r0 == r2) goto L3a
                goto L56
            L1e:
                java.lang.String r12 = "refreshUrlAndloginByAccount"
                qb0.a.d(r1, r12)
                com.tplink.libcloud.repository.TCAccountRepository r2 = com.tplink.libcloud.repository.TCAccountRepository.this
                com.tplink.cloud.context.TCAccountBean r3 = r11.f65448a
                java.lang.String r4 = r11.f65449b
                java.lang.String r5 = r11.f65450c
                java.lang.String r6 = r11.f65451d
                java.lang.String r7 = r11.f65452e
                java.lang.String r8 = r11.f65453f
                java.lang.String r9 = r11.f65454g
                boolean r10 = r11.f65455i
                ze0.q r12 = r2.Y(r3, r4, r5, r6, r7, r8, r9, r10)
                return r12
            L3a:
                java.lang.String r12 = "loginByAccount"
                qb0.a.d(r1, r12)
                com.tplink.libcloud.repository.TCAccountRepository r2 = com.tplink.libcloud.repository.TCAccountRepository.this
                com.tplink.cloud.context.TCAccountBean r3 = r11.f65448a
                java.lang.String r4 = r11.f65449b
                java.lang.String r5 = r11.f65450c
                java.lang.String r6 = r11.f65451d
                java.lang.String r7 = r11.f65452e
                java.lang.String r8 = r11.f65453f
                java.lang.String r9 = r11.f65454g
                boolean r10 = r11.f65455i
                ze0.q r12 = r2.N0(r3, r4, r5, r6, r7, r8, r9, r10)
                return r12
            L56:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "login error111="
                r0.append(r2)
                java.lang.String r2 = r12.getMessage()
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                qb0.a.d(r1, r0)
                ze0.q r12 = ze0.q.L(r12)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libcloud.repository.TCAccountRepository.l0.apply(java.lang.Throwable):ze0.t");
        }
    }

    class m implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TCAccountBean f65457a;

        m(TCAccountBean tCAccountBean) {
            this.f65457a = tCAccountBean;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            TCAccountRepository.this.W(this.f65457a.getCloudUserName()).R0(jf0.a.c()).L0();
        }
    }

    class m0 implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TCAccountBean f65459a;

        m0(TCAccountBean tCAccountBean) {
            this.f65459a = tCAccountBean;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                qb0.a.d("login", "tokenEmpty");
                return ze0.q.L(new CloudException(-20651, ""));
            }
            if (TCAccountRepository.this.G0() && TCAccountRepository.this.H0(this.f65459a)) {
                qb0.a.d("login", "isDefaultAppServerUrlOrNull");
                return ze0.q.L(new CloudException(-20212, ""));
            }
            qb0.a.d("login", "loginByToken");
            return TCAccountRepository.this.Q0(this.f65459a);
        }
    }

    class n implements df0.l<CloudResult<LoginV2Result>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65462b;

        n(String str, String str2) {
            this.f65461a = str;
            this.f65462b = str2;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(@NonNull CloudResult<LoginV2Result> cloudResult) throws Exception {
            qb0.a.f("login", xc0.b.i(cloudResult));
            if (cloudResult.getErrorCode() != 0) {
                throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
            }
            LoginV2Result result = cloudResult.getResult();
            if (r10.a.d(result.getErrorCode()) != 0) {
                throw new CloudAccountV2Exception(result);
            }
            TCAccountRepository.this.p1(this.f65461a, this.f65462b, result);
            return Boolean.TRUE;
        }
    }

    class n0 implements df0.l<CloudResult<AccountStatusAndUrlResult>, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TCAccountBean f65464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f65467d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f65468e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f65469f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f65470g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f65471i;

        n0(TCAccountBean tCAccountBean, String str, String str2, String str3, String str4, String str5, String str6, boolean z11) {
            this.f65464a = tCAccountBean;
            this.f65465b = str;
            this.f65466c = str2;
            this.f65467d = str3;
            this.f65468e = str4;
            this.f65469f = str5;
            this.f65470g = str6;
            this.f65471i = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(@NonNull CloudResult<AccountStatusAndUrlResult> cloudResult) throws Exception {
            AccountStatusAndUrlResult result = cloudResult.getResult();
            if (!TextUtils.isEmpty(result.getAppServerUrl())) {
                TCAccountRepository.this.h1(result.getAppServerUrl());
            }
            return TCAccountRepository.this.N0(this.f65464a, this.f65465b, this.f65466c, this.f65467d, this.f65468e, this.f65469f, this.f65470g, this.f65471i);
        }
    }

    class o implements df0.l<CloudResult<Void>, ze0.e> {
        o() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            return ze0.a.e();
        }
    }

    class o0 implements df0.l<CloudResult<Void>, ze0.e> {
        o0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            return ze0.a.e();
        }
    }

    class p implements df0.l<CloudResult<Void>, ze0.e> {
        p() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            return ze0.a.e();
        }
    }

    class p0 implements df0.a {
        p0() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TCAccountRepository.this.T0();
        }
    }

    class q implements df0.l<CloudResult<Void>, ze0.e> {
        q() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            TCAccountRepository.this.X0();
            return ze0.a.e();
        }
    }

    class r implements df0.l<CloudResult<Void>, ze0.e> {
        r() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(CloudResult<Void> cloudResult) throws Exception {
            return ze0.a.e();
        }
    }

    class s implements df0.l<CloudResult<LoginV2Result>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65480b;

        s(String str, String str2) {
            this.f65479a = str;
            this.f65480b = str2;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<LoginV2Result> cloudResult) throws Exception {
            qb0.a.f("login", xc0.b.i(cloudResult));
            if (cloudResult.getErrorCode() != 0) {
                throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
            }
            LoginV2Result result = cloudResult.getResult();
            if (result == null || result.getErrorCode() == null || r10.a.d(result.getErrorCode()) != 0) {
                throw new CloudAccountV2Exception(result);
            }
            TCAccountRepository.this.p1(this.f65479a, this.f65480b, result);
            TCAccountRepository.this.Z();
            return Boolean.TRUE;
        }
    }

    class t implements df0.l<CloudResult<Void>, ze0.e> {
        t() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
            TCAccountRepository.this.f65387l.postValue(new r10.b(Boolean.FALSE));
            TCAccountRepository.this.f65393r.postValue(TCAccountRepository.this.d0().getCloudUserName());
            TCAccountRepository.this.X0();
            return ze0.a.e();
        }
    }

    class v implements df0.l<CloudResult<CandidateTerminalInfoResult>, List<CandidateTerminalInfo>> {
        v() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<CandidateTerminalInfo> apply(@NonNull CloudResult<CandidateTerminalInfoResult> cloudResult) throws Exception {
            return cloudResult.getResult().getTerminalInfoList();
        }
    }

    class w implements df0.l<CloudResult<MfaResult>, Boolean> {
        w() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(@NonNull CloudResult<MfaResult> cloudResult) throws Exception {
            TCAccountRepository.this.f65393r.postValue(!TextUtils.isEmpty(cloudResult.getResult().getMfaEmail()) ? cloudResult.getResult().getMfaEmail() : ((s7.a) TCAccountRepository.this).f88749b.e().getCloudUserName());
            return cloudResult.getResult().getMfaFeatureEnabled();
        }
    }

    class x implements df0.g<Throwable> {
        x() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            TCAccountRepository.this.f65387l.postValue(new r10.b(Boolean.FALSE));
        }
    }

    class y implements df0.l<CloudResult<MfaResult>, ze0.e> {
        y() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CloudResult<MfaResult> cloudResult) throws Exception {
            TCAccountRepository.this.f65393r.postValue(!TextUtils.isEmpty(cloudResult.getResult().getMfaEmail()) ? cloudResult.getResult().getMfaEmail() : ((s7.a) TCAccountRepository.this).f88749b.e().getCloudUserName());
            TCAccountRepository.this.f65387l.postValue(new r10.b(cloudResult.getResult().getMfaFeatureEnabled()));
            return ze0.a.e();
        }
    }

    class z implements df0.l<CloudResult<TerminalInfoListByPageResult>, List<TerminalInfo>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f65489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65490c;

        z(List list, int i11, String str) {
            this.f65488a = list;
            this.f65489b = i11;
            this.f65490c = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<TerminalInfo> apply(@NonNull CloudResult<TerminalInfoListByPageResult> cloudResult) throws Exception {
            if (cloudResult.getErrorCode() != 0) {
                throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
            }
            TerminalInfoListByPageResult result = cloudResult.getResult();
            this.f65488a.addAll(result.getTerminalInfoList());
            if (result.getTotalNum() > result.getCurrentIndex() + 1) {
                return (List) TCAccountRepository.this.t0(result.getCurrentIndex() + 1, this.f65489b, this.f65490c, this.f65488a).b();
            }
            if (TerminalInfoQueryType.TRUSTED_DEVICES.equals(this.f65490c)) {
                TCAccountRepository.this.f65388m = this.f65488a;
                TCAccountRepository.this.f65390o.postValue(this.f65488a);
            } else {
                TCAccountRepository.this.f65389n = this.f65488a;
                TCAccountRepository.this.f65391p.postValue(this.f65488a);
            }
            return this.f65488a;
        }
    }

    public TCAccountRepository(n7.b bVar) {
        super(bVar);
        this.f65388m = new ArrayList();
        this.f65389n = new ArrayList();
        this.f65395t = false;
        this.f65396u = false;
        this.f65380e = (m7.a) bVar.i().w1(m7.a.class);
        this.f65381f = (m7.k) bVar.i().w1(m7.k.class);
        this.f65382g = (m7.f) bVar.i().w1(m7.f.class);
        this.f65383h = r10.d.H0();
        this.f65384i = new MutableLiveData<>();
        this.f65385j = new SingleLiveEvent<>();
        this.f65386k = new SingleLiveEvent<>();
        this.f65387l = new MutableLiveData<>();
        this.f65390o = new MutableLiveData<>();
        this.f65391p = new MutableLiveData<>();
        this.f65392q = new MutableLiveData<>();
        this.f65393r = new MutableLiveData<>();
        this.f65394s = new MutableLiveData<>();
    }

    private boolean D0() {
        Object obj;
        Map<String, Pair<String, Long>> mapF = this.f88749b.f();
        Map<String, Pair<String, Long>> mapH = this.f88749b.j().h();
        boolean z11 = true;
        if (mapF.keySet().containsAll(mapH.keySet())) {
            for (String str : mapF.keySet()) {
                Pair<String, Long> pair = mapF.get(str);
                if (pair == null || (obj = pair.first) == null || ((String) obj).isEmpty()) {
                    p10.a.a("isCloudConfigChanged", " change=true, key" + str);
                    break;
                }
            }
            z11 = false;
        } else {
            for (Map.Entry<String, Pair<String, Long>> entry : mapH.entrySet()) {
                if (!mapF.containsKey(entry.getKey())) {
                    mapF.put(entry.getKey(), entry.getValue());
                }
            }
            p10.a.a("isCloudConfigChanged", " change=true size changed");
        }
        p10.a.a("isCloudConfigChanged", "isCloudConfigChanged=" + z11);
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G0() {
        TCAccountBean tCAccountBeanD0 = d0();
        return (tCAccountBeanD0 == null || tCAccountBeanD0.getCloudUserName() == null || tCAccountBeanD0.getToken() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H0(TCAccountBean tCAccountBean) {
        return TextUtils.isEmpty(tCAccountBean.getAppServerUrl()) || tCAccountBean.getAppServerUrl().equals(f0().k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AppServiceUrlResult I0(CloudResult cloudResult) throws Exception {
        if (cloudResult.getErrorCode() == 0) {
            return (AppServiceUrlResult) cloudResult.getResult();
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean J0(AppServiceUrlResult appServiceUrlResult) throws Exception {
        Map<String, String> serviceUrls = appServiceUrlResult.getServiceUrls();
        if (serviceUrls == null || serviceUrls.isEmpty()) {
            return Boolean.FALSE;
        }
        HashMap map = new HashMap();
        for (String str : serviceUrls.keySet()) {
            map.put(str, new Pair(serviceUrls.get(str), Long.valueOf(System.currentTimeMillis() + 86400000)));
        }
        TCAccountBean tCAccountBeanE = this.f88749b.e();
        tCAccountBeanE.setAppServerMap(map);
        c1();
        p10.a.a("TCAccountRepository", "getBatchCloudConfigUrlByServiceIds saveCurrentAccountServerUrlMap= " + xc0.b.i(tCAccountBeanE.getAppServerMap()));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t K0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z11, Throwable th2) throws Exception {
        if (th2 instanceof CloudAccountV2Exception) {
            CloudAccountV2Exception cloudAccountV2Exception = (CloudAccountV2Exception) th2;
            if (r10.a.c(cloudAccountV2Exception)) {
                String appServerUrl = cloudAccountV2Exception.getLoginV2Result().getAppServerUrl();
                this.f65383h.h1(str, appServerUrl);
                this.f88749b.m(appServerUrl);
                return P0(appServerUrl, str, str2, str3, str4, str5, str6, str7, str8, z11);
            }
        }
        return ze0.q.L(th2);
    }

    private ze0.q<Boolean> O0(String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final boolean z11) {
        return P0(str, str2, str3, str4, str5, str6, str7, str8, str9, z11).q0(new df0.l() { // from class: com.tplink.libcloud.repository.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f65558a.K0(str2, str3, str4, str5, str6, str7, str8, str9, z11, (Throwable) obj);
            }
        });
    }

    private ze0.q<Boolean> P0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z11) {
        LoginV2Params loginV2Params = new LoginV2Params();
        loginV2Params.setCloudUserName(str2);
        loginV2Params.setCloudPassword(str3);
        loginV2Params.setAppType(str4);
        loginV2Params.setTerminalUUID(str5);
        loginV2Params.setPlatform(str8);
        loginV2Params.setAppVersion(str9);
        loginV2Params.setRefreshTokenNeeded(z11);
        loginV2Params.setTerminalMeta(str7);
        loginV2Params.setTerminalName(str6);
        return this.f65380e.i(str, loginV2Params).i0(new a0(str2, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> Q0(TCAccountBean tCAccountBean) {
        return R0(tCAccountBean.getCloudUserName()).G(new m(tCAccountBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setPassword(null);
        tCAccountBeanD0.setToken(null);
        this.f88749b.l(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        ArrayList arrayList = new ArrayList();
        Map<String, Pair<String, Long>> mapF = this.f88749b.f();
        if (mapF != null && !mapF.isEmpty()) {
            arrayList.addAll(mapF.keySet());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((m7.k) this.f88749b.i().w1(m7.k.class)).h(this.f88749b.h(), new AppServiceUrlParams(arrayList)).i0(new df0.l() { // from class: com.tplink.libcloud.repository.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return TCAccountRepository.I0((CloudResult) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libcloud.repository.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f65568a.J0((AppServiceUrlResult) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1(String str) {
        TCAccountBean tCAccountBeanD0 = d0();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tCAccountBeanD0.setAppServerUrl(str);
        this.f65383h.i1(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1(String str) {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setCountryCode(str);
        this.f65383h.i1(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l1(AccountAvatarResult accountAvatarResult) {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setAvatarUrl(accountAvatarResult.getAvatarUrl() == null ? "" : accountAvatarResult.getAvatarUrl());
        if (!TextUtils.isEmpty(accountAvatarResult.getAvatarUrl())) {
            this.f65383h.i1(tCAccountBeanD0);
        }
        this.f65384i.postValue(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m1(EnumAccountStatus enumAccountStatus) {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setAccountStatus(enumAccountStatus);
        this.f65384i.postValue(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n1(String str) {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setNickName(str);
        this.f65383h.g1(tCAccountBeanD0.getCloudUserName(), tCAccountBeanD0.getNickName());
        this.f65383h.i1(tCAccountBeanD0);
        this.f65384i.postValue(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o1(String str, CloudUserResult cloudUserResult) {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setAccountId(cloudUserResult.getAccountId());
        tCAccountBeanD0.setEmail(cloudUserResult.getEmail());
        tCAccountBeanD0.setUserName(cloudUserResult.getUsername());
        tCAccountBeanD0.setNickName(cloudUserResult.getNickname());
        tCAccountBeanD0.setRegTime(cloudUserResult.getRegTime());
        tCAccountBeanD0.setAvatarUrl(cloudUserResult.getAvatarUrl() == null ? "" : cloudUserResult.getAvatarUrl());
        tCAccountBeanD0.setCountryCode(cloudUserResult.getCountryCode());
        if (str.equalsIgnoreCase(cloudUserResult.getEmail())) {
            tCAccountBeanD0.setCloudUserName(cloudUserResult.getEmail());
        } else {
            tCAccountBeanD0.setCloudUserName(str);
        }
        this.f65394s.postValue(Integer.valueOf(cloudUserResult.getRiskDetected()));
        this.f65383h.g1(tCAccountBeanD0.getCloudUserName(), tCAccountBeanD0.getNickName());
        this.f65383h.i1(tCAccountBeanD0);
        this.f65384i.postValue(tCAccountBeanD0);
        this.f65385j.postValue(tCAccountBeanD0);
        this.f65386k.postValue(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p1(String str, String str2, LoginV2Result loginV2Result) {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setAccountId(loginV2Result.getAccountId());
        tCAccountBeanD0.setEmail(loginV2Result.getEmail());
        tCAccountBeanD0.setToken(loginV2Result.getToken());
        tCAccountBeanD0.setUserName(loginV2Result.getUsername());
        tCAccountBeanD0.setNickName(loginV2Result.getNickname());
        tCAccountBeanD0.setRegTime(loginV2Result.getRegTime());
        tCAccountBeanD0.setRefreshToken(loginV2Result.getRefreshToken());
        tCAccountBeanD0.setCountryCode(loginV2Result.getRegionCode());
        tCAccountBeanD0.setAvatarUrl(loginV2Result.getAvatarHttpsUrl() == null ? "" : loginV2Result.getAvatarHttpsUrl());
        if (str.equalsIgnoreCase(loginV2Result.getEmail())) {
            tCAccountBeanD0.setCloudUserName(loginV2Result.getEmail());
        } else {
            tCAccountBeanD0.setCloudUserName(str);
        }
        tCAccountBeanD0.setPassword(str2);
        tCAccountBeanD0.setAccountStatus(EnumAccountStatus.ACCOUNT_STATUS_NORMAL);
        tCAccountBeanD0.setAppServerUrl(loginV2Result.getAppServerUrl());
        d1(loginV2Result.getEmail(), loginV2Result.getAppServerUrl());
        this.f65394s.postValue(Integer.valueOf(loginV2Result.getRiskDetected()));
        this.f88749b.l(tCAccountBeanD0);
        this.f65383h.g1(tCAccountBeanD0.getCloudUserName(), tCAccountBeanD0.getNickName());
        this.f65383h.i1(tCAccountBeanD0);
        this.f65384i.postValue(tCAccountBeanD0);
        this.f65385j.postValue(tCAccountBeanD0);
        this.f65386k.postValue(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1(String str) {
        TCAccountBean tCAccountBeanD0 = d0();
        tCAccountBeanD0.setPassword(str);
        this.f65384i.postValue(tCAccountBeanD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r1(String str, int i11) {
        EnumAccountStatus enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_NORMAL;
        if (i11 == 0) {
            enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNREGISTERED;
        } else if (i11 != 1) {
            if (i11 == 2) {
                enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_LOCKED;
            } else if (i11 == 3) {
                enumAccountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNACTIVATED;
            }
        }
        if (TextUtils.isEmpty(str) || !str.equals(d0().getCloudUserName())) {
            return;
        }
        m1(enumAccountStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<List<TerminalInfo>> t0(int i11, int i12, String str, List<TerminalInfo> list) {
        TerminalInfoListByPageParams terminalInfoListByPageParams = new TerminalInfoListByPageParams();
        terminalInfoListByPageParams.setIndex(i11);
        terminalInfoListByPageParams.setLimit(i12);
        terminalInfoListByPageParams.setQueryType(str);
        return this.f65382g.n(this.f88749b.h(), terminalInfoListByPageParams).i0(new z(list, i12, str));
    }

    public ze0.a A0(String str, String str2, String str3, String str4, String str5) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(str3);
        terminalParams.setTerminalUUID(str4);
        return this.f65382g.e(this.f88749b.h(), terminalParams).T(new p());
    }

    public ze0.a B0(String str, String str2, String str3, String str4, String str5) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(str3);
        terminalParams.setTerminalUUID(str4);
        return this.f65382g.k(this.f88749b.h(), terminalParams).T(new o());
    }

    public boolean C0() {
        Object obj = this.f65380e;
        return !(obj instanceof l7.a) || ((l7.a) obj).x1();
    }

    public boolean E0() {
        TCAccountBean tCAccountBeanD0 = d0();
        return tCAccountBeanD0 != null && tCAccountBeanD0.isAccountInfoFullValid();
    }

    public boolean F0() {
        TCAccountBean tCAccountBeanD0 = d0();
        return tCAccountBeanD0 != null && tCAccountBeanD0.isAccountInfoValid();
    }

    public ze0.q<Boolean> L0(TCAccountBean tCAccountBean, String str, String str2, String str3, String str4, String str5, String str6, boolean z11) {
        return ze0.q.h0(Boolean.valueOf(tCAccountBean.getToken() == null || tCAccountBean.getToken().isEmpty())).P(new m0(tCAccountBean)).q0(new l0(tCAccountBean, str, str2, str3, str4, str5, str6, z11));
    }

    public ze0.a M(String str, String str2, String str3, String str4, String str5) {
        return this.f65382g.j(this.f88749b.h(), new ChangeMfaEmailParams(str2, str, str3, str4, str5)).T(new k0(str));
    }

    public ze0.q<Boolean> M0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z11) {
        LoginV2Params loginV2Params = new LoginV2Params();
        loginV2Params.setCloudUserName(str);
        loginV2Params.setCloudPassword(str2);
        loginV2Params.setAppType(str3);
        loginV2Params.setTerminalUUID(str4);
        loginV2Params.setPlatform(str7);
        loginV2Params.setAppVersion(str8);
        loginV2Params.setRefreshTokenNeeded(z11);
        loginV2Params.setTerminalMeta(str6);
        loginV2Params.setTerminalName(str5);
        return this.f65380e.i(this.f88749b.h(), loginV2Params).i0(new s(str, str2));
    }

    public ze0.q<Boolean> N(String str, String str2, String str3, String str4, int i11, String str5, boolean z11) {
        CheckMFACodeParams checkMFACodeParams = new CheckMFACodeParams();
        checkMFACodeParams.setCloudUserName(str);
        checkMFACodeParams.setAppType(str3);
        checkMFACodeParams.setMfaProcessId(str4);
        checkMFACodeParams.setMfaType(i11);
        checkMFACodeParams.setCode(str5);
        checkMFACodeParams.setTerminalBindEnabled(true);
        return this.f65380e.j(this.f88749b.h(), checkMFACodeParams).i0(new n(str, str2));
    }

    public ze0.q<Boolean> N0(TCAccountBean tCAccountBean, String str, String str2, String str3, String str4, String str5, String str6, boolean z11) {
        return O0(this.f88749b.h(), tCAccountBean.getCloudUserName(), tCAccountBean.getPassword(), str, str2, str3, str4, str5, str6, z11);
    }

    public ze0.q<CheckOldMFAEmailResult> O(String str, String str2, String str3, String str4, String str5) {
        return this.f65382g.g(this.f88749b.h(), new CheckOldMfaEmailParams(str, str2, str3, str4, str5)).i0(new h0());
    }

    public ze0.q<CheckPasswordV2Result> P(String str, String str2, String str3) {
        return this.f65380e.n(this.f88749b.g(), new CheckPasswordParams(str, str2, str3)).i0(new h());
    }

    public void Q() {
        if (D0()) {
            Z();
        }
    }

    public void R() {
        TCAccountBean tCAccountBeanD0 = d0();
        if (tCAccountBeanD0 != null) {
            tCAccountBeanD0.setToken(null);
            this.f88749b.l(tCAccountBeanD0);
            this.f65384i.postValue(tCAccountBeanD0);
        }
        this.f65383h.u();
    }

    public ze0.q<Boolean> R0(String str) {
        return this.f65380e.e(this.f88749b.h(), new CloudUserParams(str)).i0(new i0());
    }

    public void S() {
        TCAccountBean tCAccountBeanD0 = d0();
        if (tCAccountBeanD0 != null) {
            tCAccountBeanD0.setToken(null);
            this.f88749b.l(tCAccountBeanD0);
            this.f65384i.postValue(tCAccountBeanD0);
        }
    }

    public ze0.a S0(String str) {
        return this.f65380e.h(this.f88749b.g(), new CloudUserParams(str)).T(new o0());
    }

    public ze0.q<List<CandidateTerminalInfo>> T(final String str, final String str2, final String str3, String str4, String str5, final String str6, final String str7, final String str8, final String str9) {
        MfaEnableParams mfaEnableParams = new MfaEnableParams();
        mfaEnableParams.setCloudUserName(str);
        mfaEnableParams.setCloudPassword(str2);
        mfaEnableParams.setAppType(str3);
        mfaEnableParams.setAppVersion(str4);
        mfaEnableParams.setCode(str5);
        mfaEnableParams.setEnabledMFATypes(new ArrayList<Integer>() { // from class: com.tplink.libcloud.repository.TCAccountRepository.28
            {
                add(1);
                add(2);
            }
        });
        mfaEnableParams.setTerminalBindEnabled(true);
        TerminalBindParam terminalBindParam = new TerminalBindParam();
        terminalBindParam.setTerminalUUID(str6);
        terminalBindParam.setTerminalName(str7);
        terminalBindParam.setTerminalMeta(str8);
        mfaEnableParams.setTerminalBindParams(terminalBindParam);
        return this.f65382g.o(this.f88749b.h(), mfaEnableParams).P(new df0.l<CloudResult<Void>, ze0.t<List<CandidateTerminalInfo>>>() { // from class: com.tplink.libcloud.repository.TCAccountRepository.29
            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<List<CandidateTerminalInfo>> apply(@NonNull CloudResult<Void> cloudResult) throws Exception {
                TerminalInfo terminalInfo = new TerminalInfo();
                terminalInfo.setTerminalUUID(str6);
                terminalInfo.setTerminalName(str7);
                terminalInfo.setTerminalMeta(str8);
                terminalInfo.setTerminalBound(true);
                terminalInfo.setAppType(str3);
                TCAccountRepository.this.f65388m = new ArrayList<TerminalInfo>(terminalInfo) { // from class: com.tplink.libcloud.repository.TCAccountRepository.29.1
                    final /* synthetic */ TerminalInfo val$terminalInfo;

                    {
                        this.val$terminalInfo = terminalInfo;
                        add(terminalInfo);
                    }
                };
                TCAccountRepository.this.f65390o.postValue(TCAccountRepository.this.f65388m);
                TCAccountRepository.this.f65393r.postValue(TCAccountRepository.this.d0().getCloudUserName());
                TCAccountRepository.this.f65387l.postValue(new r10.b(Boolean.TRUE));
                TCAccountRepository.this.X0();
                return TCAccountRepository.this.a0(str, str2, str3, str6, str9);
            }
        });
    }

    public LiveData<r10.b<Boolean>> U() {
        return this.f65392q;
    }

    public ze0.a U0() {
        return ze0.q.h0(Boolean.valueOf(G0())).T(new a()).k(new p0());
    }

    public LiveData<TCAccountBean> V() {
        return this.f65384i;
    }

    public ze0.a V0(String str, String str2, String str3) {
        return this.f65380e.a(this.f88749b.g(), new ModifyCloudPasswordParams(str, str2, str3, Locale.getDefault().toString())).T(new d(str3));
    }

    public ze0.q<CloudUserResult> W(String str) {
        return this.f65380e.d(this.f88749b.g(), new CloudUserParams(str)).i0(new g(str));
    }

    public void W0() {
        TCAccountBean tCAccountBeanD0 = d0();
        if (tCAccountBeanD0 != null) {
            this.f88749b.l(tCAccountBeanD0);
            this.f65384i.postValue(tCAccountBeanD0);
        }
    }

    public LiveData<Integer> X() {
        return this.f65394s;
    }

    public void X0() {
        W(d0().getCloudUserName()).R0(jf0.a.c()).E(new u()).L0();
    }

    public ze0.q<Boolean> Y(TCAccountBean tCAccountBean, String str, String str2, String str3, String str4, String str5, String str6, boolean z11) {
        AccountStatusAndUrlParams accountStatusAndUrlParams = new AccountStatusAndUrlParams();
        accountStatusAndUrlParams.setAppType(str);
        accountStatusAndUrlParams.setCloudUserName(tCAccountBean.getCloudUserName());
        return this.f65380e.g(accountStatusAndUrlParams).P(new n0(tCAccountBean, str, str2, str3, str4, str5, str6, z11));
    }

    public ze0.a Y0(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, Boolean> map, String str8, String str9, String str10) {
        RegisterV2Params registerV2Params = new RegisterV2Params();
        registerV2Params.setEmail(str);
        registerV2Params.setNickname(str2);
        registerV2Params.setCloudPassword(str3);
        registerV2Params.setLocale(str4);
        registerV2Params.setRegionCode(str5);
        registerV2Params.setAppType(str6);
        registerV2Params.setProductLine(str7);
        registerV2Params.setTopicSubscription(map);
        registerV2Params.setMfaEnabled(true);
        registerV2Params.setTerminalBindEnabled(true);
        registerV2Params.setTerminalBindParams(str8, str9, str10);
        registerV2Params.setEnabledMFATypes(new ArrayList<Integer>() { // from class: com.tplink.libcloud.repository.TCAccountRepository.1
            {
                add(1);
                add(2);
            }
        });
        return this.f65380e.m(e0(str), registerV2Params).b0();
    }

    public ze0.a Z0(String str, String str2) {
        TrustedTerminalRemoveParams trustedTerminalRemoveParams = new TrustedTerminalRemoveParams();
        trustedTerminalRemoveParams.setTerminalUUID(str);
        trustedTerminalRemoveParams.setTerminalList(new ArrayList<String>(str2) { // from class: com.tplink.libcloud.repository.TCAccountRepository.43
            final /* synthetic */ String val$removedTerminalUUID;

            {
                this.val$removedTerminalUUID = str2;
                add(str2);
            }
        });
        return this.f65382g.f(this.f88749b.h(), trustedTerminalRemoveParams).T(new d0(str2));
    }

    public ze0.q<List<CandidateTerminalInfo>> a0(String str, String str2, String str3, String str4, String str5) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(str3);
        return this.f65382g.c(this.f88749b.h(), terminalParams).i0(new v()).t0(new ArrayList());
    }

    public ze0.a a1(String str, String str2) {
        TrustedTerminalRemoveParams trustedTerminalRemoveParams = new TrustedTerminalRemoveParams();
        trustedTerminalRemoveParams.setTerminalUUID(str);
        trustedTerminalRemoveParams.setTerminalList(new ArrayList<String>(str2) { // from class: com.tplink.libcloud.repository.TCAccountRepository.41
            final /* synthetic */ String val$removedTerminalUUID;

            {
                this.val$removedTerminalUUID = str2;
                add(str2);
            }
        });
        return this.f65382g.f(this.f88749b.h(), trustedTerminalRemoveParams).T(new c0(str2));
    }

    public ze0.q<Integer> b0(String str, String str2) {
        AccountStatusAndUrlParams accountStatusAndUrlParams = new AccountStatusAndUrlParams();
        accountStatusAndUrlParams.setCloudUserName(str);
        accountStatusAndUrlParams.setAppType(str2);
        return this.f65380e.g(accountStatusAndUrlParams).i0(new b(str));
    }

    public ze0.a b1(String str, String str2) {
        CloudUserEmailParams cloudUserEmailParams = new CloudUserEmailParams();
        cloudUserEmailParams.setEmail(str);
        cloudUserEmailParams.setLocale(r10.e.a(Locale.getDefault()));
        return this.f65380e.f(e0(str), cloudUserEmailParams).b0();
    }

    public ze0.q<Integer> c0(String str, String str2, String str3) {
        AccountStatusAndUrlParams accountStatusAndUrlParams = new AccountStatusAndUrlParams();
        accountStatusAndUrlParams.setCloudUserName(str);
        accountStatusAndUrlParams.setRegionCode(str2);
        accountStatusAndUrlParams.setAppType(str3);
        return this.f65380e.g(accountStatusAndUrlParams).i0(new c(str));
    }

    public void c1() {
        this.f65383h.i1(d0());
    }

    public TCAccountBean d0() {
        return this.f88749b.e();
    }

    public void d1(String str, String str2) {
        this.f65383h.h1(str, str2);
    }

    public String e0(String str) {
        return this.f65383h.G(str);
    }

    public ze0.a e1(String str, String str2, String str3) {
        MfaDisableParams mfaDisableParams = new MfaDisableParams();
        mfaDisableParams.setCloudUserName(this.f88749b.e().getCloudUserName());
        mfaDisableParams.setCloudPassword(this.f88749b.e().getPassword());
        mfaDisableParams.setAppType(str);
        mfaDisableParams.setMfaType(2);
        MfaDisableParams.MfaParam mfaParam = new MfaDisableParams.MfaParam();
        mfaParam.setTerminalUUID(str2);
        mfaParam.setCode(str3);
        mfaDisableParams.setMfaParams(mfaParam);
        return this.f65382g.h(this.f88749b.h(), mfaDisableParams).T(new t());
    }

    public n7.a f0() {
        return this.f88749b.j();
    }

    public void f1(TCAccountBean tCAccountBean) {
        this.f88749b.l(tCAccountBean);
    }

    public SingleLiveEvent<TCAccountBean> g0() {
        return this.f65386k;
    }

    public ze0.a g1(String str, String str2, String str3, String str4, List<CandidateTerminalInfo> list) {
        return ze0.q.h0(list).T(new b0(str, str2, str3, str4, list));
    }

    public ze0.q<List<TerminalInfo>> h0() {
        return t0(0, 20, TerminalInfoQueryType.LOGIN_ACTIVITY, new ArrayList());
    }

    public LiveData<List<TerminalInfo>> i0() {
        return this.f65391p;
    }

    public ze0.a i1(String str, String str2, String str3) {
        return this.f65380e.k(this.f88749b.g(), new UpdateAccountInfoParams(str, str2, str3)).T(new f(str3));
    }

    public ze0.q<Boolean> j0() {
        return this.f65382g.b(this.f88749b.h()).i0(new w());
    }

    public ze0.a k0() {
        return this.f65382g.b(this.f88749b.h()).T(new y()).m(new x());
    }

    public ze0.a k1(String str, String str2) {
        return this.f65380e.k(this.f88749b.g(), new UpdateAccountInfoParams(str, str2)).T(new e(str2));
    }

    public LiveData<String> l0() {
        return this.f65393r;
    }

    public LiveData<r10.b<Boolean>> m0() {
        return this.f65387l;
    }

    public ze0.q<Boolean> n0(String str, String str2, String str3) {
        MultiVersionConfigParams multiVersionConfigParams = new MultiVersionConfigParams();
        multiVersionConfigParams.setAppType(str);
        multiVersionConfigParams.setOs("ANDROID");
        multiVersionConfigParams.setGrayFieldType(str2);
        multiVersionConfigParams.setGrayFieldValue(d0().getCloudUserName());
        VersionConfigBean versionConfigBean = new VersionConfigBean();
        versionConfigBean.setType(str3);
        if (!TextUtils.isEmpty(this.f65383h.z(d0().getCloudUserName()))) {
            versionConfigBean.setName(this.f65383h.B(d0().getCloudUserName()));
            versionConfigBean.setVersion(this.f65383h.C(d0().getCloudUserName()));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(versionConfigBean);
        multiVersionConfigParams.setCurrentConfigs(arrayList);
        return this.f65381f.e(this.f88749b.h(), multiVersionConfigParams).i0(new f0());
    }

    public ze0.a o0(String str, String str2, String str3) {
        MultiVersionConfigParams multiVersionConfigParams = new MultiVersionConfigParams();
        multiVersionConfigParams.setAppType(str);
        multiVersionConfigParams.setOs("ANDROID");
        multiVersionConfigParams.setGrayFieldType(str2);
        multiVersionConfigParams.setGrayFieldValue(d0().getCloudUserName());
        VersionConfigBean versionConfigBean = new VersionConfigBean();
        versionConfigBean.setType(str3);
        versionConfigBean.setName(this.f65383h.B(d0().getCloudUserName()));
        versionConfigBean.setVersion(this.f65383h.C(d0().getCloudUserName()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(versionConfigBean);
        multiVersionConfigParams.setCurrentConfigs(arrayList);
        return this.f65381f.e(this.f88749b.h(), multiVersionConfigParams).T(new e0());
    }

    public ze0.a p0(String str, String str2, String str3, String str4, String str5) {
        return this.f65382g.i(this.f88749b.h(), new GetNewMfaEmailCodeParams(str, str2, str3, str4, str5)).T(new j0());
    }

    public ze0.a q0(String str, String str2, String str3, String str4, String str5) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(str3);
        terminalParams.setTerminalUUID(str4);
        terminalParams.setLocale(r10.e.a(Locale.getDefault()));
        return this.f65382g.l(this.f88749b.h(), terminalParams).T(new g0());
    }

    public ze0.a r0(String str, String str2) {
        return this.f65380e.l(G0() ? this.f88749b.g() : e0(str), new CloudUserEmailParams(str, str2)).b0();
    }

    public SingleLiveEvent<TCAccountBean> s0() {
        return this.f65385j;
    }

    public void s1() {
        TCAccountBean tCAccountBeanD0 = d0();
        if (tCAccountBeanD0 != null) {
            tCAccountBeanD0.setNickName(this.f65383h.D(tCAccountBeanD0.getCloudUserName()));
            this.f65384i.postValue(tCAccountBeanD0);
        }
    }

    public ze0.a t1(String str, String str2, Map<String, Boolean> map) {
        return this.f65380e.c(this.f88749b.g(), new UpdateTopicSubscriptionParams(str, str2, map)).T(new j());
    }

    public ze0.q<TopicSubscriptionResult> u0(String str, String str2) {
        return this.f65380e.b(this.f88749b.g(), new TopicSubscriptionParams(str, str2)).i0(new i());
    }

    public ze0.q<AccountAvatarResult> u1(String str, byte[] bArr) {
        return this.f65381f.f(this.f88749b.g(), new WebServiceInfoParams(Collections.singletonList("account.avatar"))).P(new l(str, bArr)).i0(new k());
    }

    public LiveData<List<TerminalInfo>> v0() {
        return this.f65390o;
    }

    public ze0.q<List<TerminalInfo>> w0() {
        return t0(0, 20, TerminalInfoQueryType.TRUSTED_DEVICES, new ArrayList());
    }

    public ze0.a x0(String str, String str2, String str3, String str4, String str5) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(str3);
        terminalParams.setTerminalUUID(str4);
        terminalParams.setLocale(r10.e.a(Locale.getDefault()));
        return this.f65382g.m(this.f88749b.h(), terminalParams).T(new r());
    }

    public ze0.a y0(String str, String str2, String str3, String str4, String str5) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(str3);
        terminalParams.setTerminalUUID(str4);
        terminalParams.setLocale(r10.e.a(Locale.getDefault()));
        return this.f65382g.a(this.f88749b.h(), terminalParams).T(new q());
    }

    public ze0.q<CloudResult<Void>> z0(String str, String str2, String str3, String str4, String str5) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(str3);
        terminalParams.setTerminalUUID(str4);
        terminalParams.setLocale(r10.e.a(Locale.getDefault()));
        return this.f65382g.e(this.f88749b.h(), terminalParams);
    }

    class u implements df0.g<Throwable> {
        u() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
        }
    }
}
