package kotlin.text;

import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StringNumberConversions.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "", "k", "(Ljava/lang/String;)Ljava/lang/Integer;", "radix", "l", "(Ljava/lang/String;I)Ljava/lang/Integer;", "", "m", "(Ljava/lang/String;)Ljava/lang/Long;", "n", "(Ljava/lang/String;I)Ljava/lang/Long;", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
public class s extends r {
    public static Integer k(String str) {
        kotlin.jvm.internal.j.h(str, "<this>");
        return l(str, 10);
    }

    public static final Integer l(String str, int i11) {
        boolean z11;
        int i12;
        int i13;
        kotlin.jvm.internal.j.h(str, "<this>");
        b.a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i14 = 0;
        char cCharAt = str.charAt(0);
        int i15 = -2147483647;
        if (kotlin.jvm.internal.j.j(cCharAt, 48) < 0) {
            i12 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i15 = Integer.MIN_VALUE;
                z11 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z11 = false;
            }
        } else {
            z11 = false;
            i12 = 0;
        }
        int i16 = -59652323;
        while (i12 < length) {
            int iB = b.b(str.charAt(i12), i11);
            if (iB < 0) {
                return null;
            }
            if ((i14 < i16 && (i16 != -59652323 || i14 < (i16 = i15 / i11))) || (i13 = i14 * i11) < i15 + iB) {
                return null;
            }
            i14 = i13 - iB;
            i12++;
        }
        return z11 ? Integer.valueOf(i14) : Integer.valueOf(-i14);
    }

    public static Long m(String str) {
        kotlin.jvm.internal.j.h(str, "<this>");
        return n(str, 10);
    }

    public static final Long n(String str, int i11) {
        boolean z11;
        kotlin.jvm.internal.j.h(str, "<this>");
        b.a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        long j11 = -9223372036854775807L;
        if (kotlin.jvm.internal.j.j(cCharAt, 48) < 0) {
            z11 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j11 = Long.MIN_VALUE;
                i12 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z11 = false;
                i12 = 1;
            }
        } else {
            z11 = false;
        }
        long j12 = -256204778801521550L;
        long j13 = 0;
        long j14 = -256204778801521550L;
        while (i12 < length) {
            int iB = b.b(str.charAt(i12), i11);
            if (iB < 0) {
                return null;
            }
            if (j13 < j14) {
                if (j14 == j12) {
                    j14 = j11 / ((long) i11);
                    if (j13 < j14) {
                    }
                }
                return null;
            }
            long j15 = j13 * ((long) i11);
            long j16 = iB;
            if (j15 < j11 + j16) {
                return null;
            }
            j13 = j15 - j16;
            i12++;
            j12 = -256204778801521550L;
        }
        return z11 ? Long.valueOf(j13) : Long.valueOf(-j13);
    }
}
