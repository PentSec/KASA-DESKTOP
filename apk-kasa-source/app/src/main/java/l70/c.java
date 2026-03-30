package l70;

/* JADX INFO: compiled from: DateUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static String a() {
        return Long.toString(System.currentTimeMillis());
    }

    public static boolean b(String str, String str2, int i11) {
        try {
            long j11 = Long.parseLong(str2) - Long.parseLong(str);
            long j12 = j11 / 86400000;
            long j13 = j11 - (86400000 * j12);
            long j14 = (j13 - ((j13 / 3600000) * 3600000)) / 60000;
            return j12 >= ((long) i11);
        } catch (Exception e11) {
            g.a("url存储时间计算出错了\n" + e11.getMessage());
            return true;
        }
    }
}
