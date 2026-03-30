package i40;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: PackageUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static String a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return "v_xxx";
        }
    }
}
