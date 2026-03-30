package ss;

import android.text.TextUtils;
import com.tplink.hellotp.ui.EditTextPlus;

/* JADX INFO: compiled from: KasaDeviceCommonUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static void a(EditTextPlus editTextPlus, String str, int i11) {
        if (TextUtils.isEmpty(str) || i11 <= 0) {
            editTextPlus.setText("");
            editTextPlus.setSelection(0);
            return;
        }
        if (str.getBytes().length <= i11) {
            editTextPlus.setText(str);
            editTextPlus.setSelection(str.length());
            return;
        }
        int length = str.length();
        int i12 = 1;
        while (i12 < length && str.substring(0, i12).getBytes().length <= i11) {
            i12++;
        }
        if (i12 <= 1) {
            editTextPlus.setText("");
            editTextPlus.setSelection(0);
        } else {
            String strSubstring = str.substring(0, i12 - 1);
            editTextPlus.setText(strSubstring);
            editTextPlus.setSelection(strSubstring.length());
        }
    }
}
