package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentButtonReplaceBatteryBindingImpl extends FragmentButtonReplaceBatteryBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31535s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31536v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayoutCompat f31537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f31538p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final FrameLayout f31539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f31540r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31536v = sparseIntArray;
        sparseIntArray.put(R.id.btn_watch_remove_cover, 3);
        sparseIntArray.put(R.id.btn_watch_replace_battery, 4);
        sparseIntArray.put(R.id.img_close, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.pag_remove_cover, 7);
        sparseIntArray.put(R.id.tv_remove_battery, 8);
        sparseIntArray.put(R.id.iv_step2, 9);
        sparseIntArray.put(R.id.tv_insert_battery_back, 10);
        sparseIntArray.put(R.id.iv_step3, 11);
    }

    public FragmentButtonReplaceBatteryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f31535s, f31536v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31540r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31540r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31540r = 1L;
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

    private FragmentButtonReplaceBatteryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (View) objArr[4], (ImageView) objArr[5], (ImageView) objArr[9], (ImageView) objArr[11], (PAGView) objArr[7], (TextView) objArr[10], (TextView) objArr[8], (TextView) objArr[6]);
        this.f31540r = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[0];
        this.f31537o = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.f31538p = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[2];
        this.f31539q = frameLayout2;
        frameLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
