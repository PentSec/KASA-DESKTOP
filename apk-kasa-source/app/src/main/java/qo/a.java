package qo;

import com.tplink.iot.Utils.iot.m;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: PlaybackResUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static int a(int i11) {
        switch (i11) {
            case 3:
            case 4:
            case 5:
                return 4;
            case 6:
            case 8:
            case 9:
            case 15:
            case 16:
                return 3;
            case 7:
            case 11:
            case 12:
            case 13:
            case 14:
            case 19:
                return 2;
            case 10:
            case 17:
            case 18:
                return 5;
            default:
                return 1;
        }
    }

    public static int b(int i11) {
        switch (i11) {
            case 2:
            default:
                return 2131233761;
            case 3:
                return 2131233767;
            case 4:
                return 2131233758;
            case 5:
                return 2131233753;
            case 6:
                return 2131233764;
            case 7:
                return 2131233754;
            case 8:
                return 2131233768;
            case 9:
                return 2131233765;
            case 10:
                return 0;
            case 11:
                return 2131233755;
            case 12:
                return 2131233759;
            case 13:
                return 2131233757;
            case 14:
            case 19:
                return 2131233766;
            case 15:
                return R.drawable.ic_playback_package_down;
            case 16:
                return R.drawable.ic_playback_package_up;
            case 17:
                return R.drawable.ic_playback_miss_ring;
            case 18:
                return R.drawable.ic_playback_answered_ring;
        }
    }

    public static int c(int i11, String str) {
        switch (i11) {
            case 3:
                return R.string.setting_video_tampering;
            case 4:
                return R.string.setting_line_crossing;
            case 5:
                return R.string.setting_area_intrusion;
            case 6:
                return R.string.tapo_care_person_detection;
            case 7:
                return R.string.camera_baby_crying;
            case 8:
                return R.string.setting_video_vehicle;
            case 9:
                return vv.c.N(m.p(str)) ? R.string.ai_detection_animal_detection : R.string.setting_video_pet;
            case 10:
                return R.string.event_log_rang;
            case 11:
                return R.string.ai_bark_detection;
            case 12:
                return R.string.ai_meow_detection;
            case 13:
                return R.string.ai_glass_detection;
            case 14:
                return R.string.ai_smoke_alarm_detection;
            case 15:
                return R.string.delivery_package_detection;
            case 16:
                return R.string.pickup_package_detection;
            case 17:
                return R.string.doorbell_missed_ring;
            case 18:
                return R.string.doorbell_answered_ring;
            case 19:
                return R.string.doorbell_theft_detection;
            default:
                return R.string.play_back_motion_detection;
        }
    }
}
