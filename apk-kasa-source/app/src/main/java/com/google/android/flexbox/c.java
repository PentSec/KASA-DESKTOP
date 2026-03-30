package com.google.android.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.MarginLayoutParamsCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlexboxHelper.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.flexbox.a f7082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f7083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    int[] f7084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    long[] f7085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private long[] f7086e;

    /* JADX INFO: compiled from: FlexboxHelper.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<com.google.android.flexbox.b> f7087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7088b;

        b() {
        }

        void a() {
            this.f7087a = null;
            this.f7088b = 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlexboxHelper.java */
    private static class C0088c implements Comparable<C0088c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7090b;

        private C0088c() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull C0088c c0088c) {
            int i11 = this.f7090b;
            int i12 = c0088c.f7090b;
            return i11 != i12 ? i11 - i12 : this.f7089a - c0088c.f7089a;
        }

        public String toString() {
            return "Order{order=" + this.f7090b + ", index=" + this.f7089a + '}';
        }
    }

    c(com.google.android.flexbox.a aVar) {
        this.f7082a = aVar;
    }

    private int A(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.r() : flexItem.U();
    }

    private int B(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.U() : flexItem.r();
    }

    private int C(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.k() : flexItem.T();
    }

    private int D(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.T() : flexItem.k();
    }

    private int E(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.getHeight() : flexItem.getWidth();
    }

    private int F(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.getWidth() : flexItem.getHeight();
    }

    private int G(boolean z11) {
        return z11 ? this.f7082a.getPaddingBottom() : this.f7082a.getPaddingEnd();
    }

    private int H(boolean z11) {
        return z11 ? this.f7082a.getPaddingEnd() : this.f7082a.getPaddingBottom();
    }

    private int I(boolean z11) {
        return z11 ? this.f7082a.getPaddingTop() : this.f7082a.getPaddingStart();
    }

    private int J(boolean z11) {
        return z11 ? this.f7082a.getPaddingStart() : this.f7082a.getPaddingTop();
    }

    private int K(View view, boolean z11) {
        return z11 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int L(View view, boolean z11) {
        return z11 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean M(int i11, int i12, com.google.android.flexbox.b bVar) {
        return i11 == i12 - 1 && bVar.c() != 0;
    }

    private boolean O(View view, int i11, int i12, int i13, int i14, FlexItem flexItem, int i15, int i16, int i17) {
        if (this.f7082a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.M()) {
            return true;
        }
        if (i11 == 0) {
            return false;
        }
        int maxLine = this.f7082a.getMaxLine();
        if (maxLine != -1 && maxLine <= i17 + 1) {
            return false;
        }
        int iF = this.f7082a.f(view, i15, i16);
        if (iF > 0) {
            i14 += iF;
        }
        return i12 < i13 + i14;
    }

    private void S(int i11, int i12, com.google.android.flexbox.b bVar, int i13, int i14, boolean z11) {
        int i15;
        int i16;
        int iMax;
        int i17 = bVar.f7070e;
        float f11 = bVar.f7076k;
        float f12 = 0.0f;
        if (f11 <= 0.0f || i13 > i17) {
            return;
        }
        float f13 = (i17 - i13) / f11;
        bVar.f7070e = i14 + bVar.f7071f;
        if (!z11) {
            bVar.f7072g = Integer.MIN_VALUE;
        }
        int i18 = 0;
        boolean z12 = false;
        int i19 = 0;
        float f14 = 0.0f;
        while (i18 < bVar.f7073h) {
            int i21 = bVar.f7080o + i18;
            View viewE = this.f7082a.e(i21);
            if (viewE == null || viewE.getVisibility() == 8) {
                i15 = i17;
                i16 = i18;
            } else {
                FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                int flexDirection = this.f7082a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i15 = i17;
                    int i22 = i18;
                    int measuredWidth = viewE.getMeasuredWidth();
                    long[] jArr = this.f7086e;
                    if (jArr != null) {
                        measuredWidth = x(jArr[i21]);
                    }
                    int measuredHeight = viewE.getMeasuredHeight();
                    long[] jArr2 = this.f7086e;
                    if (jArr2 != null) {
                        measuredHeight = w(jArr2[i21]);
                    }
                    if (this.f7083b[i21] || flexItem.D() <= 0.0f) {
                        i16 = i22;
                    } else {
                        float fD = measuredWidth - (flexItem.D() * f13);
                        i16 = i22;
                        if (i16 == bVar.f7073h - 1) {
                            fD += f14;
                            f14 = 0.0f;
                        }
                        int iRound = Math.round(fD);
                        if (iRound < flexItem.g()) {
                            iRound = flexItem.g();
                            this.f7083b[i21] = true;
                            bVar.f7076k -= flexItem.D();
                            z12 = true;
                        } else {
                            f14 += fD - iRound;
                            double d11 = f14;
                            if (d11 > 1.0d) {
                                iRound++;
                                f14 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                iRound--;
                                f14 += 1.0f;
                            }
                        }
                        int iY = y(i12, flexItem, bVar.f7078m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewE.measure(iMakeMeasureSpec, iY);
                        int measuredWidth2 = viewE.getMeasuredWidth();
                        int measuredHeight2 = viewE.getMeasuredHeight();
                        Y(i21, iMakeMeasureSpec, iY, viewE);
                        this.f7082a.i(i21, viewE);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i19, measuredHeight + flexItem.k() + flexItem.r() + this.f7082a.d(viewE));
                    bVar.f7070e += measuredWidth + flexItem.T() + flexItem.U();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewE.getMeasuredHeight();
                    long[] jArr3 = this.f7086e;
                    if (jArr3 != null) {
                        measuredHeight3 = w(jArr3[i21]);
                    }
                    int measuredWidth3 = viewE.getMeasuredWidth();
                    long[] jArr4 = this.f7086e;
                    if (jArr4 != null) {
                        measuredWidth3 = x(jArr4[i21]);
                    }
                    if (this.f7083b[i21] || flexItem.D() <= f12) {
                        i15 = i17;
                        i16 = i18;
                    } else {
                        float fD2 = measuredHeight3 - (flexItem.D() * f13);
                        if (i18 == bVar.f7073h - 1) {
                            fD2 += f14;
                            f14 = f12;
                        }
                        int iRound2 = Math.round(fD2);
                        if (iRound2 < flexItem.V()) {
                            iRound2 = flexItem.V();
                            this.f7083b[i21] = true;
                            bVar.f7076k -= flexItem.D();
                            i15 = i17;
                            i16 = i18;
                            z12 = true;
                        } else {
                            f14 += fD2 - iRound2;
                            i15 = i17;
                            i16 = i18;
                            double d12 = f14;
                            if (d12 > 1.0d) {
                                iRound2++;
                                f14 -= 1.0f;
                            } else if (d12 < -1.0d) {
                                iRound2--;
                                f14 += 1.0f;
                            }
                        }
                        int iZ = z(i11, flexItem, bVar.f7078m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewE.measure(iZ, iMakeMeasureSpec2);
                        measuredWidth3 = viewE.getMeasuredWidth();
                        int measuredHeight4 = viewE.getMeasuredHeight();
                        Y(i21, iZ, iMakeMeasureSpec2, viewE);
                        this.f7082a.i(i21, viewE);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i19, measuredWidth3 + flexItem.T() + flexItem.U() + this.f7082a.d(viewE));
                    bVar.f7070e += measuredHeight3 + flexItem.k() + flexItem.r();
                }
                bVar.f7072g = Math.max(bVar.f7072g, iMax);
                i19 = iMax;
            }
            i18 = i16 + 1;
            i17 = i15;
            f12 = 0.0f;
        }
        int i23 = i17;
        if (!z12 || i23 == bVar.f7070e) {
            return;
        }
        S(i11, i12, bVar, i13, i14, true);
    }

    private int[] T(int i11, List<C0088c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i11];
        int i12 = 0;
        for (C0088c c0088c : list) {
            int i13 = c0088c.f7089a;
            iArr[i12] = i13;
            sparseIntArray.append(i13, c0088c.f7090b);
            i12++;
        }
        return iArr;
    }

    private void U(View view, int i11, int i12) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i11 - flexItem.T()) - flexItem.U()) - this.f7082a.d(view), flexItem.g()), flexItem.P());
        long[] jArr = this.f7086e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? w(jArr[i12]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        Y(i12, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f7082a.i(i12, view);
    }

    private void V(View view, int i11, int i12) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i11 - flexItem.k()) - flexItem.r()) - this.f7082a.d(view), flexItem.V()), flexItem.X());
        long[] jArr = this.f7086e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? x(jArr[i12]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        Y(i12, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f7082a.i(i12, view);
    }

    private void Y(int i11, int i12, int i13, View view) {
        long[] jArr = this.f7085d;
        if (jArr != null) {
            jArr[i11] = R(i12, i13);
        }
        long[] jArr2 = this.f7086e;
        if (jArr2 != null) {
            jArr2[i11] = R(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List<com.google.android.flexbox.b> list, com.google.android.flexbox.b bVar, int i11, int i12) {
        bVar.f7078m = i12;
        this.f7082a.h(bVar);
        bVar.f7081p = i11;
        list.add(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.g()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.g()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.P()
            if (r1 <= r3) goto L26
            int r1 = r0.P()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.V()
            if (r2 >= r5) goto L32
            int r2 = r0.V()
            goto L3e
        L32:
            int r5 = r0.X()
            if (r2 <= r5) goto L3d
            int r2 = r0.X()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Y(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f7082a
            r0.i(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.c.i(android.view.View, int):void");
    }

    private List<com.google.android.flexbox.b> k(List<com.google.android.flexbox.b> list, int i11, int i12) {
        int i13 = (i11 - i12) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
        bVar.f7072g = i13;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (i14 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add(list.get(i14));
            if (i14 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @NonNull
    private List<C0088c> l(int i11) {
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            FlexItem flexItem = (FlexItem) this.f7082a.b(i12).getLayoutParams();
            C0088c c0088c = new C0088c();
            c0088c.f7090b = flexItem.getOrder();
            c0088c.f7089a = i12;
            arrayList.add(c0088c);
        }
        return arrayList;
    }

    private void r(int i11) {
        boolean[] zArr = this.f7083b;
        if (zArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f7083b = new boolean[i11];
        } else {
            if (zArr.length >= i11) {
                Arrays.fill(zArr, false);
                return;
            }
            int length = zArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f7083b = new boolean[i11];
        }
    }

    private void v(int i11, int i12, com.google.android.flexbox.b bVar, int i13, int i14, boolean z11) {
        int i15;
        int i16;
        int iMax;
        double d11;
        int i17;
        double d12;
        float f11 = bVar.f7075j;
        float f12 = 0.0f;
        if (f11 <= 0.0f || i13 < (i15 = bVar.f7070e)) {
            return;
        }
        float f13 = (i13 - i15) / f11;
        bVar.f7070e = i14 + bVar.f7071f;
        if (!z11) {
            bVar.f7072g = Integer.MIN_VALUE;
        }
        int i18 = 0;
        boolean z12 = false;
        int i19 = 0;
        float f14 = 0.0f;
        while (i18 < bVar.f7073h) {
            int i21 = bVar.f7080o + i18;
            View viewE = this.f7082a.e(i21);
            if (viewE == null || viewE.getVisibility() == 8) {
                i16 = i15;
            } else {
                FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                int flexDirection = this.f7082a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i22 = i15;
                    int measuredWidth = viewE.getMeasuredWidth();
                    long[] jArr = this.f7086e;
                    if (jArr != null) {
                        measuredWidth = x(jArr[i21]);
                    }
                    int measuredHeight = viewE.getMeasuredHeight();
                    long[] jArr2 = this.f7086e;
                    i16 = i22;
                    if (jArr2 != null) {
                        measuredHeight = w(jArr2[i21]);
                    }
                    if (!this.f7083b[i21] && flexItem.H() > 0.0f) {
                        float fH = measuredWidth + (flexItem.H() * f13);
                        if (i18 == bVar.f7073h - 1) {
                            fH += f14;
                            f14 = 0.0f;
                        }
                        int iRound = Math.round(fH);
                        if (iRound > flexItem.P()) {
                            iRound = flexItem.P();
                            this.f7083b[i21] = true;
                            bVar.f7075j -= flexItem.H();
                            z12 = true;
                        } else {
                            f14 += fH - iRound;
                            double d13 = f14;
                            if (d13 > 1.0d) {
                                iRound++;
                                d11 = d13 - 1.0d;
                            } else if (d13 < -1.0d) {
                                iRound--;
                                d11 = d13 + 1.0d;
                            }
                            f14 = (float) d11;
                        }
                        int iY = y(i12, flexItem, bVar.f7078m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewE.measure(iMakeMeasureSpec, iY);
                        int measuredWidth2 = viewE.getMeasuredWidth();
                        int measuredHeight2 = viewE.getMeasuredHeight();
                        Y(i21, iMakeMeasureSpec, iY, viewE);
                        this.f7082a.i(i21, viewE);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i19, measuredHeight + flexItem.k() + flexItem.r() + this.f7082a.d(viewE));
                    bVar.f7070e += measuredWidth + flexItem.T() + flexItem.U();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewE.getMeasuredHeight();
                    long[] jArr3 = this.f7086e;
                    if (jArr3 != null) {
                        measuredHeight3 = w(jArr3[i21]);
                    }
                    int measuredWidth3 = viewE.getMeasuredWidth();
                    long[] jArr4 = this.f7086e;
                    if (jArr4 != null) {
                        measuredWidth3 = x(jArr4[i21]);
                    }
                    if (this.f7083b[i21] || flexItem.H() <= f12) {
                        i17 = i15;
                    } else {
                        float fH2 = measuredHeight3 + (flexItem.H() * f13);
                        if (i18 == bVar.f7073h - 1) {
                            fH2 += f14;
                            f14 = f12;
                        }
                        int iRound2 = Math.round(fH2);
                        if (iRound2 > flexItem.X()) {
                            iRound2 = flexItem.X();
                            this.f7083b[i21] = true;
                            bVar.f7075j -= flexItem.H();
                            i17 = i15;
                            z12 = true;
                        } else {
                            f14 += fH2 - iRound2;
                            i17 = i15;
                            double d14 = f14;
                            if (d14 > 1.0d) {
                                iRound2++;
                                d12 = d14 - 1.0d;
                            } else if (d14 < -1.0d) {
                                iRound2--;
                                d12 = d14 + 1.0d;
                            }
                            f14 = (float) d12;
                        }
                        int iZ = z(i11, flexItem, bVar.f7078m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewE.measure(iZ, iMakeMeasureSpec2);
                        measuredWidth3 = viewE.getMeasuredWidth();
                        int measuredHeight4 = viewE.getMeasuredHeight();
                        Y(i21, iZ, iMakeMeasureSpec2, viewE);
                        this.f7082a.i(i21, viewE);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i19, measuredWidth3 + flexItem.T() + flexItem.U() + this.f7082a.d(viewE));
                    bVar.f7070e += measuredHeight3 + flexItem.k() + flexItem.r();
                    i16 = i17;
                }
                bVar.f7072g = Math.max(bVar.f7072g, iMax);
                i19 = iMax;
            }
            i18++;
            i15 = i16;
            f12 = 0.0f;
        }
        int i23 = i15;
        if (!z12 || i23 == bVar.f7070e) {
            return;
        }
        v(i11, i12, bVar, i13, i14, true);
    }

    private int y(int i11, FlexItem flexItem, int i12) {
        com.google.android.flexbox.a aVar = this.f7082a;
        int iC = aVar.c(i11, aVar.getPaddingTop() + this.f7082a.getPaddingBottom() + flexItem.k() + flexItem.r() + i12, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iC);
        return size > flexItem.X() ? View.MeasureSpec.makeMeasureSpec(flexItem.X(), View.MeasureSpec.getMode(iC)) : size < flexItem.V() ? View.MeasureSpec.makeMeasureSpec(flexItem.V(), View.MeasureSpec.getMode(iC)) : iC;
    }

    private int z(int i11, FlexItem flexItem, int i12) {
        com.google.android.flexbox.a aVar = this.f7082a;
        int iG = aVar.g(i11, aVar.getPaddingLeft() + this.f7082a.getPaddingRight() + flexItem.T() + flexItem.U() + i12, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iG);
        return size > flexItem.P() ? View.MeasureSpec.makeMeasureSpec(flexItem.P(), View.MeasureSpec.getMode(iG)) : size < flexItem.g() ? View.MeasureSpec.makeMeasureSpec(flexItem.g(), View.MeasureSpec.getMode(iG)) : iG;
    }

    boolean N(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f7082a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i11 = 0; i11 < flexItemCount; i11++) {
            View viewB = this.f7082a.b(i11);
            if (viewB != null && ((FlexItem) viewB.getLayoutParams()).getOrder() != sparseIntArray.get(i11)) {
                return true;
            }
        }
        return false;
    }

    void P(View view, com.google.android.flexbox.b bVar, int i11, int i12, int i13, int i14) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f7082a.getAlignItems();
        if (flexItem.C() != -1) {
            alignItems = flexItem.C();
        }
        int i15 = bVar.f7072g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f7082a.getFlexWrap() == 2) {
                    view.layout(i11, (i12 - i15) + view.getMeasuredHeight() + flexItem.k(), i13, (i14 - i15) + view.getMeasuredHeight() + flexItem.k());
                    return;
                } else {
                    int i16 = i12 + i15;
                    view.layout(i11, (i16 - view.getMeasuredHeight()) - flexItem.r(), i13, i16 - flexItem.r());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i15 - view.getMeasuredHeight()) + flexItem.k()) - flexItem.r()) / 2;
                if (this.f7082a.getFlexWrap() != 2) {
                    int i17 = i12 + measuredHeight;
                    view.layout(i11, i17, i13, view.getMeasuredHeight() + i17);
                    return;
                } else {
                    int i18 = i12 - measuredHeight;
                    view.layout(i11, i18, i13, view.getMeasuredHeight() + i18);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f7082a.getFlexWrap() != 2) {
                    int iMax = Math.max(bVar.f7077l - view.getBaseline(), flexItem.k());
                    view.layout(i11, i12 + iMax, i13, i14 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((bVar.f7077l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.r());
                    view.layout(i11, i12 - iMax2, i13, i14 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f7082a.getFlexWrap() != 2) {
            view.layout(i11, i12 + flexItem.k(), i13, i14 + flexItem.k());
        } else {
            view.layout(i11, i12 - flexItem.r(), i13, i14 - flexItem.r());
        }
    }

    void Q(View view, com.google.android.flexbox.b bVar, boolean z11, int i11, int i12, int i13, int i14) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f7082a.getAlignItems();
        if (flexItem.C() != -1) {
            alignItems = flexItem.C();
        }
        int i15 = bVar.f7072g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z11) {
                    view.layout((i11 - i15) + view.getMeasuredWidth() + flexItem.T(), i12, (i13 - i15) + view.getMeasuredWidth() + flexItem.T(), i14);
                    return;
                } else {
                    view.layout(((i11 + i15) - view.getMeasuredWidth()) - flexItem.U(), i12, ((i13 + i15) - view.getMeasuredWidth()) - flexItem.U(), i14);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i15 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                if (z11) {
                    view.layout(i11 - measuredWidth, i12, i13 - measuredWidth, i14);
                    return;
                } else {
                    view.layout(i11 + measuredWidth, i12, i13 + measuredWidth, i14);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z11) {
            view.layout(i11 - flexItem.U(), i12, i13 - flexItem.U(), i14);
        } else {
            view.layout(i11 + flexItem.T(), i12, i13 + flexItem.T(), i14);
        }
    }

    @VisibleForTesting
    long R(int i11, int i12) {
        return (((long) i11) & 4294967295L) | (((long) i12) << 32);
    }

    void W() {
        X(0);
    }

    void X(int i11) {
        View viewE;
        if (i11 >= this.f7082a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f7082a.getFlexDirection();
        if (this.f7082a.getAlignItems() != 4) {
            for (com.google.android.flexbox.b bVar : this.f7082a.getFlexLinesInternal()) {
                for (Integer num : bVar.f7079n) {
                    View viewE2 = this.f7082a.e(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        V(viewE2, bVar.f7072g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        U(viewE2, bVar.f7072g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f7084c;
        List<com.google.android.flexbox.b> flexLinesInternal = this.f7082a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i12 = iArr != null ? iArr[i11] : 0; i12 < size; i12++) {
            com.google.android.flexbox.b bVar2 = flexLinesInternal.get(i12);
            int i13 = bVar2.f7073h;
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = bVar2.f7080o + i14;
                if (i14 < this.f7082a.getFlexItemCount() && (viewE = this.f7082a.e(i15)) != null && viewE.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                    if (flexItem.C() == -1 || flexItem.C() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            V(viewE, bVar2.f7072g, i15);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            U(viewE, bVar2.f7072g, i15);
                        }
                    }
                }
            }
        }
    }

    void b(b bVar, int i11, int i12, int i13, int i14, int i15, @Nullable List<com.google.android.flexbox.b> list) {
        int i16;
        b bVar2;
        int i17;
        int i18;
        int i19;
        List<com.google.android.flexbox.b> list2;
        int i21;
        View view;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29 = i11;
        int i31 = i12;
        int i32 = i15;
        boolean zJ = this.f7082a.j();
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        List<com.google.android.flexbox.b> arrayList = list == null ? new ArrayList() : list;
        bVar.f7087a = arrayList;
        int i33 = i32 == -1 ? 1 : 0;
        int iJ = J(zJ);
        int iH = H(zJ);
        int I = I(zJ);
        int iG = G(zJ);
        com.google.android.flexbox.b bVar3 = new com.google.android.flexbox.b();
        int i34 = i14;
        bVar3.f7080o = i34;
        int i35 = iH + iJ;
        bVar3.f7070e = i35;
        int flexItemCount = this.f7082a.getFlexItemCount();
        int i36 = i33;
        int i37 = Integer.MIN_VALUE;
        int i38 = 0;
        int iCombineMeasuredStates = 0;
        int i39 = 0;
        while (true) {
            if (i34 >= flexItemCount) {
                i16 = iCombineMeasuredStates;
                bVar2 = bVar;
                break;
            }
            View viewE = this.f7082a.e(i34);
            if (viewE != null) {
                if (viewE.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                    int i41 = flexItemCount;
                    if (flexItem.C() == 4) {
                        bVar3.f7079n.add(Integer.valueOf(i34));
                    }
                    int iF = F(flexItem, zJ);
                    if (flexItem.J() != -1.0f && mode == 1073741824) {
                        iF = Math.round(size * flexItem.J());
                    }
                    if (zJ) {
                        int iG2 = this.f7082a.g(i29, i35 + D(flexItem, true) + B(flexItem, true), iF);
                        i17 = size;
                        i18 = mode;
                        int iC = this.f7082a.c(i31, I + iG + C(flexItem, true) + A(flexItem, true) + i38, E(flexItem, true));
                        viewE.measure(iG2, iC);
                        Y(i34, iG2, iC, viewE);
                        i19 = iG2;
                    } else {
                        i17 = size;
                        i18 = mode;
                        int iG3 = this.f7082a.g(i31, I + iG + C(flexItem, false) + A(flexItem, false) + i38, E(flexItem, false));
                        int iC2 = this.f7082a.c(i29, D(flexItem, false) + i35 + B(flexItem, false), iF);
                        viewE.measure(iG3, iC2);
                        Y(i34, iG3, iC2, viewE);
                        i19 = iC2;
                    }
                    this.f7082a.i(i34, viewE);
                    i(viewE, i34);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewE.getMeasuredState());
                    int i42 = i38;
                    int i43 = i35;
                    com.google.android.flexbox.b bVar4 = bVar3;
                    int i44 = i34;
                    list2 = arrayList;
                    int i45 = i19;
                    if (O(viewE, i18, i17, bVar3.f7070e, B(flexItem, zJ) + L(viewE, zJ) + D(flexItem, zJ), flexItem, i44, i39, arrayList.size())) {
                        if (bVar4.c() > 0) {
                            a(list2, bVar4, i44 > 0 ? i44 - 1 : 0, i42);
                            i38 = bVar4.f7072g + i42;
                        } else {
                            i38 = i42;
                        }
                        if (!zJ) {
                            i21 = i12;
                            view = viewE;
                            i34 = i44;
                            if (flexItem.getWidth() == -1) {
                                com.google.android.flexbox.a aVar = this.f7082a;
                                view.measure(aVar.g(i21, aVar.getPaddingLeft() + this.f7082a.getPaddingRight() + flexItem.T() + flexItem.U() + i38, flexItem.getWidth()), i45);
                                i(view, i34);
                            }
                        } else if (flexItem.getHeight() == -1) {
                            com.google.android.flexbox.a aVar2 = this.f7082a;
                            i21 = i12;
                            i34 = i44;
                            view = viewE;
                            view.measure(i45, aVar2.c(i21, aVar2.getPaddingTop() + this.f7082a.getPaddingBottom() + flexItem.k() + flexItem.r() + i38, flexItem.getHeight()));
                            i(view, i34);
                        } else {
                            i21 = i12;
                            view = viewE;
                            i34 = i44;
                        }
                        bVar3 = new com.google.android.flexbox.b();
                        i23 = 1;
                        bVar3.f7073h = 1;
                        i22 = i43;
                        bVar3.f7070e = i22;
                        bVar3.f7080o = i34;
                        i25 = Integer.MIN_VALUE;
                        i24 = 0;
                    } else {
                        i21 = i12;
                        view = viewE;
                        i34 = i44;
                        bVar3 = bVar4;
                        i22 = i43;
                        i23 = 1;
                        bVar3.f7073h++;
                        i24 = i39 + 1;
                        i38 = i42;
                        i25 = i37;
                    }
                    int[] iArr = this.f7084c;
                    if (iArr != null) {
                        iArr[i34] = list2.size();
                    }
                    bVar3.f7070e += L(view, zJ) + D(flexItem, zJ) + B(flexItem, zJ);
                    bVar3.f7075j += flexItem.H();
                    bVar3.f7076k += flexItem.D();
                    this.f7082a.a(view, i34, i24, bVar3);
                    int iMax = Math.max(i25, K(view, zJ) + C(flexItem, zJ) + A(flexItem, zJ) + this.f7082a.d(view));
                    bVar3.f7072g = Math.max(bVar3.f7072g, iMax);
                    if (zJ) {
                        if (this.f7082a.getFlexWrap() != 2) {
                            bVar3.f7077l = Math.max(bVar3.f7077l, view.getBaseline() + flexItem.k());
                        } else {
                            bVar3.f7077l = Math.max(bVar3.f7077l, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.r());
                        }
                    }
                    i26 = i41;
                    if (M(i34, i26, bVar3)) {
                        a(list2, bVar3, i34, i38);
                        i38 += bVar3.f7072g;
                    }
                    i27 = i15;
                    if (i27 == -1 || list2.size() <= 0 || list2.get(list2.size() - i23).f7081p < i27 || i34 < i27 || i36 != 0) {
                        i28 = i13;
                    } else {
                        i38 = -bVar3.a();
                        i28 = i13;
                        i36 = i23;
                    }
                    if (i38 > i28 && i36 != 0) {
                        bVar2 = bVar;
                        i16 = iCombineMeasuredStates;
                        break;
                    }
                    i39 = i24;
                    i37 = iMax;
                    i34++;
                    i29 = i11;
                    flexItemCount = i26;
                    i31 = i21;
                    i35 = i22;
                    arrayList = list2;
                    size = i17;
                    i32 = i27;
                    mode = i18;
                } else {
                    bVar3.f7074i++;
                    bVar3.f7073h++;
                    if (M(i34, flexItemCount, bVar3)) {
                        a(arrayList, bVar3, i34, i38);
                    }
                }
            } else if (M(i34, flexItemCount, bVar3)) {
                a(arrayList, bVar3, i34, i38);
            }
            i17 = size;
            i18 = mode;
            i21 = i31;
            i27 = i32;
            list2 = arrayList;
            i22 = i35;
            i26 = flexItemCount;
            i34++;
            i29 = i11;
            flexItemCount = i26;
            i31 = i21;
            i35 = i22;
            arrayList = list2;
            size = i17;
            i32 = i27;
            mode = i18;
        }
        bVar2.f7088b = i16;
    }

    void c(b bVar, int i11, int i12) {
        b(bVar, i11, i12, Integer.MAX_VALUE, 0, -1, null);
    }

    void d(b bVar, int i11, int i12, int i13, int i14, @Nullable List<com.google.android.flexbox.b> list) {
        b(bVar, i11, i12, i13, i14, -1, list);
    }

    void e(b bVar, int i11, int i12, int i13, int i14, List<com.google.android.flexbox.b> list) {
        b(bVar, i11, i12, i13, 0, i14, list);
    }

    void f(b bVar, int i11, int i12) {
        b(bVar, i12, i11, Integer.MAX_VALUE, 0, -1, null);
    }

    void g(b bVar, int i11, int i12, int i13, int i14, @Nullable List<com.google.android.flexbox.b> list) {
        b(bVar, i12, i11, i13, i14, -1, list);
    }

    void h(b bVar, int i11, int i12, int i13, int i14, List<com.google.android.flexbox.b> list) {
        b(bVar, i12, i11, i13, 0, i14, list);
    }

    void j(List<com.google.android.flexbox.b> list, int i11) {
        int i12 = this.f7084c[i11];
        if (i12 == -1) {
            i12 = 0;
        }
        for (int size = list.size() - 1; size >= i12; size--) {
            list.remove(size);
        }
        int[] iArr = this.f7084c;
        int length = iArr.length - 1;
        if (i11 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i11, length, -1);
        }
        long[] jArr = this.f7085d;
        int length2 = jArr.length - 1;
        if (i11 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i11, length2, 0L);
        }
    }

    int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f7082a.getFlexItemCount();
        return T(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] n(View view, int i11, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f7082a.getFlexItemCount();
        List<C0088c> listL = l(flexItemCount);
        C0088c c0088c = new C0088c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            c0088c.f7090b = 1;
        } else {
            c0088c.f7090b = ((FlexItem) layoutParams).getOrder();
        }
        if (i11 == -1 || i11 == flexItemCount || i11 >= this.f7082a.getFlexItemCount()) {
            c0088c.f7089a = flexItemCount;
        } else {
            c0088c.f7089a = i11;
            while (i11 < flexItemCount) {
                listL.get(i11).f7089a++;
                i11++;
            }
        }
        listL.add(c0088c);
        return T(flexItemCount + 1, listL, sparseIntArray);
    }

    void o(int i11, int i12, int i13) {
        int mode;
        int size;
        int flexDirection = this.f7082a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i12);
            int size2 = View.MeasureSpec.getSize(i12);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
        }
        List<com.google.android.flexbox.b> flexLinesInternal = this.f7082a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f7082a.getSumOfCrossSize() + i13;
            int i14 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f7072g = size - i13;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f7082a.getAlignContent();
                if (alignContent == 1) {
                    int i15 = size - sumOfCrossSize;
                    com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
                    bVar.f7072g = i15;
                    flexLinesInternal.add(0, bVar);
                    return;
                }
                if (alignContent == 2) {
                    this.f7082a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i14 < size4) {
                        arrayList.add(flexLinesInternal.get(i14));
                        if (i14 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.b bVar2 = new com.google.android.flexbox.b();
                            if (i14 == flexLinesInternal.size() - 2) {
                                bVar2.f7072g = Math.round(f11 + size3);
                                f11 = 0.0f;
                            } else {
                                bVar2.f7072g = Math.round(size3);
                            }
                            int i16 = bVar2.f7072g;
                            f11 += size3 - i16;
                            if (f11 > 1.0f) {
                                bVar2.f7072g = i16 + 1;
                                f11 -= 1.0f;
                            } else if (f11 < -1.0f) {
                                bVar2.f7072g = i16 - 1;
                                f11 += 1.0f;
                            }
                            arrayList.add(bVar2);
                        }
                        i14++;
                    }
                    this.f7082a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f7082a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.b bVar3 = new com.google.android.flexbox.b();
                    bVar3.f7072g = size5;
                    for (com.google.android.flexbox.b bVar4 : flexLinesInternal) {
                        arrayList2.add(bVar3);
                        arrayList2.add(bVar4);
                        arrayList2.add(bVar3);
                    }
                    this.f7082a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i14 < size7) {
                        com.google.android.flexbox.b bVar5 = flexLinesInternal.get(i14);
                        float f13 = bVar5.f7072g + size6;
                        if (i14 == flexLinesInternal.size() - 1) {
                            f13 += f12;
                            f12 = 0.0f;
                        }
                        int iRound = Math.round(f13);
                        f12 += f13 - iRound;
                        if (f12 > 1.0f) {
                            iRound++;
                            f12 -= 1.0f;
                        } else if (f12 < -1.0f) {
                            iRound--;
                            f12 += 1.0f;
                        }
                        bVar5.f7072g = iRound;
                        i14++;
                    }
                }
            }
        }
    }

    void p(int i11, int i12) {
        q(i11, i12, 0);
    }

    void q(int i11, int i12, int i13) {
        int size;
        int paddingLeft;
        int paddingRight;
        r(this.f7082a.getFlexItemCount());
        if (i13 >= this.f7082a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f7082a.getFlexDirection();
        int flexDirection2 = this.f7082a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode != 1073741824) {
                size = this.f7082a.getLargestMainSize();
            }
            paddingLeft = this.f7082a.getPaddingLeft();
            paddingRight = this.f7082a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i12);
            size = View.MeasureSpec.getSize(i12);
            if (mode2 != 1073741824) {
                size = this.f7082a.getLargestMainSize();
            }
            paddingLeft = this.f7082a.getPaddingTop();
            paddingRight = this.f7082a.getPaddingBottom();
        }
        int i14 = paddingLeft + paddingRight;
        int[] iArr = this.f7084c;
        List<com.google.android.flexbox.b> flexLinesInternal = this.f7082a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i15 = iArr != null ? iArr[i13] : 0; i15 < size2; i15++) {
            com.google.android.flexbox.b bVar = flexLinesInternal.get(i15);
            if (bVar.f7070e < size) {
                v(i11, i12, bVar, size, i14, false);
            } else {
                S(i11, i12, bVar, size, i14, false);
            }
        }
    }

    void s(int i11) {
        int[] iArr = this.f7084c;
        if (iArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f7084c = new int[i11];
        } else if (iArr.length < i11) {
            int length = iArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f7084c = Arrays.copyOf(iArr, i11);
        }
    }

    void t(int i11) {
        long[] jArr = this.f7085d;
        if (jArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f7085d = new long[i11];
        } else if (jArr.length < i11) {
            int length = jArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f7085d = Arrays.copyOf(jArr, i11);
        }
    }

    void u(int i11) {
        long[] jArr = this.f7086e;
        if (jArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f7086e = new long[i11];
        } else if (jArr.length < i11) {
            int length = jArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f7086e = Arrays.copyOf(jArr, i11);
        }
    }

    int w(long j11) {
        return (int) (j11 >> 32);
    }

    int x(long j11) {
        return (int) j11;
    }
}
