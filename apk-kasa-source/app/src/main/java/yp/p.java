package yp;

import cl0.s;
import cl0.t;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.common.IoTRequestBody;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingMsgPushSettings;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleAwayMode;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleLightEffect;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleSchedule;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleTimer;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.params.SubThingAddListParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingCategoryScanParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingQuickSetupInfoListParams;
import com.tplink.iot.cloud.bean.thing.params.ThingBatchUnbindParams;
import com.tplink.iot.cloud.bean.thing.params.ThingCommonDeviceParams;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.params.ThingLightingEffectParams;
import com.tplink.iot.cloud.bean.thing.params.ThingRuleDeleteParams;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.params.ThingShadowUpdateParams;
import com.tplink.iot.cloud.bean.thing.result.ControlledDeviceResult;
import com.tplink.iot.cloud.bean.thing.result.DetailReportsResult;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.OverallReportsResult;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.cloud.bean.thing.result.SubThingSettingResultListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingBatchUnbindResult;
import com.tplink.iot.cloud.bean.thing.result.ThingCommonDeviceResult;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.iot.cloud.bean.thing.result.ThingEventLogResult;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataResult;
import com.tplink.iot.cloud.bean.thing.result.ThingPanoramaViewResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceResult;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceSyncResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowUpdateResult;
import com.tplink.iot.cloud.bean.thing.result.ThingSupportInfoResult;
import java.util.List;
import okhttp3.MultipartBody;
import ze0.q;

