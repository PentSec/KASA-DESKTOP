package com.tplink.libtpinappmessaging.windowmanager;

import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;

/* JADX INFO: compiled from: IWindow.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¨\u0006\r"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/a;", "", "", "Q4", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/FragmentManager;", "manager", "Lpf0/j;", "Z9", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Y5", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public interface a {
    String Q4();

    void Y5(b bVar);

    void Z9(Activity activity, FragmentManager fragmentManager);
}
