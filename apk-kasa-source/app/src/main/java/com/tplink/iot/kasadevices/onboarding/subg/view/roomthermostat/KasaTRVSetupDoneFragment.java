package com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.databinding.FragmentKasaTrvSetupDoneBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSetupDoneFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u001a\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/roomthermostat/KasaTRVSetupDoneFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvSetupDoneBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Cd", "Ad", "", "getLayoutId", "gd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSetupDoneFragment extends KasaSubGBaseFragment<FragmentKasaTrvSetupDoneBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44717e = new LinkedHashMap();

    private final void Ad() {
        String strF = PostSetupFirmwareUpdateHelper.f();
        KasaLottieAnimationView kasaLottieAnimationView = ((FragmentKasaTrvSetupDoneBinding) this.f44594a).f33375i;
        kasaLottieAnimationView.setAnimation(strF);
        kasaLottieAnimationView.setRepeatCount(0);
        kasaLottieAnimationView.q();
    }

    private final void Cd() {
        ((FragmentKasaTrvSetupDoneBinding) this.f44594a).f33370c.setImageAsset("svg/onboarding/background/kh100_background_artwork.svg");
        ((FragmentKasaTrvSetupDoneBinding) this.f44594a).f33371d.setImageAsset("svg/onboarding/devicegraphics/ke100_device_artwork.svg");
    }

    public void _$_clearFindViewByIdCache() {
        this.f44717e.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_setup_done;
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
            Tc();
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
        ((FragmentKasaTrvSetupDoneBinding) this.f44594a).d(this);
        Cd();
        TextView textView = ((FragmentKasaTrvSetupDoneBinding) this.f44594a).f33369b;
        kotlin.jvm.internal.j.g(textView, "binding.buttonSecondary");
        textView.setVisibility(sd() ^ true ? 0 : 8);
        Ad();
    }
}
