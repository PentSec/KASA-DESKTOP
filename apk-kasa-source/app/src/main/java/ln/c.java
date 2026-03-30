package ln;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: DialogUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static boolean a(Dialog dialog) {
        if (dialog == null || !dialog.isShowing()) {
            return false;
        }
        Context baseContext = ((ContextWrapper) dialog.getContext()).getBaseContext();
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            boolean z11 = !activity.isFinishing();
            boolean z12 = !activity.isDestroyed();
            if (!z11 || !z12) {
                return false;
            }
        }
        return true;
    }
}
