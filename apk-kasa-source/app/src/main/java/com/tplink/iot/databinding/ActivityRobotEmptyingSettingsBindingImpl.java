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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotEmptyingSettingsBindingImpl extends ActivityRobotEmptyingSettingsBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29151q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29152r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f29154p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29152r = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 3);
        sparseIntArray.put(R.id.tv_emptying_mode, 4);
        sparseIntArray.put(R.id.rv_auto_emptying, 5);
        sparseIntArray.put(R.id.layout_switch, 6);
        sparseIntArray.put(R.id.tv_auto_empty_enable_note, 7);
    }

    public ActivityRobotEmptyingSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f29151q, f29152r));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29154p |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotEmptyingSettingsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29150k = onClickListener;
        synchronized (this) {
            this.f29154p |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotEmptyingSettingsBinding
    public void e(@Nullable RobotSettingViewModel robotSettingViewModel) {
        this.f29149i = robotSettingViewModel;
        synchronized (this) {
            this.f29154p |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29154p;
            this.f29154p = 0L;
        }
        View.OnClickListener onClickListener = this.f29150k;
        RobotSettingViewModel robotSettingViewModel = this.f29149i;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        boolean z11 = false;
        if (j13 != 0) {
            ObservableBoolean isLoading = robotSettingViewModel != null ? robotSettingViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            if (isLoading != null) {
                z11 = isLoading.get();
            }
        }
        if (j13 != 0) {
            b.V(this.f29144c, Boolean.valueOf(z11));
        }
        if (j12 != 0) {
            this.f29146e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29154p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29154p = 8L;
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
            e((RobotSettingViewModel) obj);
        }
        return true;
    }

    private ActivityRobotEmptyingSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LinearLayout) objArr[6], (ToolBar) objArr[3], (CameraLoadingView) objArr[2], (RecyclerView) objArr[5], (SwitchCompat) objArr[1], (AppCompatTextView) objArr[7], (AppCompatTextView) objArr[4]);
        this.f29154p = -1L;
        this.f29144c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29153o = constraintLayout;
        constraintLayout.setTag(null);
        this.f29146e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
