package com.viewpagerindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: IcsLinearLayout.java */
/* JADX INFO: loaded from: classes7.dex */
class b extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f73825f = {R.attr.divider, R.attr.showDividers, R.attr.dividerPadding};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f73826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f73829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73830e;

    public b(Context context, int i11) {
        super(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, f73825f, i11, 0);
        setDividerDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
        this.f73830e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f73829d = typedArrayObtainStyledAttributes.getInteger(1, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void a(Canvas canvas) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8 && e(i11)) {
                d(canvas, childAt.getLeft() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).leftMargin);
            }
        }
        if (e(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            d(canvas, childAt2 == null ? (getWidth() - getPaddingRight()) - this.f73827b : childAt2.getRight());
        }
    }

    private void b(Canvas canvas) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8 && e(i11)) {
                c(canvas, childAt.getTop() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).topMargin);
            }
        }
        if (e(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            c(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f73828c : childAt2.getBottom());
        }
    }

    private void c(Canvas canvas, int i11) {
        this.f73826a.setBounds(getPaddingLeft() + this.f73830e, i11, (getWidth() - getPaddingRight()) - this.f73830e, this.f73828c + i11);
        this.f73826a.draw(canvas);
    }

    private void d(Canvas canvas, int i11) {
        this.f73826a.setBounds(i11, getPaddingTop() + this.f73830e, this.f73827b + i11, (getHeight() - getPaddingBottom()) - this.f73830e);
        this.f73826a.draw(canvas);
    }

    private boolean e(int i11) {
        if (i11 == 0 || i11 == getChildCount() || (this.f73829d & 2) == 0) {
            return false;
        }
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            if (getChildAt(i12).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i11, int i12, int i13, int i14) {
        int iIndexOfChild = indexOfChild(view);
        int orientation = getOrientation();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (e(iIndexOfChild)) {
            if (orientation == 1) {
                layoutParams.topMargin = this.f73828c;
            } else {
                layoutParams.leftMargin = this.f73827b;
            }
        }
        int childCount = getChildCount();
        if (iIndexOfChild == childCount - 1 && e(childCount)) {
            if (orientation == 1) {
                layoutParams.bottomMargin = this.f73828c;
            } else {
                layoutParams.rightMargin = this.f73827b;
            }
        }
        super.measureChildWithMargins(view, i11, i12, i13, i14);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f73826a != null) {
            if (getOrientation() == 1) {
                b(canvas);
            } else {
                a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout
    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f73826a) {
            return;
        }
        this.f73826a = drawable;
        if (drawable != null) {
            this.f73827b = drawable.getIntrinsicWidth();
            this.f73828c = drawable.getIntrinsicHeight();
        } else {
            this.f73827b = 0;
            this.f73828c = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }
}
