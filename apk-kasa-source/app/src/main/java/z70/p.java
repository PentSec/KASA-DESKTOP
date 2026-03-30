package z70;

/* JADX INFO: compiled from: DisplayFormatUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class p {
    public static String a(long j11) {
        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (j11 / 3600)), Integer.valueOf((int) ((j11 / 60) % 60)), Integer.valueOf((int) (j11 % 60)));
    }
}
