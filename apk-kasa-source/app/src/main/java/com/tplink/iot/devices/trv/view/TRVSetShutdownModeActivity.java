package com.tplink.iot.devices.trv.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTrvSetShutdownModeBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EnumShutdownMode;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TRVSetShutdownModeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB\u0007¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\"\u0010\u0019\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetShutdownModeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvSetShutdownModeBinding;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "info", "Lpf0/j;", "sh", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "lh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EnumShutdownMode;", RtspHeaders.Values.MODE, "mh", "", "getLayoutId", "initData", "setupDataBinding", "initView", "loadData", "subscribeToViewModel", "Landroid/widget/CompoundButton;", "button", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "kh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "mShutdownModeInfo", "c", "Z", "mFromDetailPage", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetShutdownModeActivity extends IoTMVVMBaseActivity<ActivityTrvSetShutdownModeBinding> implements TPRadioButton.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ShutdownInfoBean mShutdownModeInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mFromDetailPage;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f41635d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetShutdownModeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetShutdownModeActivity tRVSetShutdownModeActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetShutdownModeActivity, new IoTViewModelFactory(tRVSetShutdownModeActivity, tRVSetShutdownModeActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.trv.view.TRVSetShutdownModeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TRVSetShutdownModeActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetShutdownModeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIDMD5", "", "fromDetailPage", "Lpf0/j;", "a", "EXTRA_FROM_DETAIL", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIDMD5, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIDMD5, "deviceIDMD5");
            Intent intent = new Intent(context, (Class<?>) TRVSetShutdownModeActivity.class);
            intent.putExtra("device_id_md5", deviceIDMD5);
            intent.putExtra("FromDetailPageExtra", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final TRVSettingsViewModel kh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final void lh(boolean z11) {
        EnumShutdownMode enumMode;
        RadioGroup radioGroup = getMBinding().f30362c;
        kotlin.jvm.internal.j.g(radioGroup, "mBinding.rgShutdownMode");
        radioGroup.setVisibility(z11 ? 0 : 8);
        ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
        if (shutdownInfoBean == null || (enumMode = shutdownInfoBean.getEnumMode()) == null) {
            enumMode = EnumShutdownMode.FULL_CLOSED;
        }
        if (z11) {
            mh(true, enumMode);
        } else {
            mh(false, enumMode);
        }
    }

    private final void mh(boolean z11, EnumShutdownMode enumShutdownMode) {
        ze0.a aVarU = kh().K2(new ShutdownInfoBean(z11, enumShutdownMode.getValue(), null, null, null)).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetShutdownModeActivity$saveShutdownModeInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.trv.view.g0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetShutdownModeActivity.nh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.trv.view.h0
            @Override // df0.a
            public final void run() {
                TRVSetShutdownModeActivity.oh(this.f41712a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetShutdownModeActivity$saveShutdownModeInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.trv.view.i0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetShutdownModeActivity.ph(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TRVSetShutdownModeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(TRVSetShutdownModeActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = this$0.getMBinding().f30364e;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            this$0.lh(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(TRVSetShutdownModeActivity this$0, ShutdownInfoBean shutdownInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mShutdownModeInfo = shutdownInfoBean;
        if (shutdownInfoBean != null) {
            this$0.sh(shutdownInfoBean);
        }
    }

    private final void sh(ShutdownInfoBean shutdownInfoBean) {
        getMBinding().f30364e.setChecked(shutdownInfoBean.getEnable());
        RadioGroup radioGroup = getMBinding().f30362c;
        kotlin.jvm.internal.j.g(radioGroup, "mBinding.rgShutdownMode");
        radioGroup.setVisibility(shutdownInfoBean.getEnable() ? 0 : 8);
        String mode = shutdownInfoBean.getMode();
        if (kotlin.jvm.internal.j.c(mode, EnumShutdownMode.FULL_CLOSED.getValue())) {
            getMBinding().f30362c.check(R.id.rb_full_closed);
        } else if (kotlin.jvm.internal.j.c(mode, EnumShutdownMode.FULL_OPEN.getValue())) {
            getMBinding().f30362c.check(R.id.rb_full_open);
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        boolean z13 = false;
        if ((compoundButton != null && compoundButton.getId() == R.id.rb_full_closed) && z11 && z12) {
            mh(true, EnumShutdownMode.FULL_CLOSED);
            return;
        }
        if (compoundButton != null && compoundButton.getId() == R.id.rb_full_open) {
            z13 = true;
        }
        if (z13 && z11 && z12) {
            mh(true, EnumShutdownMode.FULL_OPEN);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41635d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41635d;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_trv_set_shutdown_mode;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mFromDetailPage = intent != null ? intent.getBooleanExtra("FromDetailPageExtra", false) : false;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_shutdown_mode_title);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        if (this.mFromDetailPage || kh().S1().getValue() == null) {
            kh().R1();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().f30364e.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.trv.view.e0
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                TRVSetShutdownModeActivity.qh(this.f41706a, compoundButton, z11, z12);
            }
        });
        getMBinding().f30360a.setOnCheckedChangeListener(this);
        getMBinding().f30361b.setOnCheckedChangeListener(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        kh().S1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetShutdownModeActivity.rh(this.f41708a, (ShutdownInfoBean) obj);
            }
        });
    }
}
