package sn;

import android.text.InputFilter;
import android.text.Spanned;

/* JADX INFO: compiled from: EmojiFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        while (i11 < i12) {
            int type = Character.getType(charSequence.charAt(i11));
            if (type == 19 || type == 28) {
                return "";
            }
            i11++;
        }
        return null;
    }
}
