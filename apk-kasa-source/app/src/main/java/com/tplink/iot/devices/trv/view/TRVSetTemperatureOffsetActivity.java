package com.tplink.iot.devices.trv.view;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.LayoutTrvOneSelectSettingsBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: TRVSetTemperatureOffsetActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetTemperatureOffsetActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/LayoutTrvOneSelectSettingsBinding;", "Lpf0/j;", "uh", "", "offset", "qh", "wh", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "oh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "b", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "c", "I", "mTempOffset", "Lcom/tplink/iot/widget/viewgroup/BottomScrollPickerFragment;", "d", "Lcom/tplink/iot/widget/viewgroup/BottomScrollPickerFragment;", "mOffsetPickerFragment", "", "nh", "()Ljava/util/List;", "mTempRange", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetTemperatureOffsetActivity extends IoTMVVMBaseActivity<LayoutTrvOneSelectSettingsBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<Integer> f41637g = CollectionsKt___CollectionsKt.o0(new eg0.d(-10, 10));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<Integer> f41638i = CollectionsKt___CollectionsKt.o0(new eg0.d(-14, 14));

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mTempOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BottomScrollPickerFragment mOffsetPickerFragment;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f41643e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureOffsetActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetTemperatureOffsetActivity tRVSetTemperatureOffsetActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetTemperatureOffsetActivity, new IoTViewModelFactory(tRVSetTemperatureOffsetActivity, tRVSetTemperatureOffsetActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: compiled from: TRVSetTemperatureOffsetActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41644a;

        static {
            int[] iArr = new int[EnumTemperatureUnit.values().length];
            try {
                iArr[EnumTemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumTemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41644a = iArr;
        }
    }

    /* JADX INFO: compiled from: TRVSetTemperatureOffsetActivity.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/devices/trv/view/TRVSetTemperatureOffsetActivity$c", "Lcom/tplink/iot/widget/viewgroup/BottomScrollPickerFragment$b;", "", "value", "Lpf0/j;", "g", "", "k", "d", "e", "", "f", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomScrollPickerFragment.b {
        c() {
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.b, com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public boolean a() {
            return false;
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public String d() {
            return TRVSetTemperatureOffsetActivity.this.mTempUnit.getUnitText();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public int e() {
            return 0;
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public List<Integer> f() {
            return TRVSetTemperatureOffsetActivity.this.nh();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public void g(int i11) {
            TRVSetTemperatureOffsetActivity.this.qh(i11);
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.b, com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public String k() {
            String string = TRVSetTemperatureOffsetActivity.this.getString(R.string.common_save);
            kotlin.jvm.internal.j.g(string, "getString(R.string.common_save)");
            return string;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> nh() {
        int i11 = b.f41644a[this.mTempUnit.ordinal()];
        if (i11 == 1) {
            return f41637g;
        }
        if (i11 == 2) {
            return f41638i;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final TRVSettingsViewModel oh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(TRVSetTemperatureOffsetActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.uh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh(final int i11) {
        ze0.a aVarU = oh().L2(i11, this.mTempUnit).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureOffsetActivity$saveTemperatureOffset$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.trv.view.l0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetTemperatureOffsetActivity.rh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.trv.view.m0
            @Override // df0.a
            public final void run() {
                TRVSetTemperatureOffsetActivity.sh(this.f41722a, i11);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureOffsetActivity$saveTemperatureOffset$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.trv.view.n0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetTemperatureOffsetActivity.th(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(TRVSetTemperatureOffsetActivity this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        BottomScrollPickerFragment bottomScrollPickerFragment = this$0.mOffsetPickerFragment;
        if (bottomScrollPickerFragment != null) {
            bottomScrollPickerFragment.dismissAllowingStateLoss();
        }
        this$0.mTempOffset = i11;
        this$0.wh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void uh() {
        BottomScrollPickerFragment bottomScrollPickerFragmentA = BottomScrollPickerFragment.INSTANCE.a(new c(), Integer.valueOf(this.mTempOffset));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragmentA.jd(supportFragmentManager);
        this.mOffsetPickerFragment = bottomScrollPickerFragmentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(TRVSetTemperatureOffsetActivity this$0, IoTSubDevice ioTSubDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (ioTSubDevice != null) {
            this$0.mTempOffset = ioTSubDevice.getTempOffset();
            EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
            kotlin.jvm.internal.j.g(enumTempUnit, "enumTempUnit");
            this$0.mTempUnit = enumTempUnit;
            this$0.wh();
        }
    }

    private final void wh() {
        String strD = tr.a.d(this.mTempOffset, this.mTempUnit);
        if (this.mTempOffset > 0) {
            strD = '+' + strD;
        }
        getMBinding().f38387a.setItemInfo(strD);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41643e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41643e;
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
        return R.layout.layout_trv_one_select_settings;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.temperature_offset);
        getMBinding().f38388b.setText(getString(R.string.trv_temperature_offset_hint));
        getMBinding().f38387a.setItemTitleHint(getString(R.string.temperature_offset));
        getMBinding().f38387a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TRVSetTemperatureOffsetActivity.ph(this.f41716a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        oh().Y1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetTemperatureOffsetActivity.vh(this.f41718a, (IoTSubDevice) obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
