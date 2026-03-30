package com.tplink.iot.view.home.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.FragmentHomeOfflineDeviceActionBinding;
import com.tplink.iot.devices.sensor.view.SensorEventsLogActivity;
import com.tplink.iot.devices.ths.view.THSHistoryDataActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity;
import com.tplink.iot.view.cloudvideo.CloudVideoListActivity;
import com.tplink.iot.view.home.DeviceOfflineTroubleshootingActivity;
import com.tplink.iot.view.iothub.HubEventLogActivity;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import pf0.f;
import uo.o;
import uo.x;

/* JADX INFO: compiled from: HomeOfflineDeviceActionSheet.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0016\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002?@B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\u001a\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001dH\u0016J\b\u0010\"\u001a\u00020\u0004H\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020$H\u0016J\b\u0010'\u001a\u00020&H\u0016J\u000e\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+R\u0016\u00100\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00105\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006A"}, d2 = {"Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentHomeOfflineDeviceActionBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "ud", "yd", "Od", "Cd", "Ed", "", "visible", "Ld", "Ad", "Dd", "jd", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "qd", "gd", "kd", "pd", "Gd", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "Landroid/view/View;", "view", "onViewCreated", "v", "onClick", "dismiss", "dismissAllowingStateLoss", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "getTagName", "Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet$a;", "callback", "sd", "Landroid/content/DialogInterface$OnDismissListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "td", "g", "Ljava/lang/String;", "mDeviceIdMD5", "i", "Lpf0/f;", "cd", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "k", "Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet$a;", "mActionCallback", "o", "Landroid/content/DialogInterface$OnDismissListener;", "mDismissListener", "<init>", "()V", "q", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class HomeOfflineDeviceActionSheet extends BaseBottomSheetFragment<FragmentHomeOfflineDeviceActionBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private a mActionCallback;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DialogInterface.OnDismissListener mDismissListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f50782p = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mBaseALIoTDevice = b.b(new yf0.a<BaseALIoTDevice>() { // from class: com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet$mBaseALIoTDevice$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BaseALIoTDevice invoke() {
            return TPIoTClientManager.W0(this.this$0.mDeviceIdMD5);
        }
    });

    /* JADX INFO: compiled from: HomeOfflineDeviceActionSheet.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet$a;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HomeOfflineDeviceActionSheet.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet$b;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final HomeOfflineDeviceActionSheet a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            HomeOfflineDeviceActionSheet homeOfflineDeviceActionSheet = new HomeOfflineDeviceActionSheet();
            homeOfflineDeviceActionSheet.setArguments(bundle);
            return homeOfflineDeviceActionSheet;
        }

        private Companion() {
        }
    }

    private final void Ad(boolean z11) {
        TextView textView = getMBinding().f32923e;
        j.g(textView, "mBinding.tvEventLog");
        textView.setVisibility(z11 ? 0 : 8);
    }

    private final void Cd() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        if (baseALIoTDeviceCd != null) {
            Ad((baseALIoTDeviceCd.isTapoProtocolHub() && !baseALIoTDeviceCd.isLocalOnly()) || (baseALIoTDeviceCd.isTapoSensor() && !rr.a.e(baseALIoTDeviceCd)));
        }
    }

    private final void Dd(boolean z11) {
        TextView textView = getMBinding().f32924f;
        j.g(textView, "mBinding.tvHistoricalData");
        textView.setVisibility(z11 ? 0 : 8);
    }

    private final void Ed() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        if (baseALIoTDeviceCd != null) {
            Dd(rr.a.e(baseALIoTDeviceCd) || tr.a.q(baseALIoTDeviceCd));
        }
    }

    private final void Gd() {
        a aVar = this.mActionCallback;
        if (aVar != null) {
            aVar.a();
        }
        dismissAllowingStateLoss();
    }

    private final void Ld(boolean z11) {
        TextView textView = getMBinding().f32920b;
        j.g(textView, "mBinding.tvCloudVideo");
        textView.setVisibility(z11 ? 0 : 8);
    }

    private final void Od() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        if (baseALIoTDeviceCd != null) {
            Ld(baseALIoTDeviceCd.isCamera() && !TextUtils.isEmpty(baseALIoTDeviceCd.getDeviceId()) && !baseALIoTDeviceCd.isUserRoleTypeDevice() && yz.b.h(baseALIoTDeviceCd.getDeviceIdMD5()) && yz.b.g());
        }
    }

    private final BaseALIoTDevice cd() {
        return (BaseALIoTDevice) this.mBaseALIoTDevice.getValue();
    }

    private final void gd() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        String deviceId = baseALIoTDeviceCd != null ? baseALIoTDeviceCd.getDeviceId() : null;
        if (deviceId == null) {
            dismissAllowingStateLoss();
            return;
        }
        Intent intent = new Intent(requireActivity(), (Class<?>) CloudVideoListActivity.class);
        intent.putExtra("cloud_video_device_id", deviceId);
        requireActivity().startActivity(intent);
        dismissAllowingStateLoss();
    }

    private final void jd() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        if (baseALIoTDeviceCd != null) {
            qd(baseALIoTDeviceCd);
            DeviceOfflineTroubleshootingActivity.Ih(requireActivity(), baseALIoTDeviceCd.getDeviceType(), baseALIoTDeviceCd.getDeviceModel(), baseALIoTDeviceCd.getDeviceHwVer(), this.mDeviceIdMD5);
        }
        dismissAllowingStateLoss();
    }

    private final void kd() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        if (baseALIoTDeviceCd != null) {
            String strF = q.f(getContext(), baseALIoTDeviceCd);
            j.g(strF, "getDeviceName(context, this)");
            String location = q.e(getContext(), baseALIoTDeviceCd);
            if (baseALIoTDeviceCd.isTapoProtocolHub()) {
                o.d(baseALIoTDeviceCd.getDeviceIdMD5());
                HubEventLogActivity.Companion companion = HubEventLogActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                j.g(contextRequireContext, "requireContext()");
                String deviceIdMD5 = baseALIoTDeviceCd.getDeviceIdMD5();
                j.g(deviceIdMD5, "deviceIdMD5");
                j.g(location, "location");
                companion.a(contextRequireContext, deviceIdMD5, strF, location);
            } else if (baseALIoTDeviceCd.isTapoSensor()) {
                SensorEventsLogActivity.Companion companion2 = SensorEventsLogActivity.INSTANCE;
                Context contextRequireContext2 = requireContext();
                j.g(contextRequireContext2, "requireContext()");
                String deviceIdMD52 = baseALIoTDeviceCd.getDeviceIdMD5();
                j.g(deviceIdMD52, "deviceIdMD5");
                j.g(location, "location");
                companion2.b(contextRequireContext2, deviceIdMD52, strF, location);
            }
        }
        dismissAllowingStateLoss();
    }

    private final void pd() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        if (baseALIoTDeviceCd != null) {
            if (rr.a.e(baseALIoTDeviceCd)) {
                x.k(baseALIoTDeviceCd.getDeviceIdMD5());
                THSHistoryDataActivity.Companion companion = THSHistoryDataActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                j.g(contextRequireContext, "requireContext()");
                String deviceIdMD5 = baseALIoTDeviceCd.getDeviceIdMD5();
                j.g(deviceIdMD5, "deviceIdMD5");
                companion.a(contextRequireContext, deviceIdMD5);
            } else if (tr.a.q(baseALIoTDeviceCd)) {
                KasaTRVTempDetailReportsActivity.Companion companion2 = KasaTRVTempDetailReportsActivity.INSTANCE;
                Context contextRequireContext2 = requireContext();
                j.g(contextRequireContext2, "requireContext()");
                String deviceIdMD52 = baseALIoTDeviceCd.getDeviceIdMD5();
                j.g(deviceIdMD52, "deviceIdMD5");
                companion2.c(contextRequireContext2, deviceIdMD52);
            }
        }
        dismissAllowingStateLoss();
    }

    private final void qd(BaseALIoTDevice baseALIoTDevice) {
        if (rr.a.e(baseALIoTDevice)) {
            x.l(baseALIoTDevice.getDeviceIdMD5());
        }
    }

    public static final HomeOfflineDeviceActionSheet rd(String str) {
        return INSTANCE.a(str);
    }

    private final void ud() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        boolean z11 = false;
        if (baseALIoTDeviceCd != null && baseALIoTDeviceCd.isKasa()) {
            z11 = true;
        }
        if (z11) {
            getMBinding().f32921c.setText(R.string.alert_device_unreachable_message);
        } else {
            getMBinding().f32921c.setText(R.string.device_offline_desc);
        }
    }

    private final void yd() {
        BaseALIoTDevice baseALIoTDeviceCd = cd();
        boolean z11 = (baseALIoTDeviceCd == null || !baseALIoTDeviceCd.isKasa() || baseALIoTDeviceCd.getEnumDeviceType() == EnumDeviceType.KASA_CAMERA) ? false : true;
        TextView textView = getMBinding().f32922d;
        j.g(textView, "mBinding.tvDetails");
        textView.setVisibility(z11 ^ true ? 0 : 8);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f50782p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        DialogInterface.OnDismissListener onDismissListener = this.mDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(getDialog());
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        DialogInterface.OnDismissListener onDismissListener = this.mDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(getDialog());
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_home_offline_device_action;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().cancelable(true).hideable(false).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public String getTagName() {
        return "HomeOfflineDeviceActionSheet.TAG";
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(this);
        ud();
        yd();
        Od();
        Cd();
        Ed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        switch (v11.getId()) {
            case R.id.tv_cancel /* 2131369025 */:
                dismissAllowingStateLoss();
                break;
            case R.id.tv_cloud_video /* 2131369069 */:
                gd();
                break;
            case R.id.tv_details /* 2131369160 */:
                jd();
                break;
            case R.id.tv_event_log /* 2131369281 */:
                kd();
                break;
            case R.id.tv_historical_data /* 2131369380 */:
                pd();
                break;
            case R.id.tv_remove /* 2131369756 */:
                Gd();
                break;
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        if (cd() == null) {
            dismissAllowingStateLoss();
        }
    }

    public final void sd(a callback) {
        j.h(callback, "callback");
        this.mActionCallback = callback;
    }

    public final void td(DialogInterface.OnDismissListener listener) {
        j.h(listener, "listener");
        this.mDismissListener = listener;
    }
}
