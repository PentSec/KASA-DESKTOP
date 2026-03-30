package d70;

import cl0.f;
import cl0.i;
import cl0.k;
import cl0.o;
import cl0.s;
import cl0.t;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskParams;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: IAMApi.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @k({"Authorization-Required:false", "nbu-signature-required:true"})
    @o("{url}/app/v3/tasks/count")
    q<v<ShowedTaskResult>> a(@s(encoded = true, value = "url") String str, @cl0.a ShowedTaskParams showedTaskParams, @i("x-country-code") String str2, @i("X-Authorization-JWT") String str3, @i("Authorization") String str4);

    @f("{url}/app/v3/jwt")
    @k({"Authorization-Required:false", "nbu-signature-required:false"})
    q<TokenInfo> b(@s(encoded = true, value = "url") String str, @i("Authorization") String str2, @i("x-country-code") String str3);

    @f("{url}/app/v3/materials")
    @k({"Authorization-Required:false", "nbu-signature-required:false"})
    q<v<MaterialsResult>> c(@s(encoded = true, value = "url") String str, @t("accountId") String str2, @t("materialType") String str3, @i("x-country-code") String str4, @i("X-Authorization-JWT") String str5, @i("Authorization") String str6);

    @k({"Authorization-Required:false", "nbu-signature-required:true"})
    @o("{url}/app/v3/tasks/event")
    ze0.a d(@s(encoded = true, value = "url") String str, @cl0.a Event event, @i("x-country-code") String str2, @i("X-Authorization-JWT") String str3);

    @k({"Authorization-Required:false", "nbu-signature-required:true"})
    @o("{url}/app/v3/tasks/close")
    ze0.a e(@s(encoded = true, value = "url") String str, @cl0.a Event event, @i("x-country-code") String str2, @t("disableDataAnalysisReport") int i11, @i("X-Authorization-JWT") String str3);

    @f("{url}/app/v3/canary/user")
    @k({"Authorization-Required:false", "nbu-signature-required:true"})
    q<v<CanaryUserStatus>> f(@s(encoded = true, value = "url") String str, @t(encoded = true, value = "accountId") String str2, @t("serviceId") String str3, @i("x-country-code") String str4, @i("X-Authorization-JWT") String str5, @i("Authorization") String str6);
}
