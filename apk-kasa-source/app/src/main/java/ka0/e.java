package ka0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import ma0.j;

/* JADX INFO: compiled from: ReceiverLossList.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PriorityBlockingQueue<f> f80718a = new PriorityBlockingQueue<>(32);

    public List<Long> a(long RTT, boolean doFeedback) {
        ArrayList arrayList = new ArrayList();
        f[] fVarArr = (f[]) this.f80718a.toArray(new f[0]);
        Arrays.sort(fVarArr);
        for (f fVar : fVarArr) {
            if (j.a() - fVar.d() > fVar.c() * RTT) {
                arrayList.add(Long.valueOf(fVar.f()));
                if (doFeedback) {
                    fVar.b();
                }
            }
        }
        return arrayList;
    }

    public f b() {
        return this.f80718a.peek();
    }

    public void c(f entry) {
        synchronized (this.f80718a) {
            if (!this.f80718a.contains(entry)) {
                this.f80718a.add(entry);
            }
        }
    }

    public void d(long seqNo) {
        this.f80718a.remove(new f(seqNo));
    }

    public String toString() {
        return this.f80718a.toString();
    }
}
