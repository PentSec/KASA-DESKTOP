package h7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/* JADX INFO: compiled from: Graph.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer>[] f77056b;

    public a(int i11) {
        this.f77055a = i11;
        this.f77056b = new ArrayList[i11];
        for (int i12 = 0; i12 < this.f77055a; i12++) {
            this.f77056b[i12] = new ArrayList();
        }
    }

    public void a(int i11, int i12) {
        this.f77056b[i11].add(Integer.valueOf(i12));
    }

    public Vector<Integer> b() {
        int[] iArr = new int[this.f77055a];
        int i11 = 0;
        for (int i12 = 0; i12 < this.f77055a; i12++) {
            Iterator it = ((ArrayList) this.f77056b[i12]).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                iArr[iIntValue] = iArr[iIntValue] + 1;
            }
        }
        LinkedList linkedList = new LinkedList();
        for (int i13 = 0; i13 < this.f77055a; i13++) {
            if (iArr[i13] == 0) {
                linkedList.add(Integer.valueOf(i13));
            }
        }
        Vector<Integer> vector = new Vector<>();
        while (!linkedList.isEmpty()) {
            int iIntValue2 = ((Integer) linkedList.poll()).intValue();
            vector.add(Integer.valueOf(iIntValue2));
            Iterator<Integer> it2 = this.f77056b[iIntValue2].iterator();
            while (it2.hasNext()) {
                int iIntValue3 = it2.next().intValue();
                int i14 = iArr[iIntValue3] - 1;
                iArr[iIntValue3] = i14;
                if (i14 == 0) {
                    linkedList.add(Integer.valueOf(iIntValue3));
                }
            }
            i11++;
        }
        if (i11 == this.f77055a) {
            return vector;
        }
        throw new IllegalStateException("Exists a cycle in the graph");
    }
}
