package yp;

import cl0.s;
import com.tplink.iot.cloud.bean.auth.params.AuthParams;
import com.tplink.iot.cloud.bean.auth.result.AuthResult;
import com.tplink.iot.cloud.bean.auth.result.ServerInfoResult;
import ze0.q;

/* JADX INFO: compiled from: AuthApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface d {
    @cl0.f("{url}/v1/server-info")
    @cl0.k({"Authorization-Required:false"})
    q<ServerInfoResult> X0(@s(encoded = true, value = "url") String str);

    @cl0.k({"Authorization-Required:false"})
    @cl0.o("{url}/v1/auth/app")
    q<AuthResult> b1(@s(encoded = true, value = "url") String str, @cl0.a AuthParams authParams);
}
