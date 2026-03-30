package com.tplink.iot.kasadevices.onboarding.subg.view.firmware;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.databinding.FragmentKasaSubgQsFirmwareTransferFailBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.view.quicksetup.sub.SubGQsFirmwareRestartGuideFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaSubGQsFirmwareTransferFailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/firmware/KasaSubGQsFirmwareTransferFailFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSubgQsFirmwareTransferFailBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Cd", "Ad", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "", "getLayoutId", "gd", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSubGQsFirmwareTransferFailFragment extends KasaSubGBaseFragment<FragmentKasaSubgQsFirmwareTransferFailBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44610e = new LinkedHashMap();

    /* JADX INFO: compiled from: KasaSubGQsFirmwareTransferFailFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44611a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.TRV_KE110.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f44611a = iArr;
        }
    }

    private final void Ad() {
        String strI = PostSetupFirmwareUpdateHelper.i(UpdateStatus.FAILED);
        KasaLottieAnimationView kasaLottieAnimationView = ((FragmentKasaSubgQsFirmwareTransferFailBinding) this.f44594a).f33201g;
        kasaLottieAnimationView.setAnimation(strI);
        kasaLottieAnimationView.setRepeatCount(0);
        kasaLottieAnimationView.q();
    }

    private final void Cd() {
        SubDeviceModel subDeviceModelJ0 = this.f44597d.J0();
        int[] iArr = a.f44611a;
        ((FragmentKasaSubgQsFirmwareTransferFailBinding) this.f44594a).f33197c.setImageAsset(iArr[subDeviceModelJ0.ordinal()] == 1 ? "svg/onboarding/background/kc_background_artwork.svg" : "svg/onboarding/background/kh100_background_artwork.svg");
        ((FragmentKasaSubgQsFirmwareTransferFailBinding) this.f44594a).f33198d.setImageAsset(iArr[this.f44597d.J0().ordinal()] == 1 ? "svg/onboarding/devicegraphics/ke110_device_artwork_big.svg" : "svg/onboarding/devicegraphics/ke100_device_artwork.svg");
    }

    public void _$_clearFindViewByIdCache() {
        this.f44610e.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_qs_firmware_transfer_fail;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.button_primary) {
            Wc(SubGQsFirmwareRestartGuideFragment.class, cd(this.f44597d.P0()));
        } else if (numValueOf != null && numValueOf.intValue() == R.id.button_secondary) {
            qd();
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
        super.onViewCreated(view, bundle);
        this.f44596c.Le();
        Cd();
        ((FragmentKasaSubgQsFirmwareTransferFailBinding) this.f44594a).d(this);
        Ad();
    }
}
