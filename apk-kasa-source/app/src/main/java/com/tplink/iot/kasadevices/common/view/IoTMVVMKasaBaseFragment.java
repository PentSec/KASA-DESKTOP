package com.tplink.iot.kasadevices.common.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.switches.widget.GroupOnOffView;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.kasadevices.common.feature.AwayModeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.RuntimeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.ScheduleListKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.TimerKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.UsageKasaStyleActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.SmartSwitchActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IoTMVVMKasaBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u0000 x*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001yB\u0015\u0012\f\u0010u\u001a\b\u0012\u0004\u0012\u00028\u00010:¢\u0006\u0004\bv\u0010wJ\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u0011\u001a\u00020\t2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\tH\u0002J\u0012\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\tH\u0014J&\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0005J\u001a\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\"\u001a\u00020\tH\u0017J\b\u0010#\u001a\u00020\tH\u0017J\b\u0010$\u001a\u00020\tH\u0016J\u0012\u0010&\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010'\u001a\u00020\tH\u0017J\u0010\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020\tH\u0017J\u0012\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0015J\u001a\u00102\u001a\u00020\t2\u0010\u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010/H\u0014J\u0010\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020\fH\u0014J\b\u00105\u001a\u00020(H'J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020706H&J\b\u00109\u001a\u00020\tH&J \u0010>\u001a\u00020\t2\f\u0010;\u001a\b\u0012\u0002\b\u0003\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016J\b\u0010?\u001a\u00020\tH&J\b\u0010@\u001a\u00020\tH&J\u0010\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020\fH\u0016J\b\u0010C\u001a\u00020\tH\u0016R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010Q\u001a\u00020<8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR$\u0010`\u001a\u0004\u0018\u00010,8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010f\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\ba\u0010S\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010n\u001a\u0004\u0018\u00010g8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0014\u0010q\u001a\u00020D8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010t\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006z"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/IoTMVVMKasaBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "ContentExtVDB", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/devices/switches/widget/GroupOnOffView$a;", "Lpf0/j;", "Ld", "Od", "", "cloudConnected", "Le", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "Dd", "le", "me", "de", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Gd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "Ed", "view", "onViewCreated", "onResume", "onPause", "onDestroyView", "v", "onClick", "initView", "", "identifier", "r7", "ne", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Ve", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "ce", "isLocalOnly", "Wd", "kd", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "jd", "Ke", "Ljava/lang/Class;", "activity", "", "deviceIdMD5", "Ad", "Fe", "Cd", "on", "p4", "uc", "Lcom/tplink/iot/databinding/FragmentBaseIotDeviceDetailKasauiBinding;", "c", "Lcom/tplink/iot/databinding/FragmentBaseIotDeviceDetailKasauiBinding;", "_mBinding", "d", "Landroidx/databinding/ViewDataBinding;", "_mContentExtBinding", "e", "Ljava/lang/String;", "td", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "f", "Z", "mIsFirstIn", "g", "Lpf0/f;", "yd", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "mViewModel", "i", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "qd", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "fe", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "k", "ud", "()Z", "je", "(Z)V", "mIsToggleFromUser", "Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "o", "Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "pd", "()Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "setDeviceBackgroundResolver", "(Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;)V", "deviceBackgroundResolver", "rd", "()Lcom/tplink/iot/databinding/FragmentBaseIotDeviceDetailKasauiBinding;", "mBinding", "sd", "()Landroidx/databinding/ViewDataBinding;", "mContentExtBinding", "vmClz", "<init>", "(Ljava/lang/Class;)V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTMVVMKasaBaseFragment<ContentExtVDB extends ViewDataBinding, VM extends IoTDetailBaseViewModel> extends BaseFragment implements MultiFeaturesGridView.e, View.OnClickListener, GroupOnOffView.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FragmentBaseIotDeviceDetailKasauiBinding _mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ContentExtVDB _mContentExtBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstIn;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mIsToggleFromUser;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceBackgroundResolver deviceBackgroundResolver;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f42343p;

    public IoTMVVMKasaBaseFragment(final Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f42343p = new LinkedHashMap();
        this.mDeviceIdMD5 = "";
        this.mIsFirstIn = true;
        this.mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment$mViewModel$2
            final /* synthetic */ IoTMVVMKasaBaseFragment<ContentExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final IoTDetailBaseViewModel invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                return (IoTDetailBaseViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(this.this$0.requireActivity(), this.this$0.getMDeviceIdMD5())).get(vmClz);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        Le(boolA.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Ld() {
        FragmentBaseIotDeviceDetailKasauiBinding fragmentBaseIotDeviceDetailKasauiBinding = this._mBinding;
        if (fragmentBaseIotDeviceDetailKasauiBinding != null) {
            fragmentBaseIotDeviceDetailKasauiBinding.f(yd());
            fragmentBaseIotDeviceDetailKasauiBinding.h(this);
            fragmentBaseIotDeviceDetailKasauiBinding.setLifecycleOwner(this);
        }
        ContentExtVDB contentextvdb = this._mContentExtBinding;
        if (contentextvdb == null) {
            return;
        }
        contentextvdb.setLifecycleOwner(this);
    }

    private final void Le(boolean z11) {
        if (!z11) {
            boolean zJ0 = yd().j0();
            CardView cardView = rd().f31237b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(zJ0 ? 0 : 8);
            Wd(zJ0);
            return;
        }
        if (!kotlin.jvm.internal.j.c(yd().q0().getValue(), Boolean.TRUE)) {
            CardView cardView2 = rd().f31237b;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(8);
            Wd(false);
            return;
        }
        boolean zK0 = yd().k0();
        CardView cardView3 = rd().f31237b;
        kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
        cardView3.setVisibility(zK0 ? 0 : 8);
        Wd(zK0);
    }

    private final void Od() {
        List<MultiFeaturesGridView.FeatureData> listJd = jd();
        int i11 = listJd.size() != 4 ? 3 : 4;
        MultiFeaturesGridView multiFeaturesGridView = rd().f31251w;
        multiFeaturesGridView.f(i11);
        multiFeaturesGridView.setFeatureData(listJd);
        multiFeaturesGridView.setOnFeatureItemClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(IoTMVVMKasaBaseFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ad(SmartSwitchActivity.class, this$0.mDeviceIdMD5);
    }

    private final void de() {
        CardView cardView = rd().f31237b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            me();
        }
    }

    private final void le() {
        if (yd().getIsUserRoleTypeDevice()) {
            rd().f31238c.setVisibility(0);
        } else {
            rd().f31238c.setVisibility(8);
            me();
        }
        qb0.a.b("IoTDetail showLocalOnlyOrUserDeviceTips isUserRoleTypeDevice: " + yd().getIsUserRoleTypeDevice());
    }

    private final void me() {
        boolean zP0 = yd().p0();
        ImageView imageView = rd().f31244k;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (zP0 && yd().j0()) {
            yd().G();
        } else {
            rd().f31237b.setVisibility(8);
            Wd(false);
        }
        qb0.a.b("IoTDetail showLocalView isNoCloud: " + yd().j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void Ad(Class<?> cls, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, cls);
            intent.putExtra("device_id_md5", str);
            activity.startActivity(intent);
        }
    }

    public abstract void Cd();

    @CallSuper
    protected final void Ed(LayoutInflater inflater) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this._mContentExtBinding = (ContentExtVDB) DataBindingUtil.inflate(inflater, kd(), rd().f31240e, true);
    }

    public abstract void Fe();

    protected void Gd() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    public abstract void Ke();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void Ve(com.tplink.libbasenetwork.base.BaseALIoTDevice r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L6f
            com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r0 = r6.rd()
            android.content.Context r1 = r6.requireContext()
            java.lang.String r1 = com.tplink.iot.Utils.iot.q.f(r1, r7)
            java.lang.String r2 = "getDeviceName(requireContext(), device)"
            kotlin.jvm.internal.j.g(r1, r2)
            java.lang.CharSequence r1 = kotlin.text.l.F0(r1)
            java.lang.String r1 = r1.toString()
            android.widget.TextView r2 = r0.A
            r2.setText(r1)
            java.lang.String r1 = com.tplink.iot.Utils.iot.q.o(r7)
            java.lang.String r2 = "roomLocation"
            kotlin.jvm.internal.j.g(r1, r2)
            int r2 = r1.length()
            r3 = 1
            r4 = 0
            if (r2 <= 0) goto L33
            r2 = r3
            goto L34
        L33:
            r2 = r4
        L34:
            r5 = 8
            if (r2 == 0) goto L43
            android.widget.TextView r2 = r0.f31254z
            r2.setVisibility(r4)
            android.widget.TextView r2 = r0.f31254z
            r2.setText(r1)
            goto L48
        L43:
            android.widget.TextView r1 = r0.f31254z
            r1.setVisibility(r5)
        L48:
            com.tplink.hellotp.ui.TextViewPlus r0 = r0.B
            java.lang.String r1 = "tvSmartLightingMode"
            kotlin.jvm.internal.j.g(r0, r1)
            boolean r1 = r7.isTapoProtocolSwitch()
            if (r1 == 0) goto L67
            java.lang.Object r7 = r7.getLocalIoTDevice()
            java.lang.String r1 = "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice"
            kotlin.jvm.internal.j.f(r7, r1)
            com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r7 = (com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice) r7
            boolean r7 = r7.getSmartSwitchState()
            if (r7 != r3) goto L67
            goto L68
        L67:
            r3 = r4
        L68:
            if (r3 == 0) goto L6b
            goto L6c
        L6b:
            r4 = r5
        L6c:
            r0.setVisibility(r4)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment.Ve(com.tplink.libbasenetwork.base.BaseALIoTDevice):void");
    }

    public void _$_clearFindViewByIdCache() {
        this.f42343p.clear();
    }

    protected void ce(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        Le(z11);
    }

    protected final void fe(BaseALIoTDevice baseALIoTDevice) {
        this.mBaseALIoTDevice = baseALIoTDevice;
    }

    @CallSuper
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(requireActivity(), rd().f31250v);
        le();
        if (ds.a.f74850a.k(this.mDeviceIdMD5)) {
            rd().f31252x.setVisibility(0);
            rd().f31249s.setVisibility(0);
        } else {
            rd().f31252x.setVisibility(8);
            rd().f31249s.setVisibility(8);
        }
        Od();
        String string = getString(R.string.manual_connection_tip_title_1_2);
        kotlin.jvm.internal.j.g(string, "getString(R.string.manua…connection_tip_title_1_2)");
        String string2 = getString(R.string.smart_lighting_mode_detail_tips, string);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.smart…tail_tips, highLightText)");
        w0.j(rd().B, string2, string, ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.kasadevices.common.view.h
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                IoTMVVMKasaBaseFragment.Sd(this.f42485a);
            }
        });
        rd().f31243i.setGroupOnOffSelectedListener(this);
    }

    public abstract List<MultiFeaturesGridView.FeatureData> jd();

    protected final void je(boolean z11) {
        this.mIsToggleFromUser = z11;
    }

    @LayoutRes
    public abstract int kd();

    @CallSuper
    public void ne() {
        LiveData<BaseALIoTDevice> liveDataM = yd().M();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment$subscribeToViewModel$1
            final /* synthetic */ IoTMVVMKasaBaseFragment<ContentExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                this.this$0.fe(baseALIoTDevice);
                this.this$0.Ke();
                this.this$0.Ve(baseALIoTDevice);
            }
        };
        liveDataM.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTMVVMKasaBaseFragment.pe(lVar, obj);
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = yd().N();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final IoTMVVMKasaBaseFragment$subscribeToViewModel$2 ioTMVVMKasaBaseFragment$subscribeToViewModel$2 = new IoTMVVMKasaBaseFragment$subscribeToViewModel$2(this);
        liveDataN.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTMVVMKasaBaseFragment.re(ioTMVVMKasaBaseFragment$subscribeToViewModel$2, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = yd().O();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final IoTMVVMKasaBaseFragment$subscribeToViewModel$3 ioTMVVMKasaBaseFragment$subscribeToViewModel$3 = new IoTMVVMKasaBaseFragment$subscribeToViewModel$3(this);
        liveDataO.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTMVVMKasaBaseFragment.ve(ioTMVVMKasaBaseFragment$subscribeToViewModel$3, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = yd().a0();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment$subscribeToViewModel$4
            final /* synthetic */ IoTMVVMKasaBaseFragment<ContentExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    this.this$0.rd().f31247q.setVisibility(bool.booleanValue() ? 0 : 8);
                    if (this.this$0.yd().j0()) {
                        ImageView imageView = this.this$0.rd().f31247q;
                        kotlin.jvm.internal.j.g(imageView, "mBinding.ivRedPoint");
                        imageView.setVisibility(8);
                    }
                }
            }
        };
        liveDataA0.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTMVVMKasaBaseFragment.xe(lVar2, obj);
            }
        });
        LiveData<String> liveDataP = yd().P();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment$subscribeToViewModel$5
            final /* synthetic */ IoTMVVMKasaBaseFragment<ContentExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                this.this$0.Fe();
            }
        };
        liveDataP.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTMVVMKasaBaseFragment.De(lVar3, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            requireActivity().onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            Cd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only && yd().p0()) {
            CloudConnectGetStateActivity.qh(requireContext(), this.mDeviceIdMD5);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Gd();
        this.deviceBackgroundResolver = new DeviceBackgroundResolver(requireContext());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this._mBinding = FragmentBaseIotDeviceDetailKasauiBinding.d(inflater, container, false);
        Ed(inflater);
        return rd().getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._mBinding = null;
        this._mContentExtBinding = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onPause() {
        yd().A0();
        super.onPause();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onResume() {
        super.onResume();
        yd().y0();
        de();
        if (this.mIsFirstIn) {
            this.mIsFirstIn = false;
            yd().R();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ld();
        initView();
        ne();
    }

    /* JADX INFO: renamed from: pd, reason: from getter */
    protected final DeviceBackgroundResolver getDeviceBackgroundResolver() {
        return this.deviceBackgroundResolver;
    }

    /* JADX INFO: renamed from: qd, reason: from getter */
    protected final BaseALIoTDevice getMBaseALIoTDevice() {
        return this.mBaseALIoTDevice;
    }

    @Override // com.tplink.iot.widget.viewgroup.MultiFeaturesGridView.e
    public void r7(int i11) {
        if (i11 == 0) {
            ScheduleListKasaStyleActivity.nh(getContext(), this.mDeviceIdMD5, false);
            return;
        }
        if (i11 == 1) {
            Ad(AwayModeKasaStyleActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (i11 == 2) {
            Ad(TimerKasaStyleActivity.class, this.mDeviceIdMD5);
        } else {
            if (i11 != 3) {
                return;
            }
            if (so.a.h(this.mDeviceIdMD5, EnumIoTComponent.ENERGY_MONITORING)) {
                UsageKasaStyleActivity.qh(getContext(), this.mDeviceIdMD5);
            } else {
                RuntimeKasaStyleActivity.mh(getContext(), this.mDeviceIdMD5);
            }
        }
    }

    protected final FragmentBaseIotDeviceDetailKasauiBinding rd() {
        FragmentBaseIotDeviceDetailKasauiBinding fragmentBaseIotDeviceDetailKasauiBinding = this._mBinding;
        kotlin.jvm.internal.j.e(fragmentBaseIotDeviceDetailKasauiBinding);
        return fragmentBaseIotDeviceDetailKasauiBinding;
    }

    protected final ContentExtVDB sd() {
        ContentExtVDB contentextvdb = this._mContentExtBinding;
        kotlin.jvm.internal.j.e(contentextvdb);
        return contentextvdb;
    }

    /* JADX INFO: renamed from: td, reason: from getter */
    protected final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    /* JADX INFO: renamed from: ud, reason: from getter */
    protected final boolean getMIsToggleFromUser() {
        return this.mIsToggleFromUser;
    }

    protected final VM yd() {
        return (VM) this.mViewModel.getValue();
    }

    protected void Wd(boolean z11) {
    }

    @Override // com.tplink.iot.devices.switches.widget.GroupOnOffView.a
    public void p4(boolean z11) {
    }

    @Override // com.tplink.iot.devices.switches.widget.GroupOnOffView.a
    public void uc() {
    }
}
