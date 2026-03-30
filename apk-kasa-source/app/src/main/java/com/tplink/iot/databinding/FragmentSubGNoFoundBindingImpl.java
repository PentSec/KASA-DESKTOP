package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGNoFoundBindingImpl extends FragmentSubGNoFoundBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M = null;

    @Nullable
    private static final SparseIntArray P;

    @NonNull
    private final LinearLayout B;

    @Nullable
    private final View.OnClickListener H;

    @Nullable
    private final View.OnClickListener I;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.layout_sub_camera_no_found_content, 4);
        sparseIntArray.put(R.id.img_ble_state, 5);
        sparseIntArray.put(R.id.layout_subg_no_found_content, 6);
        sparseIntArray.put(R.id.tv_tip1, 7);
        sparseIntArray.put(R.id.tv_tip2, 8);
        sparseIntArray.put(R.id.tv_tip3, 9);
        sparseIntArray.put(R.id.tv_tip4, 10);
        sparseIntArray.put(R.id.tv_tip5, 11);
        sparseIntArray.put(R.id.tv_reset_hint, 12);
        sparseIntArray.put(R.id.ll_button_reset, 13);
        sparseIntArray.put(R.id.tv_button_reset_hint_a, 14);
        sparseIntArray.put(R.id.tv_button_reset_hint_b, 15);
        sparseIntArray.put(R.id.tv_button_reset_hint_c, 16);
        sparseIntArray.put(R.id.iv_reset, 17);
        sparseIntArray.put(R.id.tv_contact_us, 18);
    }

    public FragmentSubGNoFoundBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, M, P));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.A;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.A;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.A = fVar;
        synchronized (this) {
            this.L |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35234z = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.L;
            this.L = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35216a.setOnClickListener(this.I);
            this.f35218c.setOnClickListener(this.H);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.L != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            e((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentSubGNoFoundBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[5], (ImageView) objArr[1], (VariousImageViewLayout) objArr[17], (View) objArr[4], (LinearLayout) objArr[6], (LinearLayout) objArr[13], (LinearLayout) objArr[2], (TextView) objArr[14], (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[18], (TextView) objArr[12], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (PointTextView) objArr[10], (PointTextView) objArr[11]);
        this.L = -1L;
        this.f35216a.setTag(null);
        this.f35218c.setTag(null);
        this.f35223i.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.B = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.H = new a(this, 1);
        this.I = new a(this, 2);
        invalidateAll();
    }
}
