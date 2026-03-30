package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class WidgetTipsBarBindingImpl extends WidgetTipsBarBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38839g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38840i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ImageView f38841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38842f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38840i = sparseIntArray;
        sparseIntArray.put(R.id.error_tv, 3);
    }

    public WidgetTipsBarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f38839g, f38840i));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38842f |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.WidgetTipsBarBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f38838d = observableBoolean;
        synchronized (this) {
            this.f38842f |= 1;
        }
        notifyPropertyChanged(58);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        synchronized (this) {
            j11 = this.f38842f;
            this.f38842f = 0L;
        }
        ObservableBoolean observableBoolean = this.f38838d;
        long j12 = j11 & 3;
        if (j12 != 0) {
            z = observableBoolean != null ? observableBoolean.get() : false;
            z11 = z;
            z = !z;
        } else {
            z11 = false;
        }
        if (j12 != 0) {
            b.f0(this.f38835a, z);
            b.f0(this.f38841e, z11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38842f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38842f = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (58 != i11) {
            return false;
        }
        d((ObservableBoolean) obj);
        return true;
    }

    private WidgetTipsBarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[2], (TextView) objArr[3], (ConstraintLayout) objArr[0]);
        this.f38842f = -1L;
        this.f38835a.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f38841e = imageView;
        imageView.setTag(null);
        this.f38837c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
