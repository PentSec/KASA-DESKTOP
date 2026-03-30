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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.iot.widget.progress.MultistageProgress;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityChildCamAndHubStoreManageBindingImpl extends ActivityChildCamAndHubStoreManageBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M;

    @Nullable
    private static final SparseIntArray P;

    @NonNull
    private final LinearLayout A;

    @NonNull
    private final TextView B;

    @NonNull
    private final TextView H;

    @NonNull
    private final View I;
    private long L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26197x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ImageView f26198y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26199z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(21);
        M = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_camera_sd_card_hint"}, new int[]{13}, new int[]{R.layout.layout_camera_sd_card_hint});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 14);
        sparseIntArray.put(R.id.ll_content, 15);
        sparseIntArray.put(R.id.storage_progress, 16);
        sparseIntArray.put(R.id.ll_child_infomation, 17);
        sparseIntArray.put(R.id.ll_hub_childs_store_manage, 18);
        sparseIntArray.put(R.id.rv_child_camera_List, 19);
        sparseIntArray.put(R.id.layout_bottom, 20);
    }

    public ActivityChildCamAndHubStoreManageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, M, P));
    }

    private boolean f(LayoutCameraSdCardHintBinding layoutCameraSdCardHintBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 256;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 16;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 64;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 8;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 4;
        }
        return true;
    }

    private boolean o(ObservableField<Drawable> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 32;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 2;
        }
        return true;
    }

    private boolean q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 128;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityChildCamAndHubStoreManageBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26196w = onClickListener;
        synchronized (this) {
            this.L |= 512;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityChildCamAndHubStoreManageBinding
    public void e(@Nullable StoreManageViewModel storeManageViewModel) {
        this.f26195v = storeManageViewModel;
        synchronized (this) {
            this.L |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[PHI: r2
  0x004b: PHI (r2v4 long) = (r2v0 long), (r2v6 long) binds: [B:9:0x0028, B:22:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0132  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityChildCamAndHubStoreManageBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return this.f26184d.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        this.f26184d.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((ObservableBoolean) obj, i12);
            case 1:
                return p((ObservableField) obj, i12);
            case 2:
                return m((ObservableField) obj, i12);
            case 3:
                return l((ObservableBoolean) obj, i12);
            case 4:
                return h((ObservableBoolean) obj, i12);
            case 5:
                return o((ObservableField) obj, i12);
            case 6:
                return i((ObservableBoolean) obj, i12);
            case 7:
                return q((ObservableField) obj, i12);
            case 8:
                return f((LayoutCameraSdCardHintBinding) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f26184d.setLifecycleOwner(lifecycleOwner);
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

    private ActivityChildCamAndHubStoreManageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 9, (TextView) objArr[11], (TextView) objArr[10], (RelativeLayout) objArr[20], (LayoutCameraSdCardHintBinding) objArr[13], (CameraLoadingView) objArr[12], (LinearLayout) objArr[17], (LinearLayout) objArr[15], (LinearLayout) objArr[18], (CheckBox) objArr[8], (RecyclerView) objArr[19], (TextView) objArr[7], (MultistageProgress) objArr[16], (Toolbar) objArr[14], (TextView) objArr[3]);
        this.L = -1L;
        this.f26181a.setTag(null);
        this.f26182b.setTag(null);
        setContainedBinding(this.f26184d);
        this.f26185e.setTag(null);
        this.f26189k.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26197x = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f26198y = imageView;
        imageView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        this.f26199z = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[4];
        this.A = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.B = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.H = textView2;
        textView2.setTag(null);
        View view2 = (View) objArr[9];
        this.I = view2;
        view2.setTag(null);
        this.f26191p.setTag(null);
        this.f26194s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
