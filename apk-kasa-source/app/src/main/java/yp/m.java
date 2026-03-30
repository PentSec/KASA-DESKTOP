package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.robot.ScheduleRule;
import com.tplink.iot.cloud.bean.robot.SignedUrl;
import com.tplink.iot.cloud.bean.robot.VoicePackages;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import ze0.q;

/* JADX INFO: compiled from: RobotThingApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface m {
    @cl0.f("{url}/v1/things/{thingName}/rules?ruleType=schedule")
    q<ThingRuleListResult<ScheduleRule>> d(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @t("startIndex") int i11);

    @cl0.o("{url}/v1/things/{thingName}/rules/type/schedule")
    q<ThingRuleUpdateResult> e(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @cl0.a ScheduleRule scheduleRule);

    @cl0.p("{url}/v1/things/{thingName}/rules/{ruleId}/type/schedule")
    q<ThingRuleUpdateResult> f(@s(encoded = true, value = "url") String str, @s("thingName") String str2, @s("ruleId") String str3, @cl0.a ScheduleRule scheduleRule);

    @cl0.f("{url}/v1/voice-packages")
    q<VoicePackages> g(@s(encoded = true, value = "url") String str);

    @cl0.f("{url}/v1/voice-packages/signed-url")
    q<SignedUrl> h(@s(encoded = true, value = "url") String str, @t("voicePackageId") String str2);
}
