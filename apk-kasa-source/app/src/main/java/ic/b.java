package ic;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.hellotp.util.r;

/* JADX INFO: compiled from: VideoSummaryConfigPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f78113a = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f78114b = b.class.getSimpleName() + ".KEY_VIDEO_SUMMARY_START_TIME";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Integer f78115c = 1200;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static SharedPreferences f78116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f78117e;

    private b(Context context) {
        f78116d = context.getApplicationContext().getSharedPreferences("video_summary_config_pref_file", 0);
    }

    public static b b(Context context) {
        if (f78117e == null) {
            f78117e = new b(context);
        }
        return f78117e;
    }

    @NonNull
    public Integer a() {
        try {
            return Integer.valueOf(f78116d.getInt(f78114b, f78115c.intValue()));
        } catch (Exception e11) {
            r.b(f78113a, Log.getStackTraceString(e11));
            return f78115c;
        }
    }

    public boolean c(Integer num) {
        if (num == null) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = f78116d.edit();
            editorEdit.putInt(f78114b, num.intValue());
            return editorEdit.commit();
        } catch (Exception e11) {
            r.b(f78113a, Log.getStackTraceString(e11));
            return false;
        }
    }
}
