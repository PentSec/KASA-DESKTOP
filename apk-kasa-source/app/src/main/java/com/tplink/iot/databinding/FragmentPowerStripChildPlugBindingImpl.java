package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPowerStripChildPlugBindingImpl extends FragmentPowerStripChildPlugBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33865v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33866w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33867r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33868s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33866w = sparseIntArray;
        sparseIntArray.put(R.id.fl_above, 1);
        sparseIntArray.put(R.id.tv_plug_name, 2);
        sparseIntArray.put(R.id.cv_overheat_tip, 3);
        sparseIntArray.put(R.id.iv_overheat_warning, 4);
        sparseIntArray.put(R.id.iv_more, 5);
        sparseIntArray.put(R.id.tv_overheat_tip, 6);
        sparseIntArray.put(R.id.diffuse_view, 7);
        sparseIntArray.put(R.id.iv_switch, 8);
        sparseIntArray.put(R.id.ll_tap_on, 9);
        sparseIntArray.put(R.id.tv_on_off, 10);
        sparseIntArray.put(R.id.tv_on_off_remind, 11);
    }

    public FragmentPowerStripChildPlugBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f33865v, f33866w));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33868s |= 1;
        }
        return true;
    }

    public void e(@Nullable ObservableBoolean observableBoolean) {
        this.f33864q = observableBoolean;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33868s = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33868s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33868s = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (77 != i11) {
            return false;
        }
        e((ObservableBoolean) obj);
        return true;
    }

    private FragmentPowerStripChildPlugBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CardView) objArr[3], (DiffuseViewV2) objArr[7], (FrameLayout) objArr[1], (ImageView) objArr[5], (ImageView) objArr[4], (ImageView) objArr[8], (LinearLayout) objArr[9], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[6], (TextView) objArr[2]);
        this.f33868s = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33867r = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
