package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutListItemPickDeviceForWindowBindingImpl extends LayoutListItemPickDeviceForWindowBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37537v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37538w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f37540s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37538w = sparseIntArray;
        sparseIntArray.put(R.id.device_all_info, 1);
        sparseIntArray.put(R.id.device_icon, 2);
        sparseIntArray.put(R.id.device_info, 3);
        sparseIntArray.put(R.id.device_alias, 4);
        sparseIntArray.put(R.id.cv_sp, 5);
        sparseIntArray.put(R.id.text_offline, 6);
        sparseIntArray.put(R.id.device_location, 7);
        sparseIntArray.put(R.id.click_button, 8);
        sparseIntArray.put(R.id.iv_error_icon, 9);
        sparseIntArray.put(R.id.cb_home_item, 10);
        sparseIntArray.put(R.id.pos_view, 11);
        sparseIntArray.put(R.id.bottom_line, 12);
    }

    public LayoutListItemPickDeviceForWindowBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f37537v, f37538w));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37540s = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37540s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37540s = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private LayoutListItemPickDeviceForWindowBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[12], (TPCheckboxCompat) objArr[10], (LinearLayout) objArr[8], (CardView) objArr[5], (TextView) objArr[4], (LinearLayout) objArr[1], (ImageView) objArr[2], (LinearLayout) objArr[3], (TextView) objArr[7], (ImageView) objArr[9], (View) objArr[11], (TextView) objArr[6]);
        this.f37540s = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37539r = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
