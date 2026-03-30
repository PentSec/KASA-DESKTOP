package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.InputPwdViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2InputPwdBindingImpl extends FragmentCameraV2InputPwdBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32008v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32009w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32010x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private InverseBindingListener f32011y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InverseBindingListener f32012z;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = FragmentCameraV2InputPwdBindingImpl.this.f31995b.isChecked();
            CameraOnBoardingViewModel cameraOnBoardingViewModel = FragmentCameraV2InputPwdBindingImpl.this.f32006r;
            if (cameraOnBoardingViewModel != null) {
                ObservableBoolean observableBoolean = cameraOnBoardingViewModel.f58961f;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentCameraV2InputPwdBindingImpl.this.f31996c);
            CameraOnBoardingViewModel cameraOnBoardingViewModel = FragmentCameraV2InputPwdBindingImpl.this.f32006r;
            if (cameraOnBoardingViewModel != null) {
                ObservableField<String> observableField = cameraOnBoardingViewModel.f58955b;
                if (observableField != null) {
                    observableField.set(strE);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.scrollview, 7);
        sparseIntArray.put(R.id.rl_content, 8);
        sparseIntArray.put(R.id.tv_title, 9);
        sparseIntArray.put(R.id.tv_content, 10);
        sparseIntArray.put(R.id.tv_tip, 11);
    }

    public FragmentCameraV2InputPwdBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, B, H));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f32007s;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f32007s;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCameraV2InputPwdBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    public void i(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32006r = cameraOnBoardingViewModel;
        synchronized (this) {
            this.A |= 32;
        }
        notifyPropertyChanged(BR.onBoardingViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 128L;
        }
        requestRebind();
    }

    public void j(@Nullable f fVar) {
        this.f32007s = fVar;
        synchronized (this) {
            this.A |= 16;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void l(@Nullable InputPwdViewModel inputPwdViewModel) {
        this.f32005q = inputPwdViewModel;
        synchronized (this) {
            this.A |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return e((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            j((f) obj);
        } else if (150 == i11) {
            i((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            l((InputPwdViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2InputPwdBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (Button) objArr[5], (CheckBox) objArr[4], (DrawableEditText) objArr[3], (LinearLayout) objArr[8], (ScrollView) objArr[7], (Toolbar) objArr[6], (TextView) objArr[10], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[11], (TextView) objArr[9]);
        this.f32011y = new a();
        this.f32012z = new b();
        this.A = -1L;
        this.f31994a.setTag(null);
        this.f31995b.setTag(null);
        this.f31996c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32008v = linearLayout;
        linearLayout.setTag(null);
        this.f32001i.setTag(null);
        this.f32002k.setTag(null);
        setRootTag(view);
        this.f32009w = new wr.a(this, 1);
        this.f32010x = new wr.a(this, 2);
        invalidateAll();
    }
}
