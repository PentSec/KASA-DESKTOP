package com.tplink.iot.devices.trv.view;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTrvSetFrostProtectionBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: TRVSetFrostProtectionActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetFrostProtectionActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvSetFrostProtectionBinding;", "Lpf0/j;", "wh", "sh", "yh", "rh", "", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "ph", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "b", "Landroid/view/MenuItem;", "mSaveMenuBtn", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "mOriginInfo", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "d", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "e", "I", "mMinTemperature", "", "oh", "()Ljava/util/List;", "mTempRange", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetFrostProtectionActivity extends IoTMVVMBaseActivity<ActivityTrvSetFrostProtectionBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<Integer> f41615i = CollectionsKt___CollectionsKt.o0(new eg0.d(5, 15));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f41616k = CollectionsKt___CollectionsKt.o0(new eg0.d(41, 59));

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveMenuBtn;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FrostProtectionBean mOriginInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f41622f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetFrostProtectionActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetFrostProtectionActivity tRVSetFrostProtectionActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetFrostProtectionActivity, new IoTViewModelFactory(tRVSetFrostProtectionActivity, tRVSetFrostProtectionActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mMinTemperature = ((Number) CollectionsKt___CollectionsKt.L(oh())).intValue();

    /* JADX INFO: compiled from: TRVSetFrostProtectionActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41623a;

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
            f41623a = iArr;
        }
    }

    /* JADX INFO: compiled from: TRVSetFrostProtectionActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/trv/view/TRVSetFrostProtectionActivity$c", "Lcom/tplink/iot/widget/viewgroup/BottomScrollPickerFragment$b;", "", "value", "Lpf0/j;", "g", "", "d", "e", "", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomScrollPickerFragment.b {
        c() {
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public String d() {
            return TRVSetFrostProtectionActivity.this.mTempUnit.getUnitText();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public int e() {
            return ((Number) CollectionsKt___CollectionsKt.L(TRVSetFrostProtectionActivity.this.oh())).intValue();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public List<Integer> f() {
            return TRVSetFrostProtectionActivity.this.oh();
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public void g(int i11) {
            TRVSetFrostProtectionActivity.this.mMinTemperature = i11;
            TRVSetFrostProtectionActivity.this.yh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> oh() {
        int i11 = b.f41623a[this.mTempUnit.ordinal()];
        if (i11 == 1) {
            return f41615i;
        }
        if (i11 == 2) {
            return f41616k;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final TRVSettingsViewModel ph() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(TRVSetFrostProtectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh();
    }

    private final void rh() {
        FrostProtectionBean frostProtectionBean = this.mOriginInfo;
        MenuItem menuItem = this.mSaveMenuBtn;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(frostProtectionBean == null || frostProtectionBean.getMinTemp() != this.mMinTemperature);
    }

    private final void sh() {
        ze0.a aVarU = ph().H2(this.mMinTemperature, this.mTempUnit).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetFrostProtectionActivity$saveFrostProtectionInfo$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.trv.view.r
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetFrostProtectionActivity.th(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.trv.view.s
            @Override // df0.a
            public final void run() {
                TRVSetFrostProtectionActivity.uh(this.f41734a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetFrostProtectionActivity$saveFrostProtectionInfo$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.trv.view.t
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetFrostProtectionActivity.vh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(TRVSetFrostProtectionActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void wh() {
        BottomScrollPickerFragment bottomScrollPickerFragmentA = BottomScrollPickerFragment.INSTANCE.a(new c(), Integer.valueOf(this.mMinTemperature));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragmentA.jd(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(TRVSetFrostProtectionActivity this$0, FrostProtectionBean frostProtectionBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mOriginInfo = frostProtectionBean;
        if (frostProtectionBean != null) {
            this$0.mMinTemperature = frostProtectionBean.getMinTemp();
            this$0.mTempUnit = EnumTemperatureUnit.INSTANCE.a(frostProtectionBean.getTempUnit());
            this$0.yh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yh() {
        rh();
        getMBinding().f30331a.setItemInfo(tr.a.d(this.mMinTemperature, this.mTempUnit));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41622f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41622f;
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
        return R.layout.activity_trv_set_frost_protection;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_frost_protection);
        getMBinding().f30331a.setItemTitleHint(getString(R.string.trv_frost_protection_item_title));
        getMBinding().f30331a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TRVSetFrostProtectionActivity.qh(this.f41740a, view);
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.mSaveMenuBtn = menu != null ? menu.findItem(R.id.common_save) : null;
        rh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(item);
        }
        sh();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        ph().v1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetFrostProtectionActivity.xh(this.f41738a, (FrostProtectionBean) obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
