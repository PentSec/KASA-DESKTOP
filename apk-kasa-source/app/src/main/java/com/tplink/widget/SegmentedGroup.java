package com.tplink.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import u7.f;
import u7.h;

/* JADX INFO: loaded from: classes4.dex */
public class SegmentedGroup extends RadioGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f71994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources f71995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71997d;

    public SegmentedGroup(Context context) {
        super(context);
        this.f71997d = -1;
        Resources resources = getResources();
        this.f71995b = resources;
        this.f71996c = resources.getColor(f.radio_button_selected_color);
        this.f71994a = (int) TypedValue.applyDimension(1, 1.0f, this.f71995b.getDisplayMetrics());
    }

    private void b(View view, int i11, int i12) {
        ((Button) view).setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{-16842919, -16842912}, new int[]{-16842919, R.attr.state_checked}}, new int[]{-7829368, this.f71996c, this.f71997d}));
        Drawable drawableMutate = this.f71995b.getDrawable(i11).mutate();
        Drawable drawableMutate2 = this.f71995b.getDrawable(i12).mutate();
        ((GradientDrawable) drawableMutate).setColor(this.f71996c);
        ((GradientDrawable) drawableMutate2).setStroke(this.f71994a, this.f71996c);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842912}, drawableMutate2);
        stateListDrawable.addState(new int[]{R.attr.state_checked}, drawableMutate);
        view.setBackground(stateListDrawable);
    }

    public void a() {
        int childCount = super.getChildCount();
        if (childCount <= 1) {
            if (childCount == 1) {
                b(getChildAt(0), h.radio_checked_default, h.radio_unchecked_default);
                return;
            }
            return;
        }
        View childAt = getChildAt(0);
        RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) childAt.getLayoutParams();
        RadioGroup.LayoutParams layoutParams2 = new RadioGroup.LayoutParams(layoutParams.width, layoutParams.height, layoutParams.weight);
        layoutParams2.setMargins(0, 0, -this.f71994a, 0);
        childAt.setLayoutParams(layoutParams2);
        b(getChildAt(0), h.radio_checked_left, h.radio_unchecked_left);
        int i11 = 1;
        while (true) {
            int i12 = childCount - 1;
            if (i11 >= i12) {
                b(getChildAt(i12), h.radio_checked_right, h.radio_unchecked_right);
                return;
            }
            b(getChildAt(i11), h.radio_checked_middle, h.radio_unchecked_middle);
            View childAt2 = getChildAt(i11);
            RadioGroup.LayoutParams layoutParams3 = (RadioGroup.LayoutParams) childAt2.getLayoutParams();
            RadioGroup.LayoutParams layoutParams4 = new RadioGroup.LayoutParams(layoutParams3.width, layoutParams3.height, layoutParams3.weight);
            layoutParams4.setMargins(0, 0, -this.f71994a, 0);
            childAt2.setLayoutParams(layoutParams4);
            i11++;
        }
    }

    @Override // android.widget.RadioGroup, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        a();
    }

    public void setTintColor(int i11) {
        this.f71996c = i11;
        a();
    }

    public void setTintColor(int i11, int i12) {
        this.f71996c = i11;
        this.f71997d = i12;
        a();
    }

    public SegmentedGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f71997d = -1;
        Resources resources = getResources();
        this.f71995b = resources;
        this.f71996c = resources.getColor(f.radio_button_selected_color);
        this.f71994a = (int) TypedValue.applyDimension(1, 1.0f, this.f71995b.getDisplayMetrics());
    }
}
