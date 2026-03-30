package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _ArraysJvm.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001aS\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0011\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016\u001a&\u0010\u0018\u001a\u00020\u0014*\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006\u001a\n\u0010\u0019\u001a\u00020\u0014*\u00020\u0017\u001a\u001f\u0010\u001a\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001f\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010\u001e\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u001cj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u001d¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "", "b", "([Ljava/lang/Object;)Ljava/util/List;", "destination", "", "destinationOffset", "startIndex", "endIndex", "c", "([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;", "fromIndex", "toIndex", "f", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "", "e", "([BII)[B", "element", "Lpf0/j;", "h", "([Ljava/lang/Object;Ljava/lang/Object;II)V", "", "g", "j", "k", "([Ljava/lang/Object;)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "l", "([Ljava/lang/Object;Ljava/util/Comparator;)V", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/ArraysKt")
public class l extends k {
    public static <T> List<T> b(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        List<T> listA = n.a(tArr);
        kotlin.jvm.internal.j.g(listA, "asList(this)");
        return listA;
    }

    public static <T> T[] c(T[] tArr, T[] destination, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        kotlin.jvm.internal.j.h(destination, "destination");
        System.arraycopy(tArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    public static /* synthetic */ Object[] d(Object[] objArr, Object[] objArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = objArr.length;
        }
        return c(objArr, objArr2, i11, i12, i13);
    }

    public static final byte[] e(byte[] bArr, int i11, int i12) {
        kotlin.jvm.internal.j.h(bArr, "<this>");
        j.a(i12, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12);
        kotlin.jvm.internal.j.g(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return bArrCopyOfRange;
    }

    public static <T> T[] f(T[] tArr, int i11, int i12) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        j.a(i12, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i11, i12);
        kotlin.jvm.internal.j.g(tArr2, "copyOfRange(this, fromIndex, toIndex)");
        return tArr2;
    }

    public static void g(int[] iArr, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.h(iArr, "<this>");
        Arrays.fill(iArr, i12, i13, i11);
    }

    public static <T> void h(T[] tArr, T t11, int i11, int i12) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        Arrays.fill(tArr, i11, i12, t11);
    }

    public static /* synthetic */ void i(Object[] objArr, Object obj, int i11, int i12, int i13, Object obj2) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = objArr.length;
        }
        h(objArr, obj, i11, i12);
    }

    public static final void j(int[] iArr) {
        kotlin.jvm.internal.j.h(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static final <T> void k(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    public static <T> void l(T[] tArr, Comparator<? super T> comparator) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        kotlin.jvm.internal.j.h(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
