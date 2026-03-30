package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.FirmwareCheckViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentFirmwareCheckBindingImpl extends FragmentFirmwareCheckBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32852w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32853x;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final TextView f32855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final TextView f32856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final View f32857r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32858s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f32859v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32853x = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 8);
        sparseIntArray.put(R.id.iv_check_update, 9);
        sparseIntArray.put(R.id.auto_reboot_title, 10);
        sparseIntArray.put(R.id.icon_arrow, 11);
    }

    public FragmentFirmwareCheckBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f32852w, f32853x));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32859v |= 2;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32859v |= 1;
        }
        return true;
    }

    private boolean i(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32859v |= 4;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32859v |= 8;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32859v |= 16;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32859v |= 32;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentFirmwareCheckBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32850i = onClickListener;
        synchronized (this) {
            this.f32859v |= 64;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentFirmwareCheckBinding
    public void e(@Nullable FirmwareCheckViewModel firmwareCheckViewModel) {
        this.f32851k = firmwareCheckViewModel;
        synchronized (this) {
            this.f32859v |= 128;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentFirmwareCheckBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32859v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32859v = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return f((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableInt) obj, i12);
        }
        if (i11 == 3) {
            return j((ObservableField) obj, i12);
        }
        if (i11 == 4) {
            return l((ObservableField) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return m((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((FirmwareCheckViewModel) obj);
        }
        return true;
    }

    private FragmentFirmwareCheckBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (TextView) objArr[10], (TextView) objArr[5], (Button) objArr[7], (ImageView) objArr[11], (RelativeLayout) objArr[4], (ImageView) objArr[9], (Toolbar) objArr[8]);
        this.f32859v = -1L;
        this.f32844b.setTag(null);
        this.f32845c.setTag(null);
        this.f32847e.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32854o = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f32855p = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[2];
        this.f32856q = textView2;
        textView2.setTag(null);
        View view2 = (View) objArr[3];
        this.f32857r = view2;
        view2.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[6];
        this.f32858s = frameLayout2;
        frameLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
