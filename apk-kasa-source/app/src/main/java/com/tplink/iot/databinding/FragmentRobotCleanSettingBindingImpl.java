package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotCleanSettingBindingImpl extends FragmentRobotCleanSettingBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34074g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34075i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f34077f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34075i = sparseIntArray;
        sparseIntArray.put(R.id.tv_edit_robot_custom_clean_map_name, 2);
        sparseIntArray.put(R.id.view_robot_map_clean_setting, 3);
    }

    public FragmentRobotCleanSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f34074g, f34075i));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotCleanSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34073d = onClickListener;
        synchronized (this) {
            this.f34077f |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34077f;
            this.f34077f = 0L;
        }
        View.OnClickListener onClickListener = this.f34073d;
        if ((j11 & 3) != 0) {
            this.f34070a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34077f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34077f = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private FragmentRobotCleanSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[2], (RobotMapCleanConfigView) objArr[3]);
        this.f34077f = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34076e = constraintLayout;
        constraintLayout.setTag(null);
        this.f34070a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
