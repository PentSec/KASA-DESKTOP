package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectTypeViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraConnectTypeBindingImpl extends FragmentCameraConnectTypeBinding implements a.InterfaceC0791a {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31631z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f31632q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ImageView f31633r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final ImageView f31634s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31635v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31636w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31637x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f31638y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.layout_bulb_install, 7);
        sparseIntArray.put(R.id.title, 8);
        sparseIntArray.put(R.id.hint, 9);
        sparseIntArray.put(R.id.ll_content, 10);
    }

    public FragmentCameraConnectTypeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f31631z, A));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31638y |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f31630p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f31630p;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f31630p;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void e(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f31629o = cameraOnBoardingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f31638y;
            this.f31638y = 0L;
        }
        CameraConnectTypeViewModel cameraConnectTypeViewModel = this.f31628k;
        long j14 = j11 & 25;
        Drawable drawable4 = null;
        if (j14 != 0) {
            ObservableBoolean observableBoolean = cameraConnectTypeViewModel != null ? cameraConnectTypeViewModel.f58949a : null;
            updateRegistration(0, observableBoolean);
            boolean z11 = observableBoolean != null ? observableBoolean.get() : false;
            if (j14 != 0) {
                if (z11) {
                    j12 = j11 | 64 | 256 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                    j13 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                } else {
                    j12 = j11 | 32 | 128 | 512;
                    j13 = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                }
                j11 = j12 | j13;
            }
            Context context = this.f31626g.getContext();
            drawable2 = z11 ? AppCompatResources.getDrawable(context, R.drawable.bg_item_round_corner_blue_selected) : AppCompatResources.getDrawable(context, R.drawable.bg_item_round_corner_gray);
            Drawable drawable5 = AppCompatResources.getDrawable(this.f31633r.getContext(), z11 ? 2131236054 : 2131236055);
            drawable3 = AppCompatResources.getDrawable(this.f31634s.getContext(), z11 ? 2131236057 : 2131236056);
            drawable = z11 ? AppCompatResources.getDrawable(this.f31627i.getContext(), R.drawable.bg_item_round_corner_gray) : AppCompatResources.getDrawable(this.f31627i.getContext(), R.drawable.bg_item_round_corner_blue_selected);
            drawable4 = drawable5;
        } else {
            drawable = null;
            drawable2 = null;
            drawable3 = null;
        }
        if ((25 & j11) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f31633r, drawable4);
            ImageViewBindingAdapter.setImageDrawable(this.f31634s, drawable3);
            ViewBindingAdapter.setBackground(this.f31626g, drawable2);
            ViewBindingAdapter.setBackground(this.f31627i, drawable);
        }
        if ((j11 & 16) != 0) {
            this.f31623d.setOnClickListener(this.f31635v);
            this.f31626g.setOnClickListener(this.f31636w);
            this.f31627i.setOnClickListener(this.f31637x);
        }
    }

    public void f(@Nullable f fVar) {
        this.f31630p = fVar;
        synchronized (this) {
            this.f31638y |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void h(@Nullable CameraConnectTypeViewModel cameraConnectTypeViewModel) {
        this.f31628k = cameraConnectTypeViewModel;
        synchronized (this) {
            this.f31638y |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31638y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31638y = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            f((f) obj);
        } else if (150 == i11) {
            e((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            h((CameraConnectTypeViewModel) obj);
        }
        return true;
    }

    private FragmentCameraConnectTypeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[9], (RelativeLayout) objArr[7], (LinearLayout) objArr[10], (TPRefreshableButton2) objArr[5], (TextView) objArr[8], (Toolbar) objArr[6], (LinearLayout) objArr[1], (LinearLayout) objArr[3]);
        this.f31638y = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f31632q = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.f31633r = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArr[4];
        this.f31634s = imageView2;
        imageView2.setTag(null);
        this.f31623d.setTag(null);
        this.f31626g.setTag(null);
        this.f31627i.setTag(null);
        setRootTag(view);
        this.f31635v = new a(this, 3);
        this.f31636w = new a(this, 1);
        this.f31637x = new a(this, 2);
        invalidateAll();
    }
}
