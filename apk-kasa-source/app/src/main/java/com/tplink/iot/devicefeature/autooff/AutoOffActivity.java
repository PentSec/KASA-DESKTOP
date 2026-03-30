package com.tplink.iot.devicefeature.autooff;

import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityAutoOffBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.timepicker.HourMinuteTimePickerDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import pf0.j;
import uo.t;
import yf0.l;

/* JADX INFO: compiled from: AutoOffActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/devicefeature/autooff/AutoOffActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityAutoOffBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog$a;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "kh", "lh", "", "getLayoutId", "initView", "subscribeToViewModel", "loadData", "Landroid/view/View;", "v", "onClick", "minutes", "W8", "onDestroy", "Lcom/tplink/iot/devicefeature/autooff/AutoOffViewModel;", "a", "Lpf0/f;", "ih", "()Lcom/tplink/iot/devicefeature/autooff/AutoOffViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffActivity extends IoTMVVMBaseActivity<ActivityAutoOffBinding> implements View.OnClickListener, HourMinuteTimePickerDialog.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f39298b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<AutoOffViewModel>() { // from class: com.tplink.iot.devicefeature.autooff.AutoOffActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AutoOffViewModel invoke() {
            AutoOffActivity autoOffActivity = this.this$0;
            return (AutoOffViewModel) ((AndroidViewModel) new ViewModelProvider(autoOffActivity, new IoTViewModelFactory(autoOffActivity, autoOffActivity.getMDeviceIdMD5())).get(AutoOffViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.autooff.AutoOffActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoOffActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements l<p20.a<Integer>, j> {
        AnonymousClass1(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.t((AutoOffActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.autooff.AutoOffActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: AutoOffActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements l<p20.a<Integer>, j> {
        AnonymousClass2(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.t((AutoOffActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    private final AutoOffViewModel ih() {
        return (AutoOffViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(AutoOffActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.kh(z11);
        }
    }

    private final void kh(boolean z11) {
        ih().getIsDelayMinVisible().set(z11);
        ih().I(z11);
    }

    private final void lh() {
        HourMinuteTimePickerDialog hourMinuteTimePickerDialogA = HourMinuteTimePickerDialog.INSTANCE.a(ih().w(), 1, 120, this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        hourMinuteTimePickerDialogA.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.timepicker.HourMinuteTimePickerDialog.a
    public void W8(int i11) {
        ih().H(i11);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39298b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39298b;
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
        return R.layout.activity_auto_off;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.auto_off_title);
        ActivityAutoOffBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.e(ih());
        mBinding.f25632c.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devicefeature.autooff.c
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                AutoOffActivity.jh(this.f39343a, compoundButton, z11, z12);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ih().u();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        if (v11.getId() == R.id.item_delay_min) {
            lh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        AutoOffConfig autoOffConfigB = ih().B();
        t.a(getMDeviceIdMD5(), autoOffConfigB != null ? Boolean.valueOf(autoOffConfigB.getEnable()) : null, autoOffConfigB != null ? Integer.valueOf(autoOffConfigB.getDelayMin()) : null);
        super.onDestroy();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataC = ih().C();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        mutableLiveDataC.observe(this, new Observer() { // from class: com.tplink.iot.devicefeature.autooff.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoOffActivity.mh(anonymousClass1, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataE = ih().E();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        mutableLiveDataE.observe(this, new Observer() { // from class: com.tplink.iot.devicefeature.autooff.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoOffActivity.nh(anonymousClass2, obj);
            }
        });
    }
}
