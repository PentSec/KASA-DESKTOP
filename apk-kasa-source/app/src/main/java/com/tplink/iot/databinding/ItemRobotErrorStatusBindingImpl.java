package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.tplink.kasa_android.R;
import cu.RobotErrorStatusItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotErrorStatusBindingImpl extends ItemRobotErrorStatusBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36572i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36573k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final CardView f36574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36575g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36573k = sparseIntArray;
        sparseIntArray.put(R.id.iv_robot_error_icon, 3);
        sparseIntArray.put(R.id.iv_robot_error_status_close, 4);
    }

    public ItemRobotErrorStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f36572i, f36573k));
    }

    @Override // com.tplink.iot.databinding.ItemRobotErrorStatusBinding
    public void d(@Nullable RobotErrorStatusItem robotErrorStatusItem) {
        this.f36571e = robotErrorStatusItem;
        synchronized (this) {
            this.f36575g |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean hasFaq;
        synchronized (this) {
            j11 = this.f36575g;
            this.f36575g = 0L;
        }
        RobotErrorStatusItem robotErrorStatusItem = this.f36571e;
        long j12 = j11 & 3;
        int i11 = 0;
        String errorName = null;
        if (j12 != 0) {
            if (robotErrorStatusItem != null) {
                errorName = robotErrorStatusItem.getErrorName();
                hasFaq = robotErrorStatusItem.getHasFaq();
            } else {
                hasFaq = false;
            }
            if (j12 != 0) {
                j11 |= hasFaq ? 8L : 4L;
            }
            if (!hasFaq) {
                i11 = 8;
            }
        }
        if ((j11 & 3) != 0) {
            TextViewBindingAdapter.setText(this.f36569c, errorName);
            this.f36570d.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36575g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36575g = 2L;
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
        d((RobotErrorStatusItem) obj);
        return true;
    }

    private ItemRobotErrorStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[4], (TextView) objArr[1], (TextView) objArr[2]);
        this.f36575g = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f36574f = cardView;
        cardView.setTag(null);
        this.f36569c.setTag(null);
        this.f36570d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
