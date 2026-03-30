package r40;

import java.math.BigDecimal;
import java.util.Arrays;

/* JADX INFO: compiled from: VideoFramePerSecondThread.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f87650b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f87649a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87651c = 0;

    public d() {
        new Thread(this).start();
    }

    private int c(int[] frameWindows) {
        if (frameWindows == null) {
            return 0;
        }
        int i11 = 0;
        for (int i12 : frameWindows) {
            if (i12 >= 0) {
                i11 += i12;
            }
        }
        return i11 / frameWindows.length;
    }

    private boolean d(int[] frameWindows) {
        if (frameWindows == null) {
            return false;
        }
        for (int i11 : frameWindows) {
            if (i11 < 0) {
                return false;
            }
        }
        return true;
    }

    public void a(int frame) {
        this.f87651c += frame;
    }

    public void b() {
        this.f87649a = false;
        this.f87650b = null;
    }

    public void e(a framePerSecondCallback) {
        this.f87650b = framePerSecondCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArr = new int[8];
        Arrays.fill(iArr, -1);
        int i11 = 0;
        int i12 = 0;
        while (this.f87649a) {
            try {
                Thread.sleep(1000L);
                int iIntValue = new BigDecimal(this.f87651c - i11).setScale(1, 4).intValue();
                i11 = this.f87651c;
                iArr[i12] = iIntValue;
                i12 = (i12 + 1) % 8;
                if (d(iArr)) {
                    int iC = c(iArr);
                    a aVar = this.f87650b;
                    if (aVar != null) {
                        aVar.w(iC);
                    }
                }
            } catch (InterruptedException unused) {
                b();
            }
        }
    }
}
