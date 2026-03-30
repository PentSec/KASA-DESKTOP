package yj0;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    public static String a(int i11) {
        if (i11 == 0) {
            return "qTESLA-I";
        }
        if (i11 == 1) {
            return "qTESLA-III-size";
        }
        if (i11 == 2) {
            return "qTESLA-III-speed";
        }
        if (i11 == 3) {
            return "qTESLA-p-I";
        }
        if (i11 == 4) {
            return "qTESLA-p-III";
        }
        throw new IllegalArgumentException("unknown security category: " + i11);
    }

    static int b(int i11) {
        if (i11 == 0) {
            return 1344;
        }
        if (i11 == 1) {
            return 2112;
        }
        if (i11 == 2) {
            return 2368;
        }
        if (i11 == 3) {
            return 5184;
        }
        if (i11 == 4) {
            return 12352;
        }
        throw new IllegalArgumentException("unknown security category: " + i11);
    }

    static int c(int i11) {
        if (i11 == 0) {
            return 1504;
        }
        if (i11 == 1) {
            return 2976;
        }
        if (i11 == 2) {
            return 3104;
        }
        if (i11 == 3) {
            return 14880;
        }
        if (i11 == 4) {
            return 39712;
        }
        throw new IllegalArgumentException("unknown security category: " + i11);
    }
}
