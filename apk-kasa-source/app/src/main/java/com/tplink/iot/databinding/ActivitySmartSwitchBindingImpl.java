package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySmartSwitchBindingImpl extends ActivitySmartSwitchBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29809q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29810r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ScrollView f29811k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29812o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f29813p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29810r = sparseIntArray;
        sparseIntArray.put(R.id.smart_switch_button, 2);
        sparseIntArray.put(R.id.divider, 3);
        sparseIntArray.put(R.id.ll_smart, 4);
        sparseIntArray.put(R.id.tv_add_smart, 5);
        sparseIntArray.put(R.id.ll_configured_smart, 6);
        sparseIntArray.put(R.id.right_arrow, 7);
        sparseIntArray.put(R.id.ll_switch_button, 8);
        sparseIntArray.put(R.id.switch_button, 9);
    }

    public ActivitySmartSwitchBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f29809q, f29810r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29813p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29813p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29813p = 1L;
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

    private ActivitySmartSwitchBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (LinearLayout) objArr[6], (LinearLayout) objArr[4], (LinearLayout) objArr[8], (ImageView) objArr[7], (TPSwitchCompat) objArr[2], (TPSwitchCompat) objArr[9], (TextViewPlus) objArr[5]);
        this.f29813p = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f29811k = scrollView;
        scrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f29812o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
