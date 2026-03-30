package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.iot.widget.camerasetting.SimpleProcessBarNewIpc;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtapocameranetwork.model.SdCardStatus;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityStoreManageBindingImpl extends ActivityStoreManageBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f29859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ImageView f29860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final View f29861r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29862s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29863v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f29864w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f29865x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final View f29866y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f29867z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(16);
        A = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_camera_sd_card_hint"}, new int[]{14}, new int[]{R.layout.layout_camera_sd_card_hint});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 15);
    }

    public ActivityStoreManageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, A, B));
    }

    private boolean f(LayoutCameraSdCardHintBinding layoutCameraSdCardHintBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 32;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 128;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 2;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 16;
        }
        return true;
    }

    private boolean m(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 512;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 8;
        }
        return true;
    }

    private boolean p(ObservableField<SdCardStatus> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 1;
        }
        return true;
    }

    private boolean q(ObservableField<Drawable> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 64;
        }
        return true;
    }

    private boolean s(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 4;
        }
        return true;
    }

    private boolean t(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29867z |= 256;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityStoreManageBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29858o = onClickListener;
        synchronized (this) {
            this.f29867z |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityStoreManageBinding
    public void e(@Nullable StoreManageViewModel storeManageViewModel) {
        this.f29857k = storeManageViewModel;
        synchronized (this) {
            this.f29867z |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068 A[PHI: r2
  0x0068: PHI (r2v3 long) = (r2v0 long), (r2v13 long) binds: [B:18:0x0044, B:31:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityStoreManageBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29867z != 0) {
                return true;
            }
            return this.f29850b.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29867z = 8192L;
        }
        this.f29850b.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return p((ObservableField) obj, i12);
            case 1:
                return j((ObservableBoolean) obj, i12);
            case 2:
                return s((ObservableField) obj, i12);
            case 3:
                return o((ObservableField) obj, i12);
            case 4:
                return l((ObservableBoolean) obj, i12);
            case 5:
                return h((ObservableBoolean) obj, i12);
            case 6:
                return q((ObservableField) obj, i12);
            case 7:
                return i((ObservableBoolean) obj, i12);
            case 8:
                return t((ObservableField) obj, i12);
            case 9:
                return m((ObservableInt) obj, i12);
            case 10:
                return f((LayoutCameraSdCardHintBinding) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f29850b.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((StoreManageViewModel) obj);
        }
        return true;
    }

    private ActivityStoreManageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 11, (TextView) objArr[12], (LayoutCameraSdCardHintBinding) objArr[14], (CameraLoadingView) objArr[13], (CheckBox) objArr[10], (SimpleProcessBarNewIpc) objArr[7], (TextView) objArr[9], (Toolbar) objArr[15], (TextView) objArr[3]);
        this.f29867z = -1L;
        this.f29849a.setTag(null);
        setContainedBinding(this.f29850b);
        this.f29851c.setTag(null);
        this.f29852d.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f29859p = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f29860q = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[11];
        this.f29861r = view2;
        view2.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        this.f29862s = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[4];
        this.f29863v = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.f29864w = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.f29865x = textView2;
        textView2.setTag(null);
        View view3 = (View) objArr[8];
        this.f29866y = view3;
        view3.setTag(null);
        this.f29853e.setTag(null);
        this.f29854f.setTag(null);
        this.f29856i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
