package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.iot.robot.widget.RobotScheduleCleanSettingView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotScheduleCleaningPreferencesBindingImpl extends ActivityRobotScheduleCleaningPreferencesBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29410g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29411i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f29413f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29411i = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 2);
        sparseIntArray.put(R.id.view_clean_setting, 3);
    }

    public ActivityRobotScheduleCleaningPreferencesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f29410g, f29411i));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29413f |= 1;
        }
        return true;
    }

    public void e(@Nullable RobotScheduleViewModel robotScheduleViewModel) {
        this.f29409d = robotScheduleViewModel;
        synchronized (this) {
            this.f29413f |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29413f;
            this.f29413f = 0L;
        }
        RobotScheduleViewModel robotScheduleViewModel = this.f29409d;
        long j12 = j11 & 7;
        boolean z11 = false;
        if (j12 != 0) {
            ObservableBoolean isLoading = robotScheduleViewModel != null ? robotScheduleViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            if (isLoading != null) {
                z11 = isLoading.get();
            }
        }
        if (j12 != 0) {
            b.V(this.f29407b, Boolean.valueOf(z11));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29413f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29413f = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        e((RobotScheduleViewModel) obj);
        return true;
    }

    private ActivityRobotScheduleCleaningPreferencesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ToolBar) objArr[2], (CameraLoadingView) objArr[1], (RobotScheduleCleanSettingView) objArr[3]);
        this.f29413f = -1L;
        this.f29407b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29412e = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
