package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaAutoUpdateHintBindingImpl extends ActivityKasaAutoUpdateHintBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27247p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27248q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ScrollView f27249k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f27250o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27248q = sparseIntArray;
        sparseIntArray.put(R.id.ll_info, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_tip2, 3);
        sparseIntArray.put(R.id.item_reboot_time, 4);
        sparseIntArray.put(R.id.auto_update_time, 5);
        sparseIntArray.put(R.id.image_arrow_right, 6);
        sparseIntArray.put(R.id.tv_hub_tip, 7);
        sparseIntArray.put(R.id.btn_got_it, 8);
    }

    public ActivityKasaAutoUpdateHintBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f27247p, f27248q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27250o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27250o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27250o = 1L;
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

    private ActivityKasaAutoUpdateHintBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[5], (TextViewPlus) objArr[8], (ImageView) objArr[6], (RelativeLayout) objArr[4], (LinearLayout) objArr[1], (TextViewPlus) objArr[7], (TextViewPlus) objArr[3], (TextViewPlus) objArr[2]);
        this.f27250o = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f27249k = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
