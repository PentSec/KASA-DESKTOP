package com.tplink.libwidgetui.multishortcutswidget;

import com.tplink.libwidgetui.enumerate.EnumActionState;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MultiShortcutsAppWidgetUIState.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Integer, Map<String, EnumActionState>> f71514a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f71515b = false;

    public static void d(boolean z11) {
        f71515b = z11;
    }

    protected EnumActionState a(String str, int i11) {
        Map<String, EnumActionState> map = f71514a.get(Integer.valueOf(i11));
        if (map == null) {
            return EnumActionState.INITIAL;
        }
        EnumActionState enumActionState = map.get(str);
        return enumActionState == null ? EnumActionState.INITIAL : enumActionState;
    }

    public boolean b() {
        return f71515b;
    }

    public void c(int i11) {
        f71514a.remove(Integer.valueOf(i11));
    }

    public void e(String str, int i11, EnumActionState enumActionState) {
        Map<Integer, Map<String, EnumActionState>> map = f71514a;
        Map<String, EnumActionState> map2 = map.get(Integer.valueOf(i11));
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(Integer.valueOf(i11), map2);
        }
        map2.put(str, enumActionState);
    }
}
