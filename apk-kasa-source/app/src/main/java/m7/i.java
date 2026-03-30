package m7;

import cl0.o;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.protocol.params.HelloCloudParams;
import com.tplink.cloud.bean.protocol.result.HelloCloudResult;
import ze0.q;

/* JADX INFO: compiled from: ProtocolV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface i {
    @cl0.k({"signature-required:true", "token-required:false"})
    @o("/api/v2/common/helloCloud")
    q<CloudResult<HelloCloudResult>> a(@cl0.a HelloCloudParams helloCloudParams);
}
