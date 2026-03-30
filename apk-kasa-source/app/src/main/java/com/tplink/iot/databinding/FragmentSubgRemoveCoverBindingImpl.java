package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubgRemoveCoverBindingImpl extends FragmentSubgRemoveCoverBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35544s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35545v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35546o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35547p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35548q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f35549r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35545v = sparseIntArray;
        sparseIntArray.put(R.id.layout_bulb_install, 3);
        sparseIntArray.put(R.id.ll_info, 4);
        sparseIntArray.put(R.id.tv_remove_cover_title, 5);
        sparseIntArray.put(R.id.tv_remove_cover_hint, 6);
        sparseIntArray.put(R.id.iv_remove_cover, 7);
    }

    public FragmentSubgRemoveCoverBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f35544s, f35545v));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35543k;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35543k;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35543k = fVar;
        synchronized (this) {
            this.f35549r |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35542i = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35549r;
            this.f35549r = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35535a.setOnClickListener(this.f35547p);
            this.f35536b.setOnClickListener(this.f35548q);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35549r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35549r = 4L;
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

    private FragmentSubgRemoveCoverBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[7], (RelativeLayout) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[6], (TextView) objArr[5]);
        this.f35549r = -1L;
        this.f35535a.setTag(null);
        this.f35536b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35546o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35547p = new a(this, 2);
        this.f35548q = new a(this, 1);
        invalidateAll();
    }
}
