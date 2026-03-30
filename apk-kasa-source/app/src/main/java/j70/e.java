package j70;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import java.util.Map;

/* JADX INFO: compiled from: IAMCache.java */
/* JADX INFO: loaded from: classes6.dex */
public interface e {
    String a(String str, String str2);

    void b(Map<String, String> map);

    void c(Map<String, String> map);

    void clear(String str);

    void d(String str, MaterialsResult materialsResult);

    void e(String str, String str2, TokenInfo tokenInfo);

    void f(Map<String, Integer> map);

    Map<String, String> g();

    String getAccountId();

    Map<String, String> h();

    void i(String str);

    TokenInfo j(String str, String str2);

    Map<String, Integer> k();

    void l(String str);

    void m();

    MaterialsResult n(String str);

    void o(String str, String str2, String str3);
}
