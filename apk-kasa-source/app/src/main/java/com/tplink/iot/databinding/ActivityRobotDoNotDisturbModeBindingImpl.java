package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.setting.viewmodel.RobotDoNotDisturbModeViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotDoNotDisturbModeBindingImpl extends ActivityRobotDoNotDisturbModeBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29138x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29139y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29140v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f29141w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29139y = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 7);
        sparseIntArray.put(R.id.layout_switch, 8);
        sparseIntArray.put(R.id.tv_msg, 9);
        sparseIntArray.put(R.id.layout_time_select, 10);
        sparseIntArray.put(R.id.tv_time_start, 11);
        sparseIntArray.put(R.id.tv_time_end, 12);
    }

    public ActivityRobotDoNotDisturbModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f29138x, f29139y));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29141w |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotDoNotDisturbModeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29136r = onClickListener;
        synchronized (this) {
            this.f29141w |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotDoNotDisturbModeBinding
    public void e(@Nullable RobotDoNotDisturbModeViewModel robotDoNotDisturbModeViewModel) {
        this.f29137s = robotDoNotDisturbModeViewModel;
        synchronized (this) {
            this.f29141w |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29141w;
            this.f29141w = 0L;
        }
        View.OnClickListener onClickListener = this.f29136r;
        RobotDoNotDisturbModeViewModel robotDoNotDisturbModeViewModel = this.f29137s;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        boolean z11 = false;
        if (j13 != 0) {
            ObservableBoolean isLoading = robotDoNotDisturbModeViewModel != null ? robotDoNotDisturbModeViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            if (isLoading != null) {
                z11 = isLoading.get();
            }
        }
        if (j12 != 0) {
            this.f29124a.setOnClickListener(onClickListener);
            this.f29125b.setOnClickListener(onClickListener);
            this.f29127d.setOnClickListener(onClickListener);
            this.f29129f.setOnClickListener(onClickListener);
            this.f29132k.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.V(this.f29131i, Boolean.valueOf(z11));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29141w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29141w = 8L;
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
            e((RobotDoNotDisturbModeViewModel) obj);
        }
        return true;
    }

    private ActivityRobotDoNotDisturbModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (InnerTimePicker) objArr[5], (InnerTimePicker) objArr[3], (LinearLayout) objArr[8], (ConstraintLayout) objArr[4], (LinearLayout) objArr[10], (ConstraintLayout) objArr[2], (ToolBar) objArr[7], (CameraLoadingView) objArr[6], (SwitchCompat) objArr[1], (AppCompatTextView) objArr[9], (AppCompatTextView) objArr[12], (AppCompatTextView) objArr[11]);
        this.f29141w = -1L;
        this.f29124a.setTag(null);
        this.f29125b.setTag(null);
        this.f29127d.setTag(null);
        this.f29129f.setTag(null);
        this.f29131i.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29140v = constraintLayout;
        constraintLayout.setTag(null);
        this.f29132k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
