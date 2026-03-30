package com.tplink.libbaseui.base.core;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Process;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.debug.TapoDebugEntry;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: compiled from: TrialIoTEnvironmentUI.java */
/* JADX INFO: loaded from: classes6.dex */
public class c0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static void k(Activity activity, String str, int i11, TapoDebugEntry tapoDebugEntry, TPMaterialDialogV2 tPMaterialDialogV2) {
        if (tapoDebugEntry == TapoDebugEntry.LOGIN) {
            w(str, i11);
            tPMaterialDialogV2.dismiss();
            v(activity);
        } else {
            if ("dist".equals(str)) {
                TSnackbar.y(activity, "请先退出登录，再从登录页长按“Welcome to Tapo”进入调试页面切换云环境。", 0).O();
                return;
            }
            if ("dist".equals(i11 == 0 ? q10.a.q() : i11 == 1 ? q10.a.s() : AppEnvironment.BETA)) {
                TSnackbar.y(activity, "请先退出登录，再从登录页长按“Welcome to Tapo”进入调试页面切换云环境。", 0).O();
                return;
            }
            w(str, i11);
            tPMaterialDialogV2.dismiss();
            v(activity);
        }
    }

    private static void v(Context context) {
        ((AlarmManager) context.getSystemService("alarm")).set(1, System.currentTimeMillis() + 2500, PendingIntent.getActivity(context.getApplicationContext(), 0, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), z70.b.d() ? 1140850688 : 1073741824));
        Process.killProcess(Process.myPid());
    }

    private static void w(String str, int i11) {
        if (i11 == 0) {
            q10.a.D(str);
        } else if (1 == i11) {
            q10.a.F(str);
        } else if (2 == i11) {
            q10.a.E(str);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0108  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void x(final android.app.Activity r17, final int r18, final com.tplink.libbaseui.base.utils.debug.TapoDebugEntry r19) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.core.c0.x(android.app.Activity, int, com.tplink.libbaseui.base.utils.debug.TapoDebugEntry):void");
    }
}
