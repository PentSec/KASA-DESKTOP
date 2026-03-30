package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.tplink.kasa_android.R;
import cu.RobotCustomCleanItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotCustomCleanShortcutBindingImpl extends ItemRobotCustomCleanShortcutBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36550f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36551g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final TextView f36553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f36554e;

    public ItemRobotCustomCleanShortcutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36550f, f36551g));
    }

    @Override // com.tplink.iot.databinding.ItemRobotCustomCleanShortcutBinding
    public void d(@Nullable RobotCustomCleanItem robotCustomCleanItem) {
        this.f36549b = robotCustomCleanItem;
        synchronized (this) {
            this.f36554e |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int colorFromResource;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f36554e;
            this.f36554e = 0L;
        }
        RobotCustomCleanItem robotCustomCleanItem = this.f36549b;
        long j14 = j11 & 3;
        int colorFromResource2 = 0;
        boolean selected = false;
        String name = null;
        if (j14 != 0) {
            if (robotCustomCleanItem != null) {
                selected = robotCustomCleanItem.getSelected();
                name = robotCustomCleanItem.getName();
            }
            if (j14 != 0) {
                if (selected) {
                    j12 = j11 | 8;
                    j13 = 32;
                } else {
                    j12 = j11 | 4;
                    j13 = 16;
                }
                j11 = j12 | j13;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(this.f36553d, selected ? R.color.common_iot_main_blue : R.color.robot_light_gray_text_color);
            colorFromResource2 = ViewDataBinding.getColorFromResource(this.f36552c, selected ? R.color.common_iot_main_blue_8 : R.color.common_tplink_light_gray_transparent_10);
        } else {
            colorFromResource = 0;
        }
        if ((j11 & 3) != 0) {
            ViewBindingAdapter.setBackground(this.f36552c, Converters.convertColorToDrawable(colorFromResource2));
            TextViewBindingAdapter.setText(this.f36553d, name);
            this.f36553d.setTextColor(colorFromResource);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36554e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36554e = 2L;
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
        d((RobotCustomCleanItem) obj);
        return true;
    }

    private ItemRobotCustomCleanShortcutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[0]);
        this.f36554e = -1L;
        this.f36548a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f36552c = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f36553d = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