/* JADX INFO: compiled from: ThingApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface p {
    @cl0.o("{url}/v1/things/{thingName}/rules/type/schedule")
    q<ThingRuleUpdateResult> A0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingRuleSchedule thingRuleSchedule);

    @cl0.o("{url}/v1/things/{thingName}/presets")
    ze0.a C(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t(FirebaseAnalytics.Param.INDEX) Integer num, @cl0.a com.google.gson.h hVar);

    @cl0.p("{url}/v1/things/{thingName}/rules/{ruleId}/type/dynamicLightEffect")
    q<ThingRuleUpdateResult> E(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("ruleId") String str3, @cl0.a ThingRuleLightEffect thingRuleLightEffect);

    @cl0.o("{url}/v1/things/{thingName}/onboarding/sub-things/setting")
    q<SubThingSettingResultListResult> E0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a SubThingQuickSetupInfoListParams subThingQuickSetupInfoListParams);

    @cl0.f("{url}/v1/things/{thingName}/support-info")
    q<ThingSupportInfoResult> G(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("typeList") String str3);

    @cl0.f("{url}/v1/lighting-effect/predefined-effect-template")
    q<PageListResult<com.google.gson.h>> J(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("effectIds") String str2, @t("versions") String str3);

    @cl0.b("{url}/v1/things/{thingName}/fullView")
    ze0.a J0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.f("{url}/v1/things/{thingName}/history-data/{dataType}")
    q<ThingHistoryDataResult> K(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("dataType") String str3, @t("timeRangeTypeList") String str4, @t("lastRefreshTime") Long l11, @t("startIndex") Integer num);

    @cl0.n("{url}/v1/things/{thingName}/features/{featureType}")
    q<com.google.gson.h> L(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("featureType") String str3, @cl0.a com.google.gson.h hVar);

    @cl0.f("{url}/v1/things/{thingName}/fullView")
    q<ThingPanoramaViewResult> O(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.o("{url}/v1/things/{thingName}/command/firmware-upgrade")
    ze0.a P(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.o("{url}/v1/things/{thingName}/usage")
    q<com.google.gson.h> Q(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a IoTRequestBody<com.google.gson.h> ioTRequestBody);

    @cl0.n("{url}/v1/things/{thingName}/settings")
    ze0.a R(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingSetting thingSetting);

    @cl0.f("{url}/v1/things/{thingName}/components")
    q<ThingComponentResult> R0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.o("{url}/v1/things/{thingName}/rules/type/timer")
    q<ThingRuleUpdateResult> S(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingRuleTimer thingRuleTimer);

    @cl0.f("{url}/v1/things/{thingName}/usage")
    q<ThingUsage> S0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.o("{url}/v1/things/{thingName}/onboarding")
    ze0.a T0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a SubThingCategoryScanParams subThingCategoryScanParams);

    @cl0.f("{url}/v1/things/{thingName}/history-data/runtime")
    q<OverallReportsResult> U(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11, @t("lastRefreshTime") long j11);

    @cl0.f("{url}/v1/things/{thingName}/events")
    q<ThingEventLogResult> U0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("afterTime") Long l11, @t("beforeTime") Long l12, @t("fetchSize") int i11, @t("filteredEventIds") String str3, @t("order") String str4, @t("fetchTypes") String str5);

    @cl0.f("{url}/v1/things/{thingName}/events/push-settings")
    q<ThingMsgPushSettings> V0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("eventIds") String str3);

    @cl0.f("{url}/v1/things/shadows")
    q<ThingShadowListResult> W0(@s(encoded = true, value = "url") String str, @t("thingNames") String... strArr);

    @cl0.f("{url}/v1/things/{thingName}/firmwares/process")
    q<FirmwareDownloadState> X(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.f("{url}/v2/next-events/latest")
    q<ThingNextEvent> Y0(@s(encoded = true, value = "url") String str, @t("familyId") String str2);

    @cl0.o("{url}/v1/things/{thingName}/presets")
    ze0.a Z0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a com.google.gson.h hVar);

    @cl0.f("{url}/v1/things/{thingName}/settings")
    q<ThingSetting> a0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.f("{url}/v2/next-events")
    q<List<ThingNextEvent>> a1(@s(encoded = true, value = "url") String str, @t("familyId") String str2);

    @cl0.f("{url}/v1/things/{thingName}/firmwares/latest")
    q<ThingFirmware> b0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.o("{url}/v1/things/{thingName}/rules/type/awayMode")
    q<ThingRuleUpdateResult> c0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingRuleAwayMode thingRuleAwayMode);

    @cl0.f("{url}/v1/things/{thingName}/rules?ruleType=schedule")
    q<ThingRuleListResult<ThingRuleSchedule>> d(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11);

    @cl0.o("{url}/v1/lighting-effect/customized-effect")
    q<com.google.gson.h> d1(@s(encoded = true, value = "url") String str, @cl0.a ThingLightingEffectParams thingLightingEffectParams);

    @cl0.f("{url}/v2/things/{thingName}/controlled-things-status")
    q<ControlledDeviceResult> e0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.f("{url}/v1/lighting-effect/customized-effect")
    q<PageListResult<com.google.gson.h>> e1(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("effectIds") String str2, @t("versions") String str3);

    @cl0.f("{url}/v1/things/{thingName}/presets")
    q<com.google.gson.h> f0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.p("{url}/v1/things/{thingName}/rules/{ruleId}/type/timer")
    q<ThingRuleUpdateResult> f1(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("ruleId") String str3, @cl0.a ThingRuleTimer thingRuleTimer);

    @cl0.f("{url}/v1/things/{thingName}/history-data/{dataType}")
    q<ThingHistoryDataResult> g1(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("dataType") String str3, @t("timeRangeTypeList") String str4, @t("lastRefreshTime") Long l11);

    @cl0.f("{url}/v1/things/models/{thingModelId}")
    q<ThingModel> h1(@s(encoded = true, value = "url") String str, @s("thingModelId") String str2);

    @cl0.f("{url}/v1/things/{thingName}/next-events")
    q<NextEvent> i0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.o("{url}/v1/things/{thingName}/onboarding/sub-things")
    ze0.a j(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a SubThingAddListParams subThingAddListParams);

    @cl0.o("{url}/v1/things/{thingName}/services-sync")
    q<ThingServiceSyncResult> l(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingServiceParams thingServiceParams);

    @cl0.o("{url}/v1/things/batch-unbind")
    q<List<ThingBatchUnbindResult>> l0(@s(encoded = true, value = "url") String str, @cl0.a ThingBatchUnbindParams thingBatchUnbindParams);

    @cl0.o("{url}/v1/things/common-device")
    q<ThingCommonDeviceResult> l1(@s(encoded = true, value = "url") String str, @cl0.a ThingCommonDeviceParams thingCommonDeviceParams);

    @cl0.p("{url}/v1/lighting-effect/customized-effect")
    q<com.google.gson.h> m0(@s(encoded = true, value = "url") String str, @cl0.a ThingLightingEffectParams thingLightingEffectParams);

    @cl0.f("{url}/v1/lighting-effect/predefined-effect")
    q<PageListResult<com.google.gson.h>> n1(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("effectIds") String str2, @t("versions") String str3);

    @cl0.f("{url}/v1/things/{thingName}/rules?ruleType=awayMode")
    q<ThingRuleListResult<ThingRuleAwayMode>> o(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11);

    @cl0.f("{url}/v1/things/{thingName}/rules?ruleType=smartControlSchedule")
    q<ThingRuleListResult<SmartControlScheduleRules>> o0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11, @t("subType") String str3);

    @cl0.o("{url}/v1/things/{thingName}/unbind")
    ze0.a o1(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.f("{url}/v1/things/{thingName}/rt-info")
    q<ThingRealTimeInfo> p(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.p("{url}/v1/things/{thingName}/rules/{ruleId}/type/schedule")
    q<ThingRuleUpdateResult> p0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("ruleId") String str3, @cl0.a ThingRuleSchedule thingRuleSchedule);

    @cl0.o("{url}/v1/things/{thingName}/rules/batchDelete")
    ze0.a q1(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingRuleDeleteParams thingRuleDeleteParams);

    @cl0.o("{url}/v1/things/{thingName}/events/push-settings")
    ze0.a r(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingMsgPushSettings thingMsgPushSettings);

    @cl0.o("{url}/v1/things/{thingName}/history-data/{dataType}/report")
    q<ThingHistoryDataReportResult> r0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("dataType") String str3, @cl0.a ThingHistoryDataReportParams thingHistoryDataReportParams);

    @cl0.l
    @cl0.p("{url}/v1/things/{thingName}/fullView")
    ze0.a r1(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("angle") int i11, @cl0.q MultipartBody.Part part);

    @cl0.b("{url}/v1/lighting-effect/customized-effect")
    ze0.a s(@s(encoded = true, value = "url") String str, @t("id") String str2);

    @cl0.f("{url}/v2/things")
    q<PageListResult<ThingInfo>> s0(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("deviceTypes") String str2);

    @cl0.f("{url}/v1/things/{thingName}/details")
    q<ThingDetail> t1(@s(encoded = true, value = "url") String str, @s("thingName") String str2);

    @cl0.o("{url}/v1/things/{thingName}/services")
    q<ThingServiceResult> u0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingServiceParams thingServiceParams);

    @cl0.n("{url}/v1/things/{thingName}/shadows")
    q<ThingShadowUpdateResult> u1(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ThingShadowUpdateParams thingShadowUpdateParams);

    @cl0.f("{url}/v1/things/{thingName}/rules?ruleType=timer")
    q<ThingRuleListResult<ThingRuleTimer>> v(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11);

    @cl0.p("{url}/v1/things/{thingName}/rules/{ruleId}/type/smartControlSchedule")
    q<ThingRuleUpdateResult> v0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("ruleId") String str3, @cl0.a EditSchedule editSchedule);

    @cl0.f("{url}/v1/things/{thingName}/features/{featureType}")
    q<com.google.gson.h> w(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("featureType") String str3);

    @cl0.p("{url}/v1/things/{thingName}/rules/{ruleId}/type/awayMode")
    q<ThingRuleUpdateResult> w0(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("ruleId") String str3, @cl0.a ThingRuleAwayMode thingRuleAwayMode);

    @cl0.f("{url}/v1/things/{thingName}/history-data/temp")
    q<DetailReportsResult> x(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11, @t("lastRefreshTime") long j11);

    @cl0.f("{url}/v1/things/{thingName}/rules?ruleType=dynamicLightEffect")
    q<ThingRuleListResult<ThingRuleLightEffect>> z(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11);

    @cl0.f("{url}/v1/things/{thingName}/onboarding/sub-things")
    q<SubThingScanListResult> z0(@s(encoded = true, value = "url") String str, @s("thingName") String str2);
}
