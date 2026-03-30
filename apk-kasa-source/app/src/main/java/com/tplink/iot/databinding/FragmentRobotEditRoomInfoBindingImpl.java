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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotEditRoomInfoBindingImpl extends FragmentRobotEditRoomInfoBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34206s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34207v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34208q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f34209r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34207v = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_edit_partition_info_title, 3);
        sparseIntArray.put(R.id.tv_robot_partition_name_title, 4);
        sparseIntArray.put(R.id.recycler_view_partition_default_name_list, 5);
        sparseIntArray.put(R.id.tv_robot_edit_partition_name_title, 6);
        sparseIntArray.put(R.id.et_robot_partition_name, 7);
        sparseIntArray.put(R.id.flow_tag_layout_room_name, 8);
        sparseIntArray.put(R.id.tv_robot_partition_color_title, 9);
        sparseIntArray.put(R.id.recycler_view_partition_default_color_list, 10);
    }

    public FragmentRobotEditRoomInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f34206s, f34207v));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotEditRoomInfoBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34205p = onClickListener;
        synchronized (this) {
            this.f34209r |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34209r;
            this.f34209r = 0L;
        }
        View.OnClickListener onClickListener = this.f34205p;
        if ((j11 & 3) != 0) {
            this.f34199e.setOnClickListener(onClickListener);
            this.f34200f.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34209r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34209r = 2L;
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

    private FragmentRobotEditRoomInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (DrawableEditText) objArr[7], (FlowTagLayout) objArr[8], (RecyclerView) objArr[10], (RecyclerView) objArr[5], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[6], (TextView) objArr[9], (TextView) objArr[4]);
        this.f34209r = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34208q = constraintLayout;
        constraintLayout.setTag(null);
        this.f34199e.setTag(null);
        this.f34200f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
