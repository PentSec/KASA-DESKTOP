package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.CustomAlertViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.RippleLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCustomAlertBindingImpl extends ActivityCustomAlertBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;
    private InverseBindingListener A;
    private long B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final TextView f26249s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final TextView f26250v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f26251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f26252x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final TextView f26253y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f26254z;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(ActivityCustomAlertBindingImpl.this.f26239d);
            CustomAlertViewModel customAlertViewModel = ActivityCustomAlertBindingImpl.this.f26246p;
            if (customAlertViewModel != null) {
                ObservableField<String> observableField = customAlertViewModel.f59868b;
                if (observableField != null) {
                    observableField.set(strE);
                }
            }
        }
    }

    public static class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f26256a;

        public b a(View.OnClickListener onClickListener) {
            this.f26256a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f26256a.onClick(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 13);
        sparseIntArray.put(R.id.editor_title, 14);
        sparseIntArray.put(R.id.record_layout, 15);
    }

    public ActivityCustomAlertBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, H, I));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 32;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 128;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 64;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 4;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCustomAlertBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26247q = onClickListener;
        synchronized (this) {
            this.B |= 256;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityCustomAlertBinding
    public void e(@Nullable CustomAlertViewModel customAlertViewModel) {
        this.f26246p = customAlertViewModel;
        synchronized (this) {
            this.B |= 512;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityCustomAlertBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((ObservableBoolean) obj, i12);
            case 1:
                return o((ObservableField) obj, i12);
            case 2:
                return m((ObservableField) obj, i12);
            case 3:
                return p((ObservableField) obj, i12);
            case 4:
                return l((ObservableBoolean) obj, i12);
            case 5:
                return f((ObservableField) obj, i12);
            case 6:
                return i((ObservableBoolean) obj, i12);
            case 7:
                return h((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((CustomAlertViewModel) obj);
        }
        return true;
    }

    private ActivityCustomAlertBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[14], (DrawableEditText) objArr[3], (ConstraintLayout) objArr[15], (ImageView) objArr[11], (ImageView) objArr[8], (RippleLayout) objArr[4], (ImageView) objArr[6], (Toolbar) objArr[13]);
        this.A = new a();
        this.B = -1L;
        this.f26236a.setTag(null);
        this.f26237b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26248r = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[10];
        this.f26249s = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[12];
        this.f26250v = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[5];
        this.f26251w = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[7];
        this.f26252x = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[9];
        this.f26253y = textView5;
        textView5.setTag(null);
        this.f26239d.setTag(null);
        this.f26241f.setTag(null);
        this.f26242g.setTag(null);
        this.f26243i.setTag(null);
        this.f26244k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
