package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityKasaModeSoundDetectionBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeSoundDetectionActivity;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeSoundDetectionViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaModeSoundDetectionActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0014B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0014J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeSoundDetectionActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaModeSoundDetectionBinding;", "Landroid/view/View$OnClickListener;", "Landroidx/databinding/adapters/SeekBarBindingAdapter$OnStopTrackingTouch;", "", "getLayoutId", "Lpf0/j;", "initData", "initView", "subscribeToViewModel", "onResume", "setupDataBinding", "Landroid/widget/SeekBar;", "seekBar", "onStopTrackingTouch", "Landroid/view/View;", "v", "onClick", "", "a", "Ljava/lang/String;", "deviceIdMD5", "b", "deviceId", "", "c", "Z", "inHomeModel", "Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeSoundDetectionViewModel;", "d", "Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeSoundDetectionViewModel;", "nh", "()Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeSoundDetectionViewModel;", "rh", "(Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeSoundDetectionViewModel;)V", "mViewModel", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaModeSoundDetectionActivity extends IoTMVVMBaseActivity<ActivityKasaModeSoundDetectionBinding> implements View.OnClickListener, SeekBarBindingAdapter.OnStopTrackingTouch {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean inHomeModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public KasaModeSoundDetectionViewModel mViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f53053e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeSoundDetectionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaModeSoundDetectionActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeSoundDetectionActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "deviceId", "", "isHomeMode", "Lpf0/j;", "a", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, String deviceId, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(deviceId, "deviceId");
            Intent intent = new Intent(context, (Class<?>) KasaModeSoundDetectionActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("KasaModeSoundDetectionActivity.DEVICE_ID", deviceId);
            intent.putExtra("detection_home_mode", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeSoundDetectionActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeSoundDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "listenForSound", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<Boolean, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(Boolean listenForSound, com.tplink.libtpmediaother.database.model.d dVar) {
            kotlin.jvm.internal.j.g(listenForSound, "listenForSound");
            dVar.S(listenForSound.booleanValue());
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
            invoke2(bool);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Boolean bool) {
            if (bool != null) {
                KasaModeSoundDetectionActivity.mh(KasaModeSoundDetectionActivity.this).f27492d.setVisibility(bool.booleanValue() ? 0 : 8);
                String str = KasaModeSoundDetectionActivity.this.deviceIdMD5;
                if (str == null) {
                    kotlin.jvm.internal.j.y("deviceIdMD5");
                    str = null;
                }
                z70.o.G(str, KasaModeSoundDetectionActivity.this.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.e1
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeSoundDetectionActivity.AnonymousClass1.b(bool, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeSoundDetectionActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeSoundDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "babyCryDetection", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass2 extends Lambda implements yf0.l<Boolean, pf0.j> {
        AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(Boolean babyCryDetection, com.tplink.libtpmediaother.database.model.d dVar) {
            kotlin.jvm.internal.j.g(babyCryDetection, "babyCryDetection");
            dVar.D(babyCryDetection.booleanValue());
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
            invoke2(bool);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Boolean bool) {
            if (bool != null) {
                String str = KasaModeSoundDetectionActivity.this.deviceIdMD5;
                if (str == null) {
                    kotlin.jvm.internal.j.y("deviceIdMD5");
                    str = null;
                }
                z70.o.G(str, KasaModeSoundDetectionActivity.this.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.f1
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeSoundDetectionActivity.AnonymousClass2.b(bool, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeSoundDetectionActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeSoundDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "soundSensitivity", "Lpf0/j;", "invoke", "(Ljava/lang/Integer;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass3 extends Lambda implements yf0.l<Integer, pf0.j> {
        AnonymousClass3() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(KasaModeSoundDetectionActivity this$0, Integer num, com.tplink.libtpmediaother.database.model.d dVar) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            dVar.T(this$0.nh().q(num));
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
            invoke2(num);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Integer num) {
            if (num != null) {
                String str = KasaModeSoundDetectionActivity.this.deviceIdMD5;
                if (str == null) {
                    kotlin.jvm.internal.j.y("deviceIdMD5");
                    str = null;
                }
                boolean z11 = KasaModeSoundDetectionActivity.this.inHomeModel;
                final KasaModeSoundDetectionActivity kasaModeSoundDetectionActivity = KasaModeSoundDetectionActivity.this;
                z70.o.G(str, z11, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.g1
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeSoundDetectionActivity.AnonymousClass3.b(kasaModeSoundDetectionActivity, num, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
                KasaModeSoundDetectionActivity.mh(KasaModeSoundDetectionActivity.this).f27494f.setProgress(num.intValue());
            }
        }
    }

    public static final /* synthetic */ ActivityKasaModeSoundDetectionBinding mh(KasaModeSoundDetectionActivity kasaModeSoundDetectionActivity) {
        return kasaModeSoundDetectionActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(KasaModeSoundDetectionActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.nh().f59602f.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(KasaModeSoundDetectionActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.nh().f59601e.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(KasaModeSoundDetectionActivity this$0, com.tplink.libtpmediaother.database.model.d entity) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(entity, "entity");
        this$0.nh().f59602f.postValue(Boolean.valueOf(entity.t()));
        this$0.nh().f59601e.postValue(Boolean.valueOf(entity.e()));
        this$0.nh().f59600d.postValue(this$0.nh().o(entity.u()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f53053e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53053e;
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
        return R.layout.activity_kasa_mode_sound_detection;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KasaModeSoundDetectionActivity.DEVICE_ID");
        this.deviceId = stringExtra2 != null ? stringExtra2 : "";
        this.inHomeModel = getIntent().getBooleanExtra("detection_home_mode", false);
        rh((KasaModeSoundDetectionViewModel) ViewModelProviders.of(this).get(KasaModeSoundDetectionViewModel.class));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.camera_sound_detection);
        getMBinding().f27498o.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.c1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                KasaModeSoundDetectionActivity.oh(this.f53067a, compoundButton, z11);
            }
        });
        getMBinding().f27490b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.d1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                KasaModeSoundDetectionActivity.ph(this.f53069a, compoundButton, z11);
            }
        });
        RelativeLayout relativeLayout = getMBinding().f27493e;
        String str = this.deviceId;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceId");
            str = null;
        }
        relativeLayout.setVisibility(d.b(str) ? 0 : 8);
    }

    public final KasaModeSoundDetectionViewModel nh() {
        KasaModeSoundDetectionViewModel kasaModeSoundDetectionViewModel = this.mViewModel;
        if (kasaModeSoundDetectionViewModel != null) {
            return kasaModeSoundDetectionViewModel;
        }
        kotlin.jvm.internal.j.y("mViewModel");
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.sound_detection_switch) {
            getMBinding().f27498o.setChecked(!getMBinding().f27498o.isChecked());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.baby_crying_detection_switch) {
            getMBinding().f27490b.setChecked(!getMBinding().f27490b.isChecked());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        z70.o.r(str, this.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.y0
            @Override // h80.b
            public final void a(Object obj) {
                KasaModeSoundDetectionActivity.qh(this.f53131a, (com.tplink.libtpmediaother.database.model.d) obj);
            }
        });
    }

    @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
    public void onStopTrackingTouch(SeekBar seekBar) {
        nh().f59600d.postValue(nh().p(seekBar != null ? Integer.valueOf(seekBar.getProgress()) : null));
    }

    public final void rh(KasaModeSoundDetectionViewModel kasaModeSoundDetectionViewModel) {
        kotlin.jvm.internal.j.h(kasaModeSoundDetectionViewModel, "<set-?>");
        this.mViewModel = kasaModeSoundDetectionViewModel;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
        getMBinding().f(nh());
        getMBinding().e(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<Boolean> mutableLiveData = nh().f59602f;
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mutableLiveData.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.z0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaModeSoundDetectionActivity.sh(anonymousClass1, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveData2 = nh().f59601e;
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        mutableLiveData2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaModeSoundDetectionActivity.th(anonymousClass2, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveData3 = nh().f59600d;
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        mutableLiveData3.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaModeSoundDetectionActivity.uh(anonymousClass3, obj);
            }
        });
    }
}
