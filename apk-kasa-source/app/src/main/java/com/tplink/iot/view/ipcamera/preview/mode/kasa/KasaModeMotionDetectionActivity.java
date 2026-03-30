package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivity;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.iot.databinding.ActivityKasaModeMotionDetectionBinding;
import com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeMotionDetectionActivity;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeMotionDetectionViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaModeMotionDetectionActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 02\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u000e\u001a\u00020\u0002H\u0014J\b\u0010\u000f\u001a\u00020\u0002H\u0014J\u0018\u0010\u0013\u001a\u00020\u00022\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,¨\u00061"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeMotionDetectionActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initData", "initView", "Hh", "wh", "", "position", "allSteps", "Jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "onResume", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "r", "Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeMotionDetectionViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeMotionDetectionViewModel;", "viewModel", "", "b", "Ljava/lang/String;", "deviceIdMD5", "c", "deviceId", "Lcom/tplinkra/iot/devices/DeviceContext;", "d", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "setDeviceContext", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "deviceContext", "", "e", "Z", "inHomeModel", "Lcom/tplink/iot/databinding/ActivityKasaModeMotionDetectionBinding;", "f", "Lcom/tplink/iot/databinding/ActivityKasaModeMotionDetectionBinding;", "binding", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaModeMotionDetectionActivity extends BaseActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private KasaModeMotionDetectionViewModel viewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean inHomeModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActivityKasaModeMotionDetectionBinding binding;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f53023g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeMotionDetectionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaModeMotionDetectionActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeMotionDetectionActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "deviceId", "", "isHomeMode", "Lpf0/j;", "a", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, String deviceId, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(deviceId, "deviceId");
            Intent intent = new Intent(context, (Class<?>) KasaModeMotionDetectionActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("KasaModeMotionDetectionActivity.DEVICE_ID", deviceId);
            intent.putExtra("detection_home_mode", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaModeMotionDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeMotionDetectionActivity$b", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SmoothSeekbar.b {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(int i11, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.K(i11);
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            KasaModeMotionDetectionActivity.this.Jh(i11, 10);
            ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = KasaModeMotionDetectionActivity.this.binding;
            if (activityKasaModeMotionDetectionBinding == null) {
                kotlin.jvm.internal.j.y("binding");
                activityKasaModeMotionDetectionBinding = null;
            }
            activityKasaModeMotionDetectionBinding.H.setText(String.valueOf(i11));
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(final int i11) {
            KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = KasaModeMotionDetectionActivity.this.viewModel;
            if (kasaModeMotionDetectionViewModel == null) {
                kotlin.jvm.internal.j.y("viewModel");
                kasaModeMotionDetectionViewModel = null;
            }
            kasaModeMotionDetectionViewModel.f59580d.postValue(Integer.valueOf(i11));
            DeviceContext deviceContext = KasaModeMotionDetectionActivity.this.getDeviceContext();
            z70.o.G(ac0.a.h(deviceContext != null ? deviceContext.getDeviceId() : null), KasaModeMotionDetectionActivity.this.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.e0
                @Override // h80.b
                public final void a(Object obj) {
                    KasaModeMotionDetectionActivity.b.d(i11, (com.tplink.libtpmediaother.database.model.d) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(final KasaModeMotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this$0.viewModel;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        kasaModeMotionDetectionViewModel.o(((CheckBox) this$0._$_findCachedViewById(oo.a.video_motion_switch)).isChecked());
        DeviceContext deviceContext = this$0.deviceContext;
        z70.o.G(ac0.a.h(deviceContext != null ? deviceContext.getDeviceId() : null), this$0.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.u
            @Override // h80.b
            public final void a(Object obj) {
                KasaModeMotionDetectionActivity.Bh(this.f53122a, (com.tplink.libtpmediaother.database.model.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(KasaModeMotionDetectionActivity this$0, com.tplink.libtpmediaother.database.model.d dVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        dVar.J(((CheckBox) this$0._$_findCachedViewById(oo.a.video_motion_switch)).isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaModeMotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KCActivityZoneSettingActivity.Jh(this$0, this$0.deviceContext, -1, Boolean.valueOf(this$0.inHomeModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(KasaModeMotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KCActivityZoneSettingActivity.Jh(this$0, this$0.deviceContext, -1, Boolean.valueOf(this$0.inHomeModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(KasaModeMotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this$0.viewModel;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        kasaModeMotionDetectionViewModel.p(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(KasaModeMotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this$0.viewModel;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        kasaModeMotionDetectionViewModel.p(30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(KasaModeMotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this$0.viewModel;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        kasaModeMotionDetectionViewModel.p(60);
    }

    private final void Hh() {
        li.c cVarA = x7.i.u().p().a();
        String str = this.deviceId;
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceId");
            str = null;
        }
        li.a aVarJ = cVarA.j(str);
        Bitmap bitmapB = aVarJ != null ? aVarJ.b() : null;
        if (bitmapB == null) {
            if (this.deviceContext != null) {
                x7.i.u().p().a().q(this.deviceContext, td0.c.o(zd0.a.r()), new c());
            }
        } else {
            ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding2 = this.binding;
            if (activityKasaModeMotionDetectionBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
            } else {
                activityKasaModeMotionDetectionBinding = activityKasaModeMotionDetectionBinding2;
            }
            activityKasaModeMotionDetectionBinding.f27452b.setImageBitmap(bitmapB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(KasaModeMotionDetectionActivity this$0, com.tplink.libtpmediaother.database.model.d dVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this$0.viewModel;
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel2 = null;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        kasaModeMotionDetectionViewModel.f59577a.postValue(Boolean.valueOf(dVar.k()));
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel3 = this$0.viewModel;
        if (kasaModeMotionDetectionViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            kasaModeMotionDetectionViewModel2 = kasaModeMotionDetectionViewModel3;
        }
        kasaModeMotionDetectionViewModel2.f59580d.postValue(Integer.valueOf(dVar.l()));
        this$0.r(z70.q.c(dVar.g()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jh(int i11, int i12) {
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = this.binding;
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding2 = null;
        if (activityKasaModeMotionDetectionBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = activityKasaModeMotionDetectionBinding.H.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        layoutParams2.setMarginStart(com.tplink.iot.Utils.j.a(this, 20.0f) + (((displayMetrics.widthPixels - com.tplink.iot.Utils.j.a(this, 48.0f)) * (i11 - 1)) / (i12 - 1)));
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding3 = this.binding;
        if (activityKasaModeMotionDetectionBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityKasaModeMotionDetectionBinding2 = activityKasaModeMotionDetectionBinding3;
        }
        activityKasaModeMotionDetectionBinding2.H.setLayoutParams(layoutParams2);
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KasaModeMotionDetectionActivity.DEVICE_ID");
        this.deviceId = stringExtra2 != null ? stringExtra2 : "";
        this.inHomeModel = getIntent().getBooleanExtra("detection_home_mode", false);
        String str = this.deviceId;
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceId");
            str = null;
        }
        DeviceContext deviceContextD = t7.a.d(str);
        this.deviceContext = deviceContextD;
        if (deviceContextD == null) {
            this.deviceContext = new DeviceContextImpl();
        }
        this.viewModel = (KasaModeMotionDetectionViewModel) ViewModelProviders.of(this).get(KasaModeMotionDetectionViewModel.class);
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding2 = this.binding;
        if (activityKasaModeMotionDetectionBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding2 = null;
        }
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this.viewModel;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        activityKasaModeMotionDetectionBinding2.e(kasaModeMotionDetectionViewModel);
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding3 = this.binding;
        if (activityKasaModeMotionDetectionBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding3 = null;
        }
        activityKasaModeMotionDetectionBinding3.d(new SeekBarBindingAdapter.OnStopTrackingTouch() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.b0
            @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
            public final void onStopTrackingTouch(SeekBar seekBar) {
                KasaModeMotionDetectionActivity.vh(this.f53063a, seekBar);
            }
        });
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding4 = this.binding;
        if (activityKasaModeMotionDetectionBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding4 = null;
        }
        activityKasaModeMotionDetectionBinding4.f27462q.setAllGears(10);
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding5 = this.binding;
        if (activityKasaModeMotionDetectionBinding5 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityKasaModeMotionDetectionBinding = activityKasaModeMotionDetectionBinding5;
        }
        activityKasaModeMotionDetectionBinding.f27462q.setVisibleProgressListener(new b());
    }

    private final void initView() {
        int i11 = oo.a.mtb;
        setSupportActionBar((Toolbar) _$_findCachedViewById(i11));
        ((Toolbar) _$_findCachedViewById(i11)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeMotionDetectionActivity.zh(this.f53118a, view);
            }
        });
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = this.binding;
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding2 = null;
        if (activityKasaModeMotionDetectionBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding = null;
        }
        activityKasaModeMotionDetectionBinding.L.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeMotionDetectionActivity.Ah(this.f53124a, view);
            }
        });
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding3 = this.binding;
        if (activityKasaModeMotionDetectionBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding3 = null;
        }
        activityKasaModeMotionDetectionBinding3.f27455e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeMotionDetectionActivity.Ch(this.f53126a, view);
            }
        });
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding4 = this.binding;
        if (activityKasaModeMotionDetectionBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding4 = null;
        }
        activityKasaModeMotionDetectionBinding4.f27469z.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeMotionDetectionActivity.Dh(this.f53128a, view);
            }
        });
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding5 = this.binding;
        if (activityKasaModeMotionDetectionBinding5 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding5 = null;
        }
        activityKasaModeMotionDetectionBinding5.f27465v.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeMotionDetectionActivity.Eh(this.f53130a, view);
            }
        });
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding6 = this.binding;
        if (activityKasaModeMotionDetectionBinding6 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding6 = null;
        }
        activityKasaModeMotionDetectionBinding6.f27466w.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeMotionDetectionActivity.Fh(this.f53132a, view);
            }
        });
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding7 = this.binding;
        if (activityKasaModeMotionDetectionBinding7 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityKasaModeMotionDetectionBinding2 = activityKasaModeMotionDetectionBinding7;
        }
        activityKasaModeMotionDetectionBinding2.f27464s.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeMotionDetectionActivity.Gh(this.f53060a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(KasaModeMotionDetectionActivity this$0, SeekBar seekBar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this$0.viewModel;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        kasaModeMotionDetectionViewModel.p(seekBar.getProgress());
    }

    private final void wh() {
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this.viewModel;
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel2 = null;
        if (kasaModeMotionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeMotionDetectionViewModel = null;
        }
        MutableLiveData<Integer> mutableLiveData = kasaModeMotionDetectionViewModel.f59580d;
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeMotionDetectionActivity$initObserver$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null) {
                    ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = this.this$0.binding;
                    ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding2 = null;
                    if (activityKasaModeMotionDetectionBinding == null) {
                        kotlin.jvm.internal.j.y("binding");
                        activityKasaModeMotionDetectionBinding = null;
                    }
                    activityKasaModeMotionDetectionBinding.f27462q.setVisibleProgress(num.intValue());
                    this.this$0.Jh(num.intValue(), 10);
                    ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding3 = this.this$0.binding;
                    if (activityKasaModeMotionDetectionBinding3 == null) {
                        kotlin.jvm.internal.j.y("binding");
                    } else {
                        activityKasaModeMotionDetectionBinding2 = activityKasaModeMotionDetectionBinding3;
                    }
                    activityKasaModeMotionDetectionBinding2.H.setText(String.valueOf(num));
                }
            }
        };
        mutableLiveData.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaModeMotionDetectionActivity.xh(lVar, obj);
            }
        });
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel3 = this.viewModel;
        if (kasaModeMotionDetectionViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            kasaModeMotionDetectionViewModel2 = kasaModeMotionDetectionViewModel3;
        }
        kasaModeMotionDetectionViewModel2.f59577a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaModeMotionDetectionActivity.yh(this.f53068a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(KasaModeMotionDetectionActivity this$0, Boolean motionDetectionEnable) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CheckBox checkBox = (CheckBox) this$0._$_findCachedViewById(oo.a.video_motion_switch);
        kotlin.jvm.internal.j.g(motionDetectionEnable, "motionDetectionEnable");
        checkBox.setChecked(motionDetectionEnable.booleanValue());
        ((ConstraintLayout) this$0._$_findCachedViewById(oo.a.layout_motion_content)).setVisibility(motionDetectionEnable.booleanValue() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(KasaModeMotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53023g;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    protected final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_kasa_mode_motion_detection);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…sa_mode_motion_detection)");
        this.binding = (ActivityKasaModeMotionDetectionBinding) contentView;
        initData();
        initView();
        Hh();
        wh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            z70.o.r(ac0.a.h(deviceContext.getDeviceId()), this.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.t
                @Override // h80.b
                public final void a(Object obj) {
                    KasaModeMotionDetectionActivity.Ih(this.f53120a, (com.tplink.libtpmediaother.database.model.d) obj);
                }
            });
        }
    }

    public final void r(List<? extends DetectArea> list) {
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = this.binding;
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding2 = null;
        if (activityKasaModeMotionDetectionBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityKasaModeMotionDetectionBinding = null;
        }
        activityKasaModeMotionDetectionBinding.f27454d.setVisibility(0);
        ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding3 = this.binding;
        if (activityKasaModeMotionDetectionBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityKasaModeMotionDetectionBinding2 = activityKasaModeMotionDetectionBinding3;
        }
        ViewPortLayout viewPortLayout = activityKasaModeMotionDetectionBinding2.f27454d;
        if (viewPortLayout == null || list == null) {
            return;
        }
        RectF contentRect = viewPortLayout.getContentRect();
        viewPortLayout.Q();
        Iterator<? extends DetectArea> it = list.iterator();
        while (it.hasNext()) {
            List<hf.a> listB = xe.c.b(contentRect, it.next());
            kotlin.jvm.internal.j.g(listB, "convert(contentRect, area)");
            viewPortLayout.b(listB);
        }
        viewPortLayout.V();
    }

    /* JADX INFO: compiled from: KasaModeMotionDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeMotionDetectionActivity$c", "Lli/d;", "", "url", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements li.d {
        c() {
        }

        @Override // li.d
        public void a(String str) {
            li.c cVarA = x7.i.u().p().a();
            String str2 = KasaModeMotionDetectionActivity.this.deviceId;
            ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding = null;
            if (str2 == null) {
                kotlin.jvm.internal.j.y("deviceId");
                str2 = null;
            }
            li.a aVarJ = cVarA.j(str2);
            Bitmap bitmapB = aVarJ != null ? aVarJ.b() : null;
            if (bitmapB != null) {
                ActivityKasaModeMotionDetectionBinding activityKasaModeMotionDetectionBinding2 = KasaModeMotionDetectionActivity.this.binding;
                if (activityKasaModeMotionDetectionBinding2 == null) {
                    kotlin.jvm.internal.j.y("binding");
                } else {
                    activityKasaModeMotionDetectionBinding = activityKasaModeMotionDetectionBinding2;
                }
                activityKasaModeMotionDetectionBinding.f27452b.setImageBitmap(bitmapB);
            }
        }

        @Override // li.d
        public void b() {
        }
    }
}
