package f00;

import com.google.gson.j;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.Rule;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: TRVFireBaseUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static void A(String str, int i11, int i12) {
        c.g("trv_detail", "smart_control_edit_temperature", str, new EventValuePair("rule_id", Integer.valueOf(i11)), new EventValuePair("temp", Integer.valueOf(i12)));
    }

    public static void B(String str) {
        c.g("trv_detail", "smart_control_edit_time", str, new EventValuePair[0]);
    }

    public static void C(String str, boolean z11) {
        c.g("trv_detail", "smart_control_switch", str, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void D(String str, EditSchedule editSchedule) {
        if (editSchedule != null) {
            List<Rule> ruleList = editSchedule.getRuleList();
            Objects.requireNonNull(ruleList);
            if (ruleList.isEmpty()) {
                return;
            }
            String scheduleMode = editSchedule.getScheduleMode();
            List<Rule> ruleList2 = editSchedule.getRuleList();
            j jVar = new j();
            com.google.gson.e eVar = new com.google.gson.e();
            for (int i11 = 0; i11 < ruleList2.size(); i11++) {
                Rule rule = ruleList2.get(i11);
                if (rule != null && rule.getStartMin() != null && rule.getEndMin() != null && rule.getDesiredStates() != null) {
                    j jVar2 = new j();
                    jVar2.p("frost_protection_on", rule.getDesiredStates().getFrostProtectionOn());
                    jVar2.q("target_temp", rule.getDesiredStates().getTargetTemp());
                    jVar2.r("temp_unit", rule.getDesiredStates().getTempUnit());
                    j jVar3 = new j();
                    jVar3.q("start_min", rule.getStartMin());
                    jVar3.q("end_min", rule.getEndMin());
                    jVar3.o("desired_states", jVar2);
                    eVar.o(jVar3);
                }
            }
            jVar.o("rule_list", eVar);
            jVar.r("schedule_mode", scheduleMode);
            c.g("trv_detail", "smart_control_save_rule", str, new EventValuePair("schedule", jVar));
        }
    }

    public static void E(String str) {
        c.g("trv_detail", "smart_control_slide_edge_edit", str, new EventValuePair[0]);
    }

    public static void F(String str) {
        c.g("trv_detail", "smart_control_slide_edit", str, new EventValuePair[0]);
    }

    public static void G(String str, boolean z11) {
        c.g("trv_detail", "trv_on_off", str, new EventValuePair("device_status", c.c(z11)));
    }

    public static void H(String str, boolean z11) {
        c.g("all", "trv_on_off", str, new EventValuePair("device_status", c.c(z11)));
    }

    public static void I(String str, boolean z11, int i11) {
        c.g("trv_setting", "trv_temperature_correction_set", str, new EventValuePair("use_other_temp_sensor", Boolean.valueOf(z11)), new EventValuePair("offset", Integer.valueOf(i11)));
    }

    public static void J(String str, WindowOpenDetectionBean windowOpenDetectionBean) {
        if (windowOpenDetectionBean == null || windowOpenDetectionBean.getEnable() == null || windowOpenDetectionBean.getDetectedAction() == null) {
            return;
        }
        c.g("trv_setting", "trv_open_window_detection_set", str, new EventValuePair(PreviewAudio.AUDIO_ENABLE, Boolean.valueOf(windowOpenDetectionBean.getEnable().booleanValue())), new EventValuePair("detect_action", windowOpenDetectionBean.getDetectedAction()));
    }

    public static void a(String str, int i11, String str2) {
        j jVar = new j();
        jVar.q("target_temp", Integer.valueOf(i11));
        jVar.r("temp_unit", str2);
        c.g("trv_detail", "trv_click_to_change_tempetature", str, new EventValuePair("temperature", jVar));
    }

    public static void b(String str, String str2) {
        c.g("trv_detail", "smart_control_schedule_days_saved", str, new EventValuePair("schedule_mode", str2));
    }

    public static void c(String str, int i11, String str2) {
        j jVar = new j();
        jVar.q("target_temp", Integer.valueOf(i11));
        jVar.r("temp_unit", str2);
        c.g("trv_detail", "trv_slide_to_change_tempetature", str, new EventValuePair("temperature", jVar));
    }

    public static void d(String str) {
        c.g("trv_setting", "trv_calibration", str, new EventValuePair[0]);
    }

    public static void e(String str, boolean z11) {
        c.g("trv_setting", "trv_child_lock_switch", str, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void f(String str) {
        c.g("trv_setting", "trv_device_info_click", str, new EventValuePair[0]);
    }

    public static void g(String str) {
        c.g("trv_setting", "trv_device_remove_comfirm", str, new EventValuePair[0]);
    }

    public static void h(String str) {
        c.g("trv_setting", "trv_device_remove", str, new EventValuePair[0]);
    }

    public static void i(String str, boolean z11) {
        c.g("trv_setting", "trv_display_settings", str, new EventValuePair("led_rotation", Boolean.valueOf(z11)));
    }

    public static void j(String str) {
        c.g("trv_detail", "trv_e1_e2_tip_click", str, new EventValuePair[0]);
    }

    public static void k(String str) {
        c.g("trv_detail", "smart_control_enter_early_start", str, new EventValuePair[0]);
    }

    public static void l(String str, boolean z11) {
        c.g("trv_detail", "smart_control_early_start_switch", str, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void m(String str, int i11, String str2) {
        j jVar = new j();
        jVar.q("temperature", Integer.valueOf(i11));
        jVar.r("temp_unit", str2);
        c.g("trv_setting", "trv_frost_protection_set", str, new EventValuePair("min_temp", jVar));
    }

    public static void n(String str) {
        c.g("trv_detail", "trv_local_only_tip_click", str, new EventValuePair[0]);
    }

    public static void o(String str, boolean z11) {
        c.g("trv_setting", "trv_night_mode_switch", str, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void p(String str) {
        c.g("home", "trv_offline_historical_data_click", str, new EventValuePair[0]);
    }

    public static void q(String str) {
        c.g("trv_detail", "report_detail_enter", str, new EventValuePair[0]);
    }

    public static void r(String str) {
        c.g("trv_detail", "report_overall_enter", str, new EventValuePair[0]);
    }

    public static void s(String str) {
        c.g("trv_detail", "report_overall_tips_click", str, new EventValuePair[0]);
    }

    public static void t(String str, ShutdownInfoBean shutdownInfoBean) {
        if (shutdownInfoBean == null) {
            return;
        }
        c.g("trv_setting", "trv_sleep_mode_set", str, new EventValuePair(PreviewAudio.AUDIO_ENABLE, Boolean.valueOf(shutdownInfoBean.getEnable())), new EventValuePair(RtspHeaders.Values.MODE, shutdownInfoBean.getMode()));
    }

    public static void u(String str) {
        c.g("trv_detail", "trv_sleep_mode_turn_off", str, new EventValuePair[0]);
    }

    public static void v(String str) {
        c.g("trv_detail", "smart_control_add_rule", str, new EventValuePair[0]);
    }

    public static void w(String str) {
        c.g("trv_detail", "smart_control_edit_rule", str, new EventValuePair[0]);
    }

    public static void x(String str) {
        c.g("trv_detail", "smart_control_delete_rule", str, new EventValuePair[0]);
    }

    public static void y(String str) {
        c.i("trv_detail", "smart_control_edit_rule_guide_finish", new EventValuePair("device_type", str));
    }

    public static void z(String str) {
        c.i("trv_detail", "smart_control_edit_rule_guide_start", new EventValuePair("device_type", str));
    }
}
