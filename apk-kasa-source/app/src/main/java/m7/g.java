package m7;

import cl0.o;
import cl0.y;
import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.passthrough.params.PassThroughParams;
import com.tplink.cloud.bean.passthrough.result.PassThroughResult;
import ze0.q;

/* JADX INFO: compiled from: PassThroughApi.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface g {
    @o
    q<CloudResult<PassThroughResult>> a(@y String str, @cl0.a CloudParams<PassThroughParams> cloudParams);
}
