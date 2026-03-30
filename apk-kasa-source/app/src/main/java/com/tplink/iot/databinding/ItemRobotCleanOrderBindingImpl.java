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
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotCleanOrderBindingImpl extends ItemRobotCleanOrderBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36527f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36528g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f36530e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36528g = sparseIntArray;
        sparseIntArray.put(R.id.iv_robot_clean_item_icon, 2);
    }

    public ItemRobotCleanOrderBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36527f, f36528g));
    }

    @Override // com.tplink.iot.databinding.ItemRobotCleanOrderBinding
    public void d(@Nullable RobotCleanItemParams robotCleanItemParams) {
        this.f36526c = robotCleanItemParams;
        synchronized (this) {
            this.f36530e |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int iSafeUnbox;
        synchronized (this) {
            j11 = this.f36530e;
            this.f36530e = 0L;
        }
        RobotCleanItemParams robotCleanItemParams = this.f36526c;
        long j12 = j11 & 3;
        if (j12 != 0) {
            iSafeUnbox = ViewDataBinding.safeUnbox(robotCleanItemParams != null ? robotCleanItemParams.getId() : null);
        } else {
            iSafeUnbox = 0;
        }
        if (j12 != 0) {
            this.f36525b.setText(iSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36530e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36530e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (32 != i11) {
            return false;
        }
        d((RobotCleanItemParams) obj);
        return true;
    }

    private ItemRobotCleanOrderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (TextView) objArr[1]);
        this.f36530e = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36529d = constraintLayout;
        constraintLayout.setTag(null);
        this.f36525b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
