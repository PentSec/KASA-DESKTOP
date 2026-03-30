package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import cu.RobotCleanRoomItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotRoomCleanOrderBindingImpl extends ItemRobotRoomCleanOrderBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36664i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36665k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36667g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36665k = sparseIntArray;
        sparseIntArray.put(R.id.iv_robot_room_clean_order_drag, 3);
    }

    public ItemRobotRoomCleanOrderBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36664i, f36665k));
    }

    @Override // com.tplink.iot.databinding.ItemRobotRoomCleanOrderBinding
    public void d(@Nullable RobotCleanRoomItem robotCleanRoomItem) {
        this.f36662d = robotCleanRoomItem;
        synchronized (this) {
            this.f36667g |= 2;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemRobotRoomCleanOrderBinding
    public void e(@Nullable Integer num) {
        this.f36663e = num;
        synchronized (this) {
            this.f36667g |= 1;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36667g;
            this.f36667g = 0L;
        }
        Integer num = this.f36663e;
        RobotCleanRoomItem robotCleanRoomItem = this.f36662d;
        long j12 = 5 & j11;
        String roomName = null;
        String string = (j12 == 0 || num == null) ? null : num.toString();
        long j13 = j11 & 6;
        if (j13 != 0 && robotCleanRoomItem != null) {
            roomName = robotCleanRoomItem.getRoomName();
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.f36660b, roomName);
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f36661c, string);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36667g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36667g = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (161 == i11) {
            e((Integer) obj);
        } else {
            if (32 != i11) {
                return false;
            }
            d((RobotCleanRoomItem) obj);
        }
        return true;
    }

    private ItemRobotRoomCleanOrderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.f36667g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36666f = constraintLayout;
        constraintLayout.setTag(null);
        this.f36660b.setTag(null);
        this.f36661c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
