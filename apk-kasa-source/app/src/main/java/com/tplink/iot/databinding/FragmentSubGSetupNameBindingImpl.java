package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGSetupNameBindingImpl extends FragmentSubGSetupNameBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35354r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35355s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ScrollView f35356k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35358p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f35359q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35355s = sparseIntArray;
        sparseIntArray.put(R.id.rl_content, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tip, 6);
    }

    public FragmentSubGSetupNameBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f35354r, f35355s));
    }

    private boolean d(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35359q |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35353i;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35353i;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void e(@Nullable f fVar) {
        this.f35353i = fVar;
        synchronized (this) {
            this.f35359q |= 4;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35359q;
            this.f35359q = 0L;
        }
        SubGViewModel subGViewModel = this.f35352g;
        long j12 = 11 & j11;
        String str = null;
        if (j12 != 0) {
            ObservableField<String> observableField = subGViewModel != null ? subGViewModel.A : null;
            updateRegistration(0, observableField);
            if (observableField != null) {
                str = observableField.get();
            }
        }
        if ((j11 & 8) != 0) {
            this.f35346a.setOnClickListener(this.f35357o);
            this.f35348c.setOnClickListener(this.f35358p);
        }
        if (j12 != 0) {
            b.e(this.f35347b, str);
        }
    }

    public void f(@Nullable SubGViewModel subGViewModel) {
        this.f35352g = subGViewModel;
        synchronized (this) {
            this.f35359q |= 2;
        }
        notifyPropertyChanged(BR.subGViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35359q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35359q = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            f((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            e((f) obj);
        }
        return true;
    }

    private FragmentSubGSetupNameBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (Button) objArr[3], (DrawableEditText) objArr[2], (ImageView) objArr[1], (RelativeLayout) objArr[4], (TextView) objArr[6], (TextView) objArr[5]);
        this.f35359q = -1L;
        this.f35346a.setTag(null);
        this.f35347b.setTag(null);
        this.f35348c.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f35356k = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        this.f35357o = new a(this, 2);
        this.f35358p = new a(this, 1);
        invalidateAll();
    }
}
