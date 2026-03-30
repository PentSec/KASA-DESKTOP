package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubgQsFirmwareRestartGuideBindingImpl extends FragmentSubgQsFirmwareRestartGuideBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35500p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35501q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35502i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35503k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35504o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35501q = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 3);
        sparseIntArray.put(R.id.tv_bottom_tip, 4);
    }

    public FragmentSubgQsFirmwareRestartGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f35500p, f35501q));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35499g;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35499g;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentSubgQsFirmwareRestartGuideBinding
    public void d(@Nullable f fVar) {
        this.f35499g = fVar;
        synchronized (this) {
            this.f35504o |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35498f = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35504o;
            this.f35504o = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35493a.setOnClickListener(this.f35502i);
            this.f35495c.setOnClickListener(this.f35503k);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35504o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35504o = 4L;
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

    private FragmentSubgQsFirmwareRestartGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[2], (FrameLayout) objArr[3], (ImageView) objArr[1], (LinearLayout) objArr[0], (TextView) objArr[4]);
        this.f35504o = -1L;
        this.f35493a.setTag(null);
        this.f35495c.setTag(null);
        this.f35496d.setTag(null);
        setRootTag(view);
        this.f35502i = new a(this, 2);
        this.f35503k = new a(this, 1);
        invalidateAll();
    }
}
