package jh0;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: UnicodeUnescaper.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class j extends b {
    @Override // jh0.b
    public int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
        int i12;
        int i13;
        if (charSequence.charAt(i11) != '\\' || (i12 = i11 + 1) >= charSequence.length() || charSequence.charAt(i12) != 'u') {
            return 0;
        }
        int i14 = 2;
        while (true) {
            i13 = i11 + i14;
            if (i13 >= charSequence.length() || charSequence.charAt(i13) != 'u') {
                break;
            }
            i14++;
        }
        if (i13 < charSequence.length() && charSequence.charAt(i13) == '+') {
            i14++;
        }
        int i15 = i11 + i14;
        int i16 = i15 + 4;
        if (i16 > charSequence.length()) {
            throw new IllegalArgumentException("Less than 4 hex digits in unicode value: '" + ((Object) charSequence.subSequence(i11, charSequence.length())) + "' due to end of CharSequence");
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(i15, i16);
        try {
            writer.write((char) Integer.parseInt(charSequenceSubSequence.toString(), 16));
            return i14 + 4;
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException("Unable to parse unicode value: " + ((Object) charSequenceSubSequence), e11);
        }
    }
}
