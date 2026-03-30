package com.tplink.iot.devices.switches.view;

import android.view.MenuItem;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivitySwitchSetDelayOffBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devices.switches.adapter.SwitchDelayOffTimeAdapter;
import com.tplink.iot.devices.switches.viewmodel.SwitchSetDelayOffViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionStateBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import uo.x;

/* JADX INFO: compiled from: SwitchSetDelayOffActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0018\u0010\u000e\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchSetDelayOffActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySwitchSetDelayOffBinding;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "vh", "sh", "delayActionInfo", "nh", "mh", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "qh", "rh", "setupDataBinding", "initView", "subscribeToViewModel", "loadData", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "", "getLayoutId", "Lcom/tplink/iot/devices/switches/viewmodel/SwitchSetDelayOffViewModel;", "a", "Lpf0/f;", "ph", "()Lcom/tplink/iot/devices/switches/viewmodel/SwitchSetDelayOffViewModel;", "mViewModel", "Lcom/tplink/iot/devices/switches/adapter/SwitchDelayOffTimeAdapter;", "b", "oh", "()Lcom/tplink/iot/devices/switches/adapter/SwitchDelayOffTimeAdapter;", "mAdapter", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "mOriginInfo", "Lhq/a;", "d", "Lhq/a;", "mApplyOnceData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchSetDelayOffActivity extends IoTMVVMBaseActivity<ActivitySwitchSetDelayOffBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private DelayActionInfoBean mOriginInfo;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f41178e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SwitchSetDelayOffViewModel>() { // from class: com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SwitchSetDelayOffViewModel invoke() {
            SwitchSetDelayOffActivity switchSetDelayOffActivity = this.this$0;
            return (SwitchSetDelayOffViewModel) ((AndroidViewModel) new ViewModelProvider(switchSetDelayOffActivity, new IoTViewModelFactory(switchSetDelayOffActivity, switchSetDelayOffActivity.getMDeviceIdMD5())).get(SwitchSetDelayOffViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAdapter = kotlin.b.b(new yf0.a<SwitchDelayOffTimeAdapter>() { // from class: com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity$mAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SwitchDelayOffTimeAdapter invoke() {
            return new SwitchDelayOffTimeAdapter(this.this$0);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final hq.a<DelayActionInfoBean> mApplyOnceData = new hq.a<>();

    /* JADX INFO: renamed from: com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: SwitchSetDelayOffActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements yf0.l<p20.a<Integer>, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.t((SwitchSetDelayOffActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: SwitchSetDelayOffActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, SwitchSetDelayOffActivity.class, "handleSetInfoResult", "handleSetInfoResult(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((SwitchSetDelayOffActivity) this.receiver).qh(aVar);
        }
    }

    private final DelayActionInfoBean mh() {
        int iIntValue;
        boolean z11 = ph().getIsSwitchChecked().get();
        if (z11) {
            iIntValue = oh().s().intValue();
        } else {
            DelayActionInfoBean value = ph().s().getValue();
            Integer numValueOf = value != null ? Integer.valueOf(value.getTime()) : null;
            iIntValue = (numValueOf == null || numValueOf.intValue() == 0) ? oh().s().intValue() : numValueOf.intValue();
        }
        return new DelayActionInfoBean(new DelayActionStateBean(false), z11, iIntValue, null, 8, null);
    }

    private final void nh(DelayActionInfoBean delayActionInfoBean) {
        if (ph().v()) {
            FirmwareErrorStatusUtils.e(this, ph().getBaseALIoTDevice(), null, null, 12, null);
        } else {
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
            ph().z(delayActionInfoBean);
        }
    }

    private final SwitchDelayOffTimeAdapter oh() {
        return (SwitchDelayOffTimeAdapter) this.mAdapter.getValue();
    }

    private final SwitchSetDelayOffViewModel ph() {
        return (SwitchSetDelayOffViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh(p20.a<Boolean> aVar) {
        Boolean boolA;
        com.tplink.iot.Utils.extension.l.j();
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        if (!boolA.booleanValue()) {
            com.tplink.iot.Utils.extension.l.k(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity$handleSetInfoResult$1$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.finish();
                }
            });
        } else {
            x.E(getMDeviceIdMD5(), ph().s().getValue());
            finish();
        }
    }

    private final boolean rh(DelayActionInfoBean info) {
        DelayActionInfoBean delayActionInfoBean = this.mOriginInfo;
        if (delayActionInfoBean == null) {
            return false;
        }
        return !(delayActionInfoBean.getEnabled() || info.getEnabled()) || (delayActionInfoBean.getEnabled() == info.getEnabled() && delayActionInfoBean.getTime() == info.getTime());
    }

    private final void sh() {
        DelayActionInfoBean delayActionInfoBeanMh = mh();
        pf0.j jVar = null;
        if (rh(delayActionInfoBeanMh)) {
            delayActionInfoBeanMh = null;
        }
        if (delayActionInfoBeanMh != null) {
            nh(delayActionInfoBeanMh);
            jVar = pf0.j.f86523a;
        }
        if (jVar == null) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh(DelayActionInfoBean delayActionInfoBean) {
        ph().getIsSwitchChecked().set(delayActionInfoBean.getEnabled());
        oh().A(delayActionInfoBean.getTime());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41178e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41178e;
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
        return R.layout.activity_switch_set_delay_off;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.switch_delay_off_title);
        getMBinding().f29986b.setAdapter(oh());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ph().r();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        sh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().d(ph());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<p20.a<Integer>> liveDataU = ph().u();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        liveDataU.observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchSetDelayOffActivity.th(anonymousClass1, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataT = ph().t();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchSetDelayOffActivity.subscribeToViewModel$lambda$1(anonymousClass2, obj);
            }
        });
        LiveData<DelayActionInfoBean> liveDataS = ph().s();
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean) {
                invoke2(delayActionInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DelayActionInfoBean delayActionInfoBean) {
                hq.a aVar = SwitchSetDelayOffActivity.this.mApplyOnceData;
                final SwitchSetDelayOffActivity switchSetDelayOffActivity = SwitchSetDelayOffActivity.this;
                aVar.a(delayActionInfoBean, new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity.subscribeToViewModel.3.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean2) {
                        invoke2(delayActionInfoBean2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DelayActionInfoBean it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        switchSetDelayOffActivity.mOriginInfo = it;
                        switchSetDelayOffActivity.vh(it);
                    }
                });
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchSetDelayOffActivity.uh(lVar, obj);
            }
        });
    }
}
