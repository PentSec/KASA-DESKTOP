package com.tplink.iot.kasadevices.switchstrip.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.databinding.ActivityStripDetailKasauiBinding;
import com.tplink.iot.databinding.LayoutDeviceOverheatTipsKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripDetailViewModel;
import com.tplink.iot.kasadevices.common.OverheatProtectionFragmentKasaStyle;
import com.tplink.iot.kasadevices.powerstrip.adapter.SwitchStripDetailAdapterKasaUi;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SwitchStripDetailActivityKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u0018\u0010\u0014\u001a\u00020\u00042\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0004H\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u001a\u0010#\u001a\u00020\u00042\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 H\u0002J\u0018\u0010&\u001a\u00020\u00042\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010$H\u0002J\b\u0010'\u001a\u00020\u001dH\u0002R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0012088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010=¨\u0006H"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchStripDetailActivityKasaUi;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityStripDetailKasauiBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "", "getLayoutId", "onResume", "onPause", "initView", "subscribeToViewModel", "setupDataBinding", "Landroid/view/View;", "v", "onClick", "Th", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "powerStripDevices", "Sh", "baseALIoTDevice", "Jh", "Kh", "Gh", "Ch", "Hh", "Fh", "Ih", "", "cloudConnected", "Rh", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Eh", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "Ah", "Bh", "Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripDetailViewModel;", "a", "Lpf0/f;", "zh", "()Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripDetailViewModel;", "mViewModel", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "c", "I", "currentPosition", "Lcom/tplink/iot/kasadevices/powerstrip/adapter/SwitchStripDetailAdapterKasaUi;", "d", "Lcom/tplink/iot/kasadevices/powerstrip/adapter/SwitchStripDetailAdapterKasaUi;", "adapter", "", "e", "Ljava/util/List;", "childDeviceList", "f", "Z", "firstPageSelected", "", "g", "Ljava/lang/String;", "currentChildDeviceIdMD5", "i", "mIsFirstIn", "<init>", "()V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchStripDetailActivityKasaUi extends IoTMVVMBaseActivity<ActivityStripDetailKasauiBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SwitchStripDetailAdapterKasaUi adapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f44851k = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SwitchStripDetailViewModel>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SwitchStripDetailViewModel invoke() {
            SwitchStripDetailActivityKasaUi switchStripDetailActivityKasaUi = this.this$0;
            SwitchStripDetailActivityKasaUi switchStripDetailActivityKasaUi2 = this.this$0;
            return (SwitchStripDetailViewModel) new ViewModelProvider(switchStripDetailActivityKasaUi, new IoTViewModelFactory(switchStripDetailActivityKasaUi2, switchStripDetailActivityKasaUi2.getMDeviceIdMD5())).get(SwitchStripDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> childDeviceList = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean firstPageSelected = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String currentChildDeviceIdMD5 = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstIn = true;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchStripDetailActivityKasaUi.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchStripDetailActivityKasaUi$a;", "", "Landroid/content/Context;", "context", "", "parentDeviceIdMD5", "deviceIdMd5", "Lpf0/j;", "a", "SELECTED_DEVICE_ID", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str, String deviceIdMd5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            Intent intent = new Intent(context, (Class<?>) SwitchStripDetailActivityKasaUi.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra("SELECTED_DEVICE_ID", deviceIdMd5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi$subscribeToViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: SwitchStripDetailActivityKasaUi.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
        AnonymousClass5(Object obj) {
            super(1, obj, SwitchStripDetailActivityKasaUi.class, "parseCloudConnectStateResult", "parseCloudConnectStateResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<CloudConnectStateResult> nVar) {
            ((SwitchStripDetailActivityKasaUi) this.receiver).Eh(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi$subscribeToViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: SwitchStripDetailActivityKasaUi.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass6(Object obj) {
            super(1, obj, SwitchStripDetailActivityKasaUi.class, "handleCloudConnectSuccessEvent", "handleCloudConnectSuccessEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((SwitchStripDetailActivityKasaUi) this.receiver).Ah(aVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi$subscribeToViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: SwitchStripDetailActivityKasaUi.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements yf0.l<BaseALIoTDevice, pf0.j> {
        AnonymousClass7(Object obj) {
            super(1, obj, SwitchStripDetailActivityKasaUi.class, "showOverHeatTips", "showOverHeatTips(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
            invoke2(baseALIoTDevice);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
            ((SwitchStripDetailActivityKasaUi) this.receiver).Jh(baseALIoTDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        Rh(boolA.booleanValue());
    }

    private final boolean Bh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        return (baseALIoTDevice == null || baseALIoTDevice.isThingOnline()) ? false : true;
    }

    private final void Ch() {
        getMBinding().f29868a.f37079a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.switchstrip.view.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchStripDetailActivityKasaUi.Dh(this.f44892a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(SwitchStripDetailActivityKasaUi this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        OverheatProtectionFragmentKasaStyle overheatProtectionFragmentKasaStyle = new OverheatProtectionFragmentKasaStyle();
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = this$0.getString(R.string.overheat_120_protection_explanation);
        kotlin.jvm.internal.j.g(string, "getString(R.string.overh…0_protection_explanation)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"120"}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        OverheatProtectionFragmentKasaStyle overheatProtectionFragmentKasaStyleTc = overheatProtectionFragmentKasaStyle.Tc(str);
        String string2 = this$0.getString(R.string.use_overheat_device_again_100_explanation);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.use_o…ce_again_100_explanation)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{"100"}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        overheatProtectionFragmentKasaStyleTc.Pc(str2).Rc(1).show(this$0.getSupportFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Eh(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        Rh(z11);
    }

    private final void Fh() {
        CardView cardView = getMBinding().f29869b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            Ih();
        }
    }

    private final void Gh() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = getMBinding().f29868a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(this, R.color.color_FAEFE6));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_cool_down);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(this, R.color.color_FF9A3D));
        layoutDeviceOverheatTipsKasaStyleBinding.f37080b.setImageResource(2131231837);
        Ch();
    }

    private final void Hh() {
        if (zh().getIsUserRoleTypeDevice()) {
            getMBinding().f29870c.setVisibility(0);
        } else {
            getMBinding().f29870c.setVisibility(8);
            Ih();
        }
    }

    private final void Ih() {
        boolean zP0 = zh().p0();
        ImageView imageView = getMBinding().f29873f;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (zP0 && zh().j0()) {
            zh().G();
        } else {
            getMBinding().f29869b.setVisibility(8);
        }
        if (Bh()) {
            CardView cardView = getMBinding().f29869b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(0);
            getMBinding().f29880r.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jh(BaseALIoTDevice baseALIoTDevice) {
        View root = getMBinding().f29868a.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardDeviceOverheat.root");
        root.setVisibility(8);
        qs.a aVar = qs.a.f87274a;
        if (aVar.a(baseALIoTDevice, EnumOverheatStatus.OVERHEATED)) {
            Kh();
        } else if (aVar.a(baseALIoTDevice, EnumOverheatStatus.COOL_DOWN)) {
            Gh();
        } else {
            root.setVisibility(8);
        }
    }

    private final void Kh() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = getMBinding().f29868a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(this, R.color.color_FAEFE6));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_warning);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(this, R.color.color_FF9A3D));
        Ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Rh(boolean z11) {
        if (Bh()) {
            CardView cardView = getMBinding().f29869b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(0);
            getMBinding().f29880r.setVisibility(8);
            return;
        }
        if (!z11) {
            boolean zJ0 = zh().j0();
            CardView cardView2 = getMBinding().f29869b;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(zJ0 ? 0 : 8);
            return;
        }
        if (!kotlin.jvm.internal.j.c(zh().q0().getValue(), Boolean.TRUE)) {
            CardView cardView3 = getMBinding().f29869b;
            kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
            cardView3.setVisibility(8);
        } else {
            boolean zK0 = zh().k0();
            CardView cardView4 = getMBinding().f29869b;
            kotlin.jvm.internal.j.g(cardView4, "mBinding.cardLocalOnly");
            cardView4.setVisibility(zK0 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sh(List<? extends BaseALIoTDevice> list) {
        int size = this.childDeviceList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (kotlin.jvm.internal.j.c(this.childDeviceList.get(i11).getDeviceIdMD5(), this.currentChildDeviceIdMD5)) {
                this.currentPosition = i11;
            }
        }
        List<? extends BaseALIoTDevice> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            SwitchStripDetailAdapterKasaUi switchStripDetailAdapterKasaUi = this.adapter;
            if (switchStripDetailAdapterKasaUi != null) {
                switchStripDetailAdapterKasaUi.m(kotlin.collections.r.i());
            }
            getMBinding().f29878p.setDotsNum(0);
            return;
        }
        getMBinding().f29878p.setDotsNum(list.size());
        getMBinding().f29878p.c(this.currentPosition);
        SwitchStripDetailAdapterKasaUi switchStripDetailAdapterKasaUi2 = this.adapter;
        if (switchStripDetailAdapterKasaUi2 != null) {
            switchStripDetailAdapterKasaUi2.m(list);
        }
        if (this.firstPageSelected) {
            this.firstPageSelected = false;
            getMBinding().f29882v.setCurrentItem(this.currentPosition, false);
        }
        getMBinding().f29879q.setText(com.tplink.iot.Utils.iot.z.g(EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType(), this.currentPosition + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Th() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice != null) {
            ActivityStripDetailKasauiBinding mBinding = getMBinding();
            String strO = com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
            if (strO == null || strO.length() == 0) {
                mBinding.f29880r.setVisibility(8);
            } else {
                mBinding.f29880r.setVisibility(0);
                mBinding.f29880r.setText(strO);
            }
        }
    }

    public static final /* synthetic */ ActivityStripDetailKasauiBinding oh(SwitchStripDetailActivityKasaUi switchStripDetailActivityKasaUi) {
        return switchStripDetailActivityKasaUi.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SwitchStripDetailViewModel zh() {
        return (SwitchStripDetailViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44851k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44851k;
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
        return R.layout.activity_strip_detail_kasaui;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("SELECTED_DEVICE_ID") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.currentChildDeviceIdMD5 = stringExtra;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f29877o);
        Hh();
        this.adapter = new SwitchStripDetailAdapterKasaUi(this);
        getMBinding().f29882v.setAdapter(this.adapter);
        getMBinding().f29882v.setOffscreenPageLimit(2);
        getMBinding().f29882v.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi.initView.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                boolean z11 = false;
                if (i11 >= 0 && i11 < SwitchStripDetailActivityKasaUi.this.childDeviceList.size()) {
                    z11 = true;
                }
                if (z11) {
                    SwitchStripDetailActivityKasaUi.oh(SwitchStripDetailActivityKasaUi.this).f29878p.c(i11);
                    SwitchStripDetailActivityKasaUi.this.currentPosition = i11;
                    SwitchStripDetailActivityKasaUi switchStripDetailActivityKasaUi = SwitchStripDetailActivityKasaUi.this;
                    String deviceIdMD5 = ((BaseALIoTDevice) switchStripDetailActivityKasaUi.childDeviceList.get(i11)).getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "childDeviceList[position].deviceIdMD5");
                    switchStripDetailActivityKasaUi.currentChildDeviceIdMD5 = deviceIdMD5;
                    SwitchStripDetailActivityKasaUi.this.zh().Q0().setValue(SwitchStripDetailActivityKasaUi.this.childDeviceList.get(i11));
                    SwitchStripDetailActivityKasaUi.oh(SwitchStripDetailActivityKasaUi.this).f29879q.setText(com.tplink.iot.Utils.iot.z.g(EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType(), i11 + 1));
                    super.onPageSelected(i11);
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = getMBinding().f29874g.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            onBackPressed();
            return;
        }
        int id3 = getMBinding().f29871d.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            SwitchStripSettingsKasaStyleActivity.INSTANCE.a(this, getMDeviceIdMD5(), zh().getStartPosition());
            return;
        }
        int id4 = getMBinding().f29869b.getId();
        if (numValueOf != null && numValueOf.intValue() == id4 && zh().p0()) {
            CloudConnectGetStateActivity.qh(this, getMDeviceIdMD5());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        zh().A0();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        zh().y0();
        Fh();
        if (!this.childDeviceList.isEmpty()) {
            zh().Q0().setValue(CollectionsKt___CollectionsKt.O(this.childDeviceList, this.currentPosition));
        }
        if (this.mIsFirstIn) {
            this.mIsFirstIn = false;
            zh().R();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<BaseALIoTDevice> liveDataM = zh().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi.subscribeToViewModel.1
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
                ActivityStripDetailKasauiBinding activityStripDetailKasauiBindingOh = SwitchStripDetailActivityKasaUi.oh(SwitchStripDetailActivityKasaUi.this);
                String roomLocation = com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
                kotlin.jvm.internal.j.g(roomLocation, "roomLocation");
                if (!(roomLocation.length() > 0)) {
                    activityStripDetailKasauiBindingOh.f29880r.setVisibility(8);
                } else {
                    activityStripDetailKasauiBindingOh.f29880r.setVisibility(0);
                    activityStripDetailKasauiBindingOh.f29880r.setText(roomLocation);
                }
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.Lh(lVar, obj);
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataP0 = zh().P0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar2 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> devices) {
                List<? extends BaseALIoTDevice> list = devices;
                if (list == null || list.isEmpty()) {
                    SwitchStripDetailActivityKasaUi.this.childDeviceList.clear();
                } else {
                    SwitchStripDetailActivityKasaUi.this.childDeviceList.clear();
                    List list2 = SwitchStripDetailActivityKasaUi.this.childDeviceList;
                    kotlin.jvm.internal.j.g(devices, "devices");
                    list2.addAll(list);
                }
                SwitchStripDetailActivityKasaUi.this.Sh(devices);
                SwitchStripDetailActivityKasaUi switchStripDetailActivityKasaUi = SwitchStripDetailActivityKasaUi.this;
                switchStripDetailActivityKasaUi.Jh(switchStripDetailActivityKasaUi.zh().Q0().getValue());
            }
        };
        liveDataP0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        LiveData<String> liveDataY = zh().Y();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                SwitchStripDetailActivityKasaUi.oh(SwitchStripDetailActivityKasaUi.this).f29881s.setText(str);
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.Mh(lVar3, obj);
            }
        });
        LiveData<BaseALIoTDevice> liveDataM2 = zh().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar4 = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi.subscribeToViewModel.4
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
                SwitchStripDetailActivityKasaUi.this.mBaseALIoTDevice = baseALIoTDevice;
                SwitchStripDetailActivityKasaUi.this.Th();
            }
        };
        liveDataM2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.Nh(lVar4, obj);
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = zh().N();
        final AnonymousClass5 anonymousClass5 = new AnonymousClass5(this);
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.Oh(anonymousClass5, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = zh().O();
        final AnonymousClass6 anonymousClass6 = new AnonymousClass6(this);
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.subscribeToViewModel$lambda$5(anonymousClass6, obj);
            }
        });
        MutableLiveData<BaseALIoTDevice> mutableLiveDataQ0 = zh().Q0();
        final AnonymousClass7 anonymousClass7 = new AnonymousClass7(this);
        mutableLiveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.Ph(anonymousClass7, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = zh().a0();
        final yf0.l<Boolean, pf0.j> lVar5 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi.subscribeToViewModel.8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    SwitchStripDetailActivityKasaUi.oh(SwitchStripDetailActivityKasaUi.this).f29875i.setVisibility(bool.booleanValue() ? 0 : 8);
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailActivityKasaUi.Qh(lVar5, obj);
            }
        });
    }
}
