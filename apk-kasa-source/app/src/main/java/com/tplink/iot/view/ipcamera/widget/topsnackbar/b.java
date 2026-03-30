package com.tplink.iot.view.ipcamera.widget.topsnackbar;

import android.content.Context;
import com.tplink.cloud.bean.ota.AppPlatform;

/* JADX INFO: compiled from: ScreenUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f55260a = -1;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.content.Context r5) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.widget.topsnackbar.b.a(android.content.Context):int");
    }

    public static int b(Context context) {
        int i11 = f55260a;
        if (i11 != -1) {
            return i11;
        }
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID);
            if (identifier > 0) {
                f55260a = context.getResources().getDimensionPixelSize(identifier);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return f55260a;
    }
}
