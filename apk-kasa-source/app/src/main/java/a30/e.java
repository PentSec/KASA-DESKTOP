package a30;

import android.widget.TextView;
import androidx.annotation.ColorInt;

/* JADX INFO: compiled from: TPViewUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static void a(TextView textView, String str) {
        if (textView != null) {
            textView.setText(str);
        }
    }

    public static void b(TextView textView, @ColorInt int i11) {
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }
}
