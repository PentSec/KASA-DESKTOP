package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.widget.RobotMapShortcutListView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotMapSelectorBindingImpl extends FragmentRobotMapSelectorBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34385o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34386p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34387i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f34388k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34386p = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_change_map_title, 4);
        sparseIntArray.put(R.id.tv_robot_map_list_title, 5);
        sparseIntArray.put(R.id.view_robot_map_shortcut_list, 6);
    }

    public FragmentRobotMapSelectorBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34385o, f34386p));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotMapSelectorBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34384g = onClickListener;
        synchronized (this) {
            this.f34388k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34388k;
            this.f34388k = 0L;
        }
        View.OnClickListener onClickListener = this.f34384g;
        if ((j11 & 3) != 0) {
            this.f34378a.setOnClickListener(onClickListener);
            this.f34381d.setOnClickListener(onClickListener);
            this.f34382e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34388k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34388k = 2L;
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

    private FragmentRobotMapSelectorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3], (AppCompatTextView) objArr[2], (RobotMapShortcutListView) objArr[6]);
        this.f34388k = -1L;
        this.f34378a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34387i = constraintLayout;
        constraintLayout.setTag(null);
        this.f34381d.setTag(null);
        this.f34382e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
