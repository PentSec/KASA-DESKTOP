package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.floodlight.BrightnessQuickSelectRvAdapter;
import com.tplink.iot.databinding.ActivityFloodlightBrightnessConfigBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightBrightnessConfigViewModel;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightBrightnessConfigActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b>\u0010?J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0014R\u0014\u0010\u0014\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR%\u0010#\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u000f0\u000f0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010\u0013¨\u0006@"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/FloodLightBrightnessConfigActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFloodlightBrightnessConfigBinding;", "", HitTask.PushType.MESSAGE, "Lpf0/j;", "th", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "initView", "setupDataBinding", "subscribeToViewModel", "loadData", "", "getLayoutId", "onDestroy", "a", "Ljava/lang/String;", "TAG", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightBrightnessConfigViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightBrightnessConfigViewModel;", "ph", "()Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightBrightnessConfigViewModel;", "sh", "(Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightBrightnessConfigViewModel;)V", "mViewModel", "Lio/reactivex/subjects/PublishSubject;", "kotlin.jvm.PlatformType", "c", "Lio/reactivex/subjects/PublishSubject;", "nh", "()Lio/reactivex/subjects/PublishSubject;", "mRelayEventSubject", "Lio/reactivex/disposables/a;", "d", "Lio/reactivex/disposables/a;", "getMCompositeDisposable", "()Lio/reactivex/disposables/a;", "setMCompositeDisposable", "(Lio/reactivex/disposables/a;)V", "mCompositeDisposable", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "e", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "oh", "()Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "rh", "(Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;)V", "mRelayLimitDialogFragment", "Lcom/tplink/iot/adapter/floodlight/BrightnessQuickSelectRvAdapter;", "f", "Lcom/tplink/iot/adapter/floodlight/BrightnessQuickSelectRvAdapter;", "mQuickSelectRvAdapter", "", "g", "Z", "mRelayDialogShowing", "i", "mMinIntensityDefault", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightBrightnessConfigActivity extends IoTMVVMBaseActivity<ActivityFloodlightBrightnessConfigBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public FloodLightBrightnessConfigViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<Integer> mRelayEventSubject;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.a mCompositeDisposable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public RelayLimitDialogFragment mRelayLimitDialogFragment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private BrightnessQuickSelectRvAdapter mQuickSelectRvAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mRelayDialogShowing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mMinIntensityDefault;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f54272k = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String TAG = "FloodLightBrightnessConfigActivity";

    /* JADX INFO: compiled from: FloodLightBrightnessConfigActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/ipcamera/setting/floodlight/FloodLightBrightnessConfigActivity$a", "Lcom/tplink/iot/widget/cameralive/VideoSurfaceViewLayout$g;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements VideoSurfaceViewLayout.g {
        a() {
        }

        @Override // com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout.g
        public void a() {
            FloodLightBrightnessConfigActivity floodLightBrightnessConfigActivity = FloodLightBrightnessConfigActivity.this;
            com.tplink.libbaseui.base.utils.f0.y(floodLightBrightnessConfigActivity, floodLightBrightnessConfigActivity.getString(R.string.common_waiting));
        }

        @Override // com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout.g
        public void b() {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    public FloodLightBrightnessConfigActivity() {
        PublishSubject<Integer> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create<Int>()");
        this.mRelayEventSubject = publishSubjectX1;
        this.mCompositeDisposable = new io.reactivex.disposables.a();
        this.mMinIntensityDefault = "1";
    }

    public static final /* synthetic */ ActivityFloodlightBrightnessConfigBinding jh(FloodLightBrightnessConfigActivity floodLightBrightnessConfigActivity) {
        return floodLightBrightnessConfigActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void th(String str) {
        if (this.mRelayDialogShowing) {
            return;
        }
        this.mRelayDialogShowing = true;
        rh(new RelayLimitDialogFragment());
        oh().Yc(new c());
        oh().Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.v
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                FloodLightBrightnessConfigActivity.uh(this.f54333a, dialogInterface);
            }
        });
        oh().Vc(str);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "this.supportFragmentManager");
        oh().show(supportFragmentManager, "main.RelayLimitDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(FloodLightBrightnessConfigActivity this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mRelayDialogShowing = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54272k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54272k;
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
        return R.layout.activity_floodlight_brightness_config;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        sh((FloodLightBrightnessConfigViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(FloodLightBrightnessConfigViewModel.class));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.brightness_setting);
        getMBinding().f26849k.setPrivacyOnTextHint(R.string.enable_spotlight_exit_privacy_mode);
        getMBinding().f26849k.setDisablePrivacyModeText(R.string.smart_action_enable);
        getMBinding().f26849k.setWhiteLampCallback(new a());
        getMBinding().f26846f.setOnSeekbarChangeListener(new b());
        getMBinding().d(getMDeviceIdMD5());
        PublishSubject<Integer> publishSubject = this.mRelayEventSubject;
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightBrightnessConfigActivity$initView$disposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                if (i11 == LiveMediaAPI.getMultiDeviceTimeoutSeconds()) {
                    FloodLightBrightnessConfigActivity floodLightBrightnessConfigActivity = this.this$0;
                    String string = floodLightBrightnessConfigActivity.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getMultiDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(string, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    floodLightBrightnessConfigActivity.th(string);
                    return;
                }
                if (i11 == LiveMediaAPI.getSingleDeviceTimeoutSeconds()) {
                    FloodLightBrightnessConfigActivity floodLightBrightnessConfigActivity2 = this.this$0;
                    String string2 = floodLightBrightnessConfigActivity2.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getSingleDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    floodLightBrightnessConfigActivity2.th(string2);
                }
            }
        };
        io.reactivex.disposables.b bVarM0 = publishSubject.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.r
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightBrightnessConfigActivity.qh(lVar, obj);
            }
        });
        this.mQuickSelectRvAdapter = new BrightnessQuickSelectRvAdapter(this);
        RecyclerView recyclerView = getMBinding().f26844d;
        BrightnessQuickSelectRvAdapter brightnessQuickSelectRvAdapter = this.mQuickSelectRvAdapter;
        BrightnessQuickSelectRvAdapter brightnessQuickSelectRvAdapter2 = null;
        if (brightnessQuickSelectRvAdapter == null) {
            kotlin.jvm.internal.j.y("mQuickSelectRvAdapter");
            brightnessQuickSelectRvAdapter = null;
        }
        recyclerView.setAdapter(brightnessQuickSelectRvAdapter);
        BrightnessQuickSelectRvAdapter brightnessQuickSelectRvAdapter3 = this.mQuickSelectRvAdapter;
        if (brightnessQuickSelectRvAdapter3 == null) {
            kotlin.jvm.internal.j.y("mQuickSelectRvAdapter");
        } else {
            brightnessQuickSelectRvAdapter2 = brightnessQuickSelectRvAdapter3;
        }
        brightnessQuickSelectRvAdapter2.r(new yf0.q<Double, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightBrightnessConfigActivity.initView.3
            {
                super(3);
            }

            @Override // yf0.q
            public /* bridge */ /* synthetic */ pf0.j invoke(Double d11, Integer num, Boolean bool) {
                invoke(d11.doubleValue(), num.intValue(), bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(double d11, int i11, boolean z11) {
                FloodLightBrightnessConfigActivity.this.ph().A((int) (d11 * ((double) FloodLightBrightnessConfigActivity.jh(FloodLightBrightnessConfigActivity.this).f26846f.getMax())));
            }
        });
        getMBinding().f26844d.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightBrightnessConfigActivity.initView.4
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                kotlin.jvm.internal.j.h(outRect, "outRect");
                kotlin.jvm.internal.j.h(view, "view");
                kotlin.jvm.internal.j.h(parent, "parent");
                kotlin.jvm.internal.j.h(state, "state");
                if (parent.getChildAdapterPosition(view) != 0) {
                    if (gp.b.a(FloodLightBrightnessConfigActivity.this)) {
                        outRect.right = a30.d.a(28, AppContext.f64084c);
                    } else {
                        outRect.left = a30.d.a(28, AppContext.f64084c);
                    }
                }
            }
        });
        this.mCompositeDisposable.c(bVarM0);
        getMBinding().e(this.mRelayEventSubject);
        getMBinding().f26849k.H0();
        getMBinding().f26849k.I0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ph().z();
    }

    public final PublishSubject<Integer> nh() {
        return this.mRelayEventSubject;
    }

    public final RelayLimitDialogFragment oh() {
        RelayLimitDialogFragment relayLimitDialogFragment = this.mRelayLimitDialogFragment;
        if (relayLimitDialogFragment != null) {
            return relayLimitDialogFragment;
        }
        kotlin.jvm.internal.j.y("mRelayLimitDialogFragment");
        return null;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tplink.libbaseui.base.core.k.a();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mCompositeDisposable.e();
    }

    public final FloodLightBrightnessConfigViewModel ph() {
        FloodLightBrightnessConfigViewModel floodLightBrightnessConfigViewModel = this.mViewModel;
        if (floodLightBrightnessConfigViewModel != null) {
            return floodLightBrightnessConfigViewModel;
        }
        kotlin.jvm.internal.j.y("mViewModel");
        return null;
    }

    public final void rh(RelayLimitDialogFragment relayLimitDialogFragment) {
        kotlin.jvm.internal.j.h(relayLimitDialogFragment, "<set-?>");
        this.mRelayLimitDialogFragment = relayLimitDialogFragment;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().f(ph());
    }

    public final void sh(FloodLightBrightnessConfigViewModel floodLightBrightnessConfigViewModel) {
        kotlin.jvm.internal.j.h(floodLightBrightnessConfigViewModel, "<set-?>");
        this.mViewModel = floodLightBrightnessConfigViewModel;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<String> mutableLiveDataV = ph().v();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightBrightnessConfigActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String s11) {
                kotlin.jvm.internal.j.h(s11, "s");
                TSnackbar.y(FloodLightBrightnessConfigActivity.this, s11, -1).O();
            }
        };
        mutableLiveDataV.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightBrightnessConfigActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataT = ph().t();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightBrightnessConfigActivity.subscribeToViewModel.2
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
                    String minIntensity = FloodLightBrightnessConfigActivity.this.ph().w().getMinIntensity();
                    if (minIntensity == null || minIntensity.length() == 0) {
                        minIntensity = FloodLightBrightnessConfigActivity.this.mMinIntensityDefault;
                    }
                    if (FloodLightBrightnessConfigActivity.this.ph().w().getIntensityLevelMax() != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue == Integer.parseInt(minIntensity)) {
                            FloodLightBrightnessConfigActivity.jh(FloodLightBrightnessConfigActivity.this).f26846f.c(1);
                            FloodLightBrightnessConfigActivity.jh(FloodLightBrightnessConfigActivity.this).f26846f.setTextProgress(Integer.parseInt(minIntensity));
                        } else {
                            FloodLightBrightnessConfigActivity.jh(FloodLightBrightnessConfigActivity.this).f26846f.c(iIntValue);
                        }
                        BrightnessQuickSelectRvAdapter brightnessQuickSelectRvAdapter = FloodLightBrightnessConfigActivity.this.mQuickSelectRvAdapter;
                        if (brightnessQuickSelectRvAdapter == null) {
                            kotlin.jvm.internal.j.y("mQuickSelectRvAdapter");
                            brightnessQuickSelectRvAdapter = null;
                        }
                        brightnessQuickSelectRvAdapter.q(FloodLightBrightnessConfigActivity.jh(FloodLightBrightnessConfigActivity.this).f26846f.getMax(), iIntValue);
                    }
                }
            }
        };
        mutableLiveDataT.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightBrightnessConfigActivity.vh(lVar2, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataU = ph().u();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightBrightnessConfigActivity.subscribeToViewModel.3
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
                    FloodLightBrightnessConfigActivity.jh(FloodLightBrightnessConfigActivity.this).f26846f.setMax(num.intValue());
                }
            }
        };
        mutableLiveDataU.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightBrightnessConfigActivity.wh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: FloodLightBrightnessConfigActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/view/ipcamera/setting/floodlight/FloodLightBrightnessConfigActivity$b", "Lcom/tplink/libbaseui/base/widget/BrightnessSeekBar$b;", "", "fromUser", "Lpf0/j;", "a", "Landroid/widget/SeekBar;", "seekBar", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements BrightnessSeekBar.b {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void a(boolean z11) {
            int i11;
            BrightnessSeekBar brightnessSeekBar = FloodLightBrightnessConfigActivity.jh(FloodLightBrightnessConfigActivity.this).f26846f;
            if (brightnessSeekBar != null) {
                int progress = brightnessSeekBar.getProgress();
                FloodLightBrightnessConfigActivity floodLightBrightnessConfigActivity = FloodLightBrightnessConfigActivity.this;
                String minIntensity = floodLightBrightnessConfigActivity.ph().w().getMinIntensity();
                if (!(minIntensity == null || minIntensity.length() == 0) && progress < (i11 = Integer.parseInt(minIntensity))) {
                    FloodLightBrightnessConfigActivity.jh(floodLightBrightnessConfigActivity).f26846f.setTextProgress(i11);
                }
            }
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStopTrackingTouch(SeekBar seekBar) {
            Integer numValueOf;
            if (seekBar != null) {
                int progress = seekBar.getProgress();
                FloodLightBrightnessConfigActivity floodLightBrightnessConfigActivity = FloodLightBrightnessConfigActivity.this;
                BrightnessQuickSelectRvAdapter brightnessQuickSelectRvAdapter = null;
                try {
                    String minIntensity = floodLightBrightnessConfigActivity.ph().w().getMinIntensity();
                    numValueOf = minIntensity != null ? Integer.valueOf(Integer.parseInt(minIntensity)) : null;
                } catch (NumberFormatException unused) {
                    numValueOf = Integer.valueOf(Integer.parseInt(floodLightBrightnessConfigActivity.mMinIntensityDefault));
                }
                if (numValueOf != null && progress < numValueOf.intValue()) {
                    progress = numValueOf.intValue();
                    FloodLightBrightnessConfigActivity.jh(floodLightBrightnessConfigActivity).f26846f.c(1);
                    FloodLightBrightnessConfigActivity.jh(floodLightBrightnessConfigActivity).f26846f.setTextProgress(numValueOf.intValue());
                }
                if (progress > seekBar.getMax()) {
                    progress = seekBar.getMax();
                }
                floodLightBrightnessConfigActivity.ph().A(progress);
                BrightnessQuickSelectRvAdapter brightnessQuickSelectRvAdapter2 = floodLightBrightnessConfigActivity.mQuickSelectRvAdapter;
                if (brightnessQuickSelectRvAdapter2 == null) {
                    kotlin.jvm.internal.j.y("mQuickSelectRvAdapter");
                } else {
                    brightnessQuickSelectRvAdapter = brightnessQuickSelectRvAdapter2;
                }
                brightnessQuickSelectRvAdapter.q(seekBar.getMax(), progress);
            }
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: compiled from: FloodLightBrightnessConfigActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/ipcamera/setting/floodlight/FloodLightBrightnessConfigActivity$c", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment$a;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RelayLimitDialogFragment.a {
        c() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            FloodLightBrightnessConfigActivity.this.nh().onNext(-1);
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
        }
    }
}
