package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements com.google.android.flexbox.a, RecyclerView.SmoothScroller.ScrollVectorProvider {
    private static final Rect Q = new Rect();
    private int A;
    private boolean B;
    private SparseArray<View> H;
    private final Context I;
    private View L;
    private int M;
    private c.b P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7024g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<com.google.android.flexbox.b> f7025i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.flexbox.c f7026k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RecyclerView.Recycler f7027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private RecyclerView.State f7028p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f7029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f7030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private OrientationHelper f7031s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private OrientationHelper f7032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SavedState f7033w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f7034x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f7035y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f7036z;

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7053f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f7054g;

        private b() {
            this.f7051d = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q() {
            if (FlexboxLayoutManager.this.j() || !FlexboxLayoutManager.this.f7023f) {
                this.f7050c = this.f7052e ? FlexboxLayoutManager.this.f7031s.getEndAfterPadding() : FlexboxLayoutManager.this.f7031s.getStartAfterPadding();
            } else {
                this.f7050c = this.f7052e ? FlexboxLayoutManager.this.f7031s.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f7031s.getStartAfterPadding();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(View view) {
            if (FlexboxLayoutManager.this.j() || !FlexboxLayoutManager.this.f7023f) {
                if (this.f7052e) {
                    this.f7050c = FlexboxLayoutManager.this.f7031s.getDecoratedEnd(view) + FlexboxLayoutManager.this.f7031s.getTotalSpaceChange();
                } else {
                    this.f7050c = FlexboxLayoutManager.this.f7031s.getDecoratedStart(view);
                }
            } else if (this.f7052e) {
                this.f7050c = FlexboxLayoutManager.this.f7031s.getDecoratedStart(view) + FlexboxLayoutManager.this.f7031s.getTotalSpaceChange();
            } else {
                this.f7050c = FlexboxLayoutManager.this.f7031s.getDecoratedEnd(view);
            }
            this.f7048a = FlexboxLayoutManager.this.getPosition(view);
            this.f7054g = false;
            int[] iArr = FlexboxLayoutManager.this.f7026k.f7084c;
            int i11 = this.f7048a;
            if (i11 == -1) {
                i11 = 0;
            }
            int i12 = iArr[i11];
            this.f7049b = i12 != -1 ? i12 : 0;
            if (FlexboxLayoutManager.this.f7025i.size() > this.f7049b) {
                this.f7048a = ((com.google.android.flexbox.b) FlexboxLayoutManager.this.f7025i.get(this.f7049b)).f7080o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s() {
            this.f7048a = -1;
            this.f7049b = -1;
            this.f7050c = Integer.MIN_VALUE;
            this.f7053f = false;
            this.f7054g = false;
            if (FlexboxLayoutManager.this.j()) {
                if (FlexboxLayoutManager.this.f7019b == 0) {
                    this.f7052e = FlexboxLayoutManager.this.f7018a == 1;
                    return;
                } else {
                    this.f7052e = FlexboxLayoutManager.this.f7019b == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f7019b == 0) {
                this.f7052e = FlexboxLayoutManager.this.f7018a == 3;
            } else {
                this.f7052e = FlexboxLayoutManager.this.f7019b == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f7048a + ", mFlexLinePosition=" + this.f7049b + ", mCoordinate=" + this.f7050c + ", mPerpendicularCoordinate=" + this.f7051d + ", mLayoutFromEnd=" + this.f7052e + ", mValid=" + this.f7053f + ", mAssignedFromSavedState=" + this.f7054g + '}';
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f7063h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f7064i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f7065j;

        private c() {
            this.f7063h = 1;
            this.f7064i = 1;
        }

        static /* synthetic */ int i(c cVar) {
            int i11 = cVar.f7058c;
            cVar.f7058c = i11 + 1;
            return i11;
        }

        static /* synthetic */ int j(c cVar) {
            int i11 = cVar.f7058c;
            cVar.f7058c = i11 - 1;
            return i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean w(RecyclerView.State state, List<com.google.android.flexbox.b> list) {
            int i11;
            int i12 = this.f7059d;
            return i12 >= 0 && i12 < state.getItemCount() && (i11 = this.f7058c) >= 0 && i11 < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f7056a + ", mFlexLinePosition=" + this.f7058c + ", mPosition=" + this.f7059d + ", mOffset=" + this.f7060e + ", mScrollingOffset=" + this.f7061f + ", mLastScrollDelta=" + this.f7062g + ", mItemDirection=" + this.f7063h + ", mLayoutDirection=" + this.f7064i + '}';
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    private View A(int i11, int i12, int i13) {
        t();
        ensureLayoutState();
        int startAfterPadding = this.f7031s.getStartAfterPadding();
        int endAfterPadding = this.f7031s.getEndAfterPadding();
        int i14 = i12 > i11 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            int position = getPosition(childAt);
            if (position >= 0 && position < i13) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f7031s.getDecoratedStart(childAt) >= startAfterPadding && this.f7031s.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i11 += i14;
        }
        return view != null ? view : view2;
    }

    private int B(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    private int C(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    private int D(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    private int E(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    private int H(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        t();
        int i12 = 1;
        this.f7029q.f7065j = true;
        boolean z11 = !j() && this.f7023f;
        if (!z11 ? i11 <= 0 : i11 >= 0) {
            i12 = -1;
        }
        int iAbs = Math.abs(i11);
        b0(i12, iAbs);
        int iU = this.f7029q.f7061f + u(recycler, state, this.f7029q);
        if (iU < 0) {
            return 0;
        }
        if (z11) {
            if (iAbs > iU) {
                i11 = (-i12) * iU;
            }
        } else if (iAbs > iU) {
            i11 = i12 * iU;
        }
        this.f7031s.offsetChildren(-i11);
        this.f7029q.f7062g = i11;
        return i11;
    }

    private int I(int i11) {
        int iMin;
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        t();
        boolean zJ = j();
        View view = this.L;
        int width = zJ ? view.getWidth() : view.getHeight();
        int width2 = zJ ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i11);
            if (i11 < 0) {
                iMin = Math.min((width2 + this.f7030r.f7051d) - width, iAbs);
            } else {
                if (this.f7030r.f7051d + i11 <= 0) {
                    return i11;
                }
                iMin = this.f7030r.f7051d;
            }
        } else {
            if (i11 > 0) {
                return Math.min((width2 - this.f7030r.f7051d) - width, i11);
            }
            if (this.f7030r.f7051d + i11 >= 0) {
                return i11;
            }
            iMin = this.f7030r.f7051d;
        }
        return -iMin;
    }

    private boolean K(View view, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iC = C(view);
        int iE = E(view);
        int iD = D(view);
        int iB = B(view);
        return z11 ? (paddingLeft <= iC && width >= iD) && (paddingTop <= iE && height >= iB) : (iC >= width || iD >= paddingLeft) && (iE >= height || iB >= paddingTop);
    }

    private int L(com.google.android.flexbox.b bVar, c cVar) {
        return j() ? M(bVar, cVar) : N(bVar, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int M(com.google.android.flexbox.b r22, com.google.android.flexbox.FlexboxLayoutManager.c r23) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.M(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int N(com.google.android.flexbox.b r26, com.google.android.flexbox.FlexboxLayoutManager.c r27) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.N(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    private void O(RecyclerView.Recycler recycler, c cVar) {
        if (cVar.f7065j) {
            if (cVar.f7064i == -1) {
                P(recycler, cVar);
            } else {
                Q(recycler, cVar);
            }
        }
    }

    private void P(RecyclerView.Recycler recycler, c cVar) {
        if (cVar.f7061f < 0) {
            return;
        }
        this.f7031s.getEnd();
        int unused = cVar.f7061f;
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        int i11 = childCount - 1;
        int i12 = this.f7026k.f7084c[getPosition(getChildAt(i11))];
        if (i12 == -1) {
            return;
        }
        com.google.android.flexbox.b bVar = this.f7025i.get(i12);
        int i13 = i11;
        while (true) {
            if (i13 < 0) {
                break;
            }
            View childAt = getChildAt(i13);
            if (!q(childAt, cVar.f7061f)) {
                break;
            }
            if (bVar.f7080o == getPosition(childAt)) {
                if (i12 <= 0) {
                    childCount = i13;
                    break;
                } else {
                    i12 += cVar.f7064i;
                    bVar = this.f7025i.get(i12);
                    childCount = i13;
                }
            }
            i13--;
        }
        recycleChildren(recycler, childCount, i11);
    }

    private void Q(RecyclerView.Recycler recycler, c cVar) {
        int childCount;
        if (cVar.f7061f >= 0 && (childCount = getChildCount()) != 0) {
            int i11 = this.f7026k.f7084c[getPosition(getChildAt(0))];
            int i12 = -1;
            if (i11 == -1) {
                return;
            }
            com.google.android.flexbox.b bVar = this.f7025i.get(i11);
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i13);
                if (!r(childAt, cVar.f7061f)) {
                    break;
                }
                if (bVar.f7081p == getPosition(childAt)) {
                    if (i11 >= this.f7025i.size() - 1) {
                        i12 = i13;
                        break;
                    } else {
                        i11 += cVar.f7064i;
                        bVar = this.f7025i.get(i11);
                        i12 = i13;
                    }
                }
                i13++;
            }
            recycleChildren(recycler, 0, i12);
        }
    }

    private void R() {
        int heightMode = j() ? getHeightMode() : getWidthMode();
        this.f7029q.f7057b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    private void S() {
        int layoutDirection = getLayoutDirection();
        int i11 = this.f7018a;
        if (i11 == 0) {
            this.f7023f = layoutDirection == 1;
            this.f7024g = this.f7019b == 2;
            return;
        }
        if (i11 == 1) {
            this.f7023f = layoutDirection != 1;
            this.f7024g = this.f7019b == 2;
            return;
        }
        if (i11 == 2) {
            boolean z11 = layoutDirection == 1;
            this.f7023f = z11;
            if (this.f7019b == 2) {
                this.f7023f = !z11;
            }
            this.f7024g = false;
            return;
        }
        if (i11 != 3) {
            this.f7023f = false;
            this.f7024g = false;
            return;
        }
        boolean z12 = layoutDirection == 1;
        this.f7023f = z12;
        if (this.f7019b == 2) {
            this.f7023f = !z12;
        }
        this.f7024g = true;
    }

    private boolean W(RecyclerView.State state, b bVar) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewX = bVar.f7052e ? x(state.getItemCount()) : v(state.getItemCount());
        if (viewX == null) {
            return false;
        }
        bVar.r(viewX);
        if (!state.isPreLayout() && supportsPredictiveItemAnimations()) {
            if (this.f7031s.getDecoratedStart(viewX) >= this.f7031s.getEndAfterPadding() || this.f7031s.getDecoratedEnd(viewX) < this.f7031s.getStartAfterPadding()) {
                bVar.f7050c = bVar.f7052e ? this.f7031s.getEndAfterPadding() : this.f7031s.getStartAfterPadding();
            }
        }
        return true;
    }

    private boolean X(RecyclerView.State state, b bVar, SavedState savedState) {
        int i11;
        if (!state.isPreLayout() && (i11 = this.f7034x) != -1) {
            if (i11 >= 0 && i11 < state.getItemCount()) {
                bVar.f7048a = this.f7034x;
                bVar.f7049b = this.f7026k.f7084c[bVar.f7048a];
                SavedState savedState2 = this.f7033w;
                if (savedState2 != null && savedState2.h(state.getItemCount())) {
                    bVar.f7050c = this.f7031s.getStartAfterPadding() + savedState.f7047b;
                    bVar.f7054g = true;
                    bVar.f7049b = -1;
                    return true;
                }
                if (this.f7035y != Integer.MIN_VALUE) {
                    if (j() || !this.f7023f) {
                        bVar.f7050c = this.f7031s.getStartAfterPadding() + this.f7035y;
                    } else {
                        bVar.f7050c = this.f7035y - this.f7031s.getEndPadding();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.f7034x);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        bVar.f7052e = this.f7034x < getPosition(getChildAt(0));
                    }
                    bVar.q();
                } else {
                    if (this.f7031s.getDecoratedMeasurement(viewFindViewByPosition) > this.f7031s.getTotalSpace()) {
                        bVar.q();
                        return true;
                    }
                    if (this.f7031s.getDecoratedStart(viewFindViewByPosition) - this.f7031s.getStartAfterPadding() < 0) {
                        bVar.f7050c = this.f7031s.getStartAfterPadding();
                        bVar.f7052e = false;
                        return true;
                    }
                    if (this.f7031s.getEndAfterPadding() - this.f7031s.getDecoratedEnd(viewFindViewByPosition) < 0) {
                        bVar.f7050c = this.f7031s.getEndAfterPadding();
                        bVar.f7052e = true;
                        return true;
                    }
                    bVar.f7050c = bVar.f7052e ? this.f7031s.getDecoratedEnd(viewFindViewByPosition) + this.f7031s.getTotalSpaceChange() : this.f7031s.getDecoratedStart(viewFindViewByPosition);
                }
                return true;
            }
            this.f7034x = -1;
            this.f7035y = Integer.MIN_VALUE;
        }
        return false;
    }

    private void Y(RecyclerView.State state, b bVar) {
        if (X(state, bVar, this.f7033w) || W(state, bVar)) {
            return;
        }
        bVar.q();
        bVar.f7048a = 0;
        bVar.f7049b = 0;
    }

    private void Z(int i11) {
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        if (i11 >= iFindLastVisibleItemPosition) {
            return;
        }
        int childCount = getChildCount();
        this.f7026k.t(childCount);
        this.f7026k.u(childCount);
        this.f7026k.s(childCount);
        if (i11 >= this.f7026k.f7084c.length) {
            return;
        }
        this.M = i11;
        View childClosestToStart = getChildClosestToStart();
        if (childClosestToStart == null) {
            return;
        }
        if (iFindFirstVisibleItemPosition > i11 || i11 > iFindLastVisibleItemPosition) {
            this.f7034x = getPosition(childClosestToStart);
            if (j() || !this.f7023f) {
                this.f7035y = this.f7031s.getDecoratedStart(childClosestToStart) - this.f7031s.getStartAfterPadding();
            } else {
                this.f7035y = this.f7031s.getDecoratedEnd(childClosestToStart) + this.f7031s.getEndPadding();
            }
        }
    }

    private void a0(int i11) {
        boolean z11;
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        if (j()) {
            int i13 = this.f7036z;
            z11 = (i13 == Integer.MIN_VALUE || i13 == width) ? false : true;
            i12 = this.f7029q.f7057b ? this.I.getResources().getDisplayMetrics().heightPixels : this.f7029q.f7056a;
        } else {
            int i14 = this.A;
            z11 = (i14 == Integer.MIN_VALUE || i14 == height) ? false : true;
            i12 = this.f7029q.f7057b ? this.I.getResources().getDisplayMetrics().widthPixels : this.f7029q.f7056a;
        }
        int i15 = i12;
        this.f7036z = width;
        this.A = height;
        int i16 = this.M;
        if (i16 == -1 && (this.f7034x != -1 || z11)) {
            if (this.f7030r.f7052e) {
                return;
            }
            this.f7025i.clear();
            this.P.a();
            if (j()) {
                this.f7026k.e(this.P, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.f7030r.f7048a, this.f7025i);
            } else {
                this.f7026k.h(this.P, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.f7030r.f7048a, this.f7025i);
            }
            this.f7025i = this.P.f7087a;
            this.f7026k.p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f7026k.W();
            b bVar = this.f7030r;
            bVar.f7049b = this.f7026k.f7084c[bVar.f7048a];
            this.f7029q.f7058c = this.f7030r.f7049b;
            return;
        }
        int iMin = i16 != -1 ? Math.min(i16, this.f7030r.f7048a) : this.f7030r.f7048a;
        this.P.a();
        if (j()) {
            if (this.f7025i.size() > 0) {
                this.f7026k.j(this.f7025i, iMin);
                this.f7026k.b(this.P, iMakeMeasureSpec, iMakeMeasureSpec2, i15, iMin, this.f7030r.f7048a, this.f7025i);
            } else {
                this.f7026k.s(i11);
                this.f7026k.d(this.P, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.f7025i);
            }
        } else if (this.f7025i.size() > 0) {
            this.f7026k.j(this.f7025i, iMin);
            this.f7026k.b(this.P, iMakeMeasureSpec2, iMakeMeasureSpec, i15, iMin, this.f7030r.f7048a, this.f7025i);
        } else {
            this.f7026k.s(i11);
            this.f7026k.g(this.P, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.f7025i);
        }
        this.f7025i = this.P.f7087a;
        this.f7026k.q(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
        this.f7026k.X(iMin);
    }

    private void b0(int i11, int i12) {
        this.f7029q.f7064i = i11;
        boolean zJ = j();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z11 = !zJ && this.f7023f;
        if (i11 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            this.f7029q.f7060e = this.f7031s.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View viewY = y(childAt, this.f7025i.get(this.f7026k.f7084c[position]));
            this.f7029q.f7063h = 1;
            c cVar = this.f7029q;
            cVar.f7059d = position + cVar.f7063h;
            if (this.f7026k.f7084c.length <= this.f7029q.f7059d) {
                this.f7029q.f7058c = -1;
            } else {
                c cVar2 = this.f7029q;
                cVar2.f7058c = this.f7026k.f7084c[cVar2.f7059d];
            }
            if (z11) {
                this.f7029q.f7060e = this.f7031s.getDecoratedStart(viewY);
                this.f7029q.f7061f = (-this.f7031s.getDecoratedStart(viewY)) + this.f7031s.getStartAfterPadding();
                c cVar3 = this.f7029q;
                cVar3.f7061f = cVar3.f7061f >= 0 ? this.f7029q.f7061f : 0;
            } else {
                this.f7029q.f7060e = this.f7031s.getDecoratedEnd(viewY);
                this.f7029q.f7061f = this.f7031s.getDecoratedEnd(viewY) - this.f7031s.getEndAfterPadding();
            }
            if ((this.f7029q.f7058c == -1 || this.f7029q.f7058c > this.f7025i.size() - 1) && this.f7029q.f7059d <= getFlexItemCount()) {
                int i13 = i12 - this.f7029q.f7061f;
                this.P.a();
                if (i13 > 0) {
                    if (zJ) {
                        this.f7026k.d(this.P, iMakeMeasureSpec, iMakeMeasureSpec2, i13, this.f7029q.f7059d, this.f7025i);
                    } else {
                        this.f7026k.g(this.P, iMakeMeasureSpec, iMakeMeasureSpec2, i13, this.f7029q.f7059d, this.f7025i);
                    }
                    this.f7026k.q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f7029q.f7059d);
                    this.f7026k.X(this.f7029q.f7059d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            this.f7029q.f7060e = this.f7031s.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View viewW = w(childAt2, this.f7025i.get(this.f7026k.f7084c[position2]));
            this.f7029q.f7063h = 1;
            int i14 = this.f7026k.f7084c[position2];
            if (i14 == -1) {
                i14 = 0;
            }
            if (i14 > 0) {
                this.f7029q.f7059d = position2 - this.f7025i.get(i14 - 1).b();
            } else {
                this.f7029q.f7059d = -1;
            }
            this.f7029q.f7058c = i14 > 0 ? i14 - 1 : 0;
            if (z11) {
                this.f7029q.f7060e = this.f7031s.getDecoratedEnd(viewW);
                this.f7029q.f7061f = this.f7031s.getDecoratedEnd(viewW) - this.f7031s.getEndAfterPadding();
                c cVar4 = this.f7029q;
                cVar4.f7061f = cVar4.f7061f >= 0 ? this.f7029q.f7061f : 0;
            } else {
                this.f7029q.f7060e = this.f7031s.getDecoratedStart(viewW);
                this.f7029q.f7061f = (-this.f7031s.getDecoratedStart(viewW)) + this.f7031s.getStartAfterPadding();
            }
        }
        c cVar5 = this.f7029q;
        cVar5.f7056a = i12 - cVar5.f7061f;
    }

    private void c0(b bVar, boolean z11, boolean z12) {
        if (z12) {
            R();
        } else {
            this.f7029q.f7057b = false;
        }
        if (j() || !this.f7023f) {
            this.f7029q.f7056a = this.f7031s.getEndAfterPadding() - bVar.f7050c;
        } else {
            this.f7029q.f7056a = bVar.f7050c - getPaddingRight();
        }
        this.f7029q.f7059d = bVar.f7048a;
        this.f7029q.f7063h = 1;
        this.f7029q.f7064i = 1;
        this.f7029q.f7060e = bVar.f7050c;
        this.f7029q.f7061f = Integer.MIN_VALUE;
        this.f7029q.f7058c = bVar.f7049b;
        if (!z11 || this.f7025i.size() <= 1 || bVar.f7049b < 0 || bVar.f7049b >= this.f7025i.size() - 1) {
            return;
        }
        com.google.android.flexbox.b bVar2 = this.f7025i.get(bVar.f7049b);
        c.i(this.f7029q);
        this.f7029q.f7059d += bVar2.b();
    }

    private int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        t();
        View viewV = v(itemCount);
        View viewX = x(itemCount);
        if (state.getItemCount() == 0 || viewV == null || viewX == null) {
            return 0;
        }
        return Math.min(this.f7031s.getTotalSpace(), this.f7031s.getDecoratedEnd(viewX) - this.f7031s.getDecoratedStart(viewV));
    }

    private int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewV = v(itemCount);
        View viewX = x(itemCount);
        if (state.getItemCount() != 0 && viewV != null && viewX != null) {
            int position = getPosition(viewV);
            int position2 = getPosition(viewX);
            int iAbs = Math.abs(this.f7031s.getDecoratedEnd(viewX) - this.f7031s.getDecoratedStart(viewV));
            int i11 = this.f7026k.f7084c[position];
            if (i11 != 0 && i11 != -1) {
                return Math.round((i11 * (iAbs / ((r4[position2] - i11) + 1))) + (this.f7031s.getStartAfterPadding() - this.f7031s.getDecoratedStart(viewV)));
            }
        }
        return 0;
    }

    private int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewV = v(itemCount);
        View viewX = x(itemCount);
        if (state.getItemCount() == 0 || viewV == null || viewX == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f7031s.getDecoratedEnd(viewX) - this.f7031s.getDecoratedStart(viewV)) / ((findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    private void d0(b bVar, boolean z11, boolean z12) {
        if (z12) {
            R();
        } else {
            this.f7029q.f7057b = false;
        }
        if (j() || !this.f7023f) {
            this.f7029q.f7056a = bVar.f7050c - this.f7031s.getStartAfterPadding();
        } else {
            this.f7029q.f7056a = (this.L.getWidth() - bVar.f7050c) - this.f7031s.getStartAfterPadding();
        }
        this.f7029q.f7059d = bVar.f7048a;
        this.f7029q.f7063h = 1;
        this.f7029q.f7064i = -1;
        this.f7029q.f7060e = bVar.f7050c;
        this.f7029q.f7061f = Integer.MIN_VALUE;
        this.f7029q.f7058c = bVar.f7049b;
        if (!z11 || bVar.f7049b <= 0 || this.f7025i.size() <= bVar.f7049b) {
            return;
        }
        com.google.android.flexbox.b bVar2 = this.f7025i.get(bVar.f7049b);
        c.j(this.f7029q);
        this.f7029q.f7059d -= bVar2.b();
    }

    private void ensureLayoutState() {
        if (this.f7029q == null) {
            this.f7029q = new c();
        }
    }

    private int fixLayoutEndGap(int i11, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z11) {
        int iH;
        int endAfterPadding;
        if (!j() && this.f7023f) {
            int startAfterPadding = i11 - this.f7031s.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iH = H(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.f7031s.getEndAfterPadding() - i11;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iH = -H(-endAfterPadding2, recycler, state);
        }
        int i12 = i11 + iH;
        if (!z11 || (endAfterPadding = this.f7031s.getEndAfterPadding() - i12) <= 0) {
            return iH;
        }
        this.f7031s.offsetChildren(endAfterPadding);
        return endAfterPadding + iH;
    }

    private int fixLayoutStartGap(int i11, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z11) {
        int iH;
        int startAfterPadding;
        if (j() || !this.f7023f) {
            int startAfterPadding2 = i11 - this.f7031s.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iH = -H(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.f7031s.getEndAfterPadding() - i11;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iH = H(-endAfterPadding, recycler, state);
        }
        int i12 = i11 + iH;
        if (!z11 || (startAfterPadding = i12 - this.f7031s.getStartAfterPadding()) <= 0) {
            return iH;
        }
        this.f7031s.offsetChildren(-startAfterPadding);
        return iH - startAfterPadding;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private static boolean isMeasurementUpToDate(int i11, int i12, int i13) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        if (i13 > 0 && i11 != i13) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i11;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i11;
        }
        return true;
    }

    private boolean q(View view, int i11) {
        return (j() || !this.f7023f) ? this.f7031s.getDecoratedStart(view) >= this.f7031s.getEnd() - i11 : this.f7031s.getDecoratedEnd(view) <= i11;
    }

    private boolean r(View view, int i11) {
        return (j() || !this.f7023f) ? this.f7031s.getDecoratedEnd(view) <= i11 : this.f7031s.getEnd() - this.f7031s.getDecoratedStart(view) <= i11;
    }

    private void recycleChildren(RecyclerView.Recycler recycler, int i11, int i12) {
        while (i12 >= i11) {
            removeAndRecycleViewAt(i12, recycler);
            i12--;
        }
    }

    private void s() {
        this.f7025i.clear();
        this.f7030r.s();
        this.f7030r.f7051d = 0;
    }

    private boolean shouldMeasureChild(View view, int i11, int i12, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i12, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    private void t() {
        if (this.f7031s != null) {
            return;
        }
        if (j()) {
            if (this.f7019b == 0) {
                this.f7031s = OrientationHelper.createHorizontalHelper(this);
                this.f7032v = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f7031s = OrientationHelper.createVerticalHelper(this);
                this.f7032v = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.f7019b == 0) {
            this.f7031s = OrientationHelper.createVerticalHelper(this);
            this.f7032v = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f7031s = OrientationHelper.createHorizontalHelper(this);
            this.f7032v = OrientationHelper.createVerticalHelper(this);
        }
    }

    private int u(RecyclerView.Recycler recycler, RecyclerView.State state, c cVar) {
        if (cVar.f7061f != Integer.MIN_VALUE) {
            if (cVar.f7056a < 0) {
                cVar.f7061f += cVar.f7056a;
            }
            O(recycler, cVar);
        }
        int i11 = cVar.f7056a;
        int iA = cVar.f7056a;
        boolean zJ = j();
        int iL = 0;
        while (true) {
            if ((iA <= 0 && !this.f7029q.f7057b) || !cVar.w(state, this.f7025i)) {
                break;
            }
            com.google.android.flexbox.b bVar = this.f7025i.get(cVar.f7058c);
            cVar.f7059d = bVar.f7080o;
            iL += L(bVar, cVar);
            if (zJ || !this.f7023f) {
                cVar.f7060e += bVar.a() * cVar.f7064i;
            } else {
                cVar.f7060e -= bVar.a() * cVar.f7064i;
            }
            iA -= bVar.a();
        }
        cVar.f7056a -= iL;
        if (cVar.f7061f != Integer.MIN_VALUE) {
            cVar.f7061f += iL;
            if (cVar.f7056a < 0) {
                cVar.f7061f += cVar.f7056a;
            }
            O(recycler, cVar);
        }
        return i11 - cVar.f7056a;
    }

    private View v(int i11) {
        View viewA = A(0, getChildCount(), i11);
        if (viewA == null) {
            return null;
        }
        int i12 = this.f7026k.f7084c[getPosition(viewA)];
        if (i12 == -1) {
            return null;
        }
        return w(viewA, this.f7025i.get(i12));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View w(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r7 = r7.f7073h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f7023f
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f7031s
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f7031s
            int r4 = r4.getDecoratedEnd(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f7031s
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f7031s
            int r4 = r4.getDecoratedStart(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.w(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    private View x(int i11) {
        View viewA = A(getChildCount() - 1, -1, i11);
        if (viewA == null) {
            return null;
        }
        return y(viewA, this.f7025i.get(this.f7026k.f7084c[getPosition(viewA)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View y(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f7073h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f7023f
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f7031s
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f7031s
            int r4 = r4.getDecoratedStart(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f7031s
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f7031s
            int r4 = r4.getDecoratedEnd(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.y(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    private View z(int i11, int i12, boolean z11) {
        int i13 = i12 > i11 ? 1 : -1;
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (K(childAt, z11)) {
                return childAt;
            }
            i11 += i13;
        }
        return null;
    }

    public List<com.google.android.flexbox.b> F() {
        ArrayList arrayList = new ArrayList(this.f7025i.size());
        int size = this.f7025i.size();
        for (int i11 = 0; i11 < size; i11++) {
            com.google.android.flexbox.b bVar = this.f7025i.get(i11);
            if (bVar.b() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    int G(int i11) {
        return this.f7026k.f7084c[i11];
    }

    boolean J() {
        return this.f7023f;
    }

    public void T(int i11) {
        int i12 = this.f7021d;
        if (i12 != i11) {
            if (i12 == 4 || i11 == 4) {
                removeAllViews();
                s();
            }
            this.f7021d = i11;
            requestLayout();
        }
    }

    public void U(int i11) {
        if (this.f7018a != i11) {
            removeAllViews();
            this.f7018a = i11;
            this.f7031s = null;
            this.f7032v = null;
            s();
            requestLayout();
        }
    }

    public void V(int i11) {
        if (i11 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i12 = this.f7019b;
        if (i12 != i11) {
            if (i12 == 0 || i11 == 0) {
                removeAllViews();
                s();
            }
            this.f7019b = i11;
            this.f7031s = null;
            this.f7032v = null;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void a(View view, int i11, int i12, com.google.android.flexbox.b bVar) {
        calculateItemDecorationsForChild(view, Q);
        if (j()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            bVar.f7070e += leftDecorationWidth;
            bVar.f7071f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            bVar.f7070e += topDecorationHeight;
            bVar.f7071f += topDecorationHeight;
        }
    }

    @Override // com.google.android.flexbox.a
    public View b(int i11) {
        View view = this.H.get(i11);
        return view != null ? view : this.f7027o.getViewForPosition(i11);
    }

    @Override // com.google.android.flexbox.a
    public int c(int i11, int i12, int i13) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i12, i13, canScrollVertically());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return !j() || getWidth() > this.L.getWidth();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return j() || getHeight() > this.L.getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        computeScrollOffset(state);
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i11) {
        if (getChildCount() == 0) {
            return null;
        }
        int i12 = i11 < getPosition(getChildAt(0)) ? -1 : 1;
        return j() ? new PointF(0.0f, i12) : new PointF(i12, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // com.google.android.flexbox.a
    public int d(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (j()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.a
    public View e(int i11) {
        return b(i11);
    }

    @Override // com.google.android.flexbox.a
    public int f(View view, int i11, int i12) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (j()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    public int findFirstVisibleItemPosition() {
        View viewZ = z(0, getChildCount(), false);
        if (viewZ == null) {
            return -1;
        }
        return getPosition(viewZ);
    }

    public int findLastVisibleItemPosition() {
        View viewZ = z(getChildCount() - 1, -1, false);
        if (viewZ == null) {
            return -1;
        }
        return getPosition(viewZ);
    }

    @Override // com.google.android.flexbox.a
    public int g(int i11, int i12, int i13) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i12, i13, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f7021d;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f7018a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.f7028p.getItemCount();
    }

    @Override // com.google.android.flexbox.a
    public List<com.google.android.flexbox.b> getFlexLinesInternal() {
        return this.f7025i;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f7019b;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.f7025i.size() == 0) {
            return 0;
        }
        int size = this.f7025i.size();
        int iMax = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            iMax = Math.max(iMax, this.f7025i.get(i11).f7070e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f7022e;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f7025i.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += this.f7025i.get(i12).f7072g;
        }
        return i11;
    }

    @Override // com.google.android.flexbox.a
    public void i(int i11, View view) {
        this.H.put(i11, view);
    }

    @Override // com.google.android.flexbox.a
    public boolean j() {
        int i11 = this.f7018a;
        return i11 == 0 || i11 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.L = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.B) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsAdded(recyclerView, i11, i12);
        Z(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i11, int i12, int i13) {
        super.onItemsMoved(recyclerView, i11, i12, i13);
        Z(Math.min(i11, i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsRemoved(recyclerView, i11, i12);
        Z(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12, Object obj) {
        super.onItemsUpdated(recyclerView, i11, i12, obj);
        Z(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i11;
        int i12;
        this.f7027o = recycler;
        this.f7028p = state;
        int itemCount = state.getItemCount();
        if (itemCount == 0 && state.isPreLayout()) {
            return;
        }
        S();
        t();
        ensureLayoutState();
        this.f7026k.t(itemCount);
        this.f7026k.u(itemCount);
        this.f7026k.s(itemCount);
        this.f7029q.f7065j = false;
        SavedState savedState = this.f7033w;
        if (savedState != null && savedState.h(itemCount)) {
            this.f7034x = this.f7033w.f7046a;
        }
        if (!this.f7030r.f7053f || this.f7034x != -1 || this.f7033w != null) {
            this.f7030r.s();
            Y(state, this.f7030r);
            this.f7030r.f7053f = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f7030r.f7052e) {
            d0(this.f7030r, false, true);
        } else {
            c0(this.f7030r, false, true);
        }
        a0(itemCount);
        if (this.f7030r.f7052e) {
            u(recycler, state, this.f7029q);
            i12 = this.f7029q.f7060e;
            c0(this.f7030r, true, false);
            u(recycler, state, this.f7029q);
            i11 = this.f7029q.f7060e;
        } else {
            u(recycler, state, this.f7029q);
            i11 = this.f7029q.f7060e;
            d0(this.f7030r, true, false);
            u(recycler, state, this.f7029q);
            i12 = this.f7029q.f7060e;
        }
        if (getChildCount() > 0) {
            if (this.f7030r.f7052e) {
                fixLayoutStartGap(i12 + fixLayoutEndGap(i11, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i11 + fixLayoutStartGap(i12, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f7033w = null;
        this.f7034x = -1;
        this.f7035y = Integer.MIN_VALUE;
        this.M = -1;
        this.f7030r.s();
        this.H.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f7033w = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.f7033w != null) {
            return new SavedState(this.f7033w);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            savedState.f7046a = getPosition(childClosestToStart);
            savedState.f7047b = this.f7031s.getDecoratedStart(childClosestToStart) - this.f7031s.getStartAfterPadding();
        } else {
            savedState.i();
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!j()) {
            int iH = H(i11, recycler, state);
            this.H.clear();
            return iH;
        }
        int I = I(i11);
        this.f7030r.f7051d += I;
        this.f7032v.offsetChildren(-I);
        return I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        this.f7034x = i11;
        this.f7035y = Integer.MIN_VALUE;
        SavedState savedState = this.f7033w;
        if (savedState != null) {
            savedState.i();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (j()) {
            int iH = H(i11, recycler, state);
            this.H.clear();
            return iH;
        }
        int I = I(i11);
        this.f7030r.f7051d += I;
        this.f7032v.offsetChildren(-I);
        return I;
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<com.google.android.flexbox.b> list) {
        this.f7025i = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i11) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i11);
        startSmoothScroll(linearSmoothScroller);
    }

    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7047b;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(int i11) {
            int i12 = this.f7046a;
            return i12 >= 0 && i12 < i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i() {
            this.f7046a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f7046a + ", mAnchorOffset=" + this.f7047b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f7046a);
            parcel.writeInt(this.f7047b);
        }

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.f7046a = parcel.readInt();
            this.f7047b = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.f7046a = savedState.f7046a;
            this.f7047b = savedState.f7047b;
        }
    }

    public FlexboxLayoutManager(Context context, int i11, int i12) {
        this.f7022e = -1;
        this.f7025i = new ArrayList();
        this.f7026k = new com.google.android.flexbox.c(this);
        this.f7030r = new b();
        this.f7034x = -1;
        this.f7035y = Integer.MIN_VALUE;
        this.f7036z = Integer.MIN_VALUE;
        this.A = Integer.MIN_VALUE;
        this.H = new SparseArray<>();
        this.M = -1;
        this.P = new c.b();
        U(i11);
        V(i12);
        T(4);
        setAutoMeasureEnabled(true);
        this.I = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsUpdated(recyclerView, i11, i12);
        Z(i11);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f7037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f7038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f7040d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7041e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7042f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7043g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f7044i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f7045k;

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
            this.f7037a = 0.0f;
            this.f7038b = 1.0f;
            this.f7039c = -1;
            this.f7040d = -1.0f;
            this.f7043g = 16777215;
            this.f7044i = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int C() {
            return this.f7039c;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float D() {
            return this.f7038b;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float H() {
            return this.f7037a;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float J() {
            return this.f7040d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean M() {
            return this.f7045k;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int P() {
            return this.f7043g;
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
            return this.f7042f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int X() {
            return this.f7044i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int g() {
            return this.f7041e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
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
            parcel.writeFloat(this.f7037a);
            parcel.writeFloat(this.f7038b);
            parcel.writeInt(this.f7039c);
            parcel.writeFloat(this.f7040d);
            parcel.writeInt(this.f7041e);
            parcel.writeInt(this.f7042f);
            parcel.writeInt(this.f7043g);
            parcel.writeInt(this.f7044i);
            parcel.writeByte(this.f7045k ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i11, int i12) {
            super(i11, i12);
            this.f7037a = 0.0f;
            this.f7038b = 1.0f;
            this.f7039c = -1;
            this.f7040d = -1.0f;
            this.f7043g = 16777215;
            this.f7044i = 16777215;
        }

        protected LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f7037a = 0.0f;
            this.f7038b = 1.0f;
            this.f7039c = -1;
            this.f7040d = -1.0f;
            this.f7043g = 16777215;
            this.f7044i = 16777215;
            this.f7037a = parcel.readFloat();
            this.f7038b = parcel.readFloat();
            this.f7039c = parcel.readInt();
            this.f7040d = parcel.readFloat();
            this.f7041e = parcel.readInt();
            this.f7042f = parcel.readInt();
            this.f7043g = parcel.readInt();
            this.f7044i = parcel.readInt();
            this.f7045k = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f7022e = -1;
        this.f7025i = new ArrayList();
        this.f7026k = new com.google.android.flexbox.c(this);
        this.f7030r = new b();
        this.f7034x = -1;
        this.f7035y = Integer.MIN_VALUE;
        this.f7036z = Integer.MIN_VALUE;
        this.A = Integer.MIN_VALUE;
        this.H = new SparseArray<>();
        this.M = -1;
        this.P = new c.b();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i11, i12);
        int i13 = properties.orientation;
        if (i13 != 0) {
            if (i13 == 1) {
                if (properties.reverseLayout) {
                    U(3);
                } else {
                    U(2);
                }
            }
        } else if (properties.reverseLayout) {
            U(1);
        } else {
            U(0);
        }
        V(1);
        T(4);
        setAutoMeasureEnabled(true);
        this.I = context;
    }

    @Override // com.google.android.flexbox.a
    public void h(com.google.android.flexbox.b bVar) {
    }
}
