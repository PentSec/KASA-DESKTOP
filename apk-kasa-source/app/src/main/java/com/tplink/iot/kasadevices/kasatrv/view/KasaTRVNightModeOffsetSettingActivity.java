package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKasaTrvNightModeOffsetSettingBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeOffsetSettingActivity;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.SunsetSunriseOffsetPickerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EffectiveTime;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaTRVNightModeOffsetSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001-B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006."}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVNightModeOffsetSettingActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvNightModeOffsetSettingBinding;", "Landroid/view/View$OnClickListener;", "", "rh", "Lpf0/j;", "xh", "", "offset", "", "sh", "(Ljava/lang/Integer;)Ljava/lang/String;", "type", "uh", "getLayoutId", "initData", "initView", "loadData", "setupDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "b", "Lpf0/f;", "qh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "c", "ph", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "d", "Ljava/lang/String;", "mGroupId", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "mEditNightModeInfo", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVNightModeOffsetSettingActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvNightModeOffsetSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private NightModeInfo mEditNightModeInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f43336f = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeOffsetSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVNightModeOffsetSettingActivity kasaTRVNightModeOffsetSettingActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVNightModeOffsetSettingActivity, new IoTViewModelFactory(kasaTRVNightModeOffsetSettingActivity, kasaTRVNightModeOffsetSettingActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeOffsetSettingActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeOffsetSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVNightModeOffsetSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVNightModeOffsetSettingActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVNightModeOffsetSettingActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeOffsetSettingActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVNightModeOffsetSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass3 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass3() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(KasaTRVNightModeOffsetSettingActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.finish();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(KasaTRVNightModeOffsetSettingActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            com.tplink.libbaseui.base.utils.f0.w(this$0);
            this$0.ph().e0(list, this$0.mEditNightModeInfo);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (list.size() != 0) {
                final KasaTRVNightModeOffsetSettingActivity kasaTRVNightModeOffsetSettingActivity = KasaTRVNightModeOffsetSettingActivity.this;
                com.tplink.iot.Utils.iot.t.k(kasaTRVNightModeOffsetSettingActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        KasaTRVNightModeOffsetSettingActivity.AnonymousClass3.d(kasaTRVNightModeOffsetSettingActivity, list, dialogInterface, i11);
                    }
                });
            } else {
                TSnackbar.x(KasaTRVNightModeOffsetSettingActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
                com.tplink.libbaseui.base.core.r rVar = ((BaseActivity) KasaTRVNightModeOffsetSettingActivity.this).mHandler;
                final KasaTRVNightModeOffsetSettingActivity kasaTRVNightModeOffsetSettingActivity2 = KasaTRVNightModeOffsetSettingActivity.this;
                rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b3
                    @Override // java.lang.Runnable
                    public final void run() {
                        KasaTRVNightModeOffsetSettingActivity.AnonymousClass3.c(kasaTRVNightModeOffsetSettingActivity2);
                    }
                }, 2000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel ph() {
        return (GroupSettingViewModel) this.mGroupSettingViewModel.getValue();
    }

    private final TRVSettingsViewModel qh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean rh() {
        return this.mGroupId.length() > 0;
    }

    private final String sh(Integer offset) {
        return (offset == null || offset.intValue() <= 0) ? "" : "+";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(KasaTRVNightModeOffsetSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NightModeInfo nightModeInfo = this$0.mEditNightModeInfo;
        if (nightModeInfo != null) {
            if (this$0.rh()) {
                this$0.ph().X(nightModeInfo);
            } else {
                this$0.qh().G2(nightModeInfo);
            }
            this$0.finish();
        }
    }

    private final void uh(int i11) {
        EffectiveTime effectiveTime;
        Integer sunriseOffset;
        EffectiveTime effectiveTime2;
        Integer sunsetOffset;
        b bVar = new b();
        int iIntValue = 0;
        if (i11 == 0) {
            NightModeInfo nightModeInfo = this.mEditNightModeInfo;
            if (nightModeInfo != null && (effectiveTime2 = nightModeInfo.getEffectiveTime()) != null && (sunsetOffset = effectiveTime2.getSunsetOffset()) != null) {
                iIntValue = sunsetOffset.intValue();
            }
        } else {
            NightModeInfo nightModeInfo2 = this.mEditNightModeInfo;
            if (nightModeInfo2 != null && (effectiveTime = nightModeInfo2.getEffectiveTime()) != null && (sunriseOffset = effectiveTime.getSunriseOffset()) != null) {
                iIntValue = sunriseOffset.intValue();
            }
        }
        SunsetSunriseOffsetPickerFragment sunsetSunriseOffsetPickerFragmentA = SunsetSunriseOffsetPickerFragment.INSTANCE.a(iIntValue, i11);
        sunsetSunriseOffsetPickerFragmentA.jd(bVar);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        sunsetSunriseOffsetPickerFragmentA.kd(supportFragmentManager);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void xh() {
        String string;
        String string2;
        EffectiveTime effectiveTime;
        EffectiveTime effectiveTime2;
        ActivityKasaTrvNightModeOffsetSettingBinding activityKasaTrvNightModeOffsetSettingBinding = (ActivityKasaTrvNightModeOffsetSettingBinding) getMBinding();
        NightModeInfo nightModeInfo = this.mEditNightModeInfo;
        Integer sunriseOffset = null;
        Integer sunsetOffset = (nightModeInfo == null || (effectiveTime2 = nightModeInfo.getEffectiveTime()) == null) ? null : effectiveTime2.getSunsetOffset();
        TextViewPlus textViewPlus = activityKasaTrvNightModeOffsetSettingBinding.f27709d;
        if (sunsetOffset != null && sunsetOffset.intValue() == 0) {
            string = getString(R.string.no_offset);
        } else {
            string = sh(sunsetOffset) + sunsetOffset + getString(R.string.plug_time_unit_min);
        }
        textViewPlus.setText(string);
        NightModeInfo nightModeInfo2 = this.mEditNightModeInfo;
        if (nightModeInfo2 != null && (effectiveTime = nightModeInfo2.getEffectiveTime()) != null) {
            sunriseOffset = effectiveTime.getSunriseOffset();
        }
        TextViewPlus textViewPlus2 = activityKasaTrvNightModeOffsetSettingBinding.f27707b;
        if (sunriseOffset != null && sunriseOffset.intValue() == 0) {
            string2 = getString(R.string.no_offset);
        } else {
            string2 = sh(sunriseOffset) + sunriseOffset + getString(R.string.plug_time_unit_min);
        }
        textViewPlus2.setText(string2);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43336f.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43336f;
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
        return R.layout.activity_kasa_trv_night_mode_offset_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        if (rh()) {
            ph().Y(this.mGroupId);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.led_offset_settings);
    }

    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.sunset_cl) {
            uh(0);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.sunrise_cl) {
            uh(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvNightModeOffsetSettingBinding activityKasaTrvNightModeOffsetSettingBinding = (ActivityKasaTrvNightModeOffsetSettingBinding) getMBinding();
        activityKasaTrvNightModeOffsetSettingBinding.setVariable(BR.nightModeSetting, qh());
        activityKasaTrvNightModeOffsetSettingBinding.setVariable(BR.onClickListener, this);
        TextViewPlus textViewPlus = activityKasaTrvNightModeOffsetSettingBinding.f27710e.f38328b;
        textViewPlus.setText(getString(R.string.common_done));
        textViewPlus.setTextColor(ContextCompat.getColor(this, R.color.color_4F4F4F));
        textViewPlus.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVNightModeOffsetSettingActivity.th(this.f44119a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<NightModeInfo> liveDataE1 = qh().E1();
        final yf0.l<NightModeInfo, pf0.j> lVar = new yf0.l<NightModeInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeOffsetSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightModeInfo nightModeInfo) {
                invoke2(nightModeInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightModeInfo nightModeInfo) {
                if (KasaTRVNightModeOffsetSettingActivity.this.rh()) {
                    return;
                }
                KasaTRVNightModeOffsetSettingActivity.this.mEditNightModeInfo = nightModeInfo;
                KasaTRVNightModeOffsetSettingActivity.this.xh();
            }
        };
        liveDataE1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeOffsetSettingActivity.vh(lVar, obj);
            }
        });
        MediatorLiveData<NightModeInfo> mediatorLiveDataE = ph().E();
        final yf0.l<NightModeInfo, pf0.j> lVar2 = new yf0.l<NightModeInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeOffsetSettingActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightModeInfo nightModeInfo) {
                invoke2(nightModeInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightModeInfo nightModeInfo) {
                if (KasaTRVNightModeOffsetSettingActivity.this.rh()) {
                    KasaTRVNightModeOffsetSettingActivity.this.mEditNightModeInfo = nightModeInfo;
                    KasaTRVNightModeOffsetSettingActivity.this.xh();
                }
            }
        };
        mediatorLiveDataE.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeOffsetSettingActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = ph().N();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeOffsetSettingActivity.wh(anonymousClass3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: KasaTRVNightModeOffsetSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVNightModeOffsetSettingActivity$b", "Lcom/tplink/iot/widget/trv/SunsetSunriseOffsetPickerFragment$b;", "Lpf0/j;", "onCancel", "", "offset", "type", "b", "(Ljava/lang/Integer;I)V", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SunsetSunriseOffsetPickerFragment.b {
        b() {
        }

        @Override // com.tplink.iot.widget.trv.SunsetSunriseOffsetPickerFragment.b
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.widget.trv.SunsetSunriseOffsetPickerFragment.b
        public void b(Integer offset, int type) {
            NightModeInfo nightModeInfo = KasaTRVNightModeOffsetSettingActivity.this.mEditNightModeInfo;
            if (nightModeInfo != null) {
                KasaTRVNightModeOffsetSettingActivity kasaTRVNightModeOffsetSettingActivity = KasaTRVNightModeOffsetSettingActivity.this;
                if (type == 0) {
                    EffectiveTime effectiveTime = nightModeInfo.getEffectiveTime();
                    if (effectiveTime != null) {
                        effectiveTime.setSunsetOffset(offset);
                    }
                } else {
                    EffectiveTime effectiveTime2 = nightModeInfo.getEffectiveTime();
                    if (effectiveTime2 != null) {
                        effectiveTime2.setSunriseOffset(offset);
                    }
                }
                kasaTRVNightModeOffsetSettingActivity.xh();
            }
        }

        @Override // com.tplink.iot.widget.trv.SunsetSunriseOffsetPickerFragment.b
        public void onCancel() {
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
    }
}
