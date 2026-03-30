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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaKe110InstallBaseLayoutBindingImpl extends FragmentKasaKe110InstallBaseLayoutBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32995s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32996v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32997q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f32998r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32996v = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 4);
        sparseIntArray.put(R.id.tv_tip_title, 5);
        sparseIntArray.put(R.id.tv_tip_text, 6);
        sparseIntArray.put(R.id.iv_tip_static_image, 7);
        sparseIntArray.put(R.id.iv_enable_pairing, 8);
        sparseIntArray.put(R.id.ll_bottom_button_container, 9);
    }

    public FragmentKasaKe110InstallBaseLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f32995s, f32996v));
    }

    public void d(@Nullable f fVar) {
        this.f32994p = fVar;
        synchronized (this) {
            this.f32998r |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f32993o = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32998r;
            this.f32998r = 0L;
        }
        f fVar = this.f32994p;
        if ((j11 & 6) != 0) {
            this.f32984a.setOnClickListener(fVar);
            this.f32985b.setOnClickListener(fVar);
            this.f32990g.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32998r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32998r = 4L;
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

    private FragmentKasaKe110InstallBaseLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[8], (ImageView) objArr[7], (LinearLayout) objArr[9], (TextViewPlus) objArr[4], (TextView) objArr[3], (TextViewPlus) objArr[6], (TextViewPlus) objArr[5]);
        this.f32998r = -1L;
        this.f32984a.setTag(null);
        this.f32985b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32997q = linearLayout;
        linearLayout.setTag(null);
        this.f32990g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
