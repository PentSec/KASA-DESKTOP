package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv;

import android.view.View;
import com.tplink.iot.databinding.FragmentKasaTrvInstallWirelessLedNotBlinkingBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVInstallWirelessLEDNotBlinkingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallWirelessLEDNotBlinkingFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvInstallWirelessLedNotBlinkingBinding;", "", "getLayoutId", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVInstallWirelessLEDNotBlinkingFragment extends KasaTRVInstallBaseFragment<FragmentKasaTrvInstallWirelessLedNotBlinkingBinding> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44638f = new LinkedHashMap();

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44638f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_install_wireless_led_not_blinking;
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
