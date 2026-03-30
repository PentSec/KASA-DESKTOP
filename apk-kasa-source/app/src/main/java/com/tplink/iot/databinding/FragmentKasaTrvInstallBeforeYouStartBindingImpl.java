package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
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
public class FragmentKasaTrvInstallBeforeYouStartBindingImpl extends FragmentKasaTrvInstallBeforeYouStartBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33297o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33298p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33300g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33301i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33302k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33298p = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 4);
    }

    public FragmentKasaTrvInstallBeforeYouStartBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f33297o, f33298p));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f33296e;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f33296e;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f33296e = fVar;
        synchronized (this) {
            this.f33302k |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33302k;
            this.f33302k = 0L;
        }
        f fVar = this.f33296e;
        long j12 = 3 & j11;
        if ((j11 & 2) != 0) {
            this.f33292a.setOnClickListener(this.f33300g);
            this.f33295d.setOnClickListener(this.f33301i);
        }
        if (j12 != 0) {
            this.f33293b.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33302k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33302k = 2L;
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

    private FragmentKasaTrvInstallBeforeYouStartBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (ImageView) objArr[1], (TextViewPlus) objArr[4], (TextView) objArr[3]);
        this.f33302k = -1L;
        this.f33292a.setTag(null);
        this.f33293b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33299f = linearLayout;
        linearLayout.setTag(null);
        this.f33295d.setTag(null);
        setRootTag(view);
        this.f33300g = new a(this, 1);
        this.f33301i = new a(this, 2);
        invalidateAll();
    }
}
