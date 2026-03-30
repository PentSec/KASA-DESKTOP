package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBindTrvProcessBindingImpl extends FragmentBindTrvProcessBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31462x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31463y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f31464v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f31465w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31463y = sparseIntArray;
        sparseIntArray.put(R.id.img_close, 1);
        sparseIntArray.put(R.id.fl_image, 2);
        sparseIntArray.put(R.id.iv_status, 3);
        sparseIntArray.put(R.id.pag_binding, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_hint, 6);
        sparseIntArray.put(R.id.recycler_view, 7);
        sparseIntArray.put(R.id.fl_btn, 8);
        sparseIntArray.put(R.id.btn_bind, 9);
        sparseIntArray.put(R.id.btn_finish, 10);
        sparseIntArray.put(R.id.btn_skip, 11);
        sparseIntArray.put(R.id.ll_ob_btn, 12);
        sparseIntArray.put(R.id.btn_done_for_now, 13);
        sparseIntArray.put(R.id.btn_continue_bind, 14);
    }

    public FragmentBindTrvProcessBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f31462x, f31463y));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31465w = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31465w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31465w = 1L;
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

    private FragmentBindTrvProcessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (KasaProgressBarButton) objArr[9], (TextView) objArr[14], (Button) objArr[13], (Button) objArr[10], (TextView) objArr[11], (FrameLayout) objArr[8], (FrameLayout) objArr[2], (ImageView) objArr[1], (ImageView) objArr[3], (LinearLayout) objArr[12], (PAGView) objArr[4], (RecyclerView) objArr[7], (TextView) objArr[6], (TextView) objArr[5]);
        this.f31465w = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f31464v = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
