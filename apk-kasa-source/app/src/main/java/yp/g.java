package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.family.common.RoomOrderInfo;
import com.tplink.iot.cloud.bean.family.common.RoomThingsOrder;
import com.tplink.iot.cloud.bean.family.params.FamilyCategoryOrderParams;
import com.tplink.iot.cloud.bean.family.params.FamilyRoomThingOrderParams;
import com.tplink.iot.cloud.bean.family.params.ThingFamilyParams;
import com.tplink.iot.cloud.bean.family.result.FamilyCategoryOrderResult;
import ze0.q;

/* JADX INFO: compiled from: FamilyApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface g {
    @cl0.o("{url}/v1/families/{familyId}/rooms/{roomId}/thing-order")
    ze0.a A(@s(encoded = true, value = "url") String str, @s("familyId") String str2, @s("roomId") String str3, @cl0.a FamilyRoomThingOrderParams familyRoomThingOrderParams);

    @cl0.p("{url}/v1/families/{familyId}/rooms")
    q<RoomInfo> C0(@s(encoded = true, value = "url") String str, @s("familyId") String str2, @cl0.a RoomInfo roomInfo);

    @cl0.b("{url}/v1/families/{familyId}")
    ze0.a D(@s(encoded = true, value = "url") String str, @s("familyId") String str2);

    @cl0.p("{url}/v1/families")
    q<FamilyInfo> L0(@s(encoded = true, value = "url") String str, @cl0.a FamilyInfo familyInfo);

    @cl0.f("{url}/v1/families")
    q<PageListResult<FamilyInfo>> M(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12);

    @cl0.f("{url}/v1/families/{familyId}/category-order")
    q<FamilyCategoryOrderResult> N0(@s(encoded = true, value = "url") String str, @s("familyId") String str2);

    @cl0.o("{url}/v1/families/{familyId}/rooms/order")
    ze0.a Q0(@s(encoded = true, value = "url") String str, @s("familyId") String str2, @cl0.a RoomOrderInfo roomOrderInfo);

    @cl0.o("{url}/v1/families/thing-onboarding")
    ze0.a V(@s(encoded = true, value = "url") String str, @cl0.a ThingFamilyParams thingFamilyParams);

    @cl0.f("{url}/v1/families/{familyId}/thing-order")
    q<PageListResult<RoomThingsOrder>> h(@s(encoded = true, value = "url") String str, @s("familyId") String str2, @t("page") int i11, @t("pageSize") int i12, @t("roomIds") String str3);

    @cl0.o("{url}/v1/families/{familyId}/category-order")
    ze0.a i(@s(encoded = true, value = "url") String str, @s("familyId") String str2, @cl0.a FamilyCategoryOrderParams familyCategoryOrderParams);

    @cl0.b("{url}/v1/families/{familyId}/rooms/{roomId}")
    ze0.a i1(@s(encoded = true, value = "url") String str, @s("familyId") String str2, @s("roomId") String str3);

    @cl0.o("{url}/v1/families/thing-settings")
    ze0.a y0(@s(encoded = true, value = "url") String str, @cl0.a ThingFamilyParams thingFamilyParams);
}
