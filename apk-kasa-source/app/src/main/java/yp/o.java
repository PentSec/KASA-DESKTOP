package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.result.SmartExecResult;
import ze0.q;

/* JADX INFO: compiled from: SmartApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface o {
    @cl0.o("{url}/v1/smarts/{smartId}/exec")
    q<SmartExecResult> F(@s(encoded = true, value = "url") String str, @s("smartId") String str2);

    @cl0.b("{url}/v1/smarts/{smartId}")
    ze0.a H0(@s(encoded = true, value = "url") String str, @s("smartId") String str2);

    @cl0.f("{url}/v1/smarts")
    q<PageListResult<SmartInfo>> I0(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12);

    @cl0.f("{url}/v1/smarts/templates")
    q<PageListResult<SmartTemplate>> Z(@s(encoded = true, value = "url") String str, @t("lang") String str2, @t("page") int i11, @t("pageSize") int i12, @t("dynamicAdaptive") boolean z11);

    @cl0.p("{url}/v1/smarts")
    ze0.a c1(@s(encoded = true, value = "url") String str, @cl0.a SmartInfo smartInfo);

    @cl0.b("{url}/v1/smarts/logs")
    ze0.a j0(@s(encoded = true, value = "url") String str);

    @cl0.f("{url}/v1/smarts/logs")
    q<PageListResult<SmartLog>> q0(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("afterTime") Integer num, @t("beforeTime") Integer num2);

    @cl0.o("{url}/v1/smarts/{smartId}/touch")
    ze0.a x0(@s(encoded = true, value = "url") String str, @s("smartId") String str2);
}
