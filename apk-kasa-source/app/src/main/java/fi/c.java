package fi;

import android.content.Context;
import android.media.SoundPool;
import com.tplink.hellotp.util.r;
import java.util.HashMap;
import java.util.Map;
import x7.i;

/* JADX INFO: compiled from: TPSoundPool.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f76040d = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f76041a = i.u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Integer, Integer> f76043c = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SoundPool f76042b = new SoundPool(1, 3, 100);

    public c(Context context) {
    }

    public void a(int i11) {
        SoundPool soundPool = this.f76042b;
        if (soundPool == null) {
            return;
        }
        this.f76043c.put(Integer.valueOf(i11), Integer.valueOf(soundPool.load(i.e(), i11, 1)));
    }

    public void b(int i11) {
        if (this.f76042b == null) {
            return;
        }
        Integer num = this.f76043c.get(Integer.valueOf(i11));
        if (num != null) {
            this.f76042b.play(num.intValue(), 1.0f, 1.0f, 1, 0, 1.0f);
        } else {
            r.b(f76040d, "Sound not loaded");
        }
    }

    public void c() {
        SoundPool soundPool = this.f76042b;
        if (soundPool != null) {
            soundPool.release();
            this.f76042b = null;
        }
    }
}
