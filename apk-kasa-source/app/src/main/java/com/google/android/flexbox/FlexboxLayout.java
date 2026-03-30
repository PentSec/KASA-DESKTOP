package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Drawable f6997g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private Drawable f6998i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6999k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7000o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7001p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f7002q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f7003r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SparseIntArray f7004s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f7005v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<b> f7006w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c.b f7007x;

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    private void A() {
        if (this.f6997g == null && this.f6998i == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean k(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f7006w.get(i12).c() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean l(int i11, int i12) {
        for (int i13 = 1; i13 <= i12; i13++) {
            View viewR = r(i11 - i13);
            if (viewR != null && viewR.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void m(Canvas canvas, boolean z11, boolean z12) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f7006w.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f7006w.get(i11);
            for (int i12 = 0; i12 < bVar.f7073h; i12++) {
                int i13 = bVar.f7080o + i12;
                View viewR = r(i13);
                if (viewR != null && viewR.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewR.getLayoutParams();
                    if (s(i13, i12)) {
                        p(canvas, z11 ? viewR.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f7002q, bVar.f7067b, bVar.f7072g);
                    }
                    if (i12 == bVar.f7073h - 1 && (this.f7000o & 4) > 0) {
                        p(canvas, z11 ? (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f7002q : viewR.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, bVar.f7067b, bVar.f7072g);
                    }
                }
            }
            if (t(i11)) {
                o(canvas, paddingLeft, z12 ? bVar.f7069d : bVar.f7067b - this.f7001p, iMax);
            }
            if (u(i11) && (this.f6999k & 4) > 0) {
                o(canvas, paddingLeft, z12 ? bVar.f7067b - this.f7001p : bVar.f7069d, iMax);
            }
        }
    }

    private void n(Canvas canvas, boolean z11, boolean z12) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f7006w.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f7006w.get(i11);
            for (int i12 = 0; i12 < bVar.f7073h; i12++) {
                int i13 = bVar.f7080o + i12;
                View viewR = r(i13);
                if (viewR != null && viewR.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewR.getLayoutParams();
                    if (s(i13, i12)) {
                        o(canvas, bVar.f7066a, z12 ? viewR.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewR.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f7001p, bVar.f7072g);
                    }
                    if (i12 == bVar.f7073h - 1 && (this.f6999k & 4) > 0) {
                        o(canvas, bVar.f7066a, z12 ? (viewR.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f7001p : viewR.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, bVar.f7072g);
                    }
                }
            }
            if (t(i11)) {
                p(canvas, z11 ? bVar.f7068c : bVar.f7066a - this.f7002q, paddingTop, iMax);
            }
            if (u(i11) && (this.f7000o & 4) > 0) {
                p(canvas, z11 ? bVar.f7066a - this.f7002q : bVar.f7068c, paddingTop, iMax);
            }
        }
    }

    private void o(Canvas canvas, int i11, int i12, int i13) {
        Drawable drawable = this.f6997g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i11, i12, i13 + i11, this.f7001p + i12);
        this.f6997g.draw(canvas);
    }

    private void p(Canvas canvas, int i11, int i12, int i13) {
        Drawable drawable = this.f6998i;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i11, i12, this.f7002q + i11, i13 + i12);
        this.f6998i.draw(canvas);
    }

    private boolean s(int i11, int i12) {
        return l(i11, i12) ? j() ? (this.f7000o & 1) != 0 : (this.f6999k & 1) != 0 : j() ? (this.f7000o & 2) != 0 : (this.f6999k & 2) != 0;
    }

    private boolean t(int i11) {
        if (i11 < 0 || i11 >= this.f7006w.size()) {
            return false;
        }
        return k(i11) ? j() ? (this.f6999k & 1) != 0 : (this.f7000o & 1) != 0 : j() ? (this.f6999k & 2) != 0 : (this.f7000o & 2) != 0;
    }

    private boolean u(int i11) {
        if (i11 < 0 || i11 >= this.f7006w.size()) {
            return false;
        }
        for (int i12 = i11 + 1; i12 < this.f7006w.size(); i12++) {
            if (this.f7006w.get(i12).c() > 0) {
                return false;
            }
        }
        return j() ? (this.f6999k & 4) != 0 : (this.f7000o & 4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void v(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.v(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void w(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.w(boolean, boolean, int, int, int, int):void");
    }

    private void x(int i11, int i12) {
        this.f7006w.clear();
        this.f7007x.a();
        this.f7005v.c(this.f7007x, i11, i12);
        this.f7006w = this.f7007x.f7087a;
        this.f7005v.p(i11, i12);
        if (this.f6994d == 3) {
            for (b bVar : this.f7006w) {
                int iMax = Integer.MIN_VALUE;
                for (int i13 = 0; i13 < bVar.f7073h; i13++) {
                    View viewR = r(bVar.f7080o + i13);
                    if (viewR != null && viewR.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewR.getLayoutParams();
                        iMax = this.f6992b != 2 ? Math.max(iMax, viewR.getMeasuredHeight() + Math.max(bVar.f7077l - viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewR.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((bVar.f7077l - viewR.getMeasuredHeight()) + viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                bVar.f7072g = iMax;
            }
        }
        this.f7005v.o(i11, i12, getPaddingTop() + getPaddingBottom());
        this.f7005v.W();
        z(this.f6991a, i11, i12, this.f7007x.f7088b);
    }

    private void y(int i11, int i12) {
        this.f7006w.clear();
        this.f7007x.a();
        this.f7005v.f(this.f7007x, i11, i12);
        this.f7006w = this.f7007x.f7087a;
        this.f7005v.p(i11, i12);
        this.f7005v.o(i11, i12, getPaddingLeft() + getPaddingRight());
        this.f7005v.W();
        z(this.f6991a, i11, i12, this.f7007x.f7088b);
    }

    private void z(int i11, int i12, int i13, int i14) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = View.MeasureSpec.getSize(i13);
        if (i11 == 0 || i11 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i11 != 2 && i11 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i11);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i14 = View.combineMeasuredStates(i14, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i12, i14);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i12, i14);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i14 = View.combineMeasuredStates(i14, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i12, i14);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i14 = View.combineMeasuredStates(i14, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i13, i14);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i13, i14);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i14 = View.combineMeasuredStates(i14, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i13, i14);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.google.android.flexbox.a
    public void a(View view, int i11, int i12, b bVar) {
        if (s(i11, i12)) {
            if (j()) {
                int i13 = bVar.f7070e;
                int i14 = this.f7002q;
                bVar.f7070e = i13 + i14;
                bVar.f7071f += i14;
                return;
            }
            int i15 = bVar.f7070e;
            int i16 = this.f7001p;
            bVar.f7070e = i15 + i16;
            bVar.f7071f += i16;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (this.f7004s == null) {
            this.f7004s = new SparseIntArray(getChildCount());
        }
        this.f7003r = this.f7005v.n(view, i11, layoutParams, this.f7004s);
        super.addView(view, i11, layoutParams);
    }

    @Override // com.google.android.flexbox.a
    public View b(int i11) {
        return getChildAt(i11);
    }

    @Override // com.google.android.flexbox.a
    public int c(int i11, int i12, int i13) {
        return ViewGroup.getChildMeasureSpec(i11, i12, i13);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.a
    public int d(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.a
    public View e(int i11) {
        return r(i11);
    }

    @Override // com.google.android.flexbox.a
    public int f(View view, int i11, int i12) {
        int i13;
        int i14;
        if (j()) {
            i13 = s(i11, i12) ? 0 + this.f7002q : 0;
            if ((this.f7000o & 4) <= 0) {
                return i13;
            }
            i14 = this.f7002q;
        } else {
            i13 = s(i11, i12) ? 0 + this.f7001p : 0;
            if ((this.f6999k & 4) <= 0) {
                return i13;
            }
            i14 = this.f7001p;
        }
        return i13 + i14;
    }

    @Override // com.google.android.flexbox.a
    public int g(int i11, int i12, int i13) {
        return ViewGroup.getChildMeasureSpec(i11, i12, i13);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.f6995e;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f6994d;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f6997g;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f6998i;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f6991a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f7006w.size());
        for (b bVar : this.f7006w) {
            if (bVar.c() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<b> getFlexLinesInternal() {
        return this.f7006w;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f6992b;
    }

    public int getJustifyContent() {
        return this.f6993c;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator<b> it = this.f7006w.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f7070e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f6996f;
    }

    public int getShowDividerHorizontal() {
        return this.f6999k;
    }

    public int getShowDividerVertical() {
        return this.f7000o;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f7006w.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = this.f7006w.get(i12);
            if (t(i12)) {
                i11 += j() ? this.f7001p : this.f7002q;
            }
            if (u(i12)) {
                i11 += j() ? this.f7001p : this.f7002q;
            }
            i11 += bVar.f7072g;
        }
        return i11;
    }

    @Override // com.google.android.flexbox.a
    public void h(b bVar) {
        if (j()) {
            if ((this.f7000o & 4) > 0) {
                int i11 = bVar.f7070e;
                int i12 = this.f7002q;
                bVar.f7070e = i11 + i12;
                bVar.f7071f += i12;
                return;
            }
            return;
        }
        if ((this.f6999k & 4) > 0) {
            int i13 = bVar.f7070e;
            int i14 = this.f7001p;
            bVar.f7070e = i13 + i14;
            bVar.f7071f += i14;
        }
    }

    @Override // com.google.android.flexbox.a
    public boolean j() {
        int i11 = this.f6991a;
        return i11 == 0 || i11 == 1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f6998i == null && this.f6997g == null) {
            return;
        }
        if (this.f6999k == 0 && this.f7000o == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i11 = this.f6991a;
        if (i11 == 0) {
            m(canvas, layoutDirection == 1, this.f6992b == 2);
            return;
        }
        if (i11 == 1) {
            m(canvas, layoutDirection != 1, this.f6992b == 2);
            return;
        }
        if (i11 == 2) {
            boolean z11 = layoutDirection == 1;
            if (this.f6992b == 2) {
                z11 = !z11;
            }
            n(canvas, z11, false);
            return;
        }
        if (i11 != 3) {
            return;
        }
        boolean z12 = layoutDirection == 1;
        if (this.f6992b == 2) {
            z12 = !z12;
        }
        n(canvas, z12, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean z12;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i15 = this.f6991a;
        if (i15 == 0) {
            v(layoutDirection == 1, i11, i12, i13, i14);
            return;
        }
        if (i15 == 1) {
            v(layoutDirection != 1, i11, i12, i13, i14);
            return;
        }
        if (i15 == 2) {
            z12 = layoutDirection == 1;
            w(this.f6992b == 2 ? !z12 : z12, false, i11, i12, i13, i14);
        } else if (i15 == 3) {
            z12 = layoutDirection == 1;
            w(this.f6992b == 2 ? !z12 : z12, true, i11, i12, i13, i14);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f6991a);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f7004s == null) {
            this.f7004s = new SparseIntArray(getChildCount());
        }
        if (this.f7005v.N(this.f7004s)) {
            this.f7003r = this.f7005v.m(this.f7004s);
        }
        int i13 = this.f6991a;
        if (i13 == 0 || i13 == 1) {
            x(i11, i12);
            return;
        }
        if (i13 == 2 || i13 == 3) {
            y(i11, i12);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f6991a);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public View r(int i11) {
        if (i11 < 0) {
            return null;
        }
        int[] iArr = this.f7003r;
        if (i11 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i11]);
    }

    public void setAlignContent(int i11) {
        if (this.f6995e != i11) {
            this.f6995e = i11;
            requestLayout();
        }
    }

    public void setAlignItems(int i11) {
        if (this.f6994d != i11) {
            this.f6994d = i11;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f6997g) {
            return;
        }
        this.f6997g = drawable;
        if (drawable != null) {
            this.f7001p = drawable.getIntrinsicHeight();
        } else {
            this.f7001p = 0;
        }
        A();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f6998i) {
            return;
        }
        this.f6998i = drawable;
        if (drawable != null) {
            this.f7002q = drawable.getIntrinsicWidth();
        } else {
            this.f7002q = 0;
        }
        A();
        requestLayout();
    }

    public void setFlexDirection(int i11) {
        if (this.f6991a != i11) {
            this.f6991a = i11;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<b> list) {
        this.f7006w = list;
    }

    public void setFlexWrap(int i11) {
        if (this.f6992b != i11) {
            this.f6992b = i11;
            requestLayout();
        }
    }

    public void setJustifyContent(int i11) {
        if (this.f6993c != i11) {
            this.f6993c = i11;
            requestLayout();
        }
    }

    public void setMaxLine(int i11) {
        if (this.f6996f != i11) {
            this.f6996f = i11;
            requestLayout();
        }
    }

    public void setShowDivider(int i11) {
        setShowDividerVertical(i11);
        setShowDividerHorizontal(i11);
    }

    public void setShowDividerHorizontal(int i11) {
        if (i11 != this.f6999k) {
            this.f6999k = i11;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i11) {
        if (i11 != this.f7000o) {
            this.f7000o = i11;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f6996f = -1;
        this.f7005v = new c(this);
        this.f7006w = new ArrayList();
        this.f7007x = new c.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.FlexboxLayout, i11, 0);
        this.f6991a = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_flexDirection, 0);
        this.f6992b = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_flexWrap, 0);
        this.f6993c = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_justifyContent, 0);
        this.f6994d = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_alignItems, 4);
        this.f6995e = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_alignContent, 5);
        this.f6996f = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(d.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(d.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(d.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_showDivider, 0);
        if (i12 != 0) {
            this.f7000o = i12;
            this.f6999k = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_showDividerVertical, 0);
        if (i13 != 0) {
            this.f7000o = i13;
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_showDividerHorizontal, 0);
        if (i14 != 0) {
            this.f6999k = i14;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f7009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f7010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f7012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7013f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7014g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f7015i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f7016k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f7017o;

        static class a implements Parcelable.Creator<LayoutParams> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i11) {
                return new LayoutParams[i11];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7008a = 1;
            this.f7009b = 0.0f;
            this.f7010c = 1.0f;
            this.f7011d = -1;
            this.f7012e = -1.0f;
            this.f7015i = 16777215;
            this.f7016k = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.FlexboxLayout_Layout);
            this.f7008a = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_Layout_layout_order, 1);
            this.f7009b = typedArrayObtainStyledAttributes.getFloat(d.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f7010c = typedArrayObtainStyledAttributes.getFloat(d.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f7011d = typedArrayObtainStyledAttributes.getInt(d.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f7012e = typedArrayObtainStyledAttributes.getFraction(d.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f7013f = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.FlexboxLayout_Layout_layout_minWidth, 0);
            this.f7014g = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.FlexboxLayout_Layout_layout_minHeight, 0);
            this.f7015i = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.f7016k = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.f7017o = typedArrayObtainStyledAttributes.getBoolean(d.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.FlexItem
        public int C() {
            return this.f7011d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float D() {
            return this.f7010c;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float H() {
            return this.f7009b;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float J() {
            return this.f7012e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean M() {
            return this.f7017o;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int P() {
            return this.f7015i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int T() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int U() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int V() {
            return this.f7014g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int X() {
            return this.f7016k;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int g() {
            return this.f7013f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f7008a;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int k() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int r() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f7008a);
            parcel.writeFloat(this.f7009b);
            parcel.writeFloat(this.f7010c);
            parcel.writeInt(this.f7011d);
            parcel.writeFloat(this.f7012e);
            parcel.writeInt(this.f7013f);
            parcel.writeInt(this.f7014g);
            parcel.writeInt(this.f7015i);
            parcel.writeInt(this.f7016k);
            parcel.writeByte(this.f7017o ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f7008a = 1;
            this.f7009b = 0.0f;
            this.f7010c = 1.0f;
            this.f7011d = -1;
            this.f7012e = -1.0f;
            this.f7015i = 16777215;
            this.f7016k = 16777215;
            this.f7008a = layoutParams.f7008a;
            this.f7009b = layoutParams.f7009b;
            this.f7010c = layoutParams.f7010c;
            this.f7011d = layoutParams.f7011d;
            this.f7012e = layoutParams.f7012e;
            this.f7013f = layoutParams.f7013f;
            this.f7014g = layoutParams.f7014g;
            this.f7015i = layoutParams.f7015i;
            this.f7016k = layoutParams.f7016k;
            this.f7017o = layoutParams.f7017o;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7008a = 1;
            this.f7009b = 0.0f;
            this.f7010c = 1.0f;
            this.f7011d = -1;
            this.f7012e = -1.0f;
            this.f7015i = 16777215;
            this.f7016k = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7008a = 1;
            this.f7009b = 0.0f;
            this.f7010c = 1.0f;
            this.f7011d = -1;
            this.f7012e = -1.0f;
            this.f7015i = 16777215;
            this.f7016k = 16777215;
        }

        protected LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f7008a = 1;
            this.f7009b = 0.0f;
            this.f7010c = 1.0f;
            this.f7011d = -1;
            this.f7012e = -1.0f;
            this.f7015i = 16777215;
            this.f7016k = 16777215;
            this.f7008a = parcel.readInt();
            this.f7009b = parcel.readFloat();
            this.f7010c = parcel.readFloat();
            this.f7011d = parcel.readInt();
            this.f7012e = parcel.readFloat();
            this.f7013f = parcel.readInt();
            this.f7014g = parcel.readInt();
            this.f7015i = parcel.readInt();
            this.f7016k = parcel.readInt();
            this.f7017o = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.a
    public void i(int i11, View view) {
    }
}
