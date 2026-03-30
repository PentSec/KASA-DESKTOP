package n10;

import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: IoTNetworkDefine.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<Integer, String> f83084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, Boolean> f83085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<String, Boolean> f83086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<String, String> f83087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<String, String> f83088e;

    static {
        HashMap map = new HashMap();
        f83084a = map;
        map.put(0, "ERR_SUCCESS");
        map.put(-1, "ERR_COMMON_FAILED");
        map.put(9999, "ERR_SESSION_TIMEOUT");
        map.put(1000, "ERR_NULL_TRANSPORT");
        map.put(1001, "ERR_CMD_COMMAND_CANCEL");
        map.put(1002, "ERR_TRANSPORT_NOT_AVAILABLE");
        map.put(1100, "ERR_HAND_SHAKE_FAILED");
        map.put(1111, "ERR_LOGIN_FAILED");
        map.put(1112, "ERR_HTTP_TRANSPORT_FAILED");
        map.put(1200, "ERR_MULTI_REQUEST_FAILED");
        map.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL), "ERR_UNSPECIFIC");
        map.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL), "ERR_UNKNOWN_METHOD");
        map.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_TRANSFER_FAIL), "ERR_JSON_DECODE_FAIL");
        map.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_LOW_BATTERY), "ERR_JSON_ENCODE_FAIL");
        map.put(-1005, "ERR_AES_DECODE_FAIL");
        map.put(-1006, "ERR_REQUEST_LEN_ERROR");
        map.put(-1007, "ERR_CLOUD_FAILED");
        map.put(-1008, "ERR_PARAMS");
        map.put(-1101, "ERR_SESSION_PARAM");
        map.put(-1201, "ERR_QUICK_SETUP");
        map.put(-1301, "ERR_DEVICE");
        map.put(-1302, "ERR_DEVICE_NEXT_EVENT");
        map.put(-1401, "ERR_FIRMWARE");
        map.put(-1402, "ERR_FIRMWARE_VER_ERROR");
        map.put(-1501, "ERR_LOGIN");
        map.put(-1601, "ERR_TIME");
        map.put(-1602, "ERR_TIME_SYS");
        map.put(-1603, "ERR_TIME_SAVE");
        map.put(-1701, "ERR_WIRELESS");
        map.put(-1702, "ERR_WIRELESS_UNSUPPORTED");
        map.put(-1801, "ERR_SCHEDULE");
        map.put(-1802, "ERR_SCHEDULE_FULL");
        map.put(-1803, "ERR_SCHEDULE_CONFLICT");
        map.put(-1804, "ERR_SCHEDULE_SAVE");
        map.put(-1805, "ERR_SCHEDULE_INDEX");
        map.put(-1901, "ERR_COUNTDOWN");
        map.put(-1902, "ERR_COUNTDOWN_CONFLICT");
        map.put(-1903, "ERR_COUNTDOWN_SAVE");
        map.put(-2001, "ERR_ANTITHEFT");
        map.put(-2002, "ERR_ANTITHEFT_CONFLICT");
        map.put(-2003, "ERR_ANTITHEFT_SAVE");
        map.put(-2101, "ERR_ACCOUNT");
        map.put(-2201, "ERR_STAT");
        map.put(-2202, "ERR_STAT_SAVE");
        map.put(-2301, "ERR_DST");
        map.put(-2302, "ERR_DST_SAVE");
        HashMap map2 = new HashMap();
        f83085b = map2;
        HashMap map3 = new HashMap();
        f83086c = map3;
        HashMap map4 = new HashMap();
        f83087d = map4;
        HashMap map5 = new HashMap();
        f83088e = map5;
        Boolean bool = Boolean.TRUE;
        map2.put("get_device_info", bool);
        map3.put("set_device_info", bool);
        map4.put("get_device_infoset_device_info", "set_device_info");
        map5.put("set_device_infoget_device_info", "get_device_info");
        map2.put("get_device_running_info", bool);
        map3.put("set_device_info", bool);
        map4.put("get_device_running_infoset_device_info", "set_device_info");
        map5.put("set_device_infoget_device_running_info", "get_device_running_info");
        map2.put("get_device_time", bool);
        map3.put("set_device_time", bool);
        map4.put("get_device_timeset_device_time", "set_device_time");
        map5.put("set_device_timeget_device_time", "get_device_time");
        map2.put("get_schedule_rules", bool);
        map3.put("add_schedule_rule", bool);
        map4.put("get_schedule_rulesadd_schedule_rule", "add_schedule_rule");
        map5.put("add_schedule_ruleget_schedule_rules", "get_schedule_rules");
        map2.put("get_schedule_rules", bool);
        map3.put("edit_schedule_rule", bool);
        map4.put("get_schedule_rulesedit_schedule_rule", "edit_schedule_rule");
        map5.put("edit_schedule_ruleget_schedule_rules", "get_schedule_rules");
        map2.put("get_early_start", bool);
        map3.put("set_early_start", bool);
        map4.put("get_early_startset_early_start", "set_early_start");
        map5.put("set_early_startget_early_start", "get_early_start");
        map2.put("get_schedule_rules", bool);
        map3.put("remove_schedule_rules", bool);
        map4.put("get_schedule_rulesremove_schedule_rules", "remove_schedule_rules");
        map5.put("remove_schedule_rulesget_schedule_rules", "get_schedule_rules");
        map2.put("get_countdown_rules", bool);
        map3.put("add_countdown_rule", bool);
        map4.put("get_countdown_rulesadd_countdown_rule", "add_countdown_rule");
        map5.put("add_countdown_ruleget_countdown_rules", "get_countdown_rules");
        map2.put("get_countdown_rules", bool);
        map3.put("edit_countdown_rule", bool);
        map4.put("get_countdown_rulesedit_countdown_rule", "edit_countdown_rule");
        map5.put("edit_countdown_ruleget_countdown_rules", "get_countdown_rules");
        map2.put("get_countdown_rules", bool);
        map3.put("remove_countdown_rules", bool);
        map4.put("get_countdown_rulesremove_countdown_rules", "remove_countdown_rules");
        map5.put("remove_countdown_rulesget_countdown_rules", "get_countdown_rules");
        map2.put("get_antitheft_rules", bool);
        map3.put("add_antitheft_rule", bool);
        map4.put("get_antitheft_rulesadd_antitheft_rule", "add_antitheft_rule");
        map5.put("add_antitheft_ruleget_antitheft_rules", "get_antitheft_rules");
        map2.put("get_antitheft_rules", bool);
        map3.put("edit_antitheft_rule", bool);
        map4.put("get_antitheft_rulesedit_antitheft_rule", "edit_antitheft_rule");
        map5.put("edit_antitheft_ruleget_antitheft_rules", "get_antitheft_rules");
        map2.put("get_led_info", bool);
        map3.put("set_led_info", bool);
        map4.put("get_led_infoset_led_info", "set_led_info");
        map5.put("set_led_infoget_led_info", "get_led_info");
        map3.put("set_dynamic_light_effect_rule_enable", bool);
        map4.put("get_device_running_infoset_dynamic_light_effect_rule_enable", "set_dynamic_light_effect_rule_enable");
        map3.put("set_lighting_effect", bool);
        map2.put("get_lighting_effect", bool);
        map4.put("get_lighting_effectset_lighting_effect", "set_lighting_effect");
        map5.put("set_lighting_effectget_lighting_effect", "get_lighting_effect");
        map4.put("get_device_running_infoset_lighting_effect", "set_lighting_effect");
        map3.put("set_guard_mode", bool);
        map4.put("get_device_running_infoset_guard_mode", "set_guard_mode");
        map3.put("set_sleep_mode_interval", bool);
        map2.put("get_sleep_mode_interval", bool);
    }
}
