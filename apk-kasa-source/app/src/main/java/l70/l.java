package l70;

import android.os.CountDownTimer;
import com.tplink.libtpinappmessaging.model.IAMException;

/* JADX INFO: compiled from: SplashLoadTimer.java */
/* JADX INFO: loaded from: classes6.dex */
public class l extends CountDownTimer {
    public l(int i11) {
        super(((long) i11) * 1000, 1000L);
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        i.g(new IAMException(-2, "splash time out"));
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j11) {
    }
}
