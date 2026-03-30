package com.tplink.iot.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMultiLiveDragBindingImpl extends DialogMultiLiveDragBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30943i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30944k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final TextView f30945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30946g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30944k = sparseIntArray;
        sparseIntArray.put(R.id.position_trend_frame, 2);
        sparseIntArray.put(R.id.image, 3);
        sparseIntArray.put(R.id.multi_live_bin, 4);
    }

    public DialogMultiLiveDragBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30943i, f30944k));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30946g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.DialogMultiLiveDragBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f30942e = mutableLiveData;
        synchronized (this) {
            this.f30946g |= 1;
        }
        notifyPropertyChanged(88);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Resources resources;
        int i11;
        synchronized (this) {
            j11 = this.f30946g;
            this.f30946g = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f30942e;
        long j12 = j11 & 3;
        String string = null;
        if (j12 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 8L : 4L;
            }
            if (zSafeUnbox) {
                resources = this.f30945f.getResources();
                i11 = R.string.multi_live_main_view_remove_hint;
            } else {
                resources = this.f30945f.getResources();
                i11 = R.string.multi_live_remove_hint;
            }
            string = resources.getString(i11);
        }
        if ((j11 & 3) != 0) {
            TextViewBindingAdapter.setText(this.f30945f, string);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30946g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30946g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (88 != i11) {
            return false;
        }
        d((MutableLiveData) obj);
        return true;
    }

    private DialogMultiLiveDragBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ConstraintLayout) objArr[0], (ImageView) objArr[3], (ImageView) objArr[4], (View) objArr[2]);
        this.f30946g = -1L;
        this.f30938a.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f30945f = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
