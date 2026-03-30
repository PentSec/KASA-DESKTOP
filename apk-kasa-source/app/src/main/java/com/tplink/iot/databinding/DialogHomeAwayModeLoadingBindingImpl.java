package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class DialogHomeAwayModeLoadingBindingImpl extends DialogHomeAwayModeLoadingBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30845g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30846i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f30848f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30846i = sparseIntArray;
        sparseIntArray.put(R.id.mode_loading_ll, 2);
        sparseIntArray.put(R.id.device_img, 3);
    }

    public DialogHomeAwayModeLoadingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f30845g, f30846i));
    }

    private boolean d(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30848f |= 1;
        }
        return true;
    }

    public void e(@Nullable ObservableField<String> observableField) {
        updateRegistration(0, observableField);
        this.f30844d = observableField;
        synchronized (this) {
            this.f30848f |= 1;
        }
        notifyPropertyChanged(BR.text);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30848f;
            this.f30848f = 0L;
        }
        ObservableField<String> observableField = this.f30844d;
        long j12 = j11 & 3;
        String str = (j12 == 0 || observableField == null) ? null : observableField.get();
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f30842b, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30848f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30848f = 2L;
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
        if (206 != i11) {
            return false;
        }
        e((ObservableField) obj);
        return true;
    }

    private DialogHomeAwayModeLoadingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[3], (TextView) objArr[1], (LinearLayout) objArr[2]);
        this.f30848f = -1L;
        this.f30842b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30847e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
