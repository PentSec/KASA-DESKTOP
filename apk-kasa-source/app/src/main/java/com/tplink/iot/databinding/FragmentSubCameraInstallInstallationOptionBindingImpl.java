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
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraInstallInstallationOptionBindingImpl extends FragmentSubCameraInstallInstallationOptionBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34969x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34970y;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34971p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34972q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34973r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34974s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34975v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f34976w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34970y = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_option_1, 6);
        sparseIntArray.put(R.id.iv_image1, 7);
        sparseIntArray.put(R.id.tv_option_2, 8);
        sparseIntArray.put(R.id.iv_image2, 9);
    }

    public FragmentSubCameraInstallInstallationOptionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f34969x, f34970y));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34968o;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f34968o;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f34968o;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f34968o;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f34968o = fVar;
        synchronized (this) {
            this.f34976w |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34976w;
            this.f34976w = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f34959a.setOnClickListener(this.f34973r);
            this.f34960b.setOnClickListener(this.f34975v);
            this.f34961c.setOnClickListener(this.f34974s);
            this.f34962d.setOnClickListener(this.f34972q);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34976w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34976w = 2L;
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

    private FragmentSubCameraInstallInstallationOptionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (Button) objArr[4], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[7], (ImageView) objArr[9], (TextView) objArr[6], (TextView) objArr[8], (TextView) objArr[5]);
        this.f34976w = -1L;
        this.f34959a.setTag(null);
        this.f34960b.setTag(null);
        this.f34961c.setTag(null);
        this.f34962d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34971p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f34972q = new a(this, 2);
        this.f34973r = new a(this, 3);
        this.f34974s = new a(this, 1);
        this.f34975v = new a(this, 4);
        invalidateAll();
    }
}
