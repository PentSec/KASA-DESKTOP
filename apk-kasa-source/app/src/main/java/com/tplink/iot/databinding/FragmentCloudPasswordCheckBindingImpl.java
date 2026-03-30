package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCloudPasswordCheckBindingImpl extends FragmentCloudPasswordCheckBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32416o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32417p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32418i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32419k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32417p = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.forget_password_tips, 4);
        sparseIntArray.put(R.id.password, 5);
    }

    public FragmentCloudPasswordCheckBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f32416o, f32417p));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32419k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentCloudPasswordCheckBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32415g = onClickListener;
        synchronized (this) {
            this.f32419k |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentCloudPasswordCheckBinding
    public void e(@Nullable PasswordSettingViewModel passwordSettingViewModel) {
        this.f32414f = passwordSettingViewModel;
        synchronized (this) {
            this.f32419k |= 4;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32419k;
            this.f32419k = 0L;
        }
        View.OnClickListener onClickListener = this.f32415g;
        PasswordSettingViewModel passwordSettingViewModel = this.f32414f;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        String str = null;
        if (j13 != 0) {
            ObservableField<String> observableField = passwordSettingViewModel != null ? passwordSettingViewModel.f60257d : null;
            updateRegistration(0, observableField);
            if (observableField != null) {
                str = observableField.get();
            }
        }
        if (j12 != 0) {
            this.f32411c.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.f32413e, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32419k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32419k = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((PasswordSettingViewModel) obj);
        }
        return true;
    }

    private FragmentCloudPasswordCheckBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[4], (MaterialEditText) objArr[5], (Button) objArr[2], (Toolbar) objArr[3], (TextView) objArr[1]);
        this.f32419k = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32418i = frameLayout;
        frameLayout.setTag(null);
        this.f32411c.setTag(null);
        this.f32413e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
