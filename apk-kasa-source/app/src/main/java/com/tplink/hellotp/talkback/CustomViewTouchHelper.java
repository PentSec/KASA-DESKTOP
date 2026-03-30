package com.tplink.hellotp.talkback;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.databinding.library.baseAdapters.BR;
import dn.a;
import dn.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CustomViewTouchHelper extends ExploreByTouchHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b> f21917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21918b;

    public CustomViewTouchHelper(View view) {
        super(view);
        this.f21917a = new ArrayList();
        this.f21918b = false;
    }

    public b a(float f11, float f12) {
        List<b> list = this.f21917a;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = list.get(i11);
            if (bVar.b().contains((int) f11, (int) f12)) {
                return bVar;
            }
        }
        return null;
    }

    public b b(int i11) {
        List<b> list = this.f21917a;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = list.get(i12);
            if (bVar.c() == i11) {
                return bVar;
            }
        }
        return null;
    }

    public void c(View view, b bVar, int i11) {
        if (a.a(view.getContext())) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
            accessibilityEventObtain.setClassName(bVar.getClass().getName());
            accessibilityEventObtain.setSource(view, bVar.c());
            accessibilityEventObtain.getText().add(bVar.d());
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
        }
    }

    public void d(b bVar, boolean z11) {
        bVar.e(z11 ? 255 : BR.liveTagVisible);
    }

    public void e(List<b> list) {
        this.f21917a.clear();
        this.f21917a.addAll(list);
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected int getVirtualViewAt(float f11, float f12) {
        b bVarA = a(f11, f12);
        if (bVarA == null) {
            return Integer.MIN_VALUE;
        }
        return bVarA.c();
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected void getVisibleVirtualViews(List<Integer> list) {
        List<b> list2 = this.f21917a;
        int size = list2.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.add(Integer.valueOf(list2.get(i11).c()));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected boolean onPerformActionForVirtualView(int i11, int i12, Bundle bundle) {
        b bVarB;
        if (i12 != 16 || (bVarB = b(i11)) == null) {
            return false;
        }
        if (this.f21918b) {
            d(bVarB, bVarB.a() != 255);
        }
        invalidateVirtualView(i11);
        sendEventForVirtualView(i11, 1);
        return false;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected void onPopulateEventForVirtualView(int i11, @NonNull AccessibilityEvent accessibilityEvent) {
        b bVarB = b(i11);
        if (bVarB != null) {
            accessibilityEvent.setContentDescription(bVarB.d());
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected void onPopulateNodeForVirtualView(int i11, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        b bVarB = b(i11);
        if (bVarB == null) {
            return;
        }
        accessibilityNodeInfoCompat.setContentDescription(bVarB.d());
        accessibilityNodeInfoCompat.setBoundsInParent(bVarB.b());
        accessibilityNodeInfoCompat.addAction(16);
        accessibilityNodeInfoCompat.addAction(32);
        accessibilityNodeInfoCompat.addAction(1);
        accessibilityNodeInfoCompat.setFocusable(true);
        if (this.f21918b) {
            accessibilityNodeInfoCompat.setCheckable(true);
            accessibilityNodeInfoCompat.setChecked(bVarB.a() == 255);
        }
    }
}
