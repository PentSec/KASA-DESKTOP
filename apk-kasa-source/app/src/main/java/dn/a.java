package dn;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TalkBackUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f74828a = new AtomicInteger(0);

    public static boolean a(Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static boolean b(List<b> list, b bVar) {
        for (b bVar2 : list) {
            if (bVar2.b().equals(bVar.b()) || bVar2.b().contains(bVar.b())) {
                if (bVar2.d().equals(bVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }
}
