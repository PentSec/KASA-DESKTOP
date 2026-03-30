package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a*\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\u0002\u001a\u0015\u0010\u000b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\nH\u0086\u0002\u001a\u001f\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000e\u0010\r\u001a)\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0012\u0010\u0014\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007\u001a\u0012\u0010\u0015\u001a\u00020\u0007*\u00020\t2\u0006\u0010\u0002\u001a\u00020\n\u001a'\u0010\u0016\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0016\u0010\u0013\u001a\n\u0010\u0017\u001a\u00020\n*\u00020\t\u001a!\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0018\u0010\r\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\b\b\u0000\u0010\u0000*\u00020\u001c*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a?\u0010!\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0016*\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u001f\"\b\b\u0001\u0010\u0000*\u00020\u001c*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0012\u0010&\u001a\u00020#*\u00020#2\u0006\u0010%\u001a\u00020$\u001a-\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u001b\u001a\n\u0010(\u001a\u00020\u0006*\u00020\u0006\u001a\u0019\u0010+\u001a\u00020**\n\u0012\u0006\b\u0001\u0012\u00020)0\u0001¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010-\u001a\u00020\u0006*\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0001¢\u0006\u0004\b-\u0010.\u001a9\u0010/\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0016*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u001f*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010 \u001a\u00028\u0001¢\u0006\u0004\b/\u0010\"\u001a%\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b0\u0010\u001e\u001a\u0010\u00101\u001a\b\u0012\u0004\u0012\u00020)0\u0019*\u00020*\u001a%\u00103\u001a\b\u0012\u0004\u0012\u00028\u000002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b3\u0010\u001e\u001a\u0010\u00104\u001a\b\u0012\u0004\u0012\u00020)02*\u00020*\u001aq\u0010A\u001a\u00028\u0000\"\f\b\u0000\u00107*\u000605j\u0002`6*\u00020\u00062\u0006\u00108\u001a\u00028\u00002\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010;\u001a\u0002092\b\b\u0002\u0010<\u001a\u0002092\b\b\u0002\u0010=\u001a\u00020\u00072\b\b\u0002\u0010>\u001a\u0002092\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000209\u0018\u00010?¢\u0006\u0004\bA\u0010B\u001aT\u00107\u001a\u00020C*\u00020\u00062\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010;\u001a\u0002092\b\b\u0002\u0010<\u001a\u0002092\b\b\u0002\u0010=\u001a\u00020\u00072\b\b\u0002\u0010>\u001a\u0002092\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000209\u0018\u00010?\u001a\u001b\u0010D\u001a\u00020)*\n\u0012\u0006\b\u0001\u0012\u00020)0\u0001H\u0007¢\u0006\u0004\bD\u0010E\"#\u0010H\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "element", "", "o", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "n", "", "", "m", "s", "([Ljava/lang/Object;)Ljava/lang/Object;", "t", FirebaseAnalytics.Param.INDEX, "v", "([Ljava/lang/Object;I)Ljava/lang/Object;", "y", "([Ljava/lang/Object;Ljava/lang/Object;)I", "x", "w", "C", "D", ExifInterface.LONGITUDE_EAST, "", "p", "([Ljava/lang/Object;I)Ljava/util/List;", "", "q", "([Ljava/lang/Object;)Ljava/util/List;", "", "destination", "r", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "", "Leg0/d;", "indices", "F", "I", "G", "", "", "K", "([Ljava/lang/Float;)[F", "L", "([Ljava/lang/Integer;)[I", "J", "N", "M", "", "P", "O", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "Lkotlin/Function1;", "transform", "z", "([ILjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lyf0/l;)Ljava/lang/Appendable;", "", "H", "([Ljava/lang/Float;)F", "u", "([Ljava/lang/Object;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/ArraysKt")
public class m extends l {
    public static final String A(int[] iArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, yf0.l<? super Integer, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.j.h(iArr, "<this>");
        kotlin.jvm.internal.j.h(separator, "separator");
        kotlin.jvm.internal.j.h(prefix, "prefix");
        kotlin.jvm.internal.j.h(postfix, "postfix");
        kotlin.jvm.internal.j.h(truncated, "truncated");
        String string = ((StringBuilder) z(iArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, lVar)).toString();
        kotlin.jvm.internal.j.g(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static /* synthetic */ String B(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, yf0.l lVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i12 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i12 & 4) == 0 ? charSequence3 : "";
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        int i13 = i11;
        if ((i12 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i12 & 32) != 0) {
            lVar = null;
        }
        return A(iArr, charSequence, charSequence5, charSequence6, i13, charSequence7, lVar);
    }

    public static <T> int C(T[] tArr, T t11) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (t11 == null) {
            int length = tArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i11 = length - 1;
                    if (tArr[length] == null) {
                        return length;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                }
            }
        } else {
            int length2 = tArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i12 = length2 - 1;
                    if (kotlin.jvm.internal.j.c(t11, tArr[length2])) {
                        return length2;
                    }
                    if (i12 < 0) {
                        break;
                    }
                    length2 = i12;
                }
            }
        }
        return -1;
    }

    public static char D(char[] cArr) {
        kotlin.jvm.internal.j.h(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T E(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static byte[] F(byte[] bArr, eg0.d indices) {
        kotlin.jvm.internal.j.h(bArr, "<this>");
        kotlin.jvm.internal.j.h(indices, "indices");
        return indices.isEmpty() ? new byte[0] : l.e(bArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    public static int[] G(int[] iArr) {
        kotlin.jvm.internal.j.h(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        kotlin.jvm.internal.j.g(iArrCopyOf, "copyOf(this, size)");
        l.j(iArrCopyOf);
        return iArrCopyOf;
    }

    public static float H(Float[] fArr) {
        kotlin.jvm.internal.j.h(fArr, "<this>");
        float fFloatValue = 0.0f;
        for (Float f11 : fArr) {
            fFloatValue += f11.floatValue();
        }
        return fFloatValue;
    }

    public static final <T> List<T> I(T[] tArr, int i11) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (!(i11 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return r.i();
        }
        int length = tArr.length;
        if (i11 >= length) {
            return N(tArr);
        }
        if (i11 == 1) {
            return q.d(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(tArr[i12]);
        }
        return arrayList;
    }

    public static final <T, C extends Collection<? super T>> C J(T[] tArr, C destination) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        kotlin.jvm.internal.j.h(destination, "destination");
        for (T t11 : tArr) {
            destination.add(t11);
        }
        return destination;
    }

    public static float[] K(Float[] fArr) {
        kotlin.jvm.internal.j.h(fArr, "<this>");
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i11 = 0; i11 < length; i11++) {
            fArr2[i11] = fArr[i11].floatValue();
        }
        return fArr2;
    }

    public static int[] L(Integer[] numArr) {
        kotlin.jvm.internal.j.h(numArr, "<this>");
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = numArr[i11].intValue();
        }
        return iArr;
    }

    public static List<Float> M(float[] fArr) {
        kotlin.jvm.internal.j.h(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? O(fArr) : q.d(Float.valueOf(fArr[0])) : r.i();
    }

    public static <T> List<T> N(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? P(tArr) : q.d(tArr[0]) : r.i();
    }

    public static final List<Float> O(float[] fArr) {
        kotlin.jvm.internal.j.h(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f11 : fArr) {
            arrayList.add(Float.valueOf(f11));
        }
        return arrayList;
    }

    public static final <T> List<T> P(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        return new ArrayList(r.f(tArr));
    }

    public static boolean m(char[] cArr, char c11) {
        kotlin.jvm.internal.j.h(cArr, "<this>");
        return w(cArr, c11) >= 0;
    }

    public static boolean n(int[] iArr, int i11) {
        kotlin.jvm.internal.j.h(iArr, "<this>");
        return x(iArr, i11) >= 0;
    }

    public static <T> boolean o(T[] tArr, T t11) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        return y(tArr, t11) >= 0;
    }

    public static <T> List<T> p(T[] tArr, int i11) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (i11 >= 0) {
            return I(tArr, eg0.g.b(tArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    public static <T> List<T> q(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        return (List) r(tArr, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C r(T[] tArr, C destination) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        kotlin.jvm.internal.j.h(destination, "destination");
        for (T t11 : tArr) {
            if (t11 != null) {
                destination.add(t11);
            }
        }
        return destination;
    }

    public static <T> T s(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return tArr[0];
    }

    public static <T> T t(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static <T> int u(T[] tArr) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        return tArr.length - 1;
    }

    public static <T> T v(T[] tArr, int i11) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        if (i11 < 0 || i11 > u(tArr)) {
            return null;
        }
        return tArr[i11];
    }

    public static final int w(char[] cArr, char c11) {
        kotlin.jvm.internal.j.h(cArr, "<this>");
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (c11 == cArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static final int x(int[] iArr, int i11) {
        kotlin.jvm.internal.j.h(iArr, "<this>");
        int length = iArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (i11 == iArr[i12]) {
                return i12;
            }
        }
        return -1;
    }

    public static <T> int y(T[] tArr, T t11) {
        kotlin.jvm.internal.j.h(tArr, "<this>");
        int i11 = 0;
        if (t11 == null) {
            int length = tArr.length;
            while (i11 < length) {
                if (tArr[i11] == null) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i11 < length2) {
            if (kotlin.jvm.internal.j.c(t11, tArr[i11])) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static final <A extends Appendable> A z(int[] iArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, yf0.l<? super Integer, ? extends CharSequence> lVar) throws IOException {
        kotlin.jvm.internal.j.h(iArr, "<this>");
        kotlin.jvm.internal.j.h(buffer, "buffer");
        kotlin.jvm.internal.j.h(separator, "separator");
        kotlin.jvm.internal.j.h(prefix, "prefix");
        kotlin.jvm.internal.j.h(postfix, "postfix");
        kotlin.jvm.internal.j.h(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (int i13 : iArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (lVar != null) {
                buffer.append(lVar.invoke(Integer.valueOf(i13)));
            } else {
                buffer.append(String.valueOf(i13));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }
}
