package com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.databinding.FragmentKasaKe110SetupDoneBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaKE110SetupDoneFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/roomthermostat/KasaKE110SetupDoneFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaKe110SetupDoneBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Cd", "Ad", "Dd", "", "getLayoutId", "gd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "", "e", "Z", "getContinueBind", "()Z", "setContinueBind", "(Z)V", "continueBind", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110SetupDoneFragment extends KasaSubGBaseFragment<FragmentKasaKe110SetupDoneBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean continueBind;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44707f = new LinkedHashMap();

    private final void Ad() {
        String strF = PostSetupFirmwareUpdateHelper.f();
        KasaLottieAnimationView kasaLottieAnimationView = ((FragmentKasaKe110SetupDoneBinding) this.f44594a).f33043i;
        kasaLottieAnimationView.setAnimation(strF);
        kasaLottieAnimationView.setRepeatCount(0);
        kasaLottieAnimationView.q();
    }

    private final void Cd() {
        ((FragmentKasaKe110SetupDoneBinding) this.f44594a).f33038c.setImageAsset("svg/devicedetail/ic_t300_connect_background.svg");
        ((FragmentKasaKe110SetupDoneBinding) this.f44594a).f33039d.setImageAsset("svg/onboarding/devicegraphics/ke110_device_artwork.svg");
    }

    private final void Dd() {
        TextView textView = ((FragmentKasaKe110SetupDoneBinding) this.f44594a).f33037b;
        kotlin.jvm.internal.j.g(textView, "binding.buttonSecondary");
        textView.setVisibility(this.continueBind ? 0 : 8);
        ((FragmentKasaKe110SetupDoneBinding) this.f44594a).f33041f.setText(getString(this.continueBind ? R.string.ke110_ob_setup_and_bind_done : R.string.ke110_ob_setup_done_title));
    }

    public void _$_clearFindViewByIdCache() {
        this.f44707f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_ke110_setup_done;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.button_done) && (numValueOf == null || numValueOf.intValue() != R.id.img_close)) {
            z11 = false;
        }
        if (z11) {
            jd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.button_secondary) {
            Zc();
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
        this.f44596c.Le();
        Bundle arguments = getArguments();
        this.continueBind = arguments != null ? arguments.getBoolean("CONTINUE_BIND") : false;
        ((FragmentKasaKe110SetupDoneBinding) this.f44594a).d(this);
        Cd();
        Ad();
        Dd();
    }
}
