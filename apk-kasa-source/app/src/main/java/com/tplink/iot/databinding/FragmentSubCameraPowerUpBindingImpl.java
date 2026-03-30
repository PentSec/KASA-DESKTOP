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
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraPowerUpBindingImpl extends FragmentSubCameraPowerUpBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35112x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35113y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35114r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35115s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f35117w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35113y = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_step1, 4);
        sparseIntArray.put(R.id.iv_image1, 5);
        sparseIntArray.put(R.id.tv_step2, 6);
        sparseIntArray.put(R.id.iv_image2, 7);
        sparseIntArray.put(R.id.layout_step_3, 8);
        sparseIntArray.put(R.id.iv_image3, 9);
        sparseIntArray.put(R.id.iv_image4, 10);
        sparseIntArray.put(R.id.ll_bottom, 11);
    }

    public FragmentSubCameraPowerUpBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f35112x, f35113y));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35111q;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35111q;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraPowerUpBinding
    public void d(@Nullable f fVar) {
        this.f35111q = fVar;
        synchronized (this) {
            this.f35117w |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35117w;
            this.f35117w = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f35100a.setOnClickListener(this.f35116v);
            this.f35101b.setOnClickListener(this.f35115s);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35117w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35117w = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 != i11) {
            return false;
        }
        d((f) obj);
        return true;
    }

    private FragmentSubCameraPowerUpBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[5], (ImageView) objArr[7], (ImageView) objArr[9], (ImageView) objArr[10], (LinearLayout) objArr[8], (FrameLayout) objArr[11], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[3]);
        this.f35117w = -1L;
        this.f35100a.setTag(null);
        this.f35101b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35114r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35115s = new a(this, 1);
        this.f35116v = new a(this, 2);
        invalidateAll();
    }
}
