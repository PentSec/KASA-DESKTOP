package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.LayoutKasaTrvOneSelectSettingsBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.BottomScrollPickerFragment2;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: KasaTRVSetTemperatureOffsetActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0013B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetTemperatureOffsetActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/LayoutKasaTrvOneSelectSettingsBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Ah", "", "offset", "wh", "Bh", "vh", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "sh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "b", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "c", "I", "mTempOffset", "d", "mOriginTempOffset", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2;", "e", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2;", "mOffsetPickerFragment", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "mSaveActionTv", "", "rh", "()Ljava/util/List;", "mTempRange", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSetTemperatureOffsetActivity extends IoTMVVMBaseActivity<LayoutKasaTrvOneSelectSettingsBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f43427k = CollectionsKt___CollectionsKt.o0(new eg0.d(-8, 8));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final List<Integer> f43428o = CollectionsKt___CollectionsKt.o0(new eg0.d(-10, 10));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final List<Integer> f43429p = CollectionsKt___CollectionsKt.o0(new eg0.d(-14, 14));

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mTempOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mOriginTempOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private BottomScrollPickerFragment2 mOffsetPickerFragment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextView mSaveActionTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f43436g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetTemperatureOffsetActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVSetTemperatureOffsetActivity kasaTRVSetTemperatureOffsetActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSetTemperatureOffsetActivity, new IoTViewModelFactory(kasaTRVSetTemperatureOffsetActivity, kasaTRVSetTemperatureOffsetActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: compiled from: KasaTRVSetTemperatureOffsetActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43437a;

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
            f43437a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaTRVSetTemperatureOffsetActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetTemperatureOffsetActivity$c", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$b;", "", "value", "Lpf0/j;", "g", "", "d", "e", "", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomScrollPickerFragment2.b {
        c() {
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public String d() {
            return KasaTRVSetTemperatureOffsetActivity.this.mTempUnit.getUnitText();
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public int e() {
            return 0;
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public List<Integer> f() {
            return KasaTRVSetTemperatureOffsetActivity.this.rh();
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public void g(int i11) {
            KasaTRVSetTemperatureOffsetActivity.this.mTempOffset = i11;
            KasaTRVSetTemperatureOffsetActivity.this.Bh();
        }
    }

    private final void Ah() {
        BottomScrollPickerFragment2 bottomScrollPickerFragment2A = BottomScrollPickerFragment2.INSTANCE.a(new c(), Integer.valueOf(this.mTempOffset));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragment2A.jd(supportFragmentManager);
        this.mOffsetPickerFragment = bottomScrollPickerFragment2A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh() {
        vh();
        String strD = tr.a.d(this.mTempOffset, this.mTempUnit);
        if (this.mTempOffset > 0) {
            strD = '+' + strD;
        }
        ItemSettingLayout2 itemSettingLayout2 = getMBinding().f37429a;
        itemSettingLayout2.setRightAnnotationColor(ContextCompat.getColor(this, R.color.color_4F4F4F));
        itemSettingLayout2.setRightAnnotationTv(strD);
    }

    public static final /* synthetic */ LayoutKasaTrvOneSelectSettingsBinding jh(KasaTRVSetTemperatureOffsetActivity kasaTRVSetTemperatureOffsetActivity) {
        return kasaTRVSetTemperatureOffsetActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> rh() {
        int i11 = b.f43437a[this.mTempUnit.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return f43429p;
            }
            throw new NoWhenBranchMatchedException();
        }
        es.g gVar = es.g.f75388a;
        BaseALIoTDevice value = sh().J().getValue();
        return gVar.d(value != null ? value.getDeviceModel() : null) ? f43427k : f43428o;
    }

    private final TRVSettingsViewModel sh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(KasaTRVSetTemperatureOffsetActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ah();
    }

    private final void vh() {
        boolean z11 = this.mOriginTempOffset != this.mTempOffset;
        TextView textView = this.mSaveActionTv;
        if (textView != null) {
            textView.setEnabled(z11);
            textView.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    private final void wh(final int i11) {
        ze0.a aVarU = sh().L2(i11, this.mTempUnit).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetTemperatureOffsetActivity$saveTemperatureOffset$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p6
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSetTemperatureOffsetActivity.xh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q6
            @Override // df0.a
            public final void run() {
                KasaTRVSetTemperatureOffsetActivity.yh(this.f43994a, i11);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetTemperatureOffsetActivity$saveTemperatureOffset$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r6
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSetTemperatureOffsetActivity.zh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(KasaTRVSetTemperatureOffsetActivity this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
        f00.g.I(this$0.getMDeviceIdMD5(), false, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43436g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43436g;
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
        return R.layout.layout_kasa_trv_one_select_settings;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.mSaveActionTv = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        getMBinding().f37431c.setText(getString(R.string.trv_temperature_offset_hint));
        LiveData<BaseALIoTDevice> liveDataJ = sh().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetTemperatureOffsetActivity.initView.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                if (es.g.c(baseALIoTDevice)) {
                    KasaTRVSetTemperatureOffsetActivity.jh(KasaTRVSetTemperatureOffsetActivity.this).f37431c.setText(KasaTRVSetTemperatureOffsetActivity.this.getString(R.string.ke110_temperature_offset_hint));
                }
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetTemperatureOffsetActivity.th(lVar, obj);
            }
        });
        getMBinding().f37429a.setItemTitleHint(getString(R.string.temperature_offset));
        getMBinding().f37429a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSetTemperatureOffsetActivity.uh(this.f44079a, view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.text_nav_action) {
            z11 = true;
        }
        if (z11) {
            wh(this.mTempOffset);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        final LiveData<IoTSubDevice> liveDataY1 = sh().Y1();
        liveDataY1.observe(this, new Observer<IoTSubDevice>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetTemperatureOffsetActivity$subscribeToViewModel$$inlined$observeOnce$1
            @Override // androidx.lifecycle.Observer
            public void onChanged(IoTSubDevice value) {
                IoTSubDevice ioTSubDevice = value;
                if (ioTSubDevice != null) {
                    this.mOriginTempOffset = ioTSubDevice.getTempOffset();
                    this.mTempOffset = ioTSubDevice.getTempOffset();
                    KasaTRVSetTemperatureOffsetActivity kasaTRVSetTemperatureOffsetActivity = this;
                    EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
                    kotlin.jvm.internal.j.g(enumTempUnit, "enumTempUnit");
                    kasaTRVSetTemperatureOffsetActivity.mTempUnit = enumTempUnit;
                    this.Bh();
                }
                liveDataY1.removeObserver(this);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
