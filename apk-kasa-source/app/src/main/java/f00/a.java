package f00;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;

/* JADX INFO: compiled from: AppDataFirebaseUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a() {
        c.l("app_data", "app_startup", new EventValuePair[0]);
    }

    public static void b(long j11, long j12) {
        c.i("app_data", "foreground_time", new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(j11 - j12)));
    }

    public static void c(boolean z11) {
        c.i("app_data", "privacy_switch", new EventValuePair("status", c.c(z11)));
    }
}
