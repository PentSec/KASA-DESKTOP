package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class DialogFragmentQuickRespBindingImpl extends DialogFragmentQuickRespBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30836p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30837q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30838i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30839k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30840o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30837q = sparseIntArray;
        sparseIntArray.put(R.id.title, 2);
        sparseIntArray.put(R.id.hint, 3);
        sparseIntArray.put(R.id.rv_custom_response, 4);
        sparseIntArray.put(R.id.live_loading_view, 5);
    }

    public DialogFragmentQuickRespBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f30836p, f30837q));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f30834f;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.DialogFragmentQuickRespBinding
    public void d(@Nullable f fVar) {
        this.f30834f = fVar;
        synchronized (this) {
            this.f30840o |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.DialogFragmentQuickRespBinding
    public void e(@Nullable QuickRespViewModel quickRespViewModel) {
        this.f30835g = quickRespViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30840o;
            this.f30840o = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f30831c.setOnClickListener(this.f30839k);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30840o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30840o = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((QuickRespViewModel) obj);
        }
        return true;
    }

    private DialogFragmentQuickRespBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (CameraLoadingView) objArr[5], (ImageView) objArr[1], (RecyclerView) objArr[4], (TextView) objArr[2]);
        this.f30840o = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f30838i = constraintLayout;
        constraintLayout.setTag(null);
        this.f30831c.setTag(null);
        setRootTag(view);
        this.f30839k = new a(this, 1);
        invalidateAll();
    }
}
