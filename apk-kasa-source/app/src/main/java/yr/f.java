package yr;

import java.util.List;

/* JADX INFO: compiled from: UsageUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {
    public static int a(List<Integer> list) {
        int iIntValue = 0;
        if (list == null) {
            return 0;
        }
        for (int i11 = 23; i11 < 30; i11++) {
            iIntValue += list.get(i11).intValue();
        }
        return iIntValue;
    }
}
