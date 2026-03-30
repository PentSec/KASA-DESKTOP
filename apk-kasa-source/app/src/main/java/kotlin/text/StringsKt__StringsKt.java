package kotlin.text;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d0;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\u001a\u0016\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0005\u001a\u0012\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007\u001a\u0012\u0010\n\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007\u001a\u001c\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0000\u001a\u001c\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0000\u001a\u001c\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0000\u001a\u001c\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0000\u001a\u001c\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0000\u001a\u001a\u0010\u0016\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013\u001a\u001a\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005\u001a\u0012\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005\u001a4\u0010!\u001a\u00020\u001f*\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001fH\u0000\u001a\u001c\u0010\"\u001a\u00020\u001f*\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u001f\u001a\u001c\u0010#\u001a\u00020\u001f*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u001f\u001a&\u0010$\u001a\u00020\u0013*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f\u001a&\u0010%\u001a\u00020\u0013*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f\u001a=\u0010'\u001a\u00020\u0013*\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010(\u001aG\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0000\u0018\u00010+*\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00000)2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b,\u0010-\u001a&\u0010/\u001a\u00020\u0013*\u00020\u00052\u0006\u0010.\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f\u001a&\u00101\u001a\u00020\u0013*\u00020\u00052\u0006\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f\u001a&\u00102\u001a\u00020\u0013*\u00020\u00052\u0006\u0010.\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f\u001a&\u00103\u001a\u00020\u0013*\u00020\u00052\u0006\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f\u001a\u001f\u00104\u001a\u00020\u001f*\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u001fH\u0086\u0002\u001a?\u00108\u001a\b\u0012\u0004\u0012\u00020\u000707*\u00020\u00052\u0006\u00105\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u00109\u001aG\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000707*\u00020\u00052\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000:2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u00020\u0013H\u0002¢\u0006\u0004\b;\u0010<\u001a\u0010\u0010>\u001a\u00020=2\u0006\u00106\u001a\u00020\u0013H\u0000\u001a?\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000007*\u00020\u00052\u0012\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000:\"\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\b?\u0010@\u001a?\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00000A*\u00020\u00052\u0012\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000:\"\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\bB\u0010C\u001a0\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00000A*\u00020\u00052\n\u00105\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u00020\u0013\u001a1\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00000A*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u00106\u001a\u00020\u0013H\u0002¢\u0006\u0004\bE\u0010F\u001a\u0010\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000007*\u00020\u0005\u001a\u0010\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00000A*\u00020\u0005\"\u0015\u0010K\u001a\u00020\u0007*\u00020\u00058F¢\u0006\u0006\u001a\u0004\bI\u0010J\"\u0015\u0010N\u001a\u00020\u0013*\u00020\u00058F¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006O"}, d2 = {"", "", "", "chars", "G0", "", "F0", "Leg0/d;", "range", "s0", "r0", "delimiter", "missingDelimiterValue", "z0", "A0", "t0", "u0", "D0", "x0", "", "startIndex", "endIndex", "e0", "prefix", "suffix", "g0", "f0", "thisOffset", "other", "otherOffset", Name.LENGTH, "", "ignoreCase", "d0", "p0", "G", "R", ExifInterface.LONGITUDE_WEST, "last", "N", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lkotlin/Pair;", "I", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "char", "L", "string", "M", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LONGITUDE_EAST, "delimiters", "limit", "Lkotlin/sequences/g;", "Z", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/g;", "", "a0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/g;", "Lpf0/j;", "h0", "n0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Lkotlin/sequences/g;", "", "j0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "i0", "k0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "X", "Y", "J", "(Ljava/lang/CharSequence;)Leg0/d;", "indices", "K", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
public class StringsKt__StringsKt extends t {
    public static final String A0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(delimiter, "delimiter");
        kotlin.jvm.internal.j.h(missingDelimiterValue, "missingDelimiterValue");
        int iQ = Q(str, delimiter, 0, false, 6, null);
        if (iQ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iQ);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String B0(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return z0(str, c11, str2);
    }

    public static /* synthetic */ String C0(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return A0(str, str2, str3);
    }

    public static final String D0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(delimiter, "delimiter");
        kotlin.jvm.internal.j.h(missingDelimiterValue, "missingDelimiterValue");
        int iV = V(str, delimiter, 0, false, 6, null);
        if (iV == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iV);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static boolean E(CharSequence charSequence, CharSequence other, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(other, "other");
        if (other instanceof String) {
            if (Q(charSequence, (String) other, 0, z11, 2, null) >= 0) {
                return true;
            }
        } else if (O(charSequence, other, 0, charSequence.length(), z11, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ String E0(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return D0(str, str2, str3);
    }

    public static /* synthetic */ boolean F(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return E(charSequence, charSequence2, z11);
    }

    public static CharSequence F0(CharSequence charSequence) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean zC = b.c(charSequence.charAt(!z11 ? i11 : length));
            if (z11) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    public static final boolean G(CharSequence charSequence, CharSequence suffix, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(suffix, "suffix");
        return (!z11 && (charSequence instanceof String) && (suffix instanceof String)) ? t.q((String) charSequence, (String) suffix, false, 2, null) : d0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z11);
    }

    public static String G0(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(chars, "chars");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (!kotlin.collections.m.m(chars, str.charAt(length))) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ boolean H(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return G(charSequence, charSequence2, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Integer, String> I(CharSequence charSequence, Collection<String> collection, int i11, boolean z11, boolean z12) {
        Object next;
        Object next2;
        if (!z11 && collection.size() == 1) {
            String str = (String) CollectionsKt___CollectionsKt.e0(collection);
            int iQ = !z12 ? Q(charSequence, str, i11, false, 4, null) : V(charSequence, str, i11, false, 4, null);
            if (iQ < 0) {
                return null;
            }
            return pf0.h.a(Integer.valueOf(iQ), str);
        }
        eg0.b dVar = !z12 ? new eg0.d(eg0.g.b(i11, 0), charSequence.length()) : eg0.g.g(eg0.g.d(i11, K(charSequence)), 0);
        if (charSequence instanceof String) {
            int iA = dVar.getFirst();
            int iB = dVar.getLast();
            int iC = dVar.getStep();
            if ((iC > 0 && iA <= iB) || (iC < 0 && iB <= iA)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        if (t.u(str2, 0, (String) charSequence, iA, str2.length(), z11)) {
                            break;
                        }
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (iA == iB) {
                            break;
                        }
                        iA += iC;
                    } else {
                        return pf0.h.a(Integer.valueOf(iA), str3);
                    }
                }
            }
        } else {
            int iA2 = dVar.getFirst();
            int iB2 = dVar.getLast();
            int iC2 = dVar.getStep();
            if ((iC2 > 0 && iA2 <= iB2) || (iC2 < 0 && iB2 <= iA2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        if (d0(str4, 0, charSequence, iA2, str4.length(), z11)) {
                            break;
                        }
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (iA2 == iB2) {
                            break;
                        }
                        iA2 += iC2;
                    } else {
                        return pf0.h.a(Integer.valueOf(iA2), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final eg0.d J(CharSequence charSequence) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        return new eg0.d(0, charSequence.length() - 1);
    }

    public static int K(CharSequence charSequence) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int L(CharSequence charSequence, char c11, int i11, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        return (z11 || !(charSequence instanceof String)) ? R(charSequence, new char[]{c11}, i11, z11) : ((String) charSequence).indexOf(c11, i11);
    }

    public static final int M(CharSequence charSequence, String string, int i11, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(string, "string");
        return (z11 || !(charSequence instanceof String)) ? O(charSequence, string, i11, charSequence.length(), z11, false, 16, null) : ((String) charSequence).indexOf(string, i11);
    }

    private static final int N(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z11, boolean z12) {
        eg0.b dVar = !z12 ? new eg0.d(eg0.g.b(i11, 0), eg0.g.d(i12, charSequence.length())) : eg0.g.g(eg0.g.d(i11, K(charSequence)), eg0.g.b(i12, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iA = dVar.getFirst();
            int iB = dVar.getLast();
            int iC = dVar.getStep();
            if ((iC <= 0 || iA > iB) && (iC >= 0 || iB > iA)) {
                return -1;
            }
            while (!t.u((String) charSequence2, 0, (String) charSequence, iA, charSequence2.length(), z11)) {
                if (iA == iB) {
                    return -1;
                }
                iA += iC;
            }
            return iA;
        }
        int iA2 = dVar.getFirst();
        int iB2 = dVar.getLast();
        int iC2 = dVar.getStep();
        if ((iC2 <= 0 || iA2 > iB2) && (iC2 >= 0 || iB2 > iA2)) {
            return -1;
        }
        while (!d0(charSequence2, 0, charSequence, iA2, charSequence2.length(), z11)) {
            if (iA2 == iB2) {
                return -1;
            }
            iA2 += iC2;
        }
        return iA2;
    }

    static /* synthetic */ int O(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z11, boolean z12, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z12 = false;
        }
        return N(charSequence, charSequence2, i11, i12, z11, z12);
    }

    public static /* synthetic */ int P(CharSequence charSequence, char c11, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return L(charSequence, c11, i11, z11);
    }

    public static /* synthetic */ int Q(CharSequence charSequence, String str, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return M(charSequence, str, i11, z11);
    }

    public static final int R(CharSequence charSequence, char[] chars, int i11, boolean z11) {
        boolean z12;
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(chars, "chars");
        if (!z11 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.m.D(chars), i11);
        }
        d0 d0VarE = new eg0.d(eg0.g.b(i11, 0), K(charSequence)).iterator();
        while (d0VarE.hasNext()) {
            int iNextInt = d0VarE.nextInt();
            char cCharAt = charSequence.charAt(iNextInt);
            int length = chars.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    z12 = false;
                    break;
                }
                if (c.d(chars[i12], cCharAt, z11)) {
                    z12 = true;
                    break;
                }
                i12++;
            }
            if (z12) {
                return iNextInt;
            }
        }
        return -1;
    }

    public static final int S(CharSequence charSequence, char c11, int i11, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        return (z11 || !(charSequence instanceof String)) ? W(charSequence, new char[]{c11}, i11, z11) : ((String) charSequence).lastIndexOf(c11, i11);
    }

    public static final int T(CharSequence charSequence, String string, int i11, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(string, "string");
        return (z11 || !(charSequence instanceof String)) ? N(charSequence, string, i11, 0, z11, true) : ((String) charSequence).lastIndexOf(string, i11);
    }

    public static /* synthetic */ int U(CharSequence charSequence, char c11, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = K(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return S(charSequence, c11, i11, z11);
    }

    public static /* synthetic */ int V(CharSequence charSequence, String str, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = K(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return T(charSequence, str, i11, z11);
    }

    public static final int W(CharSequence charSequence, char[] chars, int i11, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(chars, "chars");
        if (!z11 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.m.D(chars), i11);
        }
        for (int iD = eg0.g.d(i11, K(charSequence)); -1 < iD; iD--) {
            char cCharAt = charSequence.charAt(iD);
            int length = chars.length;
            boolean z12 = false;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (c.d(chars[i12], cCharAt, z11)) {
                    z12 = true;
                    break;
                }
                i12++;
            }
            if (z12) {
                return iD;
            }
        }
        return -1;
    }

    public static final kotlin.sequences.g<String> X(CharSequence charSequence) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        return o0(charSequence, new String[]{SSLClient.NEW_LINE, "\n", "\r"}, false, 0, 6, null);
    }

    public static final List<String> Y(CharSequence charSequence) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        return SequencesKt___SequencesKt.s(X(charSequence));
    }

    private static final kotlin.sequences.g<eg0.d> Z(CharSequence charSequence, final char[] cArr, int i11, final boolean z11, int i12) {
        h0(i12);
        return new e(charSequence, i11, i12, new yf0.p<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> mo6invoke(CharSequence charSequence2, Integer num) {
                return invoke(charSequence2, num.intValue());
            }

            public final Pair<Integer, Integer> invoke(CharSequence $receiver, int i13) {
                kotlin.jvm.internal.j.h($receiver, "$this$$receiver");
                int iR = StringsKt__StringsKt.R($receiver, cArr, i13, z11);
                if (iR < 0) {
                    return null;
                }
                return pf0.h.a(Integer.valueOf(iR), 1);
            }
        });
    }

    private static final kotlin.sequences.g<eg0.d> a0(CharSequence charSequence, String[] strArr, int i11, final boolean z11, int i12) {
        h0(i12);
        final List listB = kotlin.collections.l.b(strArr);
        return new e(charSequence, i11, i12, new yf0.p<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> mo6invoke(CharSequence charSequence2, Integer num) {
                return invoke(charSequence2, num.intValue());
            }

            public final Pair<Integer, Integer> invoke(CharSequence $receiver, int i13) {
                kotlin.jvm.internal.j.h($receiver, "$this$$receiver");
                Pair pairI = StringsKt__StringsKt.I($receiver, listB, i13, z11, false);
                if (pairI != null) {
                    return pf0.h.a(pairI.getFirst(), Integer.valueOf(((String) pairI.getSecond()).length()));
                }
                return null;
            }
        });
    }

    static /* synthetic */ kotlin.sequences.g b0(CharSequence charSequence, char[] cArr, int i11, boolean z11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return Z(charSequence, cArr, i11, z11, i12);
    }

    static /* synthetic */ kotlin.sequences.g c0(CharSequence charSequence, String[] strArr, int i11, boolean z11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return a0(charSequence, strArr, i11, z11, i12);
    }

    public static final boolean d0(CharSequence charSequence, int i11, CharSequence other, int i12, int i13, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(other, "other");
        if (i12 < 0 || i11 < 0 || i11 > charSequence.length() - i13 || i12 > other.length() - i13) {
            return false;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if (!c.d(charSequence.charAt(i11 + i14), other.charAt(i12 + i14), z11)) {
                return false;
            }
        }
        return true;
    }

    public static CharSequence e0(CharSequence charSequence, int i11, int i12) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("End index (" + i12 + ") is less than start index (" + i11 + ").");
        }
        if (i12 == i11) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() - (i12 - i11));
        sb2.append(charSequence, 0, i11);
        kotlin.jvm.internal.j.g(sb2, "this.append(value, startIndex, endIndex)");
        sb2.append(charSequence, i12, charSequence.length());
        kotlin.jvm.internal.j.g(sb2, "this.append(value, startIndex, endIndex)");
        return sb2;
    }

    public static String f0(String str, CharSequence delimiter) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(delimiter, "delimiter");
        return g0(str, delimiter, delimiter);
    }

    public static final String g0(String str, CharSequence prefix, CharSequence suffix) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(prefix, "prefix");
        kotlin.jvm.internal.j.h(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !q0(str, prefix, false, 2, null) || !H(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final void h0(int i11) {
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i11).toString());
    }

    public static final List<String> i0(CharSequence charSequence, char[] delimiters, boolean z11, int i11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return k0(charSequence, String.valueOf(delimiters[0]), z11, i11);
        }
        Iterable iterableG = SequencesKt___SequencesKt.g(b0(charSequence, delimiters, 0, z11, i11, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(iterableG, 10));
        Iterator it = iterableG.iterator();
        while (it.hasNext()) {
            arrayList.add(r0(charSequence, (eg0.d) it.next()));
        }
        return arrayList;
    }

    public static final List<String> j0(CharSequence charSequence, String[] delimiters, boolean z11, int i11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (!(str.length() == 0)) {
                return k0(charSequence, str, z11, i11);
            }
        }
        Iterable iterableG = SequencesKt___SequencesKt.g(c0(charSequence, delimiters, 0, z11, i11, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(iterableG, 10));
        Iterator it = iterableG.iterator();
        while (it.hasNext()) {
            arrayList.add(r0(charSequence, (eg0.d) it.next()));
        }
        return arrayList;
    }

    private static final List<String> k0(CharSequence charSequence, String str, boolean z11, int i11) {
        h0(i11);
        int length = 0;
        int iM = M(charSequence, str, 0, z11);
        if (iM == -1 || i11 == 1) {
            return kotlin.collections.q.d(charSequence.toString());
        }
        boolean z12 = i11 > 0;
        ArrayList arrayList = new ArrayList(z12 ? eg0.g.d(i11, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM).toString());
            length = str.length() + iM;
            if (z12 && arrayList.size() == i11 - 1) {
                break;
            }
            iM = M(charSequence, str, length, z11);
        } while (iM != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List l0(CharSequence charSequence, char[] cArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return i0(charSequence, cArr, z11, i11);
    }

    public static /* synthetic */ List m0(CharSequence charSequence, String[] strArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return j0(charSequence, strArr, z11, i11);
    }

    public static final kotlin.sequences.g<String> n0(final CharSequence charSequence, String[] delimiters, boolean z11, int i11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(delimiters, "delimiters");
        return SequencesKt___SequencesKt.o(c0(charSequence, delimiters, 0, z11, i11, 2, null), new yf0.l<eg0.d, String>() { // from class: kotlin.text.StringsKt__StringsKt$splitToSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final String invoke(eg0.d it) {
                kotlin.jvm.internal.j.h(it, "it");
                return StringsKt__StringsKt.r0(charSequence, it);
            }
        });
    }

    public static /* synthetic */ kotlin.sequences.g o0(CharSequence charSequence, String[] strArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return n0(charSequence, strArr, z11, i11);
    }

    public static final boolean p0(CharSequence charSequence, CharSequence prefix, boolean z11) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(prefix, "prefix");
        return (!z11 && (charSequence instanceof String) && (prefix instanceof String)) ? t.C((String) charSequence, (String) prefix, false, 2, null) : d0(charSequence, 0, prefix, 0, prefix.length(), z11);
    }

    public static /* synthetic */ boolean q0(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return p0(charSequence, charSequence2, z11);
    }

    public static final String r0(CharSequence charSequence, eg0.d range) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        kotlin.jvm.internal.j.h(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.getEndInclusive().intValue() + 1).toString();
    }

    public static String s0(String str, eg0.d range) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(range, "range");
        String strSubstring = str.substring(range.getStart().intValue(), range.getEndInclusive().intValue() + 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String t0(String str, char c11, String missingDelimiterValue) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(missingDelimiterValue, "missingDelimiterValue");
        int iP = P(str, c11, 0, false, 6, null);
        if (iP == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iP + 1, str.length());
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String u0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(delimiter, "delimiter");
        kotlin.jvm.internal.j.h(missingDelimiterValue, "missingDelimiterValue");
        int iQ = Q(str, delimiter, 0, false, 6, null);
        if (iQ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iQ + delimiter.length(), str.length());
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String v0(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return t0(str, c11, str2);
    }

    public static /* synthetic */ String w0(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return u0(str, str2, str3);
    }

    public static String x0(String str, char c11, String missingDelimiterValue) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(missingDelimiterValue, "missingDelimiterValue");
        int iU = U(str, c11, 0, false, 6, null);
        if (iU == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iU + 1, str.length());
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String y0(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return x0(str, c11, str2);
    }

    public static final String z0(String str, char c11, String missingDelimiterValue) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(missingDelimiterValue, "missingDelimiterValue");
        int iP = P(str, c11, 0, false, 6, null);
        if (iP == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iP);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
