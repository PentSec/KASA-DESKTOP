package com.tplink.iot.kasadevices.kasatrv.view;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.CallSuper;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.messaging.Constants;
import com.tplink.iot.databinding.ActivityKasaTrvNightModeBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EffectiveTime;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: KasaTRVNightModeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002J \u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\u0012\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017R\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVNightModeActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvNightModeBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "nightModeInfo", "Lpf0/j;", "Bh", "sh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;", "et", "yh", "", "totalStr", Constants.MessagePayloadKeys.FROM, "to", "Landroid/text/SpannableString;", "Ah", "type", "", "min", "", "isFrom", "zh", "getLayoutId", "initView", "loadData", "setupDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "b", "Lpf0/f;", "th", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVNightModeActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvNightModeBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f43322c = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVNightModeActivity kasaTRVNightModeActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVNightModeActivity, new IoTViewModelFactory(kasaTRVNightModeActivity, kasaTRVNightModeActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final SpannableString Ah(String totalStr, String from, String to2) {
        SpannableString spannableString = new SpannableString(totalStr);
        try {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ContextCompat.getColor(this, R.color.color_00CCB4));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(ContextCompat.getColor(this, R.color.color_00CCB4));
            int iQ = StringsKt__StringsKt.Q(totalStr, from, 0, false, 6, null);
            int iQ2 = StringsKt__StringsKt.Q(totalStr, to2, 0, false, 6, null);
            spannableString.setSpan(foregroundColorSpan, iQ, from.length() + iQ, 33);
            spannableString.setSpan(foregroundColorSpan2, iQ2, to2.length() + iQ2, 33);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return spannableString;
    }

    private final void Bh(final NightModeInfo nightModeInfo) {
        sh(nightModeInfo);
        ze0.a aVarU = th().I2(nightModeInfo).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeActivity$setNightModeInfo$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l2
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVNightModeActivity.Dh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m2
            @Override // df0.a
            public final void run() {
                KasaTRVNightModeActivity.Eh(this.f43951a, nightModeInfo);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeActivity$setNightModeInfo$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n2
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVNightModeActivity.Ch(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(KasaTRVNightModeActivity this$0, NightModeInfo nightModeInfo) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(nightModeInfo, "$nightModeInfo");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
        Boolean enable = nightModeInfo.getEnable();
        if (enable != null) {
            f00.g.o(this$0.getMDeviceIdMD5(), enable.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Fh(KasaTRVNightModeActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = ((ActivityKasaTrvNightModeBinding) this$0.getMBinding()).f27680o;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            NightModeInfo value = this$0.th().F1().getValue();
            if (value != null) {
                this$0.Bh(new NightModeInfo(Boolean.valueOf(z11), value.getEffectiveTime()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityKasaTrvNightModeBinding nh(KasaTRVNightModeActivity kasaTRVNightModeActivity) {
        return (ActivityKasaTrvNightModeBinding) kasaTRVNightModeActivity.getMBinding();
    }

    private final void sh(NightModeInfo nightModeInfo) {
        EffectiveTime effectiveTime;
        EffectiveTime effectiveTime2;
        EffectiveTime effectiveTime3;
        EffectiveTime effectiveTime4;
        EffectiveTime effectiveTime5;
        if (nightModeInfo.getEnable() == null) {
            nightModeInfo.setEnable(Boolean.FALSE);
        }
        if (nightModeInfo.getEffectiveTime() == null) {
            nightModeInfo.setEffectiveTime(new EffectiveTime("sunrise_sunset", 0, 0, 0, 0));
            return;
        }
        EffectiveTime effectiveTime6 = nightModeInfo.getEffectiveTime();
        String type = effectiveTime6 != null ? effectiveTime6.getType() : null;
        if ((type == null || type.length() == 0) && (effectiveTime5 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime5.setType("sunrise_sunset");
        }
        EffectiveTime effectiveTime7 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime7 != null ? effectiveTime7.getStartMin() : null) == null && (effectiveTime4 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime4.setStartMin(0);
        }
        EffectiveTime effectiveTime8 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime8 != null ? effectiveTime8.getEndMin() : null) == null && (effectiveTime3 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime3.setEndMin(0);
        }
        EffectiveTime effectiveTime9 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime9 != null ? effectiveTime9.getSunriseOffset() : null) == null && (effectiveTime2 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime2.setSunriseOffset(0);
        }
        EffectiveTime effectiveTime10 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime10 != null ? effectiveTime10.getSunsetOffset() : null) != null || (effectiveTime = nightModeInfo.getEffectiveTime()) == null) {
            return;
        }
        effectiveTime.setSunsetOffset(0);
    }

    private final TRVSettingsViewModel th() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void yh(EffectiveTime effectiveTime) {
        Integer startMin = effectiveTime.getStartMin();
        int iIntValue = startMin != null ? startMin.intValue() : 0;
        Integer endMin = effectiveTime.getEndMin();
        int iIntValue2 = endMin != null ? endMin.intValue() : 0;
        String strZh = zh("custom", iIntValue, true);
        String strZh2 = zh("custom", iIntValue2, false);
        String string = getString(R.string.from_to, strZh, strZh2);
        kotlin.jvm.internal.j.g(string, "getString(R.string.from_to, from, to)");
        if (iIntValue <= iIntValue2) {
            ((ActivityKasaTrvNightModeBinding) getMBinding()).f27675e.setText(Ah(string, strZh, strZh2));
            return;
        }
        String str = getString(R.string.from_to, strZh, strZh2) + ' ' + getString(R.string.smart_action_motion_sensing_create_plus_one_day);
        SpannableString spannableStringAh = Ah(str, strZh, strZh2);
        spannableStringAh.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.color_FF5156)), string.length(), str.length(), 33);
        ((ActivityKasaTrvNightModeBinding) getMBinding()).f27675e.setText(spannableStringAh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zh(String type, int min, boolean isFrom) {
        if (kotlin.jvm.internal.j.c(type, "custom")) {
            return tr.a.u(this, Integer.valueOf(min));
        }
        String str = min > 0 ? "+" : "";
        if (min == 0) {
            String string = isFrom ? getString(R.string.trv_sunset) : getString(R.string.trv_sunrise);
            kotlin.jvm.internal.j.g(string, "{\n                    if…      }\n                }");
            return string;
        }
        if (isFrom) {
            return getString(R.string.trv_sunset) + ' ' + str + getString(R.string.time_min, Integer.valueOf(min));
        }
        return getString(R.string.trv_sunrise) + ' ' + str + getString(R.string.time_min, Integer.valueOf(min));
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43322c.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43322c;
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
        return R.layout.activity_kasa_trv_night_mode;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_night_mode_title);
        LiveData<BaseALIoTDevice> liveDataJ = th().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeActivity.initView.1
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
                if (es.g.c(baseALIoTDevice)) {
                    KasaTRVNightModeActivity.nh(KasaTRVNightModeActivity.this).f27681p.setText(KasaTRVNightModeActivity.this.getString(R.string.ke110_night_mode_switch_tips));
                }
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeActivity.uh(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ze0.a aVarU = th().D1().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeActivity.loadData.1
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
                com.tplink.iot.Utils.extension.l.x(KasaTRVNightModeActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g2
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVNightModeActivity.vh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h2
            @Override // df0.a
            public final void run() {
                KasaTRVNightModeActivity.wh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeActivity.loadData.3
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
                com.tplink.iot.Utils.extension.l.l(KasaTRVNightModeActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i2
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVNightModeActivity.xh(lVar2, obj);
            }
        }).C();
    }

    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_from_to_setting) {
            gotoActivityByDeviceIdMD5(KasaTRVNightModeEffectiveTimeActivity.class, getMDeviceIdMD5());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvNightModeBinding activityKasaTrvNightModeBinding = (ActivityKasaTrvNightModeBinding) getMBinding();
        activityKasaTrvNightModeBinding.setVariable(BR.nightModeSetting, th());
        activityKasaTrvNightModeBinding.setVariable(BR.onClickListener, this);
        activityKasaTrvNightModeBinding.f27680o.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k2
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaTRVNightModeActivity.Fh(this.f43929a, compoundButton, z11, z12);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<NightModeInfo> liveDataF1 = th().F1();
        final yf0.l<NightModeInfo, pf0.j> lVar = new yf0.l<NightModeInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightModeInfo nightModeInfo) {
                invoke2(nightModeInfo);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightModeInfo nightModeInfo) {
                EffectiveTime effectiveTime;
                Boolean enable;
                KasaTRVNightModeActivity.nh(KasaTRVNightModeActivity.this).f27680o.setChecked((nightModeInfo == null || (enable = nightModeInfo.getEnable()) == null) ? false : enable.booleanValue());
                if (nightModeInfo == null || (effectiveTime = nightModeInfo.getEffectiveTime()) == null) {
                    return;
                }
                KasaTRVNightModeActivity kasaTRVNightModeActivity = KasaTRVNightModeActivity.this;
                if (kotlin.jvm.internal.j.c(effectiveTime.getType(), "custom")) {
                    kasaTRVNightModeActivity.yh(effectiveTime);
                    return;
                }
                Integer sunsetOffset = effectiveTime.getSunsetOffset();
                String strZh = kasaTRVNightModeActivity.zh("sunrise_sunset", sunsetOffset != null ? sunsetOffset.intValue() : 0, true);
                Integer sunriseOffset = effectiveTime.getSunriseOffset();
                String strZh2 = kasaTRVNightModeActivity.zh("sunrise_sunset", sunriseOffset != null ? sunriseOffset.intValue() : 0, false);
                String string = kasaTRVNightModeActivity.getString(R.string.from_to, strZh, strZh2);
                kotlin.jvm.internal.j.g(string, "getString(R.string.from_to, from, to)");
                KasaTRVNightModeActivity.nh(kasaTRVNightModeActivity).f27675e.setText(kasaTRVNightModeActivity.Ah(string, strZh, strZh2));
            }
        };
        liveDataF1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeActivity.Gh(lVar, obj);
            }
        });
    }
}
