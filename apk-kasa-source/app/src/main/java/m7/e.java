package m7;

import cl0.o;
import cl0.s;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.cloud.bean.push.params.NotificationMsgIdListParams;
import com.tplink.cloud.bean.push.params.NotificationMsgTypeListParams;
import com.tplink.cloud.bean.push.params.NotificationParams;
import com.tplink.cloud.bean.push.params.PushInfoParams;
import com.tplink.cloud.bean.push.params.SilentModeGetParams;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import com.tplink.cloud.bean.push.result.SilentModeRuleListResult;
import ze0.q;

/* JADX INFO: compiled from: MessagePushV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e {
    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/unsubscribeNotification")
    q<CloudResult<Void>> a(@s(encoded = true, value = "url") String str, @cl0.a UnsubscribeMsgParams unsubscribeMsgParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/delAppNotification")
    q<CloudResult<Void>> b(@s(encoded = true, value = "url") String str, @cl0.a NotificationMsgTypeListParams notificationMsgTypeListParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getAppNotificationByPage")
    q<CloudResult<NotificationMsgListResult>> c(@s(encoded = true, value = "url") String str, @cl0.a NotificationParams notificationParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/postPushInfo")
    q<CloudResult<Void>> d(@s(encoded = true, value = "url") String str, @cl0.a PushInfoParams pushInfoParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/setSilentModRule")
    q<CloudResult<Void>> e(@s(encoded = true, value = "url") String str, @cl0.a SilentModeRule silentModeRule);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/delAppNotificationById")
    q<CloudResult<Void>> f(@s(encoded = true, value = "url") String str, @cl0.a NotificationMsgIdListParams notificationMsgIdListParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getSilentModRule")
    q<CloudResult<SilentModeRuleListResult>> g(@s(encoded = true, value = "url") String str, @cl0.a SilentModeGetParams silentModeGetParams);
}
