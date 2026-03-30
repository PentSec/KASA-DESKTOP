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
import bu.a;
import com.tplink.kasa_android.R;
import fu.RobotPartitionIconBean;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotPartitionIconBindingImpl extends ItemRobotPartitionIconBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36632f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36633g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final TextView f36634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f36635e;

    public ItemRobotPartitionIconBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36632f, f36633g));
    }

    @Override // com.tplink.iot.databinding.ItemRobotPartitionIconBinding
    public void d(@Nullable RobotPartitionIconBean robotPartitionIconBean) {
        this.f36631c = robotPartitionIconBean;
        synchronized (this) {
            this.f36635e |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        int iconRes;
        synchronized (this) {
            j11 = this.f36635e;
            this.f36635e = 0L;
        }
        RobotPartitionIconBean robotPartitionIconBean = this.f36631c;
        long j12 = j11 & 3;
        int i12 = 0;
        boolean iconSelected = false;
        String iconName = null;
        if (j12 != 0) {
            if (robotPartitionIconBean != null) {
                iconName = robotPartitionIconBean.getIconName();
                iconSelected = robotPartitionIconBean.getIconSelected();
                iconRes = robotPartitionIconBean.getIconRes();
            } else {
                iconRes = 0;
            }
            if (j12 != 0) {
                j11 |= iconSelected ? 8L : 4L;
            }
            int colorFromResource = ViewDataBinding.getColorFromResource(this.f36634d, iconSelected ? R.color.common_iot_main_blue : R.color.text_black);
            i12 = iconRes;
            i11 = colorFromResource;
        } else {
            i11 = 0;
        }
        if ((j11 & 3) != 0) {
            a.a(this.f36629a, Integer.valueOf(i12));
            b.R(this.f36634d, i11);
            TextViewBindingAdapter.setText(this.f36634d, iconName);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36635e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36635e = 2L;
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
        d((RobotPartitionIconBean) obj);
        return true;
    }

    private ItemRobotPartitionIconBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ConstraintLayout) objArr[0]);
        this.f36635e = -1L;
        this.f36629a.setTag(null);
        this.f36630b.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f36634d = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
