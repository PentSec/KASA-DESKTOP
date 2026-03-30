package m7;

import cl0.o;
import cl0.s;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import ze0.q;

/* JADX INFO: compiled from: FirmwareV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d {
    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getIntlFwList")
    q<CloudResult<FirmwareListResult>> a(@s(encoded = true, value = "url") String str, @cl0.a FirmwareInfoParams firmwareInfoParams);
}
