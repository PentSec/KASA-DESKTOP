package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.widget.multiOperationEditText.MultiOperationInputLayout;
import com.tplink.kasa_android.R;
import g80.i;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMarkPositionConfirmBindingImpl extends DialogMarkPositionConfirmBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30881r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30882s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f30883o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InverseBindingListener f30884p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30885q;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(DialogMarkPositionConfirmBindingImpl.this.f30873b);
            MutableLiveData<String> mutableLiveData = DialogMarkPositionConfirmBindingImpl.this.f30880k;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(textString);
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30882s = sparseIntArray;
        sparseIntArray.put(R.id.position_image, 3);
        sparseIntArray.put(R.id.textView4, 4);
        sparseIntArray.put(R.id.login_password_et, 5);
        sparseIntArray.put(R.id.view, 6);
        sparseIntArray.put(R.id.save_btn, 7);
        sparseIntArray.put(R.id.cancel_btn, 8);
    }

    public DialogMarkPositionConfirmBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f30881r, f30882s));
    }

    private boolean e(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30885q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.DialogMarkPositionConfirmBinding
    public void d(@Nullable MutableLiveData<String> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f30880k = mutableLiveData;
        synchronized (this) {
            this.f30885q |= 1;
        }
        notifyPropertyChanged(BR.positionName);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        String value;
        synchronized (this) {
            j11 = this.f30885q;
            this.f30885q = 0L;
        }
        MutableLiveData<String> mutableLiveData = this.f30880k;
        long j12 = 3 & j11;
        if (j12 != 0) {
            value = mutableLiveData != null ? mutableLiveData.getValue() : null;
            z11 = !i.g(mutableLiveData);
        } else {
            z11 = false;
            value = null;
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f30873b, value);
            b.f0(this.f30874c, z11);
        }
        if ((j11 & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.f30873b, null, null, null, this.f30884p);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30885q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30885q = 2L;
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
        if (162 != i11) {
            return false;
        }
        d((MutableLiveData) obj);
        return true;
    }

    private DialogMarkPositionConfirmBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[8], (EditText) objArr[1], (ImageView) objArr[2], (MultiOperationInputLayout) objArr[5], (ImageView) objArr[3], (TextView) objArr[7], (TextView) objArr[4], (View) objArr[6]);
        this.f30884p = new a();
        this.f30885q = -1L;
        this.f30873b.setTag(null);
        this.f30874c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f30883o = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
