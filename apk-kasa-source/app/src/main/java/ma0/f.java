package ma0;

import java.util.List;

/* JADX INFO: compiled from: StatisticsHistoryEntry.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f82657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f82658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f82659c;

    public f(boolean heading, long time, List<c> metrics) {
        this.f82659c = heading;
        this.f82658b = time;
        int size = metrics.size();
        size = heading ? size + 1 : size;
        Object[] objArr = new Object[size];
        int i11 = 0;
        if (heading) {
            objArr[0] = "time";
            while (i11 < metrics.size()) {
                int i12 = i11 + 1;
                objArr[i12] = metrics.get(i11).f();
                i11 = i12;
            }
        } else {
            while (i11 < size) {
                objArr[i11] = metrics.get(i11).d();
                i11++;
            }
        }
        this.f82657a = objArr;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (this.f82659c) {
            while (i11 < this.f82657a.length) {
                if (i11 > 0) {
                    sb2.append(" , ");
                }
                sb2.append(String.valueOf(this.f82657a[i11]));
                i11++;
            }
        } else {
            sb2.append(this.f82658b);
            Object[] objArr = this.f82657a;
            int length = objArr.length;
            while (i11 < length) {
                Object obj = objArr[i11];
                sb2.append(" , ");
                sb2.append(String.valueOf(obj));
                i11++;
            }
        }
        return sb2.toString();
    }
}
