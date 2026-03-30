package j4;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReedSolomonEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f79860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f79861b;

    public c(a aVar) {
        this.f79860a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f79861b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    private b a(int i11) {
        if (i11 >= this.f79861b.size()) {
            List<b> list = this.f79861b;
            b bVarG = list.get(list.size() - 1);
            for (int size = this.f79861b.size(); size <= i11; size++) {
                a aVar = this.f79860a;
                bVarG = bVarG.g(new b(aVar, new int[]{1, aVar.c((size - 1) + aVar.d())}));
                this.f79861b.add(bVarG);
            }
        }
        return this.f79861b.get(i11);
    }

    public void b(int[] iArr, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i11;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        b bVarA = a(i11);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrD = new b(this.f79860a, iArr2).h(i11, 1).b(bVarA)[1].d();
        int length2 = i11 - iArrD.length;
        for (int i12 = 0; i12 < length2; i12++) {
            iArr[length + i12] = 0;
        }
        System.arraycopy(iArrD, 0, iArr, length + length2, iArrD.length);
    }
}
