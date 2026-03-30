package com.tplink.iot.devices.trv.view;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTrvSetTemperatureRangeBinding;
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

/* JADX INFO: compiled from: TRVSetTemperatureRangeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b2\u00103J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetTemperatureRangeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvSetTemperatureRangeBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Ah", "", "temp", "yh", "zh", "xh", "Dh", "th", "Bh", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "sh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "b", "Landroid/view/MenuItem;", "mSaveMenuItem", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "c", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "d", "I", "mMinTemp", "e", "mMaxTemp", "", "rh", "()Ljava/util/List;", "mTempRange", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetTemperatureRangeActivity extends IoTMVVMBaseActivity<ActivityTrvSetTemperatureRangeBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<Integer> f41647i = CollectionsKt___CollectionsKt.o0(new eg0.d(5, 30));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f41648k = CollectionsKt___CollectionsKt.o0(new eg0.d(41, 86));

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveMenuItem;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f41654f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureRangeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetTemperatureRangeActivity tRVSetTemperatureRangeActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetTemperatureRangeActivity, new IoTViewModelFactory(tRVSetTemperatureRangeActivity, tRVSetTemperatureRangeActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mMinTemp = ((Number) CollectionsKt___CollectionsKt.L(rh())).intValue();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mMaxTemp = ((Number) CollectionsKt___CollectionsKt.V(rh())).intValue();

    /* JADX INFO: compiled from: TRVSetTemperatureRangeActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41655a;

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
            f41655a = iArr;
        }
    }

    /* JADX INFO: compiled from: TRVSetTemperatureRangeActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/trv/view/TRVSetTemperatureRangeActivity$c", "Lcom/tplink/iot/widget/viewgroup/BottomScrollPickerFragment$b;", "", "value", "Lpf0/j;", "g", "", "d", "e", "", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomScrollPickerFragment.b {
        c() {
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public String d() {
            return TRVSetTemperatureRangeActivity.this.mTempUnit.getUnitText();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public int e() {
            return ((Number) CollectionsKt___CollectionsKt.V(TRVSetTemperatureRangeActivity.this.rh())).intValue();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public List<Integer> f() {
            return TRVSetTemperatureRangeActivity.this.rh();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public void g(int i11) {
            TRVSetTemperatureRangeActivity.this.xh(i11);
        }
    }

    /* JADX INFO: compiled from: TRVSetTemperatureRangeActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/trv/view/TRVSetTemperatureRangeActivity$d", "Lcom/tplink/iot/widget/viewgroup/BottomScrollPickerFragment$b;", "", "value", "Lpf0/j;", "g", "", "d", "e", "", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends BottomScrollPickerFragment.b {
        d() {
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public String d() {
            return TRVSetTemperatureRangeActivity.this.mTempUnit.getUnitText();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public int e() {
            return ((Number) CollectionsKt___CollectionsKt.L(TRVSetTemperatureRangeActivity.this.rh())).intValue();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public List<Integer> f() {
            return TRVSetTemperatureRangeActivity.this.rh();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public void g(int i11) {
            TRVSetTemperatureRangeActivity.this.yh(i11);
        }
    }

    private final void Ah() {
        BottomScrollPickerFragment bottomScrollPickerFragmentA = BottomScrollPickerFragment.INSTANCE.a(new d(), Integer.valueOf(this.mMinTemp));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragmentA.jd(supportFragmentManager);
    }

    private final void Bh() {
        getMBinding().f30373c.setMessage(getString(R.string.trv_temperature_range_tip, '5' + this.mTempUnit.getUnitText()));
        getMBinding().f30373c.f(3000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh() {
        getMBinding().f30376f.setText(tr.a.d(this.mMinTemp, this.mTempUnit));
        getMBinding().f30374d.setText(tr.a.d(this.mMaxTemp, this.mTempUnit));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> rh() {
        int i11 = b.f41655a[this.mTempUnit.ordinal()];
        if (i11 == 1) {
            return f41647i;
        }
        if (i11 == 2) {
            return f41648k;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final TRVSettingsViewModel sh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final void th() {
        ze0.a aVarU = sh().M2(this.mMinTemp, this.mMaxTemp, this.mTempUnit).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureRangeActivity$saveTemperatureRange$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.trv.view.o0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetTemperatureRangeActivity.uh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.trv.view.p0
            @Override // df0.a
            public final void run() {
                TRVSetTemperatureRangeActivity.vh(this.f41729a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureRangeActivity$saveTemperatureRange$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.trv.view.q0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetTemperatureRangeActivity.wh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(TRVSetTemperatureRangeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xh(int i11) {
        if (i11 <= this.mMinTemp) {
            Bh();
            i11 = Math.min(this.mMinTemp + 5, ((Number) CollectionsKt___CollectionsKt.V(rh())).intValue());
        }
        this.mMaxTemp = i11;
        Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yh(int i11) {
        if (i11 >= this.mMaxTemp) {
            Bh();
            i11 = Math.max(this.mMaxTemp - 5, ((Number) CollectionsKt___CollectionsKt.L(rh())).intValue());
        }
        this.mMinTemp = i11;
        Dh();
    }

    private final void zh() {
        BottomScrollPickerFragment bottomScrollPickerFragmentA = BottomScrollPickerFragment.INSTANCE.a(new c(), Integer.valueOf(this.mMaxTemp));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragmentA.jd(supportFragmentManager);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41654f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41654f;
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
        return R.layout.activity_trv_set_temperature_range;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.temperature_range);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = false;
        if ((numValueOf != null && numValueOf.intValue() == R.id.tv_min_temp) || (numValueOf != null && numValueOf.intValue() == R.id.tv_min_temp_title)) {
            Ah();
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.tv_max_temp) || (numValueOf != null && numValueOf.intValue() == R.id.tv_max_temp_title)) {
            z11 = true;
        }
        if (z11) {
            zh();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.mSaveMenuItem = menu != null ? menu.findItem(R.id.common_save) : null;
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(item);
        }
        th();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().d(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<IoTSubDevice> liveDataY1 = sh().Y1();
        final yf0.l<IoTSubDevice, pf0.j> lVar = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureRangeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                if (ioTSubDevice != null) {
                    TRVSetTemperatureRangeActivity tRVSetTemperatureRangeActivity = TRVSetTemperatureRangeActivity.this;
                    tRVSetTemperatureRangeActivity.mMinTemp = ioTSubDevice.getMinControlTemp();
                    tRVSetTemperatureRangeActivity.mMaxTemp = ioTSubDevice.getMaxControlTemp();
                    EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
                    kotlin.jvm.internal.j.g(enumTempUnit, "enumTempUnit");
                    tRVSetTemperatureRangeActivity.mTempUnit = enumTempUnit;
                    tRVSetTemperatureRangeActivity.Dh();
                }
            }
        };
        liveDataY1.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetTemperatureRangeActivity.Ch(lVar, obj);
            }
        });
    }
}
