package com.tplink.iot.kasadevices.kasatrv.view.setting;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityKasaTrvSetHoldTemperatureBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: KasaTRVHoldTemperatureActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b1\u00102J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J \u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0016J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R!\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-¨\u00063"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/setting/KasaTRVHoldTemperatureActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSetHoldTemperatureBinding;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Landroid/view/View$OnClickListener;", "", "", "sh", "Lpf0/j;", "wh", "yh", "buttonId", "", "isChecked", "vh", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/widget/CompoundButton;", "button", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "v", "onClick", "Landroid/widget/RadioGroup;", "a", "Lpf0/f;", "uh", "()Landroid/widget/RadioGroup;", "radioGroup", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "b", "th", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "mSaveActionTv", "d", "rh", "()Ljava/util/List;", "durationList", "e", "I", "initValue", "f", "realTimeValue", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVHoldTemperatureActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSetHoldTemperatureBinding> implements TPRadioButton.a, View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView mSaveActionTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f44051g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radioGroup = kotlin.b.b(new yf0.a<RadioGroup>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity$radioGroup$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RadioGroup invoke() {
            return this.this$0.getMBinding().f27799d;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVHoldTemperatureActivity kasaTRVHoldTemperatureActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVHoldTemperatureActivity, new IoTViewModelFactory(kasaTRVHoldTemperatureActivity, kasaTRVHoldTemperatureActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f durationList = kotlin.b.b(new yf0.a<List<Integer>>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity$durationList$2
        {
            super(0);
        }

        @Override // yf0.a
        public final List<Integer> invoke() {
            return this.this$0.sh();
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int initValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int realTimeValue = this.initValue;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity$onClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVHoldTemperatureActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity$onClick$1", f = "KasaTRVHoldTemperatureActivity.kt", l = {BR.openQuestion1}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements yf0.p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
        int label;

        AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return KasaTRVHoldTemperatureActivity.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    pf0.g.b(obj);
                    com.tplink.iot.Utils.extension.l.x(KasaTRVHoldTemperatureActivity.this, null, 1, null);
                    TRVSettingsViewModel tRVSettingsViewModelTh = KasaTRVHoldTemperatureActivity.this.th();
                    int i12 = KasaTRVHoldTemperatureActivity.this.realTimeValue;
                    this.label = 1;
                    if (tRVSettingsViewModelTh.Z2(i12, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pf0.g.b(obj);
                }
                com.tplink.iot.Utils.extension.l.j();
                KasaTRVHoldTemperatureActivity.this.finish();
            } catch (Exception unused) {
                com.tplink.iot.Utils.extension.l.l(KasaTRVHoldTemperatureActivity.this, null, 1, null);
            }
            return pf0.j.f86523a;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final List<Integer> rh() {
        return (List) this.durationList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> sh() {
        ArrayList arrayList = new ArrayList();
        int i11 = 5;
        int iB = tf0.c.b(5, 60, 5);
        if (5 <= iB) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == iB) {
                    break;
                }
                i11 += 5;
            }
        }
        int i12 = 75;
        int iB2 = tf0.c.b(75, 180, 15);
        if (75 <= iB2) {
            while (true) {
                arrayList.add(Integer.valueOf(i12));
                if (i12 == iB2) {
                    break;
                }
                i12 += 15;
            }
        }
        int i13 = BR.turnOnMFAClickListener;
        int iB3 = tf0.c.b(BR.turnOnMFAClickListener, 300, 30);
        if (210 <= iB3) {
            while (true) {
                arrayList.add(Integer.valueOf(i13));
                if (i13 == iB3) {
                    break;
                }
                i13 += 30;
            }
        }
        int i14 = 360;
        int iB4 = tf0.c.b(360, 720, 60);
        if (360 <= iB4) {
            while (true) {
                arrayList.add(Integer.valueOf(i14));
                if (i14 == iB4) {
                    break;
                }
                i14 += 60;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVSettingsViewModel th() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final RadioGroup uh() {
        return (RadioGroup) this.radioGroup.getValue();
    }

    private final void vh(int i11, boolean z11) {
        if (i11 == R.id.set_time_sensor) {
            getMBinding().f27798c.setVisibility(z11 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wh() {
        RadioGroup radioGroupUh = uh();
        int i11 = this.initValue;
        radioGroupUh.check(i11 != 0 ? i11 != 999 ? getMBinding().f27800e.getId() : getMBinding().f27796a.getId() : getMBinding().f27797b.getId());
        if (rh().contains(Integer.valueOf(this.initValue))) {
            getMBinding().f27798c.setValue(rh().indexOf(Integer.valueOf(this.initValue)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(KasaTRVHoldTemperatureActivity this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th().a3(this$0.rh().get(i12).intValue());
    }

    private final void yh() {
        getMBinding().f27797b.setOnCheckedChangeListener(this);
        getMBinding().f27800e.setOnCheckedChangeListener(this);
        getMBinding().f27796a.setOnCheckedChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton button, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(button, "button");
        vh(button.getId(), z11);
        if (z12 && z11) {
            int id2 = button.getId();
            if (id2 == R.id.manually_resume_sensor) {
                th().a3(999);
            } else if (id2 == R.id.next_schedule_sensor) {
                th().a3(0);
            } else {
                if (id2 != R.id.set_time_sensor) {
                    return;
                }
                th().a3(rh().get(getMBinding().f27798c.getValue()).intValue());
            }
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44051g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44051g;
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
        return R.layout.activity_kasa_trv_set_hold_temperature;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.mSaveActionTv = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        yh();
        NumberPickerView numberPickerView = getMBinding().f27798c;
        List<Integer> listRh = rh();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listRh, 10));
        Iterator<T> it = listRh.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        numberPickerView.S((String[]) arrayList.toArray(new String[0]));
        numberPickerView.setHintText(getString(R.string.unit_minutes2));
        numberPickerView.setWrapSelectorWheel(false);
        numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.t
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                KasaTRVHoldTemperatureActivity.xh(this.f44069a, numberPickerView2, i11, i12);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.text_nav_action) {
            z11 = true;
        }
        if (z11) {
            kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<Integer> liveDataZ1 = th().z1();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                KasaTRVHoldTemperatureActivity kasaTRVHoldTemperatureActivity = KasaTRVHoldTemperatureActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVHoldTemperatureActivity.initValue = it.intValue();
                KasaTRVHoldTemperatureActivity.this.wh();
            }
        };
        liveDataZ1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVHoldTemperatureActivity.zh(lVar, obj);
            }
        });
        LiveData<Integer> liveDataX1 = th().x1();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                KasaTRVHoldTemperatureActivity kasaTRVHoldTemperatureActivity = KasaTRVHoldTemperatureActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVHoldTemperatureActivity.realTimeValue = it.intValue();
                TextView textView = KasaTRVHoldTemperatureActivity.this.mSaveActionTv;
                if (textView != null) {
                    boolean z11 = it.intValue() != KasaTRVHoldTemperatureActivity.this.initValue;
                    textView.setEnabled(z11);
                    textView.setAlpha(z11 ? 1.0f : 0.5f);
                }
            }
        };
        liveDataX1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVHoldTemperatureActivity.Ah(lVar2, obj);
            }
        });
    }
}
