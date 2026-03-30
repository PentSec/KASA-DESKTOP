package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.kasadevices.onboarding.widget.KasaBulletPointOneLineTextView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaKe110InstallNotBlinkingHelpBindingImpl extends FragmentKasaKe110InstallNotBlinkingHelpBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33011x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33012y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33014s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33015v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f33016w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33012y = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.ll_help_container, 4);
        sparseIntArray.put(R.id.tv_tip1, 5);
        sparseIntArray.put(R.id.tv_tip2, 6);
        sparseIntArray.put(R.id.tv_how_to_reset, 7);
        sparseIntArray.put(R.id.tv_tip3, 8);
        sparseIntArray.put(R.id.tv_tip3_content, 9);
        sparseIntArray.put(R.id.iv_reset, 10);
    }

    public FragmentKasaKe110InstallNotBlinkingHelpBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f33011x, f33012y));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f33010q;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f33010q;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f33010q = fVar;
        synchronized (this) {
            this.f33016w |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f33009p = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33016w;
            this.f33016w = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f32999a.setOnClickListener(this.f33014s);
            this.f33000b.setOnClickListener(this.f33015v);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33016w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33016w = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            e((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentKasaKe110InstallNotBlinkingHelpBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[10], (LinearLayout) objArr[4], (TextView) objArr[7], (KasaBulletPointOneLineTextView) objArr[5], (KasaBulletPointOneLineTextView) objArr[6], (KasaBulletPointOneLineTextView) objArr[8], (TextView) objArr[9], (TextView) objArr[3]);
        this.f33016w = -1L;
        this.f32999a.setTag(null);
        this.f33000b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33013r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f33014s = new a(this, 2);
        this.f33015v = new a(this, 1);
        invalidateAll();
    }
}
