package k10;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z70.b;

/* JADX INFO: compiled from: AndroidExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "filter", "Lpf0/j;", "a", "libbaseui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final void a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter filter) {
        j.h(context, "<this>");
        j.h(filter, "filter");
        if (b.e()) {
            context.registerReceiver(broadcastReceiver, filter, 2);
        } else {
            context.registerReceiver(broadcastReceiver, filter);
        }
    }
}
