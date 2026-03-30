package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.LocateSettingViewModel;
import com.tplink.iot.widget.ErrorBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySetLocationBindingImpl extends ActivitySetLocationBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29755q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29756r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f29757o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f29758p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29756r = sparseIntArray;
        sparseIntArray.put(R.id.activity_set_location_toolbar, 2);
        sparseIntArray.put(R.id.location_title, 3);
        sparseIntArray.put(R.id.location_tips, 4);
        sparseIntArray.put(R.id.locate_show_view, 5);
        sparseIntArray.put(R.id.activity_set_location_photo, 6);
        sparseIntArray.put(R.id.error_bar, 7);
    }

    public ActivitySetLocationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f29755q, f29756r));
    }

    @Override // com.tplink.iot.databinding.ActivitySetLocationBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29754k = onClickListener;
        synchronized (this) {
            this.f29758p |= 1;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    public void e(@Nullable LocateSettingViewModel locateSettingViewModel) {
        this.f29753i = locateSettingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29758p;
            this.f29758p = 0L;
        }
        View.OnClickListener onClickListener = this.f29754k;
        if ((j11 & 5) != 0) {
            this.f29752g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29758p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29758p = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((LocateSettingViewModel) obj);
        }
        return true;
    }

    private ActivitySetLocationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[6], (Toolbar) objArr[2], (ErrorBar) objArr[7], (RecyclerView) objArr[5], (TextView) objArr[4], (TextView) objArr[3], (TPRefreshableButton2) objArr[1]);
        this.f29758p = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f29757o = relativeLayout;
        relativeLayout.setTag(null);
        this.f29752g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
