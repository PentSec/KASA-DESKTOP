package com.tplink.iot.kasadevices.tapoplug.view.autooff;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityAutoOffKasaUiBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.autooff.AutoOffViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.HourMinPickerView;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import pf0.j;
import uo.t;
import yf0.l;

/* JADX INFO: compiled from: AutoOffActivityKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b(\u0010)J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0014J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001bR\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/autooff/AutoOffActivityKasaUi;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityAutoOffKasaUiBinding;", "Lcom/tplink/libbaseui/base/widget/HourMinPickerView$a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "it", "Lpf0/j;", "th", "", "minutes", "qh", "", "nh", "getLayoutId", "initData", "loadData", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "initView", "subscribeToViewModel", "onDestroy", "H8", "a", "I", "delayMin", "b", "Landroid/view/MenuItem;", "mMenuSave", "c", "selectDelayTime", "Lcom/tplink/iot/devicefeature/autooff/AutoOffViewModel;", "d", "Lpf0/f;", "mh", "()Lcom/tplink/iot/devicefeature/autooff/AutoOffViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffActivityKasaUi extends IoTMVVMBaseActivity<ActivityAutoOffKasaUiBinding> implements HourMinPickerView.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mMenuSave;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44987e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int delayMin = 120;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int selectDelayTime = 120;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<AutoOffViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffActivityKasaUi$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AutoOffViewModel invoke() {
            AutoOffActivityKasaUi autoOffActivityKasaUi = this.this$0;
            return (AutoOffViewModel) ((AndroidViewModel) new ViewModelProvider(autoOffActivityKasaUi, new IoTViewModelFactory(autoOffActivityKasaUi, autoOffActivityKasaUi.getMDeviceIdMD5())).get(AutoOffViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffActivityKasaUi$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoOffActivityKasaUi.kt */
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
            RxJavaTransformersKt.t((AutoOffActivityKasaUi) this.receiver, aVar, null, null, 6, null);
        }
    }

    private final AutoOffViewModel mh() {
        return (AutoOffViewModel) this.mViewModel.getValue();
    }

    private final boolean nh() {
        if (mh().B() == null) {
            return true;
        }
        AutoOffConfig autoOffConfigB = mh().B();
        return ((autoOffConfigB != null && autoOffConfigB.getEnable() == getMBinding().f25644c.isChecked()) && this.delayMin == this.selectDelayTime) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(AutoOffActivityKasaUi this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            MenuItem menuItem = this$0.mMenuSave;
            if (menuItem != null) {
                menuItem.setEnabled(this$0.nh());
            }
            this$0.mh().getIsDelayMinVisible().set(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(ActivityAutoOffKasaUiBinding this_run, AutoOffActivityKasaUi this$0) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_run.f25643b.setTimeInMinutes(this$0.delayMin);
    }

    private final void qh(int i11) {
        String strA = to.a.a(this, i11);
        ((ActivityAutoOffKasaUiBinding) getMBinding()).f25642a.setText(strA);
        ((ActivityAutoOffKasaUiBinding) getMBinding()).f25645d.setText(getString(R.string.auto_off_delay_hint, strA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void th(AutoOffConfig autoOffConfig) {
        ActivityAutoOffKasaUiBinding mBinding = getMBinding();
        mBinding.f25643b.setTimeInMinutes(this.delayMin);
        mBinding.f25644c.setChecked(autoOffConfig.getEnable());
        mh().getIsDelayMinVisible().set(autoOffConfig.getEnable());
        qh(this.delayMin);
    }

    @Override // com.tplink.libbaseui.base.widget.HourMinPickerView.a
    public void H8(int i11) {
        this.selectDelayTime = i11;
        qh(i11);
        MenuItem menuItem = this.mMenuSave;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(nh());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44987e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44987e;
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
        return R.layout.activity_auto_off_kasa_ui;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.delayMin = mh().w();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.auto_off_title);
        final ActivityAutoOffKasaUiBinding mBinding = getMBinding();
        mBinding.d(mh());
        mBinding.f25644c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AutoOffActivityKasaUi.oh(this.f44999a, compoundButton, z11);
            }
        });
        mBinding.f25643b.setMinimumMinutes(1);
        mBinding.f25643b.setDefaultMinutes(120);
        mBinding.f25643b.post(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.e
            @Override // java.lang.Runnable
            public final void run() {
                AutoOffActivityKasaUi.ph(mBinding, this);
            }
        });
        mBinding.f25643b.setOnTimeChangeListener(this);
        mBinding.f25643b.d(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        mh().u();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.mMenuSave = menuItemFindItem;
        if (menuItemFindItem != null) {
            menuItemFindItem.setEnabled(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        AutoOffConfig autoOffConfigB = mh().B();
        t.a(getMDeviceIdMD5(), autoOffConfigB != null ? Boolean.valueOf(autoOffConfigB.getEnable()) : null, autoOffConfigB != null ? Integer.valueOf(autoOffConfigB.getDelayMin()) : null);
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            int i11 = 120;
            int timeInMinutes = getMBinding().f25644c.isChecked() ? getMBinding().f25643b.getTimeInMinutes() : 120;
            this.selectDelayTime = timeInMinutes;
            if (timeInMinutes == 0) {
                qh(120);
            } else {
                i11 = timeInMinutes;
            }
            this.selectDelayTime = i11;
            mh().G(getMBinding().f25644c.isChecked(), this.selectDelayTime);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataC = mh().C();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        mutableLiveDataC.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoOffActivityKasaUi.rh(anonymousClass1, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataE = mh().E();
        final l<p20.a<Integer>, j> lVar = new l<p20.a<Integer>, j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffActivityKasaUi.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                final AutoOffActivityKasaUi autoOffActivityKasaUi = AutoOffActivityKasaUi.this;
                RxJavaTransformersKt.s(autoOffActivityKasaUi, aVar, new yf0.a<j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffActivityKasaUi.subscribeToViewModel.2.1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ j invoke() {
                        invoke2();
                        return j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        autoOffActivityKasaUi.finish();
                    }
                }, null);
            }
        };
        mutableLiveDataE.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoOffActivityKasaUi.sh(lVar, obj);
            }
        });
        LiveData<AutoOffConfig> liveDataV = mh().v();
        final l<AutoOffConfig, j> lVar2 = new l<AutoOffConfig, j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffActivityKasaUi.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(AutoOffConfig autoOffConfig) {
                invoke2(autoOffConfig);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutoOffConfig autoOffConfig) {
                if (autoOffConfig != null) {
                    AutoOffActivityKasaUi autoOffActivityKasaUi = AutoOffActivityKasaUi.this;
                    autoOffActivityKasaUi.delayMin = autoOffConfig.getDelayMin() == 0 ? 120 : autoOffConfig.getDelayMin();
                    autoOffActivityKasaUi.th(autoOffConfig);
                }
            }
        };
        liveDataV.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoOffActivityKasaUi.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
    }
}
