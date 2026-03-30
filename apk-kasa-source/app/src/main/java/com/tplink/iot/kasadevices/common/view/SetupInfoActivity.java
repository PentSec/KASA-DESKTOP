package com.tplink.iot.kasadevices.common.view;

import an.h;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityIotDeviceSetupCodeBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ThirdPartSetupInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: SetupInfoActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0016B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0014J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/SetupInfoActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;", "Lan/h$c;", "Lpf0/j;", "initData", "initView", "oh", "lh", "mh", "nh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onDestroy", "onPrimaryClipChanged", "we", "Lcom/tplink/iot/databinding/ActivityIotDeviceSetupCodeBinding;", "a", "Lcom/tplink/iot/databinding/ActivityIotDeviceSetupCodeBinding;", "mBinding", "", "b", "Z", "isHomeKit", "", "c", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "d", "Lpf0/f;", "kh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "mViewModel", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "e", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "mKasaUserFormFactors", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SetupInfoActivity extends BaseActivity implements View.OnClickListener, ClipboardManager.OnPrimaryClipChangedListener, h.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityIotDeviceSetupCodeBinding mBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private KasaUserFormFactors mKasaUserFormFactors;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f42374f = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isHomeKit = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<IoTDeviceInfoCommonViewModel>() { // from class: com.tplink.iot.kasadevices.common.view.SetupInfoActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final IoTDeviceInfoCommonViewModel invoke() {
            SetupInfoActivity setupInfoActivity = this.this$0;
            return (IoTDeviceInfoCommonViewModel) ((AndroidViewModel) new ViewModelProvider(setupInfoActivity, new TPBaseDeviceViewModelFactory(setupInfoActivity, setupInfoActivity.mDeviceIdMD5)).get(IoTDeviceInfoCommonViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.common.view.SetupInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SetupInfoActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/SetupInfoActivity$a;", "", "Landroid/app/Activity;", "activity", "", "deviceIdMd5", "", "isHomekit", "Lpf0/j;", "a", "IS_HOMEKIT_SETUP_INFO", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String deviceIdMd5, boolean z11) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            Intent intent = new Intent(activity, (Class<?>) SetupInfoActivity.class);
            intent.putExtra("device_id_md5", deviceIdMd5);
            intent.putExtra("is_homekit_setup_info", z11);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        this.isHomeKit = getIntent().getBooleanExtra("is_homekit_setup_info", true);
    }

    private final void initView() {
        setToolbarTitle(this.isHomeKit ? R.string.homekit_setup_code : R.string.matter_setup_code);
        Toolbar toolBar = getToolBar();
        if (toolBar != null) {
            toolBar.setBackgroundColor(0);
        }
        Object systemService = getSystemService("clipboard");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).addPrimaryClipChangedListener(this);
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = this.mBinding;
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding2 = null;
        if (activityIotDeviceSetupCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityIotDeviceSetupCodeBinding = null;
        }
        ConstraintLayout constraintLayout = activityIotDeviceSetupCodeBinding.f27196a;
        kotlin.jvm.internal.j.g(constraintLayout, "mBinding.clHomekit");
        constraintLayout.setVisibility(this.isHomeKit ? 0 : 8);
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding3 = this.mBinding;
        if (activityIotDeviceSetupCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityIotDeviceSetupCodeBinding3 = null;
        }
        ImageView imageView = activityIotDeviceSetupCodeBinding3.f27205o;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivMatter");
        imageView.setVisibility(this.isHomeKit ^ true ? 0 : 8);
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding4 = this.mBinding;
        if (activityIotDeviceSetupCodeBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityIotDeviceSetupCodeBinding2 = activityIotDeviceSetupCodeBinding4;
        }
        TextViewPlus textViewPlus = activityIotDeviceSetupCodeBinding2.f27208r;
        kotlin.jvm.internal.j.g(textViewPlus, "mBinding.tvCode");
        textViewPlus.setVisibility(this.isHomeKit ^ true ? 0 : 8);
        mh();
    }

    private final IoTDeviceInfoCommonViewModel kh() {
        return (IoTDeviceInfoCommonViewModel) this.mViewModel.getValue();
    }

    private final void lh() {
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = this.mBinding;
        if (activityIotDeviceSetupCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityIotDeviceSetupCodeBinding = null;
        }
        ConstraintLayout constraintLayout = activityIotDeviceSetupCodeBinding.M;
        com.tplink.libbaseui.base.utils.f0.w(this);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(constraintLayout.getWidth(), constraintLayout.getHeight(), Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.j.g(bitmapCreateBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        constraintLayout.draw(canvas);
        vb.t.f91352a.f(this, bitmapCreateBitmap);
        com.tplink.libbaseui.base.utils.f0.P(this, null);
    }

    private final void mh() {
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = this.mBinding;
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding2 = null;
        if (activityIotDeviceSetupCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityIotDeviceSetupCodeBinding = null;
        }
        LinearLayout linearLayout = activityIotDeviceSetupCodeBinding.f27206p;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llLoading");
        linearLayout.setVisibility(0);
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding3 = this.mBinding;
        if (activityIotDeviceSetupCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityIotDeviceSetupCodeBinding3 = null;
        }
        activityIotDeviceSetupCodeBinding3.f27204k.startAnimation(AnimationUtils.loadAnimation(this, R.anim.anim_rotate));
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding4 = this.mBinding;
        if (activityIotDeviceSetupCodeBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityIotDeviceSetupCodeBinding2 = activityIotDeviceSetupCodeBinding4;
        }
        activityIotDeviceSetupCodeBinding2.I.setText(R.string.firmware_update_loading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nh() {
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = this.mBinding;
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding2 = null;
        if (activityIotDeviceSetupCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityIotDeviceSetupCodeBinding = null;
        }
        activityIotDeviceSetupCodeBinding.f27204k.clearAnimation();
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding3 = this.mBinding;
        if (activityIotDeviceSetupCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityIotDeviceSetupCodeBinding2 = activityIotDeviceSetupCodeBinding3;
        }
        activityIotDeviceSetupCodeBinding2.I.setText(R.string.live_display_error_hint);
    }

    private final void oh() {
        LiveData<BaseALIoTDevice> liveDataT = kh().t();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.SetupInfoActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                if (baseALIoTDevice != null) {
                    SetupInfoActivity setupInfoActivity = this.this$0;
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = setupInfoActivity.mBinding;
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding2 = null;
                    if (activityIotDeviceSetupCodeBinding == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityIotDeviceSetupCodeBinding = null;
                    }
                    activityIotDeviceSetupCodeBinding.f27197b.setImageResource(com.tplink.iot.Utils.iot.q.k(EnumCountry.fromString(baseALIoTDevice.getSpecs()), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getDeviceType(), setupInfoActivity.mKasaUserFormFactors));
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding3 = setupInfoActivity.mBinding;
                    if (activityIotDeviceSetupCodeBinding3 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityIotDeviceSetupCodeBinding3 = null;
                    }
                    activityIotDeviceSetupCodeBinding3.f27200e.setText("Kasa " + baseALIoTDevice.getDeviceModel());
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding4 = setupInfoActivity.mBinding;
                    if (activityIotDeviceSetupCodeBinding4 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityIotDeviceSetupCodeBinding4 = null;
                    }
                    activityIotDeviceSetupCodeBinding4.f27198c.setText(com.tplink.iot.Utils.iot.q.h(setupInfoActivity, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding5 = setupInfoActivity.mBinding;
                    if (activityIotDeviceSetupCodeBinding5 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityIotDeviceSetupCodeBinding2 = activityIotDeviceSetupCodeBinding5;
                    }
                    activityIotDeviceSetupCodeBinding2.f27199d.setText(com.tplink.libbaseui.base.utils.p.c(baseALIoTDevice.getDeviceMac()));
                }
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SetupInfoActivity.ph(lVar, obj);
            }
        });
        LiveData<ThirdPartSetupInfo> liveDataG = kh().G();
        final yf0.l<ThirdPartSetupInfo, pf0.j> lVar2 = new yf0.l<ThirdPartSetupInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.SetupInfoActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThirdPartSetupInfo thirdPartSetupInfo) {
                invoke2(thirdPartSetupInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThirdPartSetupInfo thirdPartSetupInfo) {
                this.this$0.nh();
                pf0.j jVar = null;
                ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = null;
                if (thirdPartSetupInfo != null) {
                    SetupInfoActivity setupInfoActivity = this.this$0;
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding2 = setupInfoActivity.mBinding;
                    if (activityIotDeviceSetupCodeBinding2 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityIotDeviceSetupCodeBinding2 = null;
                    }
                    LinearLayout linearLayout = activityIotDeviceSetupCodeBinding2.f27206p;
                    kotlin.jvm.internal.j.g(linearLayout, "mBinding.llLoading");
                    linearLayout.setVisibility(8);
                    Bitmap bitmapA = com.tplink.libbaseui.base.utils.p.a(thirdPartSetupInfo.getSetupPayload(), og0.b.a(setupInfoActivity, 140.0d), og0.b.a(setupInfoActivity, 140.0d));
                    if (bitmapA != null) {
                        kotlin.jvm.internal.j.g(bitmapA, "CreateQrCode(it.setupPay…Util.dip2px(this, 140.0))");
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding3 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding3 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding3 = null;
                        }
                        activityIotDeviceSetupCodeBinding3.f27207q.setImageBitmap(bitmapA);
                    }
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding4 = setupInfoActivity.mBinding;
                    if (activityIotDeviceSetupCodeBinding4 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityIotDeviceSetupCodeBinding4 = null;
                    }
                    activityIotDeviceSetupCodeBinding4.f27208r.setText(com.tplink.libbaseui.base.utils.p.d(thirdPartSetupInfo.getSetupCode()));
                    String strE = com.tplink.libbaseui.base.utils.p.e(thirdPartSetupInfo.getSetupCode());
                    if (strE.length() >= 8) {
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding5 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding5 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding5 = null;
                        }
                        activityIotDeviceSetupCodeBinding5.f27210v.setText(String.valueOf(strE.charAt(0)));
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding6 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding6 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding6 = null;
                        }
                        activityIotDeviceSetupCodeBinding6.f27211w.setText(String.valueOf(strE.charAt(1)));
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding7 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding7 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding7 = null;
                        }
                        activityIotDeviceSetupCodeBinding7.f27212x.setText(String.valueOf(strE.charAt(2)));
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding8 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding8 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding8 = null;
                        }
                        activityIotDeviceSetupCodeBinding8.f27213y.setText(String.valueOf(strE.charAt(3)));
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding9 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding9 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding9 = null;
                        }
                        activityIotDeviceSetupCodeBinding9.f27214z.setText(String.valueOf(strE.charAt(4)));
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding10 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding10 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding10 = null;
                        }
                        activityIotDeviceSetupCodeBinding10.A.setText(String.valueOf(strE.charAt(5)));
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding11 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding11 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding11 = null;
                        }
                        activityIotDeviceSetupCodeBinding11.B.setText(String.valueOf(strE.charAt(6)));
                        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding12 = setupInfoActivity.mBinding;
                        if (activityIotDeviceSetupCodeBinding12 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityIotDeviceSetupCodeBinding12 = null;
                        }
                        activityIotDeviceSetupCodeBinding12.H.setText(String.valueOf(strE.charAt(7)));
                    }
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding13 = setupInfoActivity.mBinding;
                    if (activityIotDeviceSetupCodeBinding13 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityIotDeviceSetupCodeBinding13 = null;
                    }
                    activityIotDeviceSetupCodeBinding13.f27209s.setEnabled(true);
                    ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding14 = setupInfoActivity.mBinding;
                    if (activityIotDeviceSetupCodeBinding14 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityIotDeviceSetupCodeBinding = activityIotDeviceSetupCodeBinding14;
                    }
                    activityIotDeviceSetupCodeBinding.L.setEnabled(true);
                    jVar = pf0.j.f86523a;
                }
                if (jVar == null) {
                    com.tplink.libbaseui.base.utils.f0.A(this.this$0, R.string.common_operation_failed);
                }
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SetupInfoActivity.qh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_save) {
            an.h.a(this, null, getString(R.string.screenshot_request_permission_message), this);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_copy) {
            Object systemService = getSystemService("clipboard");
            kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding2 = this.mBinding;
            if (activityIotDeviceSetupCodeBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityIotDeviceSetupCodeBinding2 = null;
            }
            CharSequence text = activityIotDeviceSetupCodeBinding2.f27208r.getText();
            kotlin.jvm.internal.j.g(text, "mBinding.tvCode.text");
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, new Regex("-").replace(text, "")));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_loading) {
            ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding3 = this.mBinding;
            if (activityIotDeviceSetupCodeBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityIotDeviceSetupCodeBinding = activityIotDeviceSetupCodeBinding3;
            }
            if (activityIotDeviceSetupCodeBinding.f27204k.getAnimation() == null) {
                mh();
                kh().F();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_iot_device_setup_code);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ty_iot_device_setup_code)");
        ActivityIotDeviceSetupCodeBinding activityIotDeviceSetupCodeBinding = (ActivityIotDeviceSetupCodeBinding) contentView;
        this.mBinding = activityIotDeviceSetupCodeBinding;
        if (activityIotDeviceSetupCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityIotDeviceSetupCodeBinding = null;
        }
        activityIotDeviceSetupCodeBinding.d(this);
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) x7.i.u().h().get(KasaUserFormFactors.class);
        this.mKasaUserFormFactors = kasaUserFormFactors;
        if (kasaUserFormFactors != null) {
            kasaUserFormFactors.init();
        }
        initData();
        initView();
        oh();
        kh().F();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Object systemService = getSystemService("clipboard");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).removePrimaryClipChangedListener(this);
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public void onPrimaryClipChanged() {
        TSnackbar.x(this, R.string.code_copied, 0).O();
    }

    @Override // an.h.c
    public void we() {
        lh();
    }
}
