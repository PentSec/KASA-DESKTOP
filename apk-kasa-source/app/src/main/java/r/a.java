package r;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: CancelableCountDownLatch.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends CountDownLatch {
    public a(int i11) {
        super(i11);
    }

    public void a() {
        while (getCount() > 0) {
            countDown();
        }
    }
}
