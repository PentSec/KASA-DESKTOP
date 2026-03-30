package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.robot.tab.RobotTabDetailViewModel;
import com.tplink.kasa_android.R;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotWholeHomeCleanBindingImpl extends LayoutRobotWholeHomeCleanBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38016i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38017k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38019g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38017k = sparseIntArray;
        sparseIntArray.put(R.id.iv_whole_home_clean, 1);
        sparseIntArray.put(R.id.tv_whole_home_clean, 2);
    }

    public LayoutRobotWholeHomeCleanBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f38016i, f38017k));
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38019g |= 2;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38019g |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        View.OnClickListener onClickListener = this.f38015e;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutRobotWholeHomeCleanBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f38015e = onClickListener;
        synchronized (this) {
            this.f38019g |= 4;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutRobotWholeHomeCleanBinding
    public void e(@Nullable RobotTabDetailViewModel robotTabDetailViewModel) {
        this.f38014d = robotTabDetailViewModel;
        synchronized (this) {
            this.f38019g |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[PHI: r0
  0x0069: PHI (r0v3 long) = (r0v2 long), (r0v9 long) binds: [B:21:0x0041, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f38019g     // Catch: java.lang.Throwable -> L8a
            r2 = 0
            r15.f38019g = r2     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L8a
            com.tplink.iot.robot.tab.RobotTabDetailViewModel r4 = r15.f38014d
            r5 = 27
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 128(0x80, double:6.3E-322)
            r10 = 0
            r11 = 0
            if (r7 == 0) goto L3a
            if (r4 == 0) goto L1d
            androidx.lifecycle.LiveData r12 = r4.F6()
            goto L1e
        L1d:
            r12 = r10
        L1e:
            r13 = 1
            r15.updateLiveDataRegistration(r13, r12)
            if (r12 == 0) goto L2b
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            goto L2c
        L2b:
            r12 = r10
        L2c:
            boolean r12 = androidx.databinding.ViewDataBinding.safeUnbox(r12)
            if (r7 == 0) goto L3b
            if (r12 == 0) goto L38
            r13 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r13
            goto L3b
        L38:
            long r0 = r0 | r8
            goto L3b
        L3a:
            r12 = r11
        L3b:
            long r7 = r0 & r8
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 8
            if (r7 == 0) goto L69
            if (r4 == 0) goto L4a
            androidx.lifecycle.LiveData r4 = r4.E9()
            goto L4b
        L4a:
            r4 = r10
        L4b:
            r15.updateLiveDataRegistration(r11, r4)
            if (r4 == 0) goto L57
            java.lang.Object r4 = r4.getValue()
            r10 = r4
            java.lang.Boolean r10 = (java.lang.Boolean) r10
        L57:
            boolean r4 = androidx.databinding.ViewDataBinding.safeUnbox(r10)
            if (r7 == 0) goto L65
            if (r4 == 0) goto L62
            r9 = 64
            goto L64
        L62:
            r9 = 32
        L64:
            long r0 = r0 | r9
        L65:
            if (r4 == 0) goto L69
            r4 = r8
            goto L6a
        L69:
            r4 = r11
        L6a:
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L74
            if (r12 == 0) goto L73
            r11 = r8
            goto L74
        L73:
            r11 = r4
        L74:
            r6 = 16
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L82
            androidx.constraintlayout.widget.ConstraintLayout r0 = r15.f38012b
            android.view.View$OnClickListener r1 = r15.f38018f
            r0.setOnClickListener(r1)
        L82:
            if (r5 == 0) goto L89
            androidx.constraintlayout.widget.ConstraintLayout r0 = r15.f38012b
            r0.setVisibility(r11)
        L89:
            return
        L8a:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L8a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutRobotWholeHomeCleanBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38019g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38019g = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotTabDetailViewModel) obj);
        }
        return true;
    }

    private LayoutRobotWholeHomeCleanBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (AppCompatImageView) objArr[1], (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[2]);
        this.f38019g = -1L;
        this.f38012b.setTag(null);
        setRootTag(view);
        this.f38018f = new a(this, 1);
        invalidateAll();
    }
}
