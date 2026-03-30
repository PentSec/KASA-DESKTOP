package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMemorySlideOperationBindingImpl extends DialogMemorySlideOperationBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30917r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30918s = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30919g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30920i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30921k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30922o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30923p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30924q;

    public DialogMemorySlideOperationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30917r, f30918s));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30924q |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f30915e;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f30915e;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f30915e;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f30915e;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.DialogMemorySlideOperationBinding
    public void d(@Nullable MemoriesViewModel memoriesViewModel) {
        this.f30916f = memoriesViewModel;
        synchronized (this) {
            this.f30924q |= 2;
        }
        notifyPropertyChanged(BR.memoriesViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.DialogMemorySlideOperationBinding
    public void e(@Nullable f fVar) {
        this.f30915e = fVar;
        synchronized (this) {
            this.f30924q |= 4;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Context context;
        int i11;
        synchronized (this) {
            j11 = this.f30924q;
            this.f30924q = 0L;
        }
        MemoriesViewModel memoriesViewModel = this.f30916f;
        long j12 = j11 & 11;
        Drawable drawable = null;
        if (j12 != 0) {
            ObservableBoolean observableBoolean = memoriesViewModel != null ? memoriesViewModel.f58925i : null;
            updateRegistration(0, observableBoolean);
            boolean z11 = observableBoolean != null ? observableBoolean.get() : false;
            if (j12 != 0) {
                j11 |= z11 ? 32L : 16L;
            }
            if (z11) {
                context = this.f30913c.getContext();
                i11 = 2131235077;
            } else {
                context = this.f30913c.getContext();
                i11 = 2131235078;
            }
            drawable = AppCompatResources.getDrawable(context, i11);
        }
        if ((8 & j11) != 0) {
            this.f30911a.setOnClickListener(this.f30921k);
            this.f30912b.setOnClickListener(this.f30920i);
            this.f30913c.setOnClickListener(this.f30923p);
            this.f30914d.setOnClickListener(this.f30922o);
        }
        if ((j11 & 11) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f30913c, drawable);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30924q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30924q = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (142 == i11) {
            d((MemoriesViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            e((f) obj);
        }
        return true;
    }

    private DialogMemorySlideOperationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[4], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[1]);
        this.f30924q = -1L;
        this.f30911a.setTag(null);
        this.f30912b.setTag(null);
        this.f30913c.setTag(null);
        this.f30914d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30919g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f30920i = new a(this, 3);
        this.f30921k = new a(this, 4);
        this.f30922o = new a(this, 1);
        this.f30923p = new a(this, 2);
        invalidateAll();
    }
}
