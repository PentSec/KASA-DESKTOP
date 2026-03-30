package com.tplink.iot.kasadevices.onboarding.subg.view.firmware;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.Utils.x0;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.FragmentKasaSubgQsFirmwareDoneBinding;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallTestDeviceFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareDoneViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraTapoCareIntroduceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import uo.y;
import ze0.q;

/* JADX INFO: compiled from: KasaSubGQsFirmwareDoneFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/firmware/KasaSubGQsFirmwareDoneFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSubgQsFirmwareDoneBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareDoneViewModel;", "Lpf0/j;", "de", "ce", "fe", "je", "Lcom/tplink/hellotp/features/onboarding/postsetupfirmwareupdate/UpdateStatus;", "status", "Wd", "Ed", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Sd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraTapoCareIntroduceViewModel;", "e", "Lpf0/f;", "Od", "()Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraTapoCareIntroduceViewModel;", "subCameraTapoCareIntroduceViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSubGQsFirmwareDoneFragment extends KasaSubGBaseFragment<FragmentKasaSubgQsFirmwareDoneBinding, SubGQsFirmwareDoneViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44602f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f subCameraTapoCareIntroduceViewModel = kotlin.b.b(new yf0.a<SubCameraTapoCareIntroduceViewModel>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareDoneFragment$subCameraTapoCareIntroduceViewModel$2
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

    /* JADX INFO: compiled from: KasaSubGQsFirmwareDoneFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44603a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.TRV_KE110.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubDeviceModel.TRV_KE100.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubDeviceModel.TRV_E100.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44603a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaSubGQsFirmwareDoneFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/onboarding/subg/view/firmware/KasaSubGQsFirmwareDoneFragment$b", "Lcom/tplink/iot/Utils/x0$h;", "Landroid/view/View;", "view", "Lpf0/j;", "onClick", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends x0.h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ KasaSubGQsFirmwareDoneFragment f44604e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i11, KasaSubGQsFirmwareDoneFragment kasaSubGQsFirmwareDoneFragment) {
            super(i11, i11, true);
            this.f44604e = kasaSubGQsFirmwareDoneFragment;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            kotlin.jvm.internal.j.h(view, "view");
            String strValue = ((KasaSubGBaseFragment) this.f44604e).f44597d.J0().value();
            FragmentManager childFragmentManager = this.f44604e.getChildFragmentManager();
            kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
            DeviceLowBatteryUtils.b(strValue, childFragmentManager);
        }
    }

    private final void Ed() {
        if (this.f44597d.J0().isCamera()) {
            q<Pair<DeviceCloudProductV2, List<OrderInfo>>> qVarO0 = Od().r(this.f44597d.E0(), this.f44597d.K0().getDeviceType()).o0(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareDoneFragment$checkTapoCareTrialResultIfNeeded$1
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
            qVarO0.H(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.g
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaSubGQsFirmwareDoneFragment.Gd(lVar, obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.h
                @Override // df0.a
                public final void run() {
                    KasaSubGQsFirmwareDoneFragment.Ld();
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

    private final void Wd(UpdateStatus updateStatus) {
        String strI = PostSetupFirmwareUpdateHelper.i(updateStatus);
        KasaLottieAnimationView kasaLottieAnimationView = ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33180k;
        kasaLottieAnimationView.setAnimation(strI);
        kasaLottieAnimationView.setRepeatCount(0);
        kasaLottieAnimationView.q();
    }

    private final void ce() {
        String string = getString(R.string.battery_please_replace_battery);
        kotlin.jvm.internal.j.g(string, "getString(R.string.battery_please_replace_battery)");
        String str = getString(R.string.subg_qs_firmware_low_battery_hint) + ' ' + string;
        int iQ = StringsKt__StringsKt.Q(str, string, 0, false, 6, null);
        if (iQ == -1) {
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33179i.setText(str);
            return;
        }
        int length = string.length() + iQ;
        int color = ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new b(color, this), iQ, length, 33);
        TextViewPlus textViewPlus = ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33179i;
        textViewPlus.setText(spannableString);
        textViewPlus.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void de() {
        SubDeviceModel subDeviceModelJ0 = this.f44597d.J0();
        int[] iArr = a.f44603a;
        ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33174c.setImageAsset(iArr[subDeviceModelJ0.ordinal()] == 1 ? "svg/onboarding/background/kc_background_artwork.svg" : "svg/onboarding/background/kh100_background_artwork.svg");
        ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33175d.setImageAsset(iArr[this.f44597d.J0().ordinal()] == 1 ? "svg/onboarding/devicegraphics/ke110_device_artwork_big.svg" : "svg/onboarding/devicegraphics/ke100_device_artwork.svg");
    }

    private final void fe() {
        ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33172a.setText(sd() ? pr.a.h(this.f44597d.J0().value()) ? getString(R.string.switch_install_guide_title) : getString(R.string.light_strip_placement_guide) : getString(R.string.common_done));
    }

    private final void je() {
        int i11 = this.f44597d.M.get();
        if (i11 == -1) {
            Wd(UpdateStatus.FAILED);
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33178g.setText(R.string.firmware_update_failed);
            TextViewPlus textViewPlus = ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33177f;
            kotlin.jvm.internal.j.g(textViewPlus, "binding.textSubtitle");
            textViewPlus.setVisibility(8);
            LinearLayout linearLayout = ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33176e;
            kotlin.jvm.internal.j.g(linearLayout, "binding.llLowBattery");
            linearLayout.setVisibility(0);
            return;
        }
        if (i11 == 1) {
            Wd(UpdateStatus.FAILED);
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33178g.setText(R.string.quicksetup_plug_firmware_fail_later);
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33177f.setText(R.string.quicksetup_plug_firmware_fail_later_unable);
        } else if (i11 != 2) {
            Wd(UpdateStatus.SUCCEED);
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33178g.setText(R.string.quicksetup_success_all_congratulations);
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33177f.setText(R.string.quicksetup_plug_firmware_success_use);
        } else {
            Wd(UpdateStatus.SUCCEED);
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33178g.setText(R.string.subg_qs_firmware_ready_to_go);
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33177f.setText(R.string.subg_qs_firmware_firmware_installed_later_hint);
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public SubGQsFirmwareDoneViewModel gd() {
        return (SubGQsFirmwareDoneViewModel) new ViewModelProvider(this).get(SubGQsFirmwareDoneViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44602f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_qs_firmware_done;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.button_primary) {
            if (numValueOf != null && numValueOf.intValue() == R.id.button_secondary) {
                Tc();
                return;
            }
            return;
        }
        int i11 = a.f44603a[this.f44597d.J0().ordinal()];
        if (i11 == 1) {
            Vc(KasaKE110InstallTestDeviceFragment.class);
        } else if (i11 == 2 || i11 == 3) {
            Vc(KasaSubGDisplaySettingFragment.class);
        } else {
            qd();
        }
        y.H(this.f44597d);
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        this.f44596c.Le();
        ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).d(this);
        de();
        ce();
        fe();
        je();
        TextViewPlus textViewPlus = ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33173b;
        kotlin.jvm.internal.j.g(textViewPlus, "binding.buttonSecondary");
        textViewPlus.setVisibility(sd() ^ true ? 0 : 8);
        Ed();
        if (this.f44597d.J0().isSubgTRV()) {
            ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33172a.setText(getString(R.string.button_next));
            TextViewPlus textViewPlus2 = ((FragmentKasaSubgQsFirmwareDoneBinding) this.f44594a).f33173b;
            kotlin.jvm.internal.j.g(textViewPlus2, "binding.buttonSecondary");
            textViewPlus2.setVisibility(8);
        }
    }
}
