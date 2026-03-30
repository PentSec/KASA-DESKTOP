package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.smartlight.SmartNightLightViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySmartLightOptionBindingImpl extends ActivitySmartLightOptionBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29792r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29793s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29794i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final CameraLoadingView f29795k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f29796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InverseBindingListener f29797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f29798q;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivitySmartLightOptionBindingImpl.this.f29789e.isChecked();
            SmartNightLightViewModel smartNightLightViewModel = ActivitySmartLightOptionBindingImpl.this.f29790f;
            if (smartNightLightViewModel != null) {
                ObservableBoolean observableBoolean = smartNightLightViewModel.f61488a;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    public static class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f29800a;

        public b a(View.OnClickListener onClickListener) {
            this.f29800a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f29800a.onClick(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29793s = sparseIntArray;
        sparseIntArray.put(R.id.display_text, 5);
        sparseIntArray.put(R.id.smart_light_option_layout, 6);
    }

    public ActivitySmartLightOptionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f29792r, f29793s));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29798q |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29798q |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySmartLightOptionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29791g = onClickListener;
        synchronized (this) {
            this.f29798q |= 4;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivitySmartLightOptionBinding
    public void e(@Nullable SmartNightLightViewModel smartNightLightViewModel) {
        this.f29790f = smartNightLightViewModel;
        synchronized (this) {
            this.f29798q |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySmartLightOptionBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29798q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29798q = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((SmartNightLightViewModel) obj);
        }
        return true;
    }

    private ActivitySmartLightOptionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[1], (TextView) objArr[5], (TextView) objArr[3], (FrameLayout) objArr[6], (CheckBox) objArr[2]);
        this.f29797p = new a();
        this.f29798q = -1L;
        this.f29785a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29794i = constraintLayout;
        constraintLayout.setTag(null);
        CameraLoadingView cameraLoadingView = (CameraLoadingView) objArr[4];
        this.f29795k = cameraLoadingView;
        cameraLoadingView.setTag(null);
        this.f29787c.setTag(null);
        this.f29789e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
