package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.setting.base.SwipeRecyclerView;
import com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotNetworkManagementBindingImpl extends ActivityRobotNetworkManagementBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29321q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29322r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29323o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f29324p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29322r = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 4);
        sparseIntArray.put(R.id.tv_saved_networks, 5);
        sparseIntArray.put(R.id.layout_networks, 6);
        sparseIntArray.put(R.id.rv_wireless, 7);
    }

    public ActivityRobotNetworkManagementBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f29321q, f29322r));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29324p |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotNetworkManagementBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29320k = onClickListener;
        synchronized (this) {
            this.f29324p |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotNetworkManagementBinding
    public void e(@Nullable RobotNetworkViewModel robotNetworkViewModel) {
        this.f29319i = robotNetworkViewModel;
        synchronized (this) {
            this.f29324p |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29324p;
            this.f29324p = 0L;
        }
        View.OnClickListener onClickListener = this.f29320k;
        RobotNetworkViewModel robotNetworkViewModel = this.f29319i;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        boolean z11 = false;
        if (j13 != 0) {
            ObservableBoolean isLoading = robotNetworkViewModel != null ? robotNetworkViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            if (isLoading != null) {
                z11 = isLoading.get();
            }
        }
        if (j12 != 0) {
            this.f29312a.setOnClickListener(onClickListener);
            this.f29313b.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.V(this.f29316e, Boolean.valueOf(z11));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29324p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29324p = 8L;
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
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotNetworkViewModel) obj);
        }
        return true;
    }

    private ActivityRobotNetworkManagementBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayoutNew) objArr[1], (ItemSettingLayoutNew) objArr[2], (FrameLayout) objArr[6], (ToolBar) objArr[4], (CameraLoadingView) objArr[3], (SwipeRecyclerView) objArr[7], (AppCompatTextView) objArr[5]);
        this.f29324p = -1L;
        this.f29312a.setTag(null);
        this.f29313b.setTag(null);
        this.f29316e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29323o = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
