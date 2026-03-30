package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthResult;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import com.tplink.iot.cloud.bean.aclauth.result.OtherAppThingsResult;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import ze0.q;

/* JADX INFO: compiled from: AclAuthApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    @cl0.f("{url}/v2/things/other-app-things")
    q<OtherAppThingsResult> D0(@s(encoded = true, value = "url") String str);

    @cl0.b("{url}/v2/auth/acl")
    q<AclAuthResult> G0(@s(encoded = true, value = "url") String str);

    @cl0.p("{url}/v2/auth/acl")
    q<AclAuthResult> K0(@s(encoded = true, value = "url") String str);

    @cl0.f("{url}/v2/auth/acl")
    q<AclAuthStatusResult> n0(@s(encoded = true, value = "url") String str);

    @cl0.f("{url}/v2/things/other-brand")
    q<PageListResult<ThingInfo>> u(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12);
}
