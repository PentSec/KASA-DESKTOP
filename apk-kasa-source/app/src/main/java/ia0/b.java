package ia0;

import java.util.List;

/* JADX INFO: compiled from: CongestionControl.java */
/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void a(long ackSeqno);

    long b();

    double c();

    long d();

    double e();

    void f(List<Integer> lossInfo);

    long g();

    void h(long rtt, long rttVar);

    void i(long rate, long linkCapacity);

    void init();
}
