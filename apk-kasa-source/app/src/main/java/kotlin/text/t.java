package kotlin.text;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.d0;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0006\u001a \u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001a$\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001a$\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001a\u001c\u0010\r\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001a$\u0010\u0010\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001a\u001c\u0010\u0012\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001a\u001c\u0010\u0013\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001a\n\u0010\u0015\u001a\u00020\u0002*\u00020\u0014\u001a4\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u0002¨\u0006\u001a"}, d2 = {"", "other", "", "ignoreCase", "r", "", "oldChar", "newChar", "v", "oldValue", "newValue", "w", "prefix", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "startIndex", "z", "suffix", "p", "o", "", "t", "thisOffset", "otherOffset", Name.LENGTH, "u", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
public class t extends s {
    public static boolean A(String str, String prefix, boolean z11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(prefix, "prefix");
        return !z11 ? str.startsWith(prefix) : u(str, 0, prefix, 0, prefix.length(), z11);
    }

    public static /* synthetic */ boolean B(String str, String str2, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return z(str, str2, i11, z11);
    }

    public static /* synthetic */ boolean C(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return A(str, str2, z11);
    }

    public static int o(String str, String other, boolean z11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(other, "other");
        return z11 ? str.compareToIgnoreCase(other) : str.compareTo(other);
    }

    public static boolean p(String str, String suffix, boolean z11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(suffix, "suffix");
        return !z11 ? str.endsWith(suffix) : u(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean q(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return p(str, str2, z11);
    }

    public static boolean r(String str, String str2, boolean z11) {
        return str == null ? str2 == null : !z11 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean s(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return r(str, str2, z11);
    }

    public static boolean t(CharSequence charSequence) {
        boolean z11;
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable iterableJ = StringsKt__StringsKt.J(charSequence);
        if ((iterableJ instanceof Collection) && ((Collection) iterableJ).isEmpty()) {
            z11 = true;
        } else {
            Iterator it = iterableJ.iterator();
            while (it.hasNext()) {
                if (!b.c(charSequence.charAt(((d0) it).nextInt()))) {
                    z11 = false;
                    break;
                }
            }
            z11 = true;
        }
        return z11;
    }

    public static final boolean u(String str, int i11, String other, int i12, int i13, boolean z11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(other, "other");
        return !z11 ? str.regionMatches(i11, other, i12, i13) : str.regionMatches(z11, i11, other, i12, i13);
    }

    public static final String v(String str, char c11, char c12, boolean z11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        if (!z11) {
            String strReplace = str.replace(c11, c12);
            kotlin.jvm.internal.j.g(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (c.d(cCharAt, c11, z11)) {
                cCharAt = c12;
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.g(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static String w(String str, String oldValue, String newValue, boolean z11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(oldValue, "oldValue");
        kotlin.jvm.internal.j.h(newValue, "newValue");
        int i11 = 0;
        int iM = StringsKt__StringsKt.M(str, oldValue, 0, z11);
        if (iM < 0) {
            return str;
        }
        int length = oldValue.length();
        int iB = eg0.g.b(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i11, iM);
            sb2.append(newValue);
            i11 = iM + length;
            if (iM >= str.length()) {
                break;
            }
            iM = StringsKt__StringsKt.M(str, oldValue, iM + iB, z11);
        } while (iM > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.j.g(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static /* synthetic */ String x(String str, char c11, char c12, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return v(str, c11, c12, z11);
    }

    public static /* synthetic */ String y(String str, String str2, String str3, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return w(str, str2, str3, z11);
    }

    public static final boolean z(String str, String prefix, int i11, boolean z11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        kotlin.jvm.internal.j.h(prefix, "prefix");
        return !z11 ? str.startsWith(prefix, i11) : u(str, i11, prefix, 0, prefix.length(), z11);
    }
}
