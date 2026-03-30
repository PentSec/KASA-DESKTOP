package g1;

import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.constraint.FieldConstraints;
import com.cronutils.model.field.value.SpecialChar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FieldConstraintsBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Integer> f76269a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, Integer> f76270b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f76271c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f76272d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<SpecialChar> f76273e;

    /* JADX INFO: renamed from: g1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FieldConstraintsBuilder.java */
    static /* synthetic */ class C0493a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76274a;

        static {
            int[] iArr = new int[CronFieldName.values().length];
            f76274a = iArr;
            try {
                iArr[CronFieldName.SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76274a[CronFieldName.MINUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76274a[CronFieldName.HOUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76274a[CronFieldName.DAY_OF_WEEK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76274a[CronFieldName.DAY_OF_MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76274a[CronFieldName.MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f76274a[CronFieldName.DAY_OF_YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private a() {
        HashSet hashSet = new HashSet();
        this.f76273e = hashSet;
        hashSet.add(SpecialChar.NONE);
    }

    private static Map<String, Integer> g() {
        HashMap map = new HashMap();
        map.put("MON", 1);
        map.put("TUE", 2);
        map.put("WED", 3);
        map.put("THU", 4);
        map.put("FRI", 5);
        map.put("SAT", 6);
        map.put("SUN", 7);
        return map;
    }

    public static a i() {
        return new a();
    }

    private static Map<String, Integer> j() {
        HashMap map = new HashMap();
        map.put("JAN", 1);
        map.put("FEB", 2);
        map.put("MAR", 3);
        map.put("APR", 4);
        map.put("MAY", 5);
        map.put("JUN", 6);
        map.put("JUL", 7);
        map.put("AUG", 8);
        map.put("SEP", 9);
        map.put("OCT", 10);
        map.put("NOV", 11);
        map.put("DEC", 12);
        return map;
    }

    public a a() {
        this.f76273e.add(SpecialChar.HASH);
        return this;
    }

    public a b() {
        this.f76273e.add(SpecialChar.L);
        return this;
    }

    public a c() {
        this.f76273e.add(SpecialChar.LW);
        return this;
    }

    public a d() {
        this.f76273e.add(SpecialChar.QUESTION_MARK);
        return this;
    }

    public a e() {
        this.f76273e.add(SpecialChar.W);
        return this;
    }

    public FieldConstraints f() {
        return new FieldConstraints(this.f76269a, this.f76270b, this.f76273e, this.f76271c, this.f76272d);
    }

    public a h(CronFieldName cronFieldName) {
        switch (C0493a.f76274a[cronFieldName.ordinal()]) {
            case 1:
            case 2:
                this.f76272d = 59;
                break;
            case 3:
                this.f76272d = 23;
                break;
            case 4:
                this.f76269a = g();
                this.f76272d = 6;
                break;
            case 5:
                this.f76271c = 1;
                this.f76272d = 31;
                break;
            case 6:
                this.f76269a = j();
                this.f76271c = 1;
                this.f76272d = 12;
                break;
            case 7:
                this.f76271c = 1;
                this.f76272d = 366;
                break;
        }
        return this;
    }

    public a k(int i11, int i12) {
        this.f76270b.put(Integer.valueOf(i11), Integer.valueOf(i12));
        return this;
    }

    public a l(int i11) {
        if (i11 > 0 || this.f76272d < this.f76269a.size()) {
            for (Map.Entry<String, Integer> entry : this.f76269a.entrySet()) {
                int iIntValue = entry.getValue().intValue() + i11;
                int i12 = this.f76272d;
                if (iIntValue > i12) {
                    iIntValue -= this.f76269a.size();
                } else {
                    int i13 = this.f76271c;
                    if (iIntValue < i13) {
                        iIntValue += i13 - i12;
                    }
                }
                this.f76269a.put(entry.getKey(), Integer.valueOf(iIntValue));
            }
        }
        return this;
    }

    public a m(int i11, int i12) {
        this.f76271c = i11;
        this.f76272d = i12;
        return this;
    }
}
