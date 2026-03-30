package kotlin.text;

import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\r\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\u0012\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u0012\u0010\u0007\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u0012\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\t"}, d2 = {"", "", "J0", "", "", "n", "H0", "I0", "K0", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
public class v extends u {
    public static final String H0(String str, int i11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        if (i11 >= 0) {
            String strSubstring = str.substring(eg0.g.d(i11, str.length()));
            kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    public static String I0(String str, int i11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        if (i11 >= 0) {
            return K0(str, eg0.g.b(str.length() - i11, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    public static char J0(CharSequence charSequence) {
        kotlin.jvm.internal.j.h(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        return charSequence.charAt(StringsKt__StringsKt.K(charSequence));
    }

    public static final String K0(String str, int i11) {
        kotlin.jvm.internal.j.h(str, "<this>");
        if (i11 >= 0) {
            String strSubstring = str.substring(0, eg0.g.d(i11, str.length()));
            kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }
}
