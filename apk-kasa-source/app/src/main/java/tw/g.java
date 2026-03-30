package tw;

import android.content.Context;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.os.Vibrator;
import com.tplink.libbaseui.base.core.AppContext;

/* JADX INFO: compiled from: NotificationSoundManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f90236c = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Ringtone f90237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vibrator f90238b;

    public static g a() {
        return f90236c;
    }

    public void b(Context context) {
        Ringtone ringtone = this.f90237a;
        if (ringtone != null) {
            ringtone.isPlaying();
        }
    }

    public void c(Context context) {
        try {
            Ringtone ringtone = RingtoneManager.getRingtone(context, RingtoneManager.getDefaultUri(2));
            if (ringtone == null) {
                return;
            }
            try {
                if (z70.b.b()) {
                    AudioManager audioManager = (AudioManager) AppContext.f64084c.getSystemService("audio");
                    ringtone.setVolume((float) ((((double) audioManager.getStreamVolume(5)) * 1.0d) / ((double) audioManager.getStreamMaxVolume(5))));
                }
            } catch (Exception unused) {
                qb0.a.d("NotificationSoundManager", "play notification set Volume error");
            }
            ringtone.play();
        } catch (Exception unused2) {
            qb0.a.d("NotificationSoundManager", "play notification error");
        }
    }

    public void d() {
        Ringtone ringtone = this.f90237a;
        if (ringtone != null && ringtone.isPlaying()) {
            this.f90237a.stop();
        }
        Vibrator vibrator = this.f90238b;
        if (vibrator != null) {
            vibrator.cancel();
        }
    }
}
