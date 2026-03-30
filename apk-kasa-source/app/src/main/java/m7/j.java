package m7;

import cl0.o;
import cl0.s;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.share.params.ShareBlacklistParams;
import com.tplink.cloud.bean.share.params.ShareBlacklistUpdateParams;
import com.tplink.cloud.bean.share.result.ShareBlacklistResult;
import com.tplink.cloud.bean.share.result.ShareBlacklistUpdateResult;
import ze0.q;

/* JADX INFO: compiled from: ShareV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface j {
    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/removeShareBlackList")
    q<CloudResult<ShareBlacklistUpdateResult>> a(@s(encoded = true, value = "url") String str, @cl0.a ShareBlacklistUpdateParams shareBlacklistUpdateParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getShareBlackListByPage")
    q<CloudResult<ShareBlacklistResult>> b(@s(encoded = true, value = "url") String str, @cl0.a ShareBlacklistParams shareBlacklistParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/addShareBlackList")
    q<CloudResult<ShareBlacklistUpdateResult>> c(@s(encoded = true, value = "url") String str, @cl0.a ShareBlacklistUpdateParams shareBlacklistUpdateParams);
}
