package gp;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BlankAndDividerDecoration.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¨\u0006\u0004"}, d2 = {"Landroid/content/Context;", "context", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    @TargetApi(17)
    public static final boolean a(Context context) {
        j.h(context, "context");
        Configuration configuration = context.getResources().getConfiguration();
        j.g(configuration, "context.resources.configuration");
        return configuration.getLayoutDirection() == 1;
    }
}
