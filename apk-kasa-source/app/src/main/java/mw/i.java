package mw;

import android.content.Context;
import android.content.Intent;
import com.tplink.iot.view.ipcamera.setting.video.VideoQualityActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: VideoQualityActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class i {
    public static final void a(Context context, String deviceIdMD5) {
        j.h(context, "context");
        j.h(deviceIdMD5, "deviceIdMD5");
        context.startActivity(new Intent(context, (Class<?>) VideoQualityActivity.class).putExtra("device_id_md5", deviceIdMD5));
    }
}
