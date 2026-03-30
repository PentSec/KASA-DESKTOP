package yp;

import cl0.s;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import ze0.q;

/* JADX INFO: compiled from: AsyncApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    @cl0.f("{url}/v1/requests/{requestId}")
    q<AsyncResult> p1(@s(encoded = true, value = "url") String str, @s("requestId") String str2);
}
