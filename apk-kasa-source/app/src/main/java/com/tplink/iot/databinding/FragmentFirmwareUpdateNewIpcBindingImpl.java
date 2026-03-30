package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.FirmwareUpdateViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentFirmwareUpdateNewIpcBindingImpl extends FragmentFirmwareUpdateNewIpcBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32873s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final TextView f32874v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f32875w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f32876x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final View f32877y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32878z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.fw_update_title, 12);
        sparseIntArray.put(R.id.tv_subg_update_hub, 13);
        sparseIntArray.put(R.id.fw_update_tips, 14);
        sparseIntArray.put(R.id.auto_reboot_title, 15);
        sparseIntArray.put(R.id.icon_arrow, 16);
    }

    public FragmentFirmwareUpdateNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, B, H));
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

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 128;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 32;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 64;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentFirmwareUpdateNewIpcBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32872r = onClickListener;
        synchronized (this) {
            this.A |= 256;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentFirmwareUpdateNewIpcBinding
    public void e(@Nullable FirmwareUpdateViewModel firmwareUpdateViewModel) {
        this.f32871q = firmwareUpdateViewModel;
        synchronized (this) {
            this.A |= 512;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d7 A[PHI: r2
  0x00d7: PHI (r2v4 long) = (r2v3 long), (r2v6 long) binds: [B:56:0x00b4, B:69:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentFirmwareUpdateNewIpcBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return f((ObservableField) obj, i12);
            case 1:
                return p((ObservableField) obj, i12);
            case 2:
                return l((ObservableBoolean) obj, i12);
            case 3:
                return j((ObservableBoolean) obj, i12);
            case 4:
                return i((ObservableBoolean) obj, i12);
            case 5:
                return m((ObservableField) obj, i12);
            case 6:
                return o((ObservableField) obj, i12);
            case 7:
                return h((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((FirmwareUpdateViewModel) obj);
        }
        return true;
    }

    private FragmentFirmwareUpdateNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (TextView) objArr[15], (TextView) objArr[8], (Button) objArr[10], (TextView) objArr[2], (TextView) objArr[14], (TextView) objArr[12], (ImageView) objArr[16], (ImageView) objArr[1], (RelativeLayout) objArr[7], (CameraLoadingView) objArr[11], (TextView) objArr[13]);
        this.A = -1L;
        this.f32861b.setTag(null);
        this.f32862c.setTag(null);
        this.f32863d.setTag(null);
        this.f32867i.setTag(null);
        this.f32868k.setTag(null);
        this.f32869o.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32873s = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f32874v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.f32875w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[5];
        this.f32876x = textView3;
        textView3.setTag(null);
        View view2 = (View) objArr[6];
        this.f32877y = view2;
        view2.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[9];
        this.f32878z = frameLayout2;
        frameLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
