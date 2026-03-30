package q3;

import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: WebvttSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class k implements h3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<e> f86973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f86974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f86975c;

    public k(List<e> cueInfos) {
        this.f86973a = Collections.unmodifiableList(new ArrayList(cueInfos));
        this.f86974b = new long[cueInfos.size() * 2];
        for (int i11 = 0; i11 < cueInfos.size(); i11++) {
            e eVar = cueInfos.get(i11);
            int i12 = i11 * 2;
            long[] jArr = this.f86974b;
            jArr[i12] = eVar.f86944b;
            jArr[i12 + 1] = eVar.f86945c;
        }
        long[] jArr2 = this.f86974b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f86975c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(e eVar, e eVar2) {
        return Long.compare(eVar.f86944b, eVar2.f86944b);
    }

    @Override // h3.e
    public long a(int index) {
        com.google.android.exoplayer2.util.a.a(index >= 0);
        com.google.android.exoplayer2.util.a.a(index < this.f86975c.length);
        return this.f86975c[index];
    }

    @Override // h3.e
    public int b() {
        return this.f86975c.length;
    }

    @Override // h3.e
    public int c(long timeUs) {
        int iE = s0.e(this.f86975c, timeUs, false, false);
        if (iE < this.f86975c.length) {
            return iE;
        }
        return -1;
    }

    @Override // h3.e
    public List<h3.a> d(long timeUs) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < this.f86973a.size(); i11++) {
            long[] jArr = this.f86974b;
            int i12 = i11 * 2;
            if (jArr[i12] <= timeUs && timeUs < jArr[i12 + 1]) {
                e eVar = this.f86973a.get(i11);
                h3.a aVar = eVar.f86943a;
                if (aVar.f76986e == -3.4028235E38f) {
                    arrayList2.add(eVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: q3.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return k.f((e) obj, (e) obj2);
            }
        });
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            arrayList.add(((e) arrayList2.get(i13)).f86943a.a().h((-1) - i13, 1).a());
        }
        return arrayList;
    }
}
