package w10;

import java.util.Random;

/* JADX INFO: compiled from: RandomUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static String a(int i11) {
        Random random = new Random();
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            if (random.nextInt(2) == 0) {
                sb2.append(Character.toString(Character.toChars(random.nextInt(26) + (random.nextInt(2) == 0 ? 65 : 97))[0]));
            } else {
                sb2.append(String.valueOf(random.nextInt(10)));
            }
        }
        return sb2.toString();
    }
}
