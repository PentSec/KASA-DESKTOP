package uo;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.cloud.bean.thing.common.MsgPushSetting;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.switches.DimmerActionBean;
import f00.EventValuePair;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubDeviceFireBaseUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000e\u001a\u0017\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0082\u0004\u001a\u0018\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0000\u001a\u0010\u0010\t\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u001a\u0010\f\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u001a\u001a\u0010\u000e\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0000\u001a!\u0010\u0011\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0010\u0010\u0013\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0018\u0010\u0016\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u0014\u001a\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u001a\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u001a\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u001a\u0010\u0010 \u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0018\u0010\"\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010!\u001a\u00020\u0000\u001a\u0010\u0010#\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010$\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010%\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010&\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010'\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010(\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010)\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a!\u0010*\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b*\u0010\u0012\u001a+\u0010.\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010-\u001a\u0004\u0018\u00010+¢\u0006\u0004\b.\u0010/\u001a\u0010\u00100\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00101\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u001a\u00103\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u00102\u001a\u0004\u0018\u00010\u0000\u001a5\u00107\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u00105\u001a\u0004\u0018\u0001042\b\u00106\u001a\u0004\u0018\u0001042\b\u00102\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b7\u00108\u001a+\u00109\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u00105\u001a\u0004\u0018\u00010\u000f2\b\u00106\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b9\u0010:\u001a\u0010\u0010;\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010<\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010=\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010>\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010?\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010@\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010A\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¨\u0006B"}, d2 = {"", "", "value", "Lf00/d;", "H", "deviceIdMD5", "filterType", "Lpf0/j;", "v", "w", "Lcom/tplink/iot/cloud/bean/thing/common/MsgPushSetting;", "msgPushSetting", "x", "sensitivity", "D", "", "interval", "C", "(Ljava/lang/String;Ljava/lang/Integer;)V", "u", "", PreviewAudio.AUDIO_ENABLE, "a", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "delayActionInfo", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "dimmerActionBean", "F", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "doubleClickInfo", "G", "h", "volume", "b", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "o", "p", "q", "r", "s", "t", "f", "", "startTime", "endTime", "g", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "j", "i", "tempUnit", "e", "", "min", "max", "d", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V", "c", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "z", "n", "y", "m", "l", "k", "B", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class x {
    public static final void A(String str) {
        f00.c.g("sensor_detail", "sensor_detail_play_alarm", str, new EventValuePair[0]);
    }

    public static final void B(String str) {
        f00.c.g("sensor_detail", "sensor_detail_retry_get_chart_data", str, new EventValuePair[0]);
    }

    public static final void C(String str, Integer num) {
        f00.c.g("sensor_detail", "sensor_detail_trigger_interval", str, H("trigger_interval", num));
    }

    public static final void D(String str, String str2) {
        f00.c.g("sensor_detail", "sensor_detail_trigger_sensitivity", str, H("sensitivity", str2));
    }

    public static final void E(String str, DelayActionInfoBean delayActionInfoBean) {
        f00.c.g("switch_detail", "switch_detail_save_delay_action", str, H("delay_action", delayActionInfoBean));
    }

    public static final void F(String str, DimmerActionBean dimmerActionBean) {
        f00.c.g("switch_detail", "switch_detail_save_dimmer_configuration", str, H("dimmer_custom_action", dimmerActionBean));
    }

    public static final void G(String str, DoubleClickInfoBean doubleClickInfoBean) {
        f00.c.g("switch_detail", "switch_detail_save_double_click", str, H("double_click", doubleClickInfoBean));
    }

    private static final EventValuePair H(String str, Object obj) {
        return new EventValuePair(str, obj);
    }

    public static final void a(String str, boolean z11) {
        f00.c.g("button_detail", "button_detail_save_double_click", str, H(PreviewAudio.AUDIO_ENABLE, z11 ? "on" : "off"));
    }

    public static final void b(String str, String volume) {
        kotlin.jvm.internal.j.h(volume, "volume");
        f00.c.g("sensor_detail", "sensor_detail_change_alarm_volume", str, H("alarm_volume", volume));
    }

    public static final void c(String str, Integer num, Integer num2) {
        f00.c.g("sensor_detail", "sensor_detail_change_humidity_comfort_range", str, H("humidity_min", num), H("humidity_max", num2));
    }

    public static final void d(String str, Float f11, Float f12, String str2) {
        f00.c.g("sensor_detail", "sensor_detail_change_temperature_comfort_range", str, H("temperature_min", f11), H("temperature_max", f12), H("temp_unit", str2));
    }

    public static final void e(String str, String str2) {
        f00.c.g("sensor_detail", "sensor_detail_change_temperature_unit", str, H("temp_unit", str2));
    }

    public static final void f(String str, Integer num) {
        f00.c.g("sensor_detail", "sensor_detail_choose_export_interval", str, H("interval", num));
    }

    public static final void g(String str, Long l11, Long l12) {
        f00.c.g("sensor_detail", "sensor_detail_choose_time_frame", str, H("start_time", l11), H("end_time", l12));
    }

    public static final void h(String str) {
        f00.c.g("sensor_detail", "sensor_detail_clear_alert", str, new EventValuePair[0]);
    }

    public static final void i(String str) {
        f00.c.g("sensor_detail", "sensor_detail_click_export_done", str, new EventValuePair[0]);
    }

    public static final void j(String str) {
        f00.c.g("sensor_detail", "sensor_detail_click_export_send", str, new EventValuePair[0]);
    }

    public static final void k(String str) {
        f00.c.g("sensor_detail", "sensor_detail_click_historical_data", str, new EventValuePair[0]);
    }

    public static final void l(String str) {
        f00.c.g("sensor_detail", "sensor_detail_click_offline_detail", str, new EventValuePair[0]);
    }

    public static final void m(String str) {
        f00.c.g("sensor_detail", "sensor_detail_close_humidity_reminder", str, new EventValuePair[0]);
    }

    public static final void n(String str) {
        f00.c.g("sensor_detail", "sensor_detail_close_temperature_reminder", str, new EventValuePair[0]);
    }

    public static final void o(String str) {
        f00.c.g("sensor_detail", "sensor_detail_effective_range_test", str, new EventValuePair[0]);
    }

    public static final void p(String str) {
        f00.c.g("sensor_detail", "sensor_detail_enter_chart", str, new EventValuePair[0]);
    }

    public static final void q(String str) {
        f00.c.g("sensor_detail", "sensor_detail_enter_day_chart", str, new EventValuePair[0]);
    }

    public static final void r(String str) {
        f00.c.g("sensor_detail", "sensor_detail_enter_month_chart", str, new EventValuePair[0]);
    }

    public static final void s(String str) {
        f00.c.g("sensor_detail", "sensor_detail_enter_year_chart", str, new EventValuePair[0]);
    }

    public static final void t(String str) {
        f00.c.g("sensor_detail", "sensor_detail_export_data", str, new EventValuePair[0]);
    }

    public static final void u(String str) {
        f00.c.g("sensor_detail", "sensor_detail_frequently_triggered", str, new EventValuePair[0]);
    }

    public static final void v(String str, String filterType) {
        kotlin.jvm.internal.j.h(filterType, "filterType");
        f00.c.g("sensor_detail", "sensor_detail_history_filter", str, H("filter_type", filterType));
    }

    public static final void w(String str) {
        f00.c.g("sensor_detail", "sensor_detail_history_view_all", str, new EventValuePair[0]);
    }

    public static final void x(String str, MsgPushSetting msgPushSetting) {
        f00.c.g("sensor_detail", "sensor_detail_notification_config", str, H("msg_push_settings", msgPushSetting));
    }

    public static final void y(String str) {
        f00.c.g("sensor_detail", "sensor_detail_open_humidity_reminder", str, new EventValuePair[0]);
    }

    public static final void z(String str) {
        f00.c.g("sensor_detail", "sensor_detail_open_temperature_reminder", str, new EventValuePair[0]);
    }
}
