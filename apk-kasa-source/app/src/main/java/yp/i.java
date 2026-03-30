package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.params.GroupThingGroupListParams;
import com.tplink.iot.cloud.bean.group.params.GroupThingListParams;
import java.util.List;
import ze0.q;

/* JADX INFO: compiled from: GroupApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface i {
    @cl0.o("{url}/v2/groups/things")
    ze0.a B(@s(encoded = true, value = "url") String str, @cl0.a GroupThingGroupListParams groupThingGroupListParams);

    @cl0.b("{url}/v2/groups")
    ze0.a T(@s(encoded = true, value = "url") String str, @t("groupIds") String... strArr);

    @cl0.n("{url}/v2/groups")
    ze0.a d0(@s(encoded = true, value = "url") String str, @t("groupIds") List<String> list, @cl0.a GroupInfo groupInfo);

    @cl0.p("{url}/v2/groups")
    ze0.a h0(@s(encoded = true, value = "url") String str, @cl0.a GroupInfo groupInfo);

    @cl0.f("{url}/v2/groups")
    q<PageListResult<GroupInfo>> s1(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("groupIds") String... strArr);

    @cl0.h(hasBody = true, method = "DELETE", path = "{url}/v2/groups/{groupId}/things")
    ze0.a y(@s(encoded = true, value = "url") String str, @s("groupId") String str2, @cl0.a GroupThingListParams groupThingListParams);
}
