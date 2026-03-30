package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import jh0.b;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class NumericEntityUnescaper extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumSet<OPTION> f84801b;

    public enum OPTION {
        semiColonRequired,
        semiColonOptional,
        errorIfNoSemiColon
    }

    public NumericEntityUnescaper(OPTION... optionArr) {
        if (optionArr.length > 0) {
            this.f84801b = EnumSet.copyOf((Collection) Arrays.asList(optionArr));
        } else {
            this.f84801b = EnumSet.copyOf((Collection) Arrays.asList(OPTION.semiColonRequired));
        }
    }

    @Override // jh0.b
    public int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
        int i12;
        int length = charSequence.length();
        if (charSequence.charAt(i11) == '&' && i11 < length - 2 && charSequence.charAt(i11 + 1) == '#') {
            int i13 = i11 + 2;
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt == 'x' || cCharAt == 'X') {
                i13++;
                if (i13 == length) {
                    return 0;
                }
                i12 = 1;
            } else {
                i12 = 0;
            }
            int i14 = i13;
            while (i14 < length && ((charSequence.charAt(i14) >= '0' && charSequence.charAt(i14) <= '9') || ((charSequence.charAt(i14) >= 'a' && charSequence.charAt(i14) <= 'f') || (charSequence.charAt(i14) >= 'A' && charSequence.charAt(i14) <= 'F')))) {
                i14++;
            }
            int i15 = (i14 == length || charSequence.charAt(i14) != ';') ? 0 : 1;
            if (i15 == 0) {
                if (f(OPTION.semiColonRequired)) {
                    return 0;
                }
                if (f(OPTION.errorIfNoSemiColon)) {
                    throw new IllegalArgumentException("Semi-colon required at end of numeric entity");
                }
            }
            try {
                int i16 = i12 != 0 ? Integer.parseInt(charSequence.subSequence(i13, i14).toString(), 16) : Integer.parseInt(charSequence.subSequence(i13, i14).toString(), 10);
                if (i16 > 65535) {
                    char[] chars = Character.toChars(i16);
                    writer.write(chars[0]);
                    writer.write(chars[1]);
                } else {
                    writer.write(i16);
                }
                return ((i14 + 2) - i13) + i12 + i15;
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public boolean f(OPTION option) {
        EnumSet<OPTION> enumSet = this.f84801b;
        return enumSet != null && enumSet.contains(option);
    }
}
