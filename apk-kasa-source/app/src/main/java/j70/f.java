package j70;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: IAMCloud.java */
/* JADX INFO: loaded from: classes6.dex */
public interface f {
    void a(String str);

    void b(String str);

    q<v<CanaryUserStatus>> c(String str, String str2);

    void clear();

    void d(String str, String str2, c cVar, boolean z11);

    q<v<ShowedTaskResult>> e(String str, String str2);

    void f(Event event);

    void g(String str);

    q<TokenInfo> h(String str);

    void i(Event event, int i11);

    void j(String str);

    q<v<MaterialsResult>> k(String str, String str2);
}
