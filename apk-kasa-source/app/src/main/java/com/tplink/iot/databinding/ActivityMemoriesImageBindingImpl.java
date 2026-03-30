package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMemoriesImageBindingImpl extends ActivityMemoriesImageBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28264x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28265y;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28266k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final TextView f28267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f28268p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f28269q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final DialogMemorySlideOperationBinding f28270r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final TextView f28271s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f28272v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f28273w;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(12);
        f28264x = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"dialog_memory_bottom_operation"}, new int[]{10}, new int[]{R.layout.dialog_memory_bottom_operation});
        includedLayouts.setIncludes(5, new String[]{"dialog_memory_slide_operation"}, new int[]{9}, new int[]{R.layout.dialog_memory_slide_operation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28265y = sparseIntArray;
        sparseIntArray.put(R.id.snapshot_fullscreen_image, 11);
    }

    public ActivityMemoriesImageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f28264x, f28265y));
    }

    private boolean i(ObservableField<CharSequence> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28273w |= 16;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28273w |= 2;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28273w |= 8;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28273w |= 1;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28273w |= 4;
        }
        return true;
    }

    private boolean p(DialogMemoryBottomOperationBinding dialogMemoryBottomOperationBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28273w |= 32;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f28262g;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0122  */
    /* JADX WARN: Type inference failed for: r40v0, types: [androidx.databinding.ViewDataBinding, com.tplink.iot.databinding.ActivityMemoriesImageBinding, com.tplink.iot.databinding.ActivityMemoriesImageBindingImpl] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [androidx.databinding.Observable, androidx.databinding.ObservableBoolean] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityMemoriesImageBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityMemoriesImageBinding
    public void f(@Nullable MemoriesViewModel memoriesViewModel) {
        this.f28263i = memoriesViewModel;
        synchronized (this) {
            this.f28273w |= 64;
        }
        notifyPropertyChanged(BR.memoriesViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityMemoriesImageBinding
    public void h(@Nullable f fVar) {
        this.f28262g = fVar;
        synchronized (this) {
            this.f28273w |= 128;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f28273w != 0) {
                return true;
            }
            return this.f28270r.hasPendingBindings() || this.f28261f.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28273w = 256L;
        }
        this.f28270r.invalidateAll();
        this.f28261f.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return m((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return j((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return o((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return i((ObservableField) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return p((DialogMemoryBottomOperationBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f28270r.setLifecycleOwner(lifecycleOwner);
        this.f28261f.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (142 == i11) {
            f((MemoriesViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            h((f) obj);
        }
        return true;
    }

    private ActivityMemoriesImageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ImageView) objArr[6], (CameraLoadingView) objArr[8], (SubsamplingScaleImageView) objArr[11], (SubsamplingScaleImageView) objArr[3], (View) objArr[1], (DialogMemoryBottomOperationBinding) objArr[10]);
        this.f28273w = -1L;
        this.f28256a.setTag(null);
        this.f28257b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28266k = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f28267o = textView;
        textView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[4];
        this.f28268p = frameLayout;
        frameLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[5];
        this.f28269q = relativeLayout;
        relativeLayout.setTag(null);
        DialogMemorySlideOperationBinding dialogMemorySlideOperationBinding = (DialogMemorySlideOperationBinding) objArr[9];
        this.f28270r = dialogMemorySlideOperationBinding;
        setContainedBinding(dialogMemorySlideOperationBinding);
        TextView textView2 = (TextView) objArr[7];
        this.f28271s = textView2;
        textView2.setTag(null);
        this.f28259d.setTag(null);
        this.f28260e.setTag(null);
        setContainedBinding(this.f28261f);
        setRootTag(view);
        this.f28272v = new a(this, 1);
        invalidateAll();
    }
}
