package x00;

import g80.t;
import java.util.Locale;

/* JADX INFO: compiled from: CommonFeedbackUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a() {
        return "&locale=" + b();
    }

    public static String b() {
        return t.e(Locale.getDefault());
    }
}
