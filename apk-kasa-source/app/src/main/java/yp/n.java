package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.share.device.DeviceOwnerInfoResult;
import com.tplink.iot.cloud.bean.share.device.DeviceUserListResult;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUserRoleListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUsersParams;
import com.tplink.iot.cloud.bean.share.result.DeviceShareActionHandleListResult;
import com.tplink.iot.cloud.bean.share.result.DeviceShareLaunchResult;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceListResult;
import ze0.q;

/* JADX INFO: compiled from: ShareApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface n {
    @cl0.f("{url}/v1/things/share")
    q<ShareDeviceListResult> H(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("shareStatus") String str2, @t("shareRole") String str3, @t("deviceTypeList") String str4);

    @cl0.h(hasBody = true, method = "DELETE", path = "{url}/v1/things/user-role")
    ze0.a I(@s(encoded = true, value = "url") String str, @cl0.a DeviceUserRoleListParams deviceUserRoleListParams);

    @cl0.f("{url}/v1/things/{thingName}/owner")
    q<DeviceOwnerInfoResult> Y(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("isSubThing") boolean z11);

    @cl0.p("{url}/v1/things/share")
    q<DeviceShareLaunchResult> k(@s(encoded = true, value = "url") String str, @cl0.a DeviceShareListParams deviceShareListParams);

    @cl0.f("{url}/v1/things/{thingName}/users")
    q<DeviceUserListResult> k1(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("isSubThing") boolean z11);

    @cl0.h(hasBody = true, method = "DELETE", path = "{url}/v1/things/{thingName}/users")
    ze0.a q(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a DeviceUsersParams deviceUsersParams);

    @cl0.o("{url}/v1/things/share")
    q<DeviceShareActionHandleListResult> t0(@s(encoded = true, value = "url") String str, @cl0.a DeviceShareActionListParams deviceShareActionListParams);
}
