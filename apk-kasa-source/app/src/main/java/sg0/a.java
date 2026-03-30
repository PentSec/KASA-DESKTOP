package sg0;

import androidx.databinding.library.baseAdapters.BR;
import java.lang.reflect.Field;
import java.util.HashMap;
import sk0.p;
import sk0.q;
import sk0.t;

/* JADX INFO: compiled from: ASMUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {
    protected static void a(q qVar, t tVar) {
        switch (tVar.n()) {
            case 1:
                qVar.u(BR.showDivider, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                break;
            case 2:
                qVar.u(BR.showDivider, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
                break;
            case 3:
                qVar.u(BR.showDivider, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                break;
            case 4:
                qVar.u(BR.showDivider, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                break;
            case 5:
                qVar.u(BR.showDivider, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                break;
            case 6:
                qVar.u(BR.showDivider, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                break;
            case 7:
                qVar.u(BR.showDivider, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                break;
            case 8:
                qVar.u(BR.showDivider, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                break;
        }
    }

    public static b[] b(Class<?> cls, j jVar) {
        HashMap map = new HashMap();
        if (jVar == null) {
            jVar = c.f88944a;
        }
        while (cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                String name = field.getName();
                if (!map.containsKey(name)) {
                    b bVar = new b(cls, field, jVar);
                    if (bVar.g()) {
                        map.put(name, bVar);
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return (b[]) map.values().toArray(new b[map.size()]);
    }

    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i11 = 1; i11 < length; i11++) {
            cArr[i11 + 3] = str.charAt(i11);
        }
        return new String(cArr);
    }

    public static String d(String str) {
        int length = str.length();
        char[] cArr = new char[length + 2];
        cArr[0] = 'i';
        cArr[1] = 's';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[2] = cCharAt;
        for (int i11 = 1; i11 < length; i11++) {
            cArr[i11 + 2] = str.charAt(i11);
        }
        return new String(cArr);
    }

    public static String e(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 's';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i11 = 1; i11 < length; i11++) {
            cArr[i11 + 3] = str.charAt(i11);
        }
        return new String(cArr);
    }

    public static p[] f(int i11) {
        p[] pVarArr = new p[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            pVarArr[i12] = new p();
        }
        return pVarArr;
    }
}
