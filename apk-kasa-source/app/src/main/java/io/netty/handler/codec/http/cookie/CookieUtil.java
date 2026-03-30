package io.netty.handler.codec.http.cookie;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.StringUtil;
import java.util.BitSet;

/* JADX INFO: loaded from: classes7.dex */
final class CookieUtil {
    private static final BitSet VALID_COOKIE_NAME_OCTETS = validCookieNameOctets();
    private static final BitSet VALID_COOKIE_VALUE_OCTETS = validCookieValueOctets();
    private static final BitSet VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS = validCookieAttributeValueOctets();

    private CookieUtil() {
    }

    static void add(StringBuilder sb2, String str, long j11) {
        sb2.append(str);
        sb2.append('=');
        sb2.append(j11);
        sb2.append(';');
        sb2.append(' ');
    }

    static void addQuoted(StringBuilder sb2, String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str);
        sb2.append('=');
        sb2.append(StringUtil.DOUBLE_QUOTE);
        sb2.append(str2);
        sb2.append(StringUtil.DOUBLE_QUOTE);
        sb2.append(';');
        sb2.append(' ');
    }

    static int firstInvalidCookieNameOctet(CharSequence charSequence) {
        return firstInvalidOctet(charSequence, VALID_COOKIE_NAME_OCTETS);
    }

    static int firstInvalidCookieValueOctet(CharSequence charSequence) {
        return firstInvalidOctet(charSequence, VALID_COOKIE_VALUE_OCTETS);
    }

    static int firstInvalidOctet(CharSequence charSequence, BitSet bitSet) {
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!bitSet.get(charSequence.charAt(i11))) {
                return i11;
            }
        }
        return -1;
    }

    static StringBuilder stringBuilder() {
        return InternalThreadLocalMap.get().stringBuilder();
    }

    static String stripTrailingSeparator(StringBuilder sb2) {
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 2);
        }
        return sb2.toString();
    }

    static String stripTrailingSeparatorOrNull(StringBuilder sb2) {
        if (sb2.length() == 0) {
            return null;
        }
        return stripTrailingSeparator(sb2);
    }

    static CharSequence unwrapValue(CharSequence charSequence) {
        int length = charSequence.length();
        if (length <= 0 || charSequence.charAt(0) != '\"') {
            return charSequence;
        }
        if (length >= 2) {
            int i11 = length - 1;
            if (charSequence.charAt(i11) == '\"') {
                return length == 2 ? "" : charSequence.subSequence(1, i11);
            }
        }
        return null;
    }

    private static BitSet validCookieAttributeValueOctets() {
        BitSet bitSet = new BitSet();
        for (int i11 = 32; i11 < 127; i11++) {
            bitSet.set(i11);
        }
        bitSet.set(59, false);
        return bitSet;
    }

    private static BitSet validCookieNameOctets() {
        BitSet bitSet = new BitSet();
        for (int i11 = 32; i11 < 127; i11++) {
            bitSet.set(i11);
        }
        int[] iArr = {40, 41, 60, 62, 64, 44, 59, 58, 92, 34, 47, 91, 93, 63, 61, 123, BR.listener, 32, 9};
        for (int i12 = 0; i12 < 19; i12++) {
            bitSet.set(iArr[i12], false);
        }
        return bitSet;
    }

    private static BitSet validCookieValueOctets() {
        BitSet bitSet = new BitSet();
        bitSet.set(33);
        for (int i11 = 35; i11 <= 43; i11++) {
            bitSet.set(i11);
        }
        for (int i12 = 45; i12 <= 58; i12++) {
            bitSet.set(i12);
        }
        for (int i13 = 60; i13 <= 91; i13++) {
            bitSet.set(i13);
        }
        for (int i14 = 93; i14 <= 126; i14++) {
            bitSet.set(i14);
        }
        return bitSet;
    }

    static String validateAttributeValue(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        String strTrim = str2.trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        int iFirstInvalidOctet = firstInvalidOctet(strTrim, VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS);
        if (iFirstInvalidOctet == -1) {
            return strTrim;
        }
        throw new IllegalArgumentException(str + " contains the prohibited characters: " + strTrim.charAt(iFirstInvalidOctet));
    }

    static void add(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append('=');
        sb2.append(str2);
        sb2.append(';');
        sb2.append(' ');
    }

    static void add(StringBuilder sb2, String str) {
        sb2.append(str);
        sb2.append(';');
        sb2.append(' ');
    }
}
