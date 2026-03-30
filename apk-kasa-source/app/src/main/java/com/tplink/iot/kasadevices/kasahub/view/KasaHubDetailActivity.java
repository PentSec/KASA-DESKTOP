package com.tplink.iot.kasadevices.kasahub.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.Observable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityKasaHubDetailBinding;
import com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsActivity;
import com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.view.iothub.HubEventLogActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: compiled from: KasaHubDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001DB\u0007¢\u0006\u0004\bA\u0010BJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u0018\u0010\u0013\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\u001a\u0010\u001a\u001a\u00020\u00042\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0018\u0010 \u001a\u00020\u00042\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001eH\u0002J\b\u0010!\u001a\u00020\u0004H\u0002J\b\u0010#\u001a\u00020\"H\u0016J\u0012\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\b\u0010'\u001a\u00020\u0004H\u0016J\b\u0010(\u001a\u00020\u0004H\u0016J\b\u0010)\u001a\u00020\u0004H\u0017J\b\u0010*\u001a\u00020\u0004H\u0014J\b\u0010+\u001a\u00020\u0004H\u0014J\u0012\u0010.\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,H\u0016R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u0010?¨\u0006E"}, d2 = {"Lcom/tplink/iot/kasadevices/kasahub/view/KasaHubDetailActivity;", "Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaHubDetailBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "subscribeToViewModel", "loadData", "Jh", "Dh", "Eh", "Hh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "ci", "Oh", "Zh", "bi", "", "allChildDeviceList", "Fh", "Ph", "Rh", "Sh", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Ih", "", "cloudConnected", "ai", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "Gh", "Nh", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "setupDataBinding", "initView", "onResume", "onPause", "Landroid/view/View;", "v", "onClick", "", "c", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devices/iothub/viewmodel/HubDetailViewModel;", "d", "Lpf0/f;", "Ch", "()Lcom/tplink/iot/devices/iothub/viewmodel/HubDetailViewModel;", "mViewModel", "e", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "Lcom/tplink/iot/kasadevices/kasahub/widget/KasaHubConnectedDevicesBubbleLayout;", "f", "Bh", "()Lcom/tplink/iot/kasadevices/kasahub/widget/KasaHubConnectedDevicesBubbleLayout;", "mConnectedDevicesBubbleLayout", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubDetailActivity extends DataBindingBaseActivity<ActivityKasaHubDetailBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f42537g = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<HubDetailViewModel>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final HubDetailViewModel invoke() {
            KasaHubDetailActivity kasaHubDetailActivity = this.this$0;
            return (HubDetailViewModel) ((AndroidViewModel) new ViewModelProvider(kasaHubDetailActivity, new IoTViewModelFactory(kasaHubDetailActivity, kasaHubDetailActivity.mDeviceIdMD5)).get(HubDetailViewModel.class));
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mConnectedDevicesBubbleLayout = kotlin.b.b(new yf0.a<KasaHubConnectedDevicesBubbleLayout>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$mConnectedDevicesBubbleLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final KasaHubConnectedDevicesBubbleLayout invoke() {
            return new KasaHubConnectedDevicesBubbleLayout(this.this$0);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaHubDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasahub/view/KasaHubDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaHubDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$subscribeToViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: KasaHubDetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements yf0.l<List<? extends BaseALIoTDevice>, pf0.j> {
        AnonymousClass4(Object obj) {
            super(1, obj, KasaHubDetailActivity.class, "handleAllChildDeviceList", "handleAllChildDeviceList(Ljava/util/List;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends BaseALIoTDevice> list) {
            ((KasaHubDetailActivity) this.receiver).Fh(list);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$subscribeToViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: KasaHubDetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
        AnonymousClass6(Object obj) {
            super(1, obj, KasaHubDetailActivity.class, "parseCloudConnectStateResult", "parseCloudConnectStateResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<CloudConnectStateResult> nVar) {
            ((KasaHubDetailActivity) this.receiver).Ih(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$subscribeToViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: KasaHubDetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass7(Object obj) {
            super(1, obj, KasaHubDetailActivity.class, "handleCloudConnectSuccessEvent", "handleCloudConnectSuccessEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((KasaHubDetailActivity) this.receiver).Gh(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KasaHubConnectedDevicesBubbleLayout Bh() {
        return (KasaHubConnectedDevicesBubbleLayout) this.mConnectedDevicesBubbleLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HubDetailViewModel Ch() {
        return (HubDetailViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh() {
        KasaHubAddChildDeviceActivity.vh(this, this.mDeviceIdMD5, true, false);
    }

    private final void Eh() {
        gotoActivityByDeviceIdMD5(KasaHubChildDeviceListActivity.class, this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fh(List<? extends BaseALIoTDevice> list) {
        boolean z11 = false;
        getMBinding().f27286c.setText(String.valueOf(list != null ? list.size() : 0));
        List<? extends BaseALIoTDevice> list2 = list;
        if ((list2 == null || list2.isEmpty()) && !Ch().getIsUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            Ph();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gh(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        ai(boolA.booleanValue());
    }

    private final void Hh() {
        boolean z11 = !Ch().getIsAlarmOn().get();
        com.tplink.libbaseui.base.utils.h0.a(this, 200L);
        if (z11) {
            getMBinding().f27288e.b();
        } else {
            getMBinding().f27288e.c();
        }
        Ch().c1(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ih(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        ai(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jh() {
        if (Ch().getIsUserRoleTypeDevice()) {
            Eh();
            return;
        }
        List<BaseALIoTDevice> value = Ch().S0().getValue();
        if (!(value == null || value.isEmpty())) {
            Eh();
            return;
        }
        ze0.q<Boolean> qVarO0 = Ch().O0().o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$performClickConnectedDevices$1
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
        ze0.q<Boolean> qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.iot.kasadevices.kasahub.view.p
            @Override // df0.g
            public final void accept(Object obj) {
                KasaHubDetailActivity.Mh(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$performClickConnectedDevices$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean needToUpgrade) {
                com.tplink.iot.Utils.extension.l.j();
                kotlin.jvm.internal.j.g(needToUpgrade, "needToUpgrade");
                if (!needToUpgrade.booleanValue()) {
                    this.this$0.Dh();
                } else {
                    KasaHubDetailActivity kasaHubDetailActivity = this.this$0;
                    KasaIoTFirmwareUpdateActivity.Jh(kasaHubDetailActivity, kasaHubDetailActivity.mDeviceIdMD5);
                }
            }
        };
        ze0.q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasahub.view.r
            @Override // df0.g
            public final void accept(Object obj) {
                KasaHubDetailActivity.Kh(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity$performClickConnectedDevices$3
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
        qVarG.E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasahub.view.s
            @Override // df0.g
            public final void accept(Object obj) {
                KasaHubDetailActivity.Lh(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    private final void Nh() {
        CardView cardView = getMBinding().f27284a;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            Sh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh() {
        Zh();
        bi();
    }

    private final void Ph() {
        getMBinding().f27297s.post(new Runnable() { // from class: com.tplink.iot.kasadevices.kasahub.view.q
            @Override // java.lang.Runnable
            public final void run() {
                KasaHubDetailActivity.Qh(this.f42609a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(KasaHubDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaHubConnectedDevicesBubbleLayout kasaHubConnectedDevicesBubbleLayoutBh = this$0.Bh();
        ConstraintLayout constraintLayout = this$0.getMBinding().f27297s;
        kotlin.jvm.internal.j.g(constraintLayout, "mBinding.itemConnectedDevices");
        ConstraintLayout constraintLayout2 = this$0.getMBinding().f27297s;
        kotlin.jvm.internal.j.g(constraintLayout2, "mBinding.itemConnectedDevices");
        kasaHubConnectedDevicesBubbleLayoutBh.q(constraintLayout, constraintLayout2);
    }

    private final void Rh() {
        if (Ch().getIsUserRoleTypeDevice()) {
            CardView cardView = getMBinding().f27285b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardUserDevice");
            cardView.setVisibility(0);
        } else {
            CardView cardView2 = getMBinding().f27285b;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardUserDevice");
            cardView2.setVisibility(8);
            Sh();
        }
        qb0.a.b("IoTDetail showLocalOnlyOrUserDeviceTips isUserRoleTypeDevice: " + Ch().getIsUserRoleTypeDevice());
    }

    private final void Sh() {
        boolean zP0 = Ch().p0();
        ImageView imageView = getMBinding().f27295q;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (zP0 && Ch().j0()) {
            Ch().G();
        } else {
            getMBinding().f27284a.setVisibility(8);
        }
        qb0.a.b("IoTDetail showLocalView isNoCloud: " + Ch().j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Zh() {
        if (Ch().getIsAlarmOn().get()) {
            getMBinding().f27288e.b();
        } else {
            getMBinding().f27288e.c();
        }
    }

    private final void ai(boolean z11) {
        if (!z11) {
            CardView cardView = getMBinding().f27284a;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(Ch().j0() ? 0 : 8);
        } else if (kotlin.jvm.internal.j.c(Ch().q0().getValue(), Boolean.TRUE)) {
            CardView cardView2 = getMBinding().f27284a;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(Ch().k0() ? 0 : 8);
        } else {
            CardView cardView3 = getMBinding().f27284a;
            kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
            cardView3.setVisibility(8);
        }
    }

    private final void bi() {
        if (Ch().getIsAlarmOn().get()) {
            PAGView pAGView = getMBinding().I;
            pAGView.setRepeatCount(0);
            pAGView.play();
        } else {
            PAGView pAGView2 = getMBinding().I;
            pAGView2.stop();
            pAGView2.setProgress(0.0d);
        }
    }

    private final void loadData() {
        Ch().X0();
        Ch().R();
    }

    public static final /* synthetic */ ActivityKasaHubDetailBinding ph(KasaHubDetailActivity kasaHubDetailActivity) {
        return kasaHubDetailActivity.getMBinding();
    }

    private final void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataM = Ch().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity.subscribeToViewModel.1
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
                KasaHubDetailActivity.this.mBaseALIoTDevice = baseALIoTDevice;
                KasaHubDetailActivity.this.ci(baseALIoTDevice);
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubDetailActivity.Th(lVar, obj);
            }
        });
        LiveData<String> liveDataY = Ch().Y();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity.subscribeToViewModel.2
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
                KasaHubDetailActivity.ph(KasaHubDetailActivity.this).Q.setText(str);
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubDetailActivity.Uh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataV0 = Ch().V0();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity.subscribeToViewModel.3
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
                KasaHubDetailActivity.this.Ch().getIsAlarmOn().set(kotlin.jvm.internal.j.c(bool, Boolean.TRUE));
            }
        };
        liveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubDetailActivity.Vh(lVar3, obj);
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataS0 = Ch().S0();
        final AnonymousClass4 anonymousClass4 = new AnonymousClass4(this);
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubDetailActivity.subscribeToViewModel$lambda$5(anonymousClass4, obj);
            }
        });
        Ch().getIsAlarmOn().addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity.subscribeToViewModel.5
            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public void onPropertyChanged(Observable observable, int i11) {
                qb0.a.q("Hub", "alarmStatus: " + KasaHubDetailActivity.this.Ch().getIsAlarmOn().get());
                KasaHubDetailActivity.this.Oh();
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = Ch().N();
        final AnonymousClass6 anonymousClass6 = new AnonymousClass6(this);
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubDetailActivity.Wh(anonymousClass6, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = Ch().O();
        final AnonymousClass7 anonymousClass7 = new AnonymousClass7(this);
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubDetailActivity.Xh(anonymousClass7, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = Ch().a0();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity.subscribeToViewModel.8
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
                    KasaHubDetailActivity.ph(KasaHubDetailActivity.this).A.setVisibility(bool.booleanValue() ? 0 : 8);
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubDetailActivity.Yh(lVar4, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_hub_detail;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    public void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().L);
        getMBinding().f27301y.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.bg_kasa_hub_kh100_detail));
        Bh().o(new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity.initView.1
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
                KasaHubDetailActivity.this.Bh().i();
                KasaHubDetailActivity.this.Jh();
            }
        });
        getMBinding().I.setComposition(PAGFile.Load(getAssets(), "hub/kasa_hub_detail_ringing.pag"));
        Oh();
        Rh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            gotoActivityByDeviceIdMD5(KasaHubSettingsActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_alarm_switcher) {
            Hh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_alarm_log) {
            gotoActivityByDeviceIdMD5(HubEventLogActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_connected_devices) {
            Jh();
            return;
        }
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.tv_alarm_type) && (numValueOf == null || numValueOf.intValue() != R.id.iv_alarm_type)) {
            z11 = false;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(KasaHubAlarmSoundSettingsActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only) {
            if (Ch().p0()) {
                CloudConnectGetStateActivity.qh(this, this.mDeviceIdMD5);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            onBackPressed();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        subscribeToViewModel();
        loadData();
        uo.i.z();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Ch().A0();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Ch().y0();
        Ch().Q0();
        Nh();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    public void setupDataBinding() {
        ActivityKasaHubDetailBinding mBinding = getMBinding();
        mBinding.d(Ch());
        mBinding.e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ci(BaseALIoTDevice baseALIoTDevice) {
    }
}
