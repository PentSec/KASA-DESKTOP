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
public class LayoutListItemPickTrvBindingImpl extends LayoutListItemPickTrvBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37555x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37556y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37557v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f37558w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37556y = sparseIntArray;
        sparseIntArray.put(R.id.cb_home_item, 1);
        sparseIntArray.put(R.id.device_icon, 2);
        sparseIntArray.put(R.id.device_info, 3);
        sparseIntArray.put(R.id.device_alias, 4);
        sparseIntArray.put(R.id.cv_sp, 5);
        sparseIntArray.put(R.id.text_offline, 6);
        sparseIntArray.put(R.id.device_location, 7);
        sparseIntArray.put(R.id.device_status, 8);
        sparseIntArray.put(R.id.iv_binded_icon, 9);
        sparseIntArray.put(R.id.iv_more, 10);
        sparseIntArray.put(R.id.pos_view, 11);
        sparseIntArray.put(R.id.bottom_line, 12);
        sparseIntArray.put(R.id.view_bubble, 13);
        sparseIntArray.put(R.id.tv_toast_des, 14);
    }

    public LayoutListItemPickTrvBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f37555x, f37556y));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37558w = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37558w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37558w = 1L;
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

    private LayoutListItemPickTrvBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[12], (TPCheckboxCompat) objArr[1], (CardView) objArr[5], (TextView) objArr[4], (ImageView) objArr[2], (LinearLayout) objArr[3], (TextView) objArr[7], (TextView) objArr[8], (ImageView) objArr[9], (ImageView) objArr[10], (View) objArr[11], (TextView) objArr[6], (TextView) objArr[14], (LinearLayout) objArr[13]);
        this.f37558w = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37557v = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
