package sn;

import android.text.InputFilter;
import android.text.Spanned;
import android.util.Log;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: EditTextByteLengthFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f89362a;

    public a(int i11) {
        this.f89362a = i11;
    }

    private int b(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    protected int a(String str) {
        if (b(str) == 0) {
            return 0;
        }
        return this.f89362a - (b(str) - str.length());
    }

    protected int c(String str, String str2, int i11) {
        int length = str2.length();
        int iB = this.f89362a - b(str.toString());
        if (length <= 0) {
            return length;
        }
        while (b(str2.subSequence(i11, i11 + length).toString()) > iB && length - 1 > 0) {
            try {
            } catch (IndexOutOfBoundsException e11) {
                Log.e("plusMaxLength", e11.getMessage());
            }
        }
        return length;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        int iA = a(((new String() + ((Object) spanned.subSequence(0, i13))) + ((Object) charSequence.subSequence(i11, i12))) + ((Object) spanned.subSequence(i14, spanned.length()))) - (spanned.length() - (i14 - i13));
        int i15 = iA >= 0 ? iA : 0;
        int iC = c(spanned.toString(), charSequence.toString(), i11);
        if (i15 <= 0 && iC <= 0) {
            return "";
        }
        if (i15 >= i12 - i11) {
            return null;
        }
        return (spanned.length() != 0 || iC > 0) ? iC <= 0 ? charSequence.subSequence(i11, (charSequence.length() - 1) + i11) : charSequence.subSequence(i11, iC + i11) : charSequence.subSequence(i11, i15 + i11);
    }
}
