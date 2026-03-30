package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.setting.viewmodel.RobotCarpetCleaningViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotCarpetCleaningBindingImpl extends ActivityRobotCarpetCleaningBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28998o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28999p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29000i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f29001k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28999p = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 3);
        sparseIntArray.put(R.id.tv_carpet_cleaning, 4);
        sparseIntArray.put(R.id.rv_carpet_cleaning_mode, 5);
    }

    public ActivityRobotCarpetCleaningBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f28998o, f28999p));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29001k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotCarpetCleaningBinding
    public void d(@Nullable Boolean bool) {
        this.f28997g = bool;
        synchronized (this) {
            this.f29001k |= 2;
        }
        notifyPropertyChanged(108);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotCarpetCleaningBinding
    public void e(@Nullable RobotCarpetCleaningViewModel robotCarpetCleaningViewModel) {
        this.f28996f = robotCarpetCleaningViewModel;
        synchronized (this) {
            this.f29001k |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029 A[PHI: r0
  0x0029: PHI (r0v2 long) = (r0v1 long), (r0v7 long) binds: [B:6:0x0013, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f29001k     // Catch: java.lang.Throwable -> L58
            r2 = 0
            r12.f29001k = r2     // Catch: java.lang.Throwable -> L58
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L58
            java.lang.Boolean r4 = r12.f28997g
            com.tplink.iot.robot.setting.viewmodel.RobotCarpetCleaningViewModel r5 = r12.f28996f
            r6 = 10
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L29
            boolean r4 = androidx.databinding.ViewDataBinding.safeUnbox(r4)
            if (r8 == 0) goto L23
            if (r4 == 0) goto L20
            r10 = 32
            goto L22
        L20:
            r10 = 16
        L22:
            long r0 = r0 | r10
        L23:
            if (r4 == 0) goto L26
            goto L29
        L26:
            r4 = 8
            goto L2a
        L29:
            r4 = r9
        L2a:
            r10 = 13
            long r10 = r10 & r0
            int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r8 == 0) goto L42
            if (r5 == 0) goto L38
            androidx.databinding.ObservableBoolean r5 = r5.getIsLoading()
            goto L39
        L38:
            r5 = 0
        L39:
            r12.updateRegistration(r9, r5)
            if (r5 == 0) goto L42
            boolean r9 = r5.get()
        L42:
            if (r8 == 0) goto L4d
            com.tplink.libbaseui.base.widget.CameraLoadingView r5 = r12.f28992b
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r9)
            vv.b.V(r5, r8)
        L4d:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L57
            androidx.appcompat.widget.AppCompatTextView r0 = r12.f28995e
            r0.setVisibility(r4)
        L57:
            return
        L58:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L58
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotCarpetCleaningBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29001k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29001k = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (108 == i11) {
            d((Boolean) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotCarpetCleaningViewModel) obj);
        }
        return true;
    }

    private ActivityRobotCarpetCleaningBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ToolBar) objArr[3], (CameraLoadingView) objArr[2], (RecyclerView) objArr[5], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[1]);
        this.f29001k = -1L;
        this.f28992b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29000i = constraintLayout;
        constraintLayout.setTag(null);
        this.f28995e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
