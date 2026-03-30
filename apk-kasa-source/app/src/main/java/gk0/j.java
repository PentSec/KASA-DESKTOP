package gk0;

/* JADX INFO: loaded from: classes8.dex */
public final class j {
    public static int a(int i11) {
        int i12 = -1;
        while (i11 != 0) {
            i12++;
            i11 >>>= 1;
        }
        return i12;
    }

    public static int b(int i11, int i12) {
        while (true) {
            int i13 = i12;
            int i14 = i11;
            i11 = i13;
            if (i11 == 0) {
                return i14;
            }
            i12 = e(i14, i11);
        }
    }

    public static boolean c(int i11) {
        if (i11 == 0) {
            return false;
        }
        int iA = a(i11) >>> 1;
        int iD = 2;
        for (int i12 = 0; i12 < iA; i12++) {
            iD = d(iD, iD, i11);
            if (b(iD ^ 2, i11) != 1) {
                return false;
            }
        }
        return true;
    }

    public static int d(int i11, int i12, int i13) {
        int iE = e(i11, i13);
        int iE2 = e(i12, i13);
        int i14 = 0;
        if (iE2 != 0) {
            int iA = 1 << a(i13);
            while (iE != 0) {
                if (((byte) (iE & 1)) == 1) {
                    i14 ^= iE2;
                }
                iE >>>= 1;
                iE2 <<= 1;
                if (iE2 >= iA) {
                    iE2 ^= i13;
                }
            }
        }
        return i14;
    }

    public static int e(int i11, int i12) {
        if (i12 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        while (a(i11) >= a(i12)) {
            i11 ^= i12 << (a(i11) - a(i12));
        }
        return i11;
    }
}
