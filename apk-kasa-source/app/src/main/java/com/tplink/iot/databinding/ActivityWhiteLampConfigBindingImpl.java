package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWhiteLampConfigBindingImpl extends ActivityWhiteLampConfigBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30603s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30604v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30605q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f30606r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30604v = sparseIntArray;
        sparseIntArray.put(R.id.tv_whitelamp_brightness_divider, 1);
        sparseIntArray.put(R.id.rl_seek_bar, 2);
        sparseIntArray.put(R.id.ll_level_text, 3);
        sparseIntArray.put(R.id.intensity_level_one_btn, 4);
        sparseIntArray.put(R.id.intensity_level_two_btn, 5);
        sparseIntArray.put(R.id.intensity_level_three_btn, 6);
        sparseIntArray.put(R.id.intensity_level_four_btn, 7);
        sparseIntArray.put(R.id.intensity_level_five_btn, 8);
        sparseIntArray.put(R.id.intensity_bar, 9);
        sparseIntArray.put(R.id.tv_wlb_hint, 10);
        sparseIntArray.put(R.id.live_loading_view, 11);
    }

    public ActivityWhiteLampConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f30603s, f30604v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30606r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30606r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30606r = 1L;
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

    private ActivityWhiteLampConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (SeekBar) objArr[9], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[5], (CameraLoadingView) objArr[11], (LinearLayout) objArr[3], (RelativeLayout) objArr[2], (TextView) objArr[1], (TextView) objArr[10]);
        this.f30606r = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f30605q = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
