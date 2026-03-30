package o1;

import android.net.NetworkInfo;
import df0.n;

/* JADX INFO: compiled from: ConnectivityPredicate.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: compiled from: ConnectivityPredicate.java */
    class a implements n<o1.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NetworkInfo.State[] f83797a;

        a(NetworkInfo.State[] stateArr) {
            this.f83797a = stateArr;
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(o1.a aVar) throws Exception {
            for (NetworkInfo.State state : this.f83797a) {
                if (aVar.h() == state) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: o1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectivityPredicate.java */
    class C0630b implements n<o1.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int[] f83798a;

        C0630b(int[] iArr) {
            this.f83798a = iArr;
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(o1.a aVar) throws Exception {
            for (int i11 : this.f83798a) {
                if (aVar.i() == i11) {
                    return true;
                }
            }
            return false;
        }
    }

    protected static int[] a(int[] iArr) {
        int[] iArr2 = new int[iArr.length + 1];
        int i11 = 0;
        for (int i12 : iArr) {
            iArr2[i11] = i12;
            i11++;
        }
        iArr2[i11] = -1;
        return iArr2;
    }

    public static n<o1.a> b(NetworkInfo.State... stateArr) {
        return new a(stateArr);
    }

    public static n<o1.a> c(int... iArr) {
        return new C0630b(a(iArr));
    }
}
