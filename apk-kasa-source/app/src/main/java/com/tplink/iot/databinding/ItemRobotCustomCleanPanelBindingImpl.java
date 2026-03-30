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
public class ItemRobotCustomCleanPanelBindingImpl extends ItemRobotCustomCleanPanelBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36543g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36544i = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final TextView f36546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f36547f;

    public ItemRobotCustomCleanPanelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36543g, f36544i));
    }

    @Override // com.tplink.iot.databinding.ItemRobotCustomCleanPanelBinding
    public void d(@Nullable RobotCustomCleanItem robotCustomCleanItem) {
        this.f36542c = robotCustomCleanItem;
        synchronized (this) {
            this.f36547f |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        int colorFromResource;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f36547f;
            this.f36547f = 0L;
        }
        RobotCustomCleanItem robotCustomCleanItem = this.f36542c;
        long j14 = j11 & 3;
        int i12 = 0;
        boolean selected = false;
        String name = null;
        if (j14 != 0) {
            if (robotCustomCleanItem != null) {
                selected = robotCustomCleanItem.getSelected();
                name = robotCustomCleanItem.getName();
            }
            if (j14 != 0) {
                if (selected) {
                    j12 = j11 | 8 | 32;
                    j13 = 128;
                } else {
                    j12 = j11 | 4 | 16;
                    j13 = 64;
                }
                j11 = j12 | j13;
            }
            int colorFromResource2 = ViewDataBinding.getColorFromResource(this.f36545d, selected ? R.color.common_iot_main_blue : R.color.standard_background);
            TextView textView = this.f36541b;
            colorFromResource = selected ? ViewDataBinding.getColorFromResource(textView, R.color.white) : ViewDataBinding.getColorFromResource(textView, R.color.common_iot_light_gray);
            int colorFromResource3 = selected ? ViewDataBinding.getColorFromResource(this.f36546e, R.color.white) : ViewDataBinding.getColorFromResource(this.f36546e, R.color.text_black);
            i12 = colorFromResource2;
            i11 = colorFromResource3;
        } else {
            i11 = 0;
            colorFromResource = 0;
        }
        if ((j11 & 3) != 0) {
            ViewBindingAdapter.setBackground(this.f36545d, Converters.convertColorToDrawable(i12));
            TextViewBindingAdapter.setText(this.f36546e, name);
            this.f36546e.setTextColor(i11);
            this.f36541b.setTextColor(colorFromResource);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36547f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36547f = 2L;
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

    private ItemRobotCustomCleanPanelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[0], (TextView) objArr[3]);
        this.f36547f = -1L;
        this.f36540a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f36545d = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f36546e = textView;
        textView.setTag(null);
        this.f36541b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
