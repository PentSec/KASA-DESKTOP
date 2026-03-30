package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.x0;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.FragmentSubgQsFirmwareDoneBinding;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareDoneViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraTapoCareIntroduceViewModel;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: SubGQsFirmwareDoneFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGQsFirmwareDoneFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgQsFirmwareDoneBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareDoneViewModel;", "Lpf0/j;", "Wd", "de", "fe", "Ed", "ce", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Sd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraTapoCareIntroduceViewModel;", "e", "Lpf0/f;", "Od", "()Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraTapoCareIntroduceViewModel;", "subCameraTapoCareIntroduceViewModel", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGQsFirmwareDoneFragment extends SubGBaseFragment<FragmentSubgQsFirmwareDoneBinding, SubGQsFirmwareDoneViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f56554f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f subCameraTapoCareIntroduceViewModel = kotlin.b.b(new yf0.a<SubCameraTapoCareIntroduceViewModel>() { // from class: com.tplink.iot.view.quicksetup.sub.SubGQsFirmwareDoneFragment$subCameraTapoCareIntroduceViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SubCameraTapoCareIntroduceViewModel invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (SubCameraTapoCareIntroduceViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubCameraTapoCareIntroduceViewModel.class);
        }
    });

    /* JADX INFO: compiled from: SubGQsFirmwareDoneFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/quicksetup/sub/SubGQsFirmwareDoneFragment$b", "Lcom/tplink/iot/Utils/x0$h;", "Landroid/view/View;", "view", "Lpf0/j;", "onClick", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends x0.h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SubGQsFirmwareDoneFragment f56555e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i11, SubGQsFirmwareDoneFragment subGQsFirmwareDoneFragment) {
            super(i11, i11, true);
            this.f56555e = subGQsFirmwareDoneFragment;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            kotlin.jvm.internal.j.h(view, "view");
            String strValue = this.f56555e.f56518d.J0().value();
            FragmentManager childFragmentManager = this.f56555e.getChildFragmentManager();
            kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
            DeviceLowBatteryUtils.b(strValue, childFragmentManager);
        }
    }

    private final void Ed() {
        if (this.f56518d.J0().isCamera()) {
            ze0.q<Pair<DeviceCloudProductV2, List<OrderInfo>>> qVarO0 = Od().r(this.f56518d.E0(), this.f56518d.K0().getDeviceType()).o0(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.SubGQsFirmwareDoneFragment$checkTapoCareTrialResultIfNeeded$1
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
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
                    }
                }
            };
            qVarO0.H(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.b0
                @Override // df0.g
                public final void accept(Object obj) {
                    SubGQsFirmwareDoneFragment.Gd(lVar, obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.view.quicksetup.sub.c0
                @Override // df0.a
                public final void run() {
                    SubGQsFirmwareDoneFragment.Ld();
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld() {
        com.tplink.iot.Utils.extension.l.j();
    }

    private final SubCameraTapoCareIntroduceViewModel Od() {
        return (SubCameraTapoCareIntroduceViewModel) this.subCameraTapoCareIntroduceViewModel.getValue();
    }

    private final void Wd() {
        String string = getString(R.string.battery_please_replace_battery);
        kotlin.jvm.internal.j.g(string, "getString(R.string.battery_please_replace_battery)");
        StringBuilder sb2 = new StringBuilder();
        String string2 = getString(R.string.subg_qs_firmware_low_battery_hint);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.subg_…irmware_low_battery_hint)");
        sb2.append(kotlin.text.t.y(string2, "Kasa", "Tapo", false, 4, null));
        sb2.append(' ');
        sb2.append(string);
        String string3 = sb2.toString();
        int iQ = StringsKt__StringsKt.Q(string3, string, 0, false, 6, null);
        if (iQ != -1) {
            int length = string.length() + iQ;
            int color = ContextCompat.getColor(requireContext(), R.color.common_iot_purple);
            SpannableString spannableString = new SpannableString(string3);
            spannableString.setSpan(new b(color, this), iQ, length, 33);
            TextView textView = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35483o;
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35483o.setText(string3);
        }
        TextView textView2 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35488v;
        String string4 = getString(R.string.subg_qs_firmware_continue_use_and_update_later);
        kotlin.jvm.internal.j.g(string4, "getString(R.string.subg_…nue_use_and_update_later)");
        textView2.setText(kotlin.text.t.y(string4, "Kasa", "Tapo", false, 4, null));
    }

    private final void ce() {
        Fragment fragmentA = FirmwareErrorStatusUtils.a(this.f56518d.J0().value(), true);
        if (fragmentA instanceof BaseBottomSheetFragment) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
            ((BaseBottomSheetFragment) fragmentA).showSingle(childFragmentManager);
        }
    }

    private final void de() {
        ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35474a.setText(rd() ? pr.a.h(this.f56518d.J0().value()) ? getString(R.string.switch_install_guide_title) : sd() ? getString(R.string.common_next) : getString(R.string.light_strip_placement_guide) : getString(R.string.common_done));
    }

    private final void fe() {
        int i11 = this.f56518d.M.get();
        if (i11 == -1) {
            ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35487s.setText(R.string.firmware_update_failed);
            TextView textView = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35486r;
            kotlin.jvm.internal.j.g(textView, "binding.tvTip2");
            textView.setVisibility(8);
            LinearLayout linearLayout = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35480g;
            kotlin.jvm.internal.j.g(linearLayout, "binding.llLowBattery");
            linearLayout.setVisibility(0);
            ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35476c.setImageResource(this.f56518d.Y0().k());
            LinearLayout linearLayout2 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35481i;
            kotlin.jvm.internal.j.g(linearLayout2, "binding.llRestart");
            linearLayout2.setVisibility(8);
            return;
        }
        if (i11 == 1) {
            ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35487s.setText(R.string.quicksetup_plug_firmware_fail_later);
            TextView textView2 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35486r;
            String string = getString(R.string.quicksetup_plug_firmware_fail_later_unable);
            kotlin.jvm.internal.j.g(string, "getString(R.string.quick…rmware_fail_later_unable)");
            textView2.setText(kotlin.text.t.y(string, "Kasa", "Tapo", false, 4, null));
            ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35476c.setImageResource(this.f56518d.Y0().k());
            LinearLayout linearLayout3 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35481i;
            kotlin.jvm.internal.j.g(linearLayout3, "binding.llRestart");
            linearLayout3.setVisibility(8);
            return;
        }
        if (i11 != 2) {
            ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35487s.setText(R.string.quicksetup_success_all_congratulations);
            TextView textView3 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35486r;
            String string2 = getString(R.string.quicksetup_plug_firmware_success_use);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.quick…lug_firmware_success_use)");
            textView3.setText(kotlin.text.t.y(string2, "Kasa", "Tapo", false, 4, null));
            ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35476c.setImageResource(this.f56518d.Y0().v());
            LinearLayout linearLayout4 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35481i;
            kotlin.jvm.internal.j.g(linearLayout4, "binding.llRestart");
            linearLayout4.setVisibility(8);
            return;
        }
        ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35487s.setText(R.string.subg_qs_firmware_ready_to_go);
        TextView textView4 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35486r;
        String string3 = getString(R.string.subg_qs_firmware_firmware_installed_later_hint);
        kotlin.jvm.internal.j.g(string3, "getString(R.string.subg_…are_installed_later_hint)");
        textView4.setText(kotlin.text.t.y(string3, "Kasa", "Tapo", false, 4, null));
        ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35476c.setImageResource(this.f56518d.Y0().v());
        LinearLayout linearLayout5 = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35481i;
        kotlin.jvm.internal.j.g(linearLayout5, "binding.llRestart");
        linearLayout5.setVisibility(0);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public SubGQsFirmwareDoneViewModel cd() {
        return (SubGQsFirmwareDoneViewModel) new ViewModelProvider(this).get(SubGQsFirmwareDoneViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56554f.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_qs_firmware_done;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_restart_device) {
            ce();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_add_device) {
            Tc();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_done) {
            pd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_secondary) {
            gd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        this.f56517c.Le();
        Wd();
        de();
        fe();
        Button button = ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35475b;
        kotlin.jvm.internal.j.g(button, "binding.btnSecondary");
        button.setVisibility(rd() ? 0 : 8);
        ((FragmentSubgQsFirmwareDoneBinding) this.f56515a).f35484p.setPaintFlags(8);
        Ed();
    }
}
