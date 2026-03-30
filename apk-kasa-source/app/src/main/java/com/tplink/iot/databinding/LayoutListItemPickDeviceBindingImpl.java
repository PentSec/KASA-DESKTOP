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
public class LayoutListItemPickDeviceBindingImpl extends LayoutListItemPickDeviceBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37521r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37522s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37523p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f37524q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37522s = sparseIntArray;
        sparseIntArray.put(R.id.device_icon, 1);
        sparseIntArray.put(R.id.device_info, 2);
        sparseIntArray.put(R.id.device_alias, 3);
        sparseIntArray.put(R.id.cv_sp, 4);
        sparseIntArray.put(R.id.text_offline, 5);
        sparseIntArray.put(R.id.device_location, 6);
        sparseIntArray.put(R.id.iv_error_icon, 7);
        sparseIntArray.put(R.id.cb_home_item, 8);
        sparseIntArray.put(R.id.pos_view, 9);
        sparseIntArray.put(R.id.bottom_line, 10);
    }

    public LayoutListItemPickDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f37521r, f37522s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37524q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37524q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37524q = 1L;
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

    private LayoutListItemPickDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[10], (TPCheckboxCompat) objArr[8], (CardView) objArr[4], (TextView) objArr[3], (ImageView) objArr[1], (LinearLayout) objArr[2], (TextView) objArr[6], (ImageView) objArr[7], (View) objArr[9], (TextView) objArr[5]);
        this.f37524q = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37523p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
