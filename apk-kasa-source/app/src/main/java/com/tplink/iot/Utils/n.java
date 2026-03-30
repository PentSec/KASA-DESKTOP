package com.tplink.iot.Utils;

import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¨\u0006\u0005"}, d2 = {"Landroid/view/View;", "", "b", "Lpf0/j;", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class n {
    public static final boolean b(View view) {
        boolean z11;
        kotlin.jvm.internal.j.h(view, "<this>");
        if (!view.isInLayout()) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z11 = false;
                    break;
                }
                if (parent.isLayoutRequested()) {
                    z11 = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z11) {
                return true;
            }
        } else if (!view.isLayoutRequested()) {
            return true;
        }
        return false;
    }

    public static final void c(final View view) {
        kotlin.jvm.internal.j.h(view, "<this>");
        if (b(view)) {
            view.requestLayout();
        } else {
            view.post(new Runnable() { // from class: com.tplink.iot.Utils.m
                @Override // java.lang.Runnable
                public final void run() {
                    n.d(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(View this_safeRequestLayout) {
        kotlin.jvm.internal.j.h(this_safeRequestLayout, "$this_safeRequestLayout");
        this_safeRequestLayout.requestLayout();
    }
}
