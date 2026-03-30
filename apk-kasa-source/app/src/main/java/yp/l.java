package yp;

import cl0.s;
import com.tplink.iot.cloud.bean.regioncode.params.RegionCodeParams;
import com.tplink.iot.cloud.bean.regioncode.result.ModifyRegionResult;
import ze0.q;

/* JADX INFO: compiled from: RegionCodeApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface l {
    @cl0.o("{url}/v1/regionCode")
    q<ModifyRegionResult> P0(@s(encoded = true, value = "url") String str, @cl0.a RegionCodeParams regionCodeParams);
}
