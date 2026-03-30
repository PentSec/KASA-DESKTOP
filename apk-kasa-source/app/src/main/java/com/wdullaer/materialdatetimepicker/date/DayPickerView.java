package com.wdullaer.materialdatetimepicker.date;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.wdullaer.materialdatetimepicker.date.MonthAdapter;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DayPickerView extends RecyclerView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SimpleDateFormat f73838g = new SimpleDateFormat("yyyy", Locale.getDefault());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f73839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f73840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f73841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f73842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f73843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinearLayoutManager f73844f;

    public DayPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f73839a = 6;
        this.f73840b = false;
        this.f73841c = 7;
        this.f73843e = 0;
        b(context);
    }

    private MonthAdapter.a a() {
        MonthAdapter.a accessibilityFocus;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((childAt instanceof MonthView) && (accessibilityFocus = ((MonthView) childAt).getAccessibilityFocus()) != null) {
                return accessibilityFocus;
            }
        }
        return null;
    }

    private boolean c(MonthAdapter.a aVar) {
        if (aVar == null) {
            return false;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((childAt instanceof MonthView) && ((MonthView) childAt).l(aVar)) {
                return true;
            }
        }
        return false;
    }

    private int getFirstVisiblePosition() {
        return getChildAdapterPosition(getChildAt(0));
    }

    public void b(Context context) {
        throw null;
    }

    public MonthView getMostVisibleMonth() {
        boolean z11 = ((LinearLayoutManager) getLayoutManager()).getOrientation() == 1;
        int height = z11 ? getHeight() : getWidth();
        MonthView monthView = null;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < height) {
            View childAt = getChildAt(i12);
            if (childAt == null) {
                break;
            }
            int bottom = z11 ? childAt.getBottom() : getRight();
            int iMin = Math.min(bottom, height) - Math.max(0, childAt.getTop());
            if (iMin > i13) {
                monthView = (MonthView) childAt;
                i13 = iMin;
            }
            i12++;
            i11 = bottom;
        }
        return monthView;
    }

    public int getMostVisiblePosition() {
        return getChildAdapterPosition(getMostVisibleMonth());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(-1);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        c(a());
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public boolean performAccessibilityAction(int i11, Bundle bundle) {
        if (i11 != 4096 && i11 != 8192) {
            return super.performAccessibilityAction(i11, bundle);
        }
        getFirstVisiblePosition();
        throw null;
    }

    public void setController(a aVar) {
        throw null;
    }

    protected void setMonthDisplayed(MonthAdapter.a aVar) {
        this.f73842d = aVar.f73853b;
    }

    public void setScrollOrientation(int i11) {
        this.f73844f.setOrientation(i11);
    }
}
