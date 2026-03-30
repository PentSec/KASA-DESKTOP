package la0;

import java.util.LinkedList;

/* JADX INFO: compiled from: SenderLossList.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList<Long> f81767a = new LinkedList<>();

    public Long a() {
        Long lPoll;
        synchronized (this.f81767a) {
            lPoll = this.f81767a.poll();
        }
        return lPoll;
    }

    public void b(Long obj) {
        synchronized (this.f81767a) {
            if (!this.f81767a.contains(obj)) {
                for (int i11 = 0; i11 < this.f81767a.size(); i11++) {
                    if (obj.longValue() < this.f81767a.getFirst().longValue()) {
                        this.f81767a.add(i11, obj);
                        return;
                    }
                }
                this.f81767a.add(obj);
            }
        }
    }

    public boolean c() {
        return this.f81767a.isEmpty();
    }

    public String toString() {
        String string;
        synchronized (this.f81767a) {
            string = this.f81767a.toString();
        }
        return string;
    }
}
