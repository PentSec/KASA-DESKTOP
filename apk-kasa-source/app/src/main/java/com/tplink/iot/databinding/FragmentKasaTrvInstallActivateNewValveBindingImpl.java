package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvInstallActivateNewValveBindingImpl extends FragmentKasaTrvInstallActivateNewValveBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33286o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33287p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33289g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33290i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33291k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33287p = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 4);
    }

    public FragmentKasaTrvInstallActivateNewValveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f33286o, f33287p));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f33285e;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f33285e;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f33285e = fVar;
        synchronized (this) {
            this.f33291k |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33291k;
            this.f33291k = 0L;
        }
        f fVar = this.f33285e;
        long j12 = 3 & j11;
        if ((j11 & 2) != 0) {
            this.f33281a.setOnClickListener(this.f33290i);
            this.f33284d.setOnClickListener(this.f33289g);
        }
        if (j12 != 0) {
            this.f33282b.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33291k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33291k = 2L;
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

    private FragmentKasaTrvInstallActivateNewValveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (ImageView) objArr[1], (TextViewPlus) objArr[4], (TextViewPlus) objArr[3]);
        this.f33291k = -1L;
        this.f33281a.setTag(null);
        this.f33282b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33288f = linearLayout;
        linearLayout.setTag(null);
        this.f33284d.setTag(null);
        setRootTag(view);
        this.f33289g = new a(this, 2);
        this.f33290i = new a(this, 1);
        invalidateAll();
    }
}
