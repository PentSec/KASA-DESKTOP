package com.tplink.iot.kasadevices.kasatrv.view.setting;

import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.ActivityKasaTrvSetBoostTemperatureBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostSettingHelpDialogFragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: KasaTRVBoostTemperatureActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u001b\u0010\u0017\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR!\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010$R!\u0010)\u001a\b\u0012\u0004\u0012\u00020&0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010$R\u0016\u0010,\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+¨\u00061"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/setting/KasaTRVBoostTemperatureActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSetBoostTemperatureBinding;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "vh", "uh", "", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "Landroid/view/View;", "v", "onClick", "a", "Lpf0/f;", "th", "()Landroid/widget/RadioGroup;", "radioGroup", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "b", "rh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "mSaveActionTv", "", "d", "qh", "()Ljava/util/List;", "durationList", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton;", "e", "sh", "radioButtonList", "f", "I", "initValue", "g", "realTimeValue", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVBoostTemperatureActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSetBoostTemperatureBinding> implements RadioGroup.OnCheckedChangeListener, View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView mSaveActionTv;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f44044i = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radioGroup = kotlin.b.b(new yf0.a<RadioGroup>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity$radioGroup$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RadioGroup invoke() {
            return this.this$0.getMBinding().f27766a;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVBoostTemperatureActivity kasaTRVBoostTemperatureActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVBoostTemperatureActivity, new IoTViewModelFactory(kasaTRVBoostTemperatureActivity, kasaTRVBoostTemperatureActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f durationList = kotlin.b.b(new yf0.a<List<? extends Integer>>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity$durationList$2
        @Override // yf0.a
        public final List<? extends Integer> invoke() {
            return kotlin.collections.r.l(600, 1200, 1800, 2700, 3600, 7200);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radioButtonList = kotlin.b.b(new yf0.a<List<? extends TPRadioButton>>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity$radioButtonList$2
        {
            super(0);
        }

        @Override // yf0.a
        public final List<? extends TPRadioButton> invoke() {
            return kotlin.collections.r.l(this.this$0.getMBinding().f27767b, this.this$0.getMBinding().f27769d, this.this$0.getMBinding().f27770e, this.this$0.getMBinding().f27771f, this.this$0.getMBinding().f27772g, this.this$0.getMBinding().f27768c);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int initValue = 1800;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int realTimeValue = 1800;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity$onClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVBoostTemperatureActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity$onClick$1", f = "KasaTRVBoostTemperatureActivity.kt", l = {112}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements yf0.p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
        int label;

        AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return KasaTRVBoostTemperatureActivity.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    pf0.g.b(obj);
                    com.tplink.iot.Utils.extension.l.x(KasaTRVBoostTemperatureActivity.this, null, 1, null);
                    TRVSettingsViewModel tRVSettingsViewModelRh = KasaTRVBoostTemperatureActivity.this.rh();
                    int i12 = KasaTRVBoostTemperatureActivity.this.realTimeValue;
                    this.label = 1;
                    if (tRVSettingsViewModelRh.X2(i12, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pf0.g.b(obj);
                }
                com.tplink.iot.Utils.extension.l.j();
                KasaTRVBoostTemperatureActivity.this.finish();
            } catch (Exception unused) {
                com.tplink.iot.Utils.extension.l.l(KasaTRVBoostTemperatureActivity.this, null, 1, null);
            }
            return pf0.j.f86523a;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
        }
    }

    private final List<Integer> qh() {
        return (List) this.durationList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVSettingsViewModel rh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final List<TPRadioButton> sh() {
        return (List) this.radioButtonList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final RadioGroup th() {
        return (RadioGroup) this.radioGroup.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uh() {
        th().check(sh().get(qh().indexOf(Integer.valueOf(this.initValue))).getId());
    }

    private final void vh() {
        int i11 = 0;
        for (Object obj : sh()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            ((TPRadioButton) obj).setText(es.n.h(qh().get(i11).intValue()));
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(KasaTRVBoostTemperatureActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BoostSettingHelpDialogFragment boostSettingHelpDialogFragment = new BoostSettingHelpDialogFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        boostSettingHelpDialogFragment.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44044i.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44044i;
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
        return R.layout.activity_kasa_trv_set_boost_temperature;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.mSaveActionTv = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = getMBinding().f27774k;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.boost_guide_content);
        kotlin.jvm.internal.j.g(string, "getString(R.string.boost_guide_content)");
        String str = String.format(string, Arrays.copyOf(new Object[]{30}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textView2.setText(str);
        TextView textView3 = getMBinding().f27775o;
        SpannableString spannableString = new SpannableString(getString(R.string.how_to_start_boost));
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        textView3.setText(spannableString);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVBoostTemperatureActivity.wh(this.f44066a, view);
            }
        });
        th().setOnCheckedChangeListener(this);
        vh();
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        Iterator<TPRadioButton> it = sh().iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            } else {
                if (it.next().getId() == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        rh().Y2(qh().get(i12).intValue());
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
        LiveData<Integer> liveDataM1 = rh().m1();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity.subscribeToViewModel.1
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
                KasaTRVBoostTemperatureActivity kasaTRVBoostTemperatureActivity = KasaTRVBoostTemperatureActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVBoostTemperatureActivity.initValue = it.intValue();
                KasaTRVBoostTemperatureActivity.this.uh();
            }
        };
        liveDataM1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVBoostTemperatureActivity.xh(lVar, obj);
            }
        });
        LiveData<Integer> liveDataL1 = rh().l1();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity.subscribeToViewModel.2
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
                KasaTRVBoostTemperatureActivity kasaTRVBoostTemperatureActivity = KasaTRVBoostTemperatureActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVBoostTemperatureActivity.realTimeValue = it.intValue();
                TextView textView = KasaTRVBoostTemperatureActivity.this.mSaveActionTv;
                if (textView != null) {
                    boolean z11 = it.intValue() != KasaTRVBoostTemperatureActivity.this.initValue;
                    textView.setEnabled(z11);
                    textView.setAlpha(z11 ? 1.0f : 0.5f);
                }
            }
        };
        liveDataL1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVBoostTemperatureActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
    }
}
