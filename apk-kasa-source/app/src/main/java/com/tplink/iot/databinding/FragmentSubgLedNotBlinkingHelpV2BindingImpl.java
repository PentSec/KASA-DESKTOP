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
public class FragmentSubgLedNotBlinkingHelpV2BindingImpl extends FragmentSubgLedNotBlinkingHelpV2Binding implements a.InterfaceC0791a {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35441z = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35442v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35443w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35444x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f35445y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.ll_info, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.ll_help_container, 5);
        sparseIntArray.put(R.id.tv_tip1, 6);
        sparseIntArray.put(R.id.tv_tip2, 7);
        sparseIntArray.put(R.id.tv_tip3, 8);
        sparseIntArray.put(R.id.tv_tip4, 9);
        sparseIntArray.put(R.id.tv_reset_hint, 10);
        sparseIntArray.put(R.id.iv_reset, 11);
        sparseIntArray.put(R.id.tv_bottom_tip, 12);
    }

    public FragmentSubgLedNotBlinkingHelpV2BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f35441z, A));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35440s;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35440s;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35440s = fVar;
        synchronized (this) {
            this.f35445y |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35439r = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35445y;
            this.f35445y = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35427a.setOnClickListener(this.f35444x);
            this.f35428b.setOnClickListener(this.f35443w);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35445y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35445y = 4L;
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

    private FragmentSubgLedNotBlinkingHelpV2BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[11], (LinearLayout) objArr[5], (LinearLayout) objArr[3], (TextView) objArr[12], (TextView) objArr[10], (PointTextView) objArr[6], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (TextView) objArr[4]);
        this.f35445y = -1L;
        this.f35427a.setTag(null);
        this.f35428b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35442v = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35443w = new a(this, 1);
        this.f35444x = new a(this, 2);
        invalidateAll();
    }
}
