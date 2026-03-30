package com.tplink.iot.devices.sensor.view;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivitySensorSetReportIntervalBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devices.sensor.view.SelectReportIntervalFragment;
import com.tplink.iot.devices.sensor.viewmodel.SensorSetReportIntervalViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: SensorSetReportIntervalActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorSetReportIntervalActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySensorSetReportIntervalBinding;", "Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment$a;", "Lpf0/j;", "oh", "", "getLayoutId", "initView", "loadData", "subscribeToViewModel", "interval", "Lg", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetReportIntervalViewModel;", "a", "Lpf0/f;", "mh", "()Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetReportIntervalViewModel;", "mViewModel", "Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment;", "b", "Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment;", "mSelectReportIntervalFragment", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorSetReportIntervalActivity extends IoTMVVMBaseActivity<ActivitySensorSetReportIntervalBinding> implements SelectReportIntervalFragment.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SelectReportIntervalFragment mSelectReportIntervalFragment;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f40946c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SensorSetReportIntervalViewModel>() { // from class: com.tplink.iot.devices.sensor.view.SensorSetReportIntervalActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SensorSetReportIntervalViewModel invoke() {
            SensorSetReportIntervalActivity sensorSetReportIntervalActivity = this.this$0;
            return (SensorSetReportIntervalViewModel) ((AndroidViewModel) new ViewModelProvider(sensorSetReportIntervalActivity, new IoTViewModelFactory(sensorSetReportIntervalActivity, sensorSetReportIntervalActivity.getMDeviceIdMD5())).get(SensorSetReportIntervalViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.sensor.view.SensorSetReportIntervalActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: SensorSetReportIntervalActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements yf0.l<p20.a<Integer>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.t((SensorSetReportIntervalActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    public static final /* synthetic */ ActivitySensorSetReportIntervalBinding ih(SensorSetReportIntervalActivity sensorSetReportIntervalActivity) {
        return sensorSetReportIntervalActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SensorSetReportIntervalViewModel mh() {
        return (SensorSetReportIntervalViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(SensorSetReportIntervalActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oh();
    }

    private final void oh() {
        SelectReportIntervalFragment selectReportIntervalFragmentA = SelectReportIntervalFragment.INSTANCE.a(getMDeviceIdMD5());
        selectReportIntervalFragmentA.sd(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        selectReportIntervalFragmentA.showSingle(supportFragmentManager);
        this.mSelectReportIntervalFragment = selectReportIntervalFragmentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    @Override // com.tplink.iot.devices.sensor.view.SelectReportIntervalFragment.a
    public void Lg(int i11) {
        if (mh().p()) {
            FirmwareErrorStatusUtils.e(this, mh().getBaseALIoTDevice(), null, null, 12, null);
        } else {
            mh().u(i11);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40946c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40946c;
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
        return R.layout.activity_sensor_set_report_interval;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.sensor_report_interval_title);
        getMBinding().f29731a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SensorSetReportIntervalActivity.nh(this.f40994a, view);
            }
        });
        getMBinding().f29731a.setItemInfoColor(getResources().getColor(R.color.common_iot_main_blue));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        mh().r();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<Integer> liveDataS = mh().s();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorSetReportIntervalActivity.subscribeToViewModel.1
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
                    SensorSetReportIntervalActivity sensorSetReportIntervalActivity = SensorSetReportIntervalActivity.this;
                    int iIntValue = num.intValue();
                    SensorSetReportIntervalActivity.ih(sensorSetReportIntervalActivity).f29731a.setItemInfo(sensorSetReportIntervalActivity.getString(e00.a.k(Integer.valueOf(iIntValue)), Integer.valueOf(iIntValue)));
                }
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorSetReportIntervalActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataQ = mh().q();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        mutableLiveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorSetReportIntervalActivity.ph(anonymousClass2, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataT = mh().t();
        final yf0.l<p20.a<Integer>, pf0.j> lVar2 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorSetReportIntervalActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                final SensorSetReportIntervalActivity sensorSetReportIntervalActivity = SensorSetReportIntervalActivity.this;
                RxJavaTransformersKt.t(sensorSetReportIntervalActivity, aVar, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorSetReportIntervalActivity.subscribeToViewModel.3.1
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
                        SelectReportIntervalFragment selectReportIntervalFragment = sensorSetReportIntervalActivity.mSelectReportIntervalFragment;
                        if (selectReportIntervalFragment != null) {
                            selectReportIntervalFragment.dismissAllowingStateLoss();
                        }
                        uo.x.C(sensorSetReportIntervalActivity.getMDeviceIdMD5(), sensorSetReportIntervalActivity.mh().s().getValue());
                    }
                }, null, 4, null);
            }
        };
        mutableLiveDataT.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorSetReportIntervalActivity.qh(lVar2, obj);
            }
        });
    }
}
