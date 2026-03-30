package ma0;

import java.util.Random;

/* JADX INFO: compiled from: SequenceNumber.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static long a(long seq1, long seq2) {
        long j11 = seq1 - seq2;
        return Math.abs(j11) < 1073741823 ? j11 : seq2 - seq1;
    }

    public static long b(long seq) {
        if (seq == 0) {
            return 2147483647L;
        }
        return seq - 1;
    }

    public static long c(long seq) {
        if (seq == 2147483647L) {
            return 0L;
        }
        return seq + 1;
    }

    public static long d() {
        return new Random().nextInt(1073741823) + 1;
    }

    public static long e(long seq1, long seq2) {
        return Math.abs(seq1 - seq2) < 1073741823 ? seq2 - seq1 : seq1 < seq2 ? ((seq2 - seq1) - 2147483647L) - 1 : (seq2 - seq1) + 2147483647L + 1;
    }
}
