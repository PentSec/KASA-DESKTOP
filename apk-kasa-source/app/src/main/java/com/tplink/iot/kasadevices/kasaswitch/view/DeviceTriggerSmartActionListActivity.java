package com.tplink.iot.kasadevices.kasaswitch.view;

import android.view.View;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.databinding.ActivityTriggerSmartActionListBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.kasadevices.kasaswitch.adapter.ConfiguredSmartActionAdapter;
import com.tplink.iot.kasadevices.kasaswitch.viewmodel.SmartLightingModeViewModel;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.model.DeleteSmartResult;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceTriggerSmartActionListActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\rB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/DeviceTriggerSmartActionListActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTriggerSmartActionListBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "a", "Lpf0/f;", "ih", "()Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mActionViewModel", "Lcom/tplink/iot/kasadevices/kasaswitch/viewmodel/SmartLightingModeViewModel;", "b", "jh", "()Lcom/tplink/iot/kasadevices/kasaswitch/viewmodel/SmartLightingModeViewModel;", "mSmartLightingModeViewModel", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/ConfiguredSmartActionAdapter;", "c", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/ConfiguredSmartActionAdapter;", "mAdapter", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceTriggerSmartActionListActivity extends IoTMVVMBaseActivity<ActivityTriggerSmartActionListBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ConfiguredSmartActionAdapter mAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f42896d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mActionViewModel = kotlin.b.b(new yf0.a<SmartActionViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.DeviceTriggerSmartActionListActivity$mActionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartActionViewModel invoke() {
            return (SmartActionViewModel) new ViewModelProvider(this.this$0).get(SmartActionViewModel.class);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartLightingModeViewModel = kotlin.b.b(new yf0.a<SmartLightingModeViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.DeviceTriggerSmartActionListActivity$mSmartLightingModeViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartLightingModeViewModel invoke() {
            return (SmartLightingModeViewModel) new ViewModelProvider(this.this$0).get(SmartLightingModeViewModel.class);
        }
    });

    private final SmartActionViewModel ih() {
        return (SmartActionViewModel) this.mActionViewModel.getValue();
    }

    private final SmartLightingModeViewModel jh() {
        return (SmartLightingModeViewModel) this.mSmartLightingModeViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42896d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42896d;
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
        return R.layout.activity_trigger_smart_action_list;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.configured_smart_actions);
        this.mAdapter = new ConfiguredSmartActionAdapter(this, getMDeviceIdMD5(), ih());
        RecyclerView recyclerView = getMBinding().f30310b;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.mAdapter);
        recyclerView.setNestedScrollingEnabled(true);
        getMBinding().f30309a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_add_smart) {
            startActivity(SmartActionDetailActivity.INSTANCE.f(this, 2, jh().q(TPIoTClientManager.W0(getMDeviceIdMD5())), false));
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MediatorLiveData<List<SmartInfo>> mediatorLiveDataR = jh().r();
        final yf0.l<List<? extends SmartInfo>, pf0.j> lVar = new yf0.l<List<? extends SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.DeviceTriggerSmartActionListActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends SmartInfo> list) {
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (SmartInfo smartInfo : list) {
                        if (smartInfo.getTriggerSetting().getThings() != null) {
                            Iterator<SmartThingTrigger> it = smartInfo.getTriggerSetting().getThings().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    SmartThingTrigger next = it.next();
                                    if (next.getThingName() != null && kotlin.jvm.internal.j.c(ac0.a.h(next.getThingName()), DeviceTriggerSmartActionListActivity.this.getMDeviceIdMD5())) {
                                        ThingEventParams event = next.getEvent();
                                        if (kotlin.jvm.internal.j.c("smartSingleClick", event != null ? event.getName() : null)) {
                                            arrayList.add(smartInfo);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ConfiguredSmartActionAdapter configuredSmartActionAdapter = DeviceTriggerSmartActionListActivity.this.mAdapter;
                    if (configuredSmartActionAdapter != null) {
                        configuredSmartActionAdapter.G(arrayList);
                    }
                }
            }
        };
        mediatorLiveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceTriggerSmartActionListActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        SingleLiveEvent<IoTDataWrapper<Integer>> singleLiveEventV = ih().V();
        final yf0.l<IoTDataWrapper<Integer>, pf0.j> lVar2 = new yf0.l<IoTDataWrapper<Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.DeviceTriggerSmartActionListActivity.subscribeToViewModel.2

            /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.DeviceTriggerSmartActionListActivity$subscribeToViewModel$2$a */
            /* JADX INFO: compiled from: DeviceTriggerSmartActionListActivity.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f42897a;

                static {
                    int[] iArr = new int[DeleteSmartResult.values().length];
                    try {
                        iArr[DeleteSmartResult.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[DeleteSmartResult.FAILURE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[DeleteSmartResult.ERROR_DEVICE_OFFLINE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f42897a = iArr;
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTDataWrapper<Integer> ioTDataWrapper) {
                invoke2(ioTDataWrapper);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTDataWrapper<Integer> ioTDataWrapper) {
                com.tplink.libbaseui.base.utils.f0.j();
                int i11 = a.f42897a[ay.a.a(ioTDataWrapper).ordinal()];
                if (i11 == 1) {
                    zo.a.t();
                } else if (i11 == 2) {
                    com.tplink.iot.view.smart.utils.h.B(DeviceTriggerSmartActionListActivity.this);
                } else {
                    if (i11 != 3) {
                        return;
                    }
                    LocalSmartUtils.c(DeviceTriggerSmartActionListActivity.this);
                }
            }
        };
        singleLiveEventV.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceTriggerSmartActionListActivity.kh(lVar2, obj);
            }
        });
    }
}
