package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import vv.b;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutDayNightModeBindingImpl extends LayoutDayNightModeBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37039q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37040r = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37041i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37042k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37043o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f37044p;

    public LayoutDayNightModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f37039q, f37040r));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37044p |= 4;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37044p |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37044p |= 1;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37044p |= 8;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f37037f;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f37037f;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f37037f;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutDayNightModeBinding
    public void d(@Nullable f fVar) {
        this.f37037f = fVar;
        synchronized (this) {
            this.f37044p |= 16;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutDayNightModeBinding
    public void e(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f37036e = videoPlayViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        long j12;
        Drawable drawable;
        int colorFromResource;
        int i11;
        Drawable drawable2;
        int colorFromResource2;
        Drawable drawable3;
        boolean z11;
        boolean z12;
        Context context;
        int i12;
        long j13;
        long j14;
        Context context2;
        int i13;
        long j15;
        long j16;
        Context context3;
        int i14;
        long j17;
        long j18;
        synchronized (this) {
            j11 = this.f37044p;
            this.f37044p = 0L;
        }
        MultiLiveVideoViewModel multiLiveVideoViewModel = this.f37038g;
        if ((207 & j11) != 0) {
            long j19 = j11 & 193;
            if (j19 != 0) {
                ObservableBoolean observableBoolean = multiLiveVideoViewModel != null ? multiLiveVideoViewModel.A : null;
                updateRegistration(0, observableBoolean);
                z12 = observableBoolean != null ? observableBoolean.get() : false;
                if (j19 != 0) {
                    j11 |= z12 ? PlaybackStateCompat.ACTION_PREPARE_FROM_URI : PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                }
            } else {
                z12 = false;
            }
            long j21 = j11 & 194;
            if (j21 != 0) {
                ObservableBoolean observableBoolean2 = multiLiveVideoViewModel != null ? multiLiveVideoViewModel.f59220z : null;
                updateRegistration(1, observableBoolean2);
                boolean z13 = observableBoolean2 != null ? observableBoolean2.get() : false;
                if (j21 != 0) {
                    if (z13) {
                        j17 = j11 | 8192;
                        j18 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
                    } else {
                        j17 = j11 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                        j18 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    }
                    j11 = j17 | j18;
                }
                TextView textView = this.f37034c;
                colorFromResource = z13 ? ViewDataBinding.getColorFromResource(textView, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(textView, R.color.pure_white);
                if (z13) {
                    context3 = this.f37034c.getContext();
                    i14 = 2131235097;
                } else {
                    context3 = this.f37034c.getContext();
                    i14 = 2131235096;
                }
                drawable2 = AppCompatResources.getDrawable(context3, i14);
            } else {
                colorFromResource = 0;
                drawable2 = null;
            }
            long j22 = j11 & 196;
            if (j22 != 0) {
                ObservableBoolean observableBoolean3 = multiLiveVideoViewModel != null ? multiLiveVideoViewModel.f59214x : null;
                updateRegistration(2, observableBoolean3);
                boolean z14 = observableBoolean3 != null ? observableBoolean3.get() : false;
                if (j22 != 0) {
                    if (z14) {
                        j15 = j11 | 512;
                        j16 = PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                    } else {
                        j15 = j11 | 256;
                        j16 = 16384;
                    }
                    j11 = j15 | j16;
                }
                TextView textView2 = this.f37033b;
                colorFromResource2 = z14 ? ViewDataBinding.getColorFromResource(textView2, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(textView2, R.color.pure_white);
                if (z14) {
                    context2 = this.f37033b.getContext();
                    i13 = 2131235093;
                } else {
                    context2 = this.f37033b.getContext();
                    i13 = 2131235092;
                }
                drawable3 = AppCompatResources.getDrawable(context2, i13);
            } else {
                colorFromResource2 = 0;
                drawable3 = null;
            }
            long j23 = j11 & 200;
            if (j23 != 0) {
                ObservableBoolean observableBoolean4 = multiLiveVideoViewModel != null ? multiLiveVideoViewModel.f59217y : null;
                updateRegistration(3, observableBoolean4);
                boolean z15 = observableBoolean4 != null ? observableBoolean4.get() : false;
                if (j23 != 0) {
                    if (z15) {
                        j13 = j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                        j14 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
                    } else {
                        j13 = j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                        j14 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                    }
                    j11 = j13 | j14;
                }
                TextView textView3 = this.f37035d;
                int colorFromResource3 = z15 ? ViewDataBinding.getColorFromResource(textView3, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(textView3, R.color.pure_white);
                if (z15) {
                    context = this.f37035d.getContext();
                    i12 = 2131235099;
                } else {
                    context = this.f37035d.getContext();
                    i12 = 2131235098;
                }
                drawable = AppCompatResources.getDrawable(context, i12);
                i11 = colorFromResource3;
                z11 = z12;
            } else {
                z11 = z12;
                drawable = null;
                i11 = 0;
            }
            j12 = 193;
        } else {
            j12 = 193;
            drawable = null;
            colorFromResource = 0;
            i11 = 0;
            drawable2 = null;
            colorFromResource2 = 0;
            drawable3 = null;
            z11 = false;
        }
        if ((j12 & j11) != 0) {
            b.b(this.f37032a, z11, null);
        }
        if ((196 & j11) != 0) {
            TextViewBindingAdapter.setDrawableStart(this.f37033b, drawable3);
            this.f37033b.setTextColor(colorFromResource2);
        }
        if ((128 & j11) != 0) {
            this.f37033b.setOnClickListener(this.f37042k);
            this.f37034c.setOnClickListener(this.f37043o);
            this.f37035d.setOnClickListener(this.f37041i);
        }
        if ((194 & j11) != 0) {
            TextViewBindingAdapter.setDrawableStart(this.f37034c, drawable2);
            this.f37034c.setTextColor(colorFromResource);
        }
        if ((j11 & 200) != 0) {
            TextViewBindingAdapter.setDrawableStart(this.f37035d, drawable);
            this.f37035d.setTextColor(i11);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutDayNightModeBinding
    public void f(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel) {
        this.f37038g = multiLiveVideoViewModel;
        synchronized (this) {
            this.f37044p |= 64;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37044p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37044p = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return l((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else if (216 == i11) {
            e((VideoPlayViewModel) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            f((MultiLiveVideoViewModel) obj);
        }
        return true;
    }

    private LayoutDayNightModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (LinearLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f37044p = -1L;
        this.f37032a.setTag(null);
        this.f37033b.setTag(null);
        this.f37034c.setTag(null);
        this.f37035d.setTag(null);
        setRootTag(view);
        this.f37041i = new a(this, 3);
        this.f37042k = new a(this, 1);
        this.f37043o = new a(this, 2);
        invalidateAll();
    }
}
