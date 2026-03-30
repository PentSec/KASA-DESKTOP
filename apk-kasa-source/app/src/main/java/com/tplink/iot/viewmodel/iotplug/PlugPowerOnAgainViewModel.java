package com.tplink.iot.viewmodel.iotplug;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlugPowerOnAgainViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/viewmodel/iotplug/PlugPowerOnAgainViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/enumerate/EnumPowerOnState;", "powerOnState", "Lpf0/j;", "D", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "a", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "mPlugRepository", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "", "b", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "C", "()Lcom/tplink/libcloud/utils/SingleLiveEvent;", "powerOnStateSetEvent", "Landroidx/lifecycle/LiveData;", "B", "()Landroidx/lifecycle/LiveData;", "powerOnStateLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PlugPowerOnAgainViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractThingRepository mPlugRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> powerOnStateSetEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlugPowerOnAgainViewModel(Application application, ThingContext iotDeviceContext) {
        AbstractThingRepository abstractThingRepository;
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        if (iotDeviceContext.isTapoPowerStripChildDevice()) {
            com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarA = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.j(iotDeviceContext).a(iotDeviceContext, PowerStripRepository.class);
            kotlin.jvm.internal.j.g(bVarA, "of(\n            iotDevic…ipRepository::class.java)");
            abstractThingRepository = (AbstractThingRepository) bVarA;
        } else if (iotDeviceContext.isWiFiSwitchDevice()) {
            com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarA2 = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.j(iotDeviceContext).a(iotDeviceContext, WiFiSwitchRepository.class);
            kotlin.jvm.internal.j.g(bVarA2, "of(iotDeviceContext)\n   …chRepository::class.java)");
            abstractThingRepository = (AbstractThingRepository) bVarA2;
        } else {
            com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarA3 = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.j(iotDeviceContext).a(iotDeviceContext, PlugRepository.class);
            kotlin.jvm.internal.j.g(bVarA3, "of(iotDeviceContext)\n   …ugRepository::class.java)");
            abstractThingRepository = (AbstractThingRepository) bVarA3;
        }
        this.mPlugRepository = abstractThingRepository;
        this.powerOnStateSetEvent = new SingleLiveEvent<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumPowerOnState A(IoTPowerStripDevice ioTPowerStripDevice) {
        DefaultStatesBean defaultStates;
        if (ioTPowerStripDevice != null && (defaultStates = ioTPowerStripDevice.getDefaultStates()) != null) {
            EnumPowerOnState enumPowerOnState = (kotlin.jvm.internal.j.c(defaultStates.getType(), "last_states") || defaultStates.getLightState() == null) ? EnumPowerOnState.LAST_STATES : defaultStates.getLightState().isOn() ? EnumPowerOnState.ALWAYS_ON : EnumPowerOnState.ALWAYS_OFF;
            if (enumPowerOnState != null) {
                return enumPowerOnState;
            }
        }
        return EnumPowerOnState.LAST_STATES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(PlugPowerOnAgainViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.powerOnStateSetEvent.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(PlugPowerOnAgainViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.powerOnStateSetEvent.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(PlugPowerOnAgainViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.powerOnStateSetEvent.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumPowerOnState y(IoTPlugDevice ioTPlugDevice) {
        DefaultStatesBean defaultStates;
        if (ioTPlugDevice != null && (defaultStates = ioTPlugDevice.getDefaultStates()) != null) {
            EnumPowerOnState enumPowerOnState = (kotlin.jvm.internal.j.c(defaultStates.getType(), "last_states") || defaultStates.getLightState() == null) ? EnumPowerOnState.LAST_STATES : defaultStates.getLightState().isOn() ? EnumPowerOnState.ALWAYS_ON : EnumPowerOnState.ALWAYS_OFF;
            if (enumPowerOnState != null) {
                return enumPowerOnState;
            }
        }
        return EnumPowerOnState.LAST_STATES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumPowerOnState z(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        DefaultStatesBean defaultStates;
        if (ioTWiFiSwitchDevice != null && (defaultStates = ioTWiFiSwitchDevice.getDefaultStates()) != null) {
            EnumPowerOnState enumPowerOnState = (kotlin.jvm.internal.j.c(defaultStates.getType(), "last_states") || defaultStates.getLightState() == null) ? EnumPowerOnState.LAST_STATES : defaultStates.getLightState().isOn() ? EnumPowerOnState.ALWAYS_ON : EnumPowerOnState.ALWAYS_OFF;
            if (enumPowerOnState != null) {
                return enumPowerOnState;
            }
        }
        return EnumPowerOnState.LAST_STATES;
    }

    public final LiveData<EnumPowerOnState> B() {
        AbstractThingRepository abstractThingRepository = this.mPlugRepository;
        if (abstractThingRepository instanceof PlugRepository) {
            LiveData<EnumPowerOnState> map = Transformations.map(((PlugRepository) abstractThingRepository).x2(), new Function() { // from class: com.tplink.iot.viewmodel.iotplug.m
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return PlugPowerOnAgainViewModel.y((IoTPlugDevice) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(mPlugRepository.devi…LAST_STATES\n            }");
            return map;
        }
        if (abstractThingRepository instanceof WiFiSwitchRepository) {
            LiveData<EnumPowerOnState> map2 = Transformations.map(((WiFiSwitchRepository) abstractThingRepository).f3(), new Function() { // from class: com.tplink.iot.viewmodel.iotplug.n
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return PlugPowerOnAgainViewModel.z((IoTWiFiSwitchDevice) obj);
                }
            });
            kotlin.jvm.internal.j.g(map2, "map(mPlugRepository.getD…LAST_STATES\n            }");
            return map2;
        }
        if (!(abstractThingRepository instanceof PowerStripRepository)) {
            return new MutableLiveData(EnumPowerOnState.LAST_STATES);
        }
        LiveData<EnumPowerOnState> map3 = Transformations.map(((PowerStripRepository) abstractThingRepository).H1(), new Function() { // from class: com.tplink.iot.viewmodel.iotplug.o
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PlugPowerOnAgainViewModel.A((IoTPowerStripDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(mPlugRepository.devi…LAST_STATES\n            }");
        return map3;
    }

    public final SingleLiveEvent<Boolean> C() {
        return this.powerOnStateSetEvent;
    }

    public final void D(EnumPowerOnState powerOnState) {
        kotlin.jvm.internal.j.h(powerOnState, "powerOnState");
        DefaultStatesBean defaultStatesBean = new DefaultStatesBean();
        defaultStatesBean.setType(powerOnState.getType());
        if (kotlin.jvm.internal.j.c(powerOnState.getType(), "custom")) {
            LightStateBean lightStateBean = new LightStateBean();
            lightStateBean.setOn(powerOnState == EnumPowerOnState.ALWAYS_ON);
            defaultStatesBean.setLightState(lightStateBean);
        }
        qb0.a.j("setPowerOnState: " + xc0.b.k(defaultStatesBean));
        AbstractThingRepository abstractThingRepository = this.mPlugRepository;
        if (abstractThingRepository instanceof PlugRepository) {
            ze0.a aVarU = ((PlugRepository) abstractThingRepository).G3(defaultStatesBean).u(bf0.a.a());
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iotplug.PlugPowerOnAgainViewModel$setPowerOnState$1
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
                    this.this$0.C().setValue(Boolean.FALSE);
                }
            };
            aVarU.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.p
                @Override // df0.g
                public final void accept(Object obj) {
                    PlugPowerOnAgainViewModel.I(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.q
                @Override // df0.a
                public final void run() {
                    PlugPowerOnAgainViewModel.J(this.f58883a);
                }
            }).C();
        } else if (abstractThingRepository instanceof WiFiSwitchRepository) {
            ze0.a aVarU2 = ((WiFiSwitchRepository) abstractThingRepository).M3(defaultStatesBean).u(bf0.a.a());
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iotplug.PlugPowerOnAgainViewModel$setPowerOnState$3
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
                    this.this$0.C().setValue(Boolean.FALSE);
                }
            };
            aVarU2.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.r
                @Override // df0.g
                public final void accept(Object obj) {
                    PlugPowerOnAgainViewModel.E(lVar2, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.s
                @Override // df0.a
                public final void run() {
                    PlugPowerOnAgainViewModel.F(this.f58885a);
                }
            }).C();
        } else {
            kotlin.jvm.internal.j.f(abstractThingRepository, "null cannot be cast to non-null type com.tplink.libtapoiotapi.repository.parent.PowerStripRepository");
            ze0.a aVarU3 = ((PowerStripRepository) abstractThingRepository).Q1(defaultStatesBean).u(bf0.a.a());
            final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iotplug.PlugPowerOnAgainViewModel$setPowerOnState$5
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
                    this.this$0.C().setValue(Boolean.FALSE);
                }
            };
            aVarU3.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.t
                @Override // df0.g
                public final void accept(Object obj) {
                    PlugPowerOnAgainViewModel.G(lVar3, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.u
                @Override // df0.a
                public final void run() {
                    PlugPowerOnAgainViewModel.H(this.f58887a);
                }
            }).C();
        }
    }
}
