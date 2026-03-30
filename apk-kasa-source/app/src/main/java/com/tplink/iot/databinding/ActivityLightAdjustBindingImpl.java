package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.LightFrequencyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLightAdjustBindingImpl extends ActivityLightAdjustBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28017v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28018w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final FrameLayout f28019k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final View f28020o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final View f28021p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final View f28022q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final TextView f28023r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f28024s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28018w = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 9);
        sparseIntArray.put(R.id.radio_group, 10);
    }

    public ActivityLightAdjustBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f28017v, f28018w));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28024s |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28024s |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28024s |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28024s |= 8;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityLightAdjustBinding
    public void d(@Nullable LightFrequencyViewModel lightFrequencyViewModel) {
        this.f28015g = lightFrequencyViewModel;
        synchronized (this) {
            this.f28024s |= 32;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityLightAdjustBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28024s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28024s = 64L;
        }
        requestRebind();
    }

    public void j(@Nullable View.OnClickListener onClickListener) {
        this.f28016i = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            j((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            d((LightFrequencyViewModel) obj);
        }
        return true;
    }

    private ActivityLightAdjustBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (RadioButton) objArr[1], (RadioButton) objArr[3], (RadioButton) objArr[5], (CameraLoadingView) objArr[8], (RadioGroup) objArr[10], (Toolbar) objArr[9]);
        this.f28024s = -1L;
        this.f28009a.setTag(null);
        this.f28010b.setTag(null);
        this.f28011c.setTag(null);
        this.f28012d.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f28019k = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArr[2];
        this.f28020o = view2;
        view2.setTag(null);
        View view3 = (View) objArr[4];
        this.f28021p = view3;
        view3.setTag(null);
        View view4 = (View) objArr[6];
        this.f28022q = view4;
        view4.setTag(null);
        TextView textView = (TextView) objArr[7];
        this.f28023r = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
