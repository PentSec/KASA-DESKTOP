package uo;

import android.text.TextUtils;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpmediastatistics.SSLClient;
import f00.EventValuePair;
import java.math.BigDecimal;
import java.util.Calendar;

/* JADX INFO: compiled from: CameraMainFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {
    public static void A() {
        f00.c.e("memory", "share_click", null, new EventValuePair[0]);
    }

    public static void B(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("sound_status", z11 ? "on" : "off");
        f00.c.e("camera_preview", "sound_click", str, eventValuePairArr);
    }

    public static void C(String str, boolean z11) {
        f00.c.e("detail", "speaker_click", str, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void D(String str, double d11) {
        f00.c.e("detail", "talk_end", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Double.valueOf(a(d11))));
    }

    public static void E(String str) {
        f00.c.e("detail", "reach_max_count_of_viewer_live", str, new EventValuePair[0]);
    }

    public static void F(String str) {
        f00.c.e("detail", "reach_max_count_of_viewer_playback", str, new EventValuePair[0]);
    }

    public static void G(String str, double d11) {
        f00.c.e("detail", "voice_call_end", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Double.valueOf(a(d11))));
    }

    public static void H(String str, boolean z11) {
        f00.c.e("detail", "voice_call_mute_click", str, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void I(String str, boolean z11) {
        f00.c.e("detail", "voice_call_speaker_click", str, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    private static double a(double d11) {
        return new BigDecimal(d11).setScale(2, 4).doubleValue();
    }

    private static com.google.gson.j b() {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", "SMART.IPCAMERA");
        return jVar;
    }

    public static void c() {
        f00.c.i("away_mode", "start_away_mode", new EventValuePair("device_info", b()));
    }

    public static void d(String str, int i11) {
        f00.c.e("detail", "statistics_power", str, new EventValuePair("battery_electric_quantity", Integer.valueOf(i11)));
    }

    public static void e(String str) {
        f00.c.e("detail", "change_live_view", str, new EventValuePair[0]);
    }

    public static void f(String str, double d11) {
        f00.c.e("detail", "change_microphone", str, new EventValuePair("volume", Double.valueOf(a(d11))));
    }

    public static void g(String str) {
        f00.c.e("detail", "change_quality", str, new EventValuePair[0]);
    }

    public static void h(String str, String str2) {
        f00.c.e("detail", "change_quality_setting", str, new EventValuePair("quality", str2));
    }

    public static void i(String str, double d11) {
        f00.c.e("detail", "change_speaker", str, new EventValuePair("volume", Double.valueOf(d11)));
    }

    public static void j(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("white_lamp_on", z11 ? "on" : "off");
        f00.c.e("detail", "change_white_lamp_status", str, eventValuePairArr);
    }

    public static void k(String str) {
        f00.c.e("detail", "cruise_click", str, new EventValuePair[0]);
    }

    public static void l(String str) {
        f00.c.e("detail", "cruise_stop", str, new EventValuePair[0]);
    }

    public static void m(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        f00.c.e("detail", "enter_privacy_mode", str, new EventValuePair("time", calendar.get(11) + SSLClient.COLON + calendar.get(12) + SSLClient.COLON + calendar.get(13)));
    }

    public static void n() {
        f00.c.i("home_mode", "start_home_mode", new EventValuePair("device_info", b()));
    }

    public static void o(String str) {
        f00.c.e("detail", "joystick_click", str, new EventValuePair[0]);
    }

    public static void p(String str, double d11, BitStreamType bitStreamType, String str2, boolean z11, boolean z12, String str3) {
        if (d11 < 0.0d) {
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = BitStreamType.MINOR_VGA.equals(bitStreamType) ? "lq" : "hq";
        }
        f00.c.e("detail", "live_end", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Double.valueOf(a(d11))), new EventValuePair("quality", str3), new EventValuePair("connect_type", str2), new EventValuePair("screen_type", z11 ? "fourscreen" : z12 ? "fullscreen" : "portrait"));
    }

    public static void q(String str) {
        f00.c.e("camera_preview", "manage_click", str, new EventValuePair[0]);
    }

    public static void r(String str) {
        f00.c.e("detail", "mark_succeed", str, new EventValuePair[0]);
    }

    public static void s(String str) {
        f00.c.e("camera_preview", "play_click", str, new EventValuePair[0]);
    }

    public static void t(String str, double d11, String str2) {
        f00.c.e("detail", "playback_end", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Double.valueOf(a(d11))), new EventValuePair("connect_type", str2));
    }

    public static void u() {
        f00.c.i("camera_preview", "change_mode_success", new EventValuePair("device_info", b()));
    }

    public static void v(String str, double d11, String str2) {
        if (d11 < 0.0d) {
            return;
        }
        f00.c.e("camera_preview", "preview_end", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Double.valueOf(a(d11))), new EventValuePair("connect_type", str2));
    }

    public static void w(String str) {
        f00.c.e("detail", "record_click", str, new EventValuePair[0]);
    }

    public static void x(String str) {
        f00.c.e("detail", "resume_play", str, new EventValuePair[0]);
    }

    public static void y(String str) {
        f00.c.e("detail", "screenshot_click", str, new EventValuePair[0]);
    }

    public static void z(String str) {
        f00.c.e("detail", "sdcard_user_count", str, new EventValuePair[0]);
    }
}
