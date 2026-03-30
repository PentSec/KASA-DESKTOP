package m7;

import cl0.o;
import cl0.s;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.passthrough.params.PassThroughParams;
import com.tplink.cloud.bean.passthrough.result.PassThroughResult;
import ze0.q;

/* JADX INFO: compiled from: PassThroughV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface h {
    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/passthrough")
    q<CloudResult<PassThroughResult>> a(@s(encoded = true, value = "url") String str, @cl0.a PassThroughParams passThroughParams);
}
