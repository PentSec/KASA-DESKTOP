package uo;

import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import f00.EventValuePair;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationFireBaseUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000\u001a\u0006\u0010\u0005\u001a\u00020\u0003\u001a\u0006\u0010\u0006\u001a\u00020\u0003\u001a\"\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u001a\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007\u001a\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007\u001a\u0016\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f\u001a\u0006\u0010\u0012\u001a\u00020\u0003\u001a\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007\u001a\u000e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013\u001a\u0018\u0010\u0018\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0013\u001a\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013\u001a\u000e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a\u001a\u0017\u0010 \u001a\u00020\u001f*\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0082\u0004¨\u0006!"}, d2 = {"", "importantMsgCount", "categoryMsgCount", "Lpf0/j;", "f", "m", "h", "", "action", "categoryMsgType", "deviceIdMD5", "a", "msgType", "i", "c", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "l", "g", "", "on", "switchName", "n", "d", "e", "k", "Lcom/tplink/cloud/bean/push/SilentModeRule;", "rule", "j", "", "value", "Lf00/d;", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class r {
    public static final void a(String action, int i11, String str) {
        kotlin.jvm.internal.j.h(action, "action");
        if (i11 == 1) {
            f00.c.g(StreamControlType.NOTIFICATION, action, str, o("category_msg_type", "Device"));
        } else {
            f00.c.i(StreamControlType.NOTIFICATION, action, o("category_msg_type", i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? i11 != 6 ? "unknownType" : "Device Sharing" : "New Device Found" : "Firmware Update" : "Tapo" : "Tapo Care"));
        }
    }

    public static /* synthetic */ void b(String str, int i11, String str2, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            str2 = null;
        }
        a(str, i11, str2);
    }

    public static final void c(String msgType) {
        kotlin.jvm.internal.j.h(msgType, "msgType");
        f00.c.i(StreamControlType.NOTIFICATION, "notification_detail_item_click", o("msgType", msgType));
    }

    public static final void d(boolean z11) {
        f00.c.i(StreamControlType.NOTIFICATION, "device_notification_main_setting", o("on_off", f00.c.c(z11)));
    }

    public static final void e(String str, boolean z11) {
        f00.c.g(StreamControlType.NOTIFICATION, "device_notification_single_setting", str, o("on_off", f00.c.c(z11)));
    }

    public static final void f(int i11, int i12) {
        f00.c.i(StreamControlType.NOTIFICATION, "enter_notification_page", o("important_msg_count", Integer.valueOf(i11)), o("category_msg_count", Integer.valueOf(i12)));
    }

    public static final void g() {
        f00.c.i(StreamControlType.NOTIFICATION, "enter_notification_setting", new EventValuePair[0]);
    }

    public static final void h() {
        f00.c.i(StreamControlType.NOTIFICATION, "help_click", new EventValuePair[0]);
    }

    public static final void i(String action, String msgType) {
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(msgType, "msgType");
        f00.c.i(StreamControlType.NOTIFICATION, action, o("msgType", msgType));
    }

    public static final void j(SilentModeRule rule) {
        kotlin.jvm.internal.j.h(rule, "rule");
        f00.c.i(StreamControlType.NOTIFICATION, "not_disturb_detail_setting", o("rule", new SilentModeRule(null, rule.getZoneId(), rule.getStatus(), rule.getRuleId(), rule.getDayOfWeek(), rule.getStartMin(), rule.getEndMin(), rule.getExcludeDevices())));
    }

    public static final void k(boolean z11) {
        f00.c.i(StreamControlType.NOTIFICATION, "not_disturb_setting", o("on_off", f00.c.c(z11)));
    }

    public static final void l(String action, long j11) {
        kotlin.jvm.internal.j.h(action, "action");
        f00.c.i(StreamControlType.NOTIFICATION, action, o(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(j11)));
    }

    public static final void m() {
        f00.c.i(StreamControlType.NOTIFICATION, "setting_click", new EventValuePair[0]);
    }

    public static final void n(boolean z11, String switchName) {
        kotlin.jvm.internal.j.h(switchName, "switchName");
        f00.c.i(StreamControlType.NOTIFICATION, "system_notification_setting", o("switch_name", switchName), o("on_off", f00.c.c(z11)));
    }

    private static final EventValuePair o(String str, Object obj) {
        return new EventValuePair(str, obj);
    }
}
