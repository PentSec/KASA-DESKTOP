package ed0;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: WidgetProviderHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {
    public static void a(Context context, Class cls) {
        int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context.getPackageName(), cls.getName()));
        if (appWidgetIds.length == 0) {
            return;
        }
        String packageName = context.getPackageName();
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("appWidgetIds", appWidgetIds);
        intent.setPackage(packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, Class cls, int i11) {
        int[] iArr = {i11};
        String packageName = context.getPackageName();
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("appWidgetIds", iArr);
        qb0.a.d("TapoWidgetProviderHelper", "getIntExtra=" + intent.getIntExtra("appWidgetId", -1));
        intent.setPackage(packageName);
        context.sendBroadcast(intent);
    }
}
