package com.tplink.iot.kasadevices.onboarding.subg.view.firmware;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.iot.databinding.FragmentKasaSubgQsFirmwareBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevicescommon.widget.KasaSquareProgressBarButton;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import uo.y;

/* JADX INFO: compiled from: KasaSubGQsFirmwareFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\u0012\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/firmware/KasaSubGQsFirmwareFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSubgQsFirmwareBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareViewModel;", "Lpf0/j;", "initView", "me", "ne", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "downloadStatus", "Od", "re", "ve", "", NotificationCompat.CATEGORY_PROGRESS, "xe", "De", "fe", "ce", "Sd", "le", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "getLayoutId", "Ld", "Landroid/view/View;", "v", "onClick", "view", "onViewCreated", "", "e", "Ljava/lang/String;", "mDeviceIdMD5", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSubGQsFirmwareFragment extends KasaSubGBaseFragment<FragmentKasaSubgQsFirmwareBinding, SubGQsFirmwareViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44606f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: compiled from: KasaSubGQsFirmwareFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44607a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.TRV_KE110.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f44607a = iArr;
        }
    }

    private final void De() {
        ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33158a.setModeAndTextParams(2, getString(R.string.fw_installing));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Od(FwDownloadStatus fwDownloadStatus) {
        if (fwDownloadStatus == null) {
            ce();
        }
        switch (fwDownloadStatus.getErrorCode()) {
            case 2:
                ve();
                xe(0);
                break;
            case 3:
            default:
                ce();
                break;
            case 4:
                xe(fwDownloadStatus.getDownloadProgress());
                break;
            case 5:
                De();
                break;
            case 6:
                fe();
                break;
            case 7:
                Sd();
                break;
            case 8:
                le();
                break;
        }
    }

    private final void Sd() {
        this.f44597d.M.set(2);
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.l
            @Override // java.lang.Runnable
            public final void run() {
                KasaSubGQsFirmwareFragment.Wd(this.f44623a);
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(KasaSubGQsFirmwareFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Vc(KasaSubGQsFirmwareDoneFragment.class);
    }

    private final void ce() {
        this.f44597d.M.set(1);
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.j
            @Override // java.lang.Runnable
            public final void run() {
                KasaSubGQsFirmwareFragment.de(this.f44621a);
            }
        }, 5000L);
        y.q(this.f44597d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(KasaSubGQsFirmwareFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Vc(KasaSubGQsFirmwareDoneFragment.class);
    }

    private final void fe() {
        this.f44597d.M.set(0);
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.k
            @Override // java.lang.Runnable
            public final void run() {
                KasaSubGQsFirmwareFragment.je(this.f44622a);
            }
        }, 5000L);
        y.s(this.f44597d);
    }

    private final void initView() {
        ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).d(this);
        me();
        ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33166k.setAnimation(PostSetupFirmwareUpdateHelper.i(UpdateStatus.UPDATING));
        ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33166k.setRepeatCount(-1);
        re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(KasaSubGQsFirmwareFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Vc(KasaSubGQsFirmwareDoneFragment.class);
    }

    private final void le() {
        this.f44597d.M.set(3);
        Vc(KasaSubGQsFirmwareTransferFailFragment.class);
    }

    private final void me() {
        SubDeviceModel subDeviceModelJ0 = this.f44597d.J0();
        int[] iArr = a.f44607a;
        ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33161d.setImageAsset(iArr[subDeviceModelJ0.ordinal()] == 1 ? "svg/onboarding/background/kc_background_artwork.svg" : "svg/onboarding/background/kh100_background_artwork.svg");
        ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33162e.setImageAsset(iArr[this.f44597d.J0().ordinal()] == 1 ? "svg/onboarding/devicegraphics/ke110_device_artwork_big.svg" : "svg/onboarding/devicegraphics/ke100_device_artwork.svg");
    }

    private final void ne() {
        LiveData<FwDownloadStatus> liveDataC0 = ((SubGQsFirmwareViewModel) this.f44595b).c0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final KasaSubGQsFirmwareFragment$subscribeToViewModel$1 kasaSubGQsFirmwareFragment$subscribeToViewModel$1 = new KasaSubGQsFirmwareFragment$subscribeToViewModel$1(this);
        liveDataC0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSubGQsFirmwareFragment.pe(kasaSubGQsFirmwareFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void re() {
        FragmentKasaSubgQsFirmwareBinding fragmentKasaSubgQsFirmwareBinding = (FragmentKasaSubgQsFirmwareBinding) this.f44594a;
        fragmentKasaSubgQsFirmwareBinding.f33166k.h();
        ButtonWithProgress buttonWithProgress = fragmentKasaSubgQsFirmwareBinding.f33160c;
        kotlin.jvm.internal.j.g(buttonWithProgress, "buttonWithProgress");
        buttonWithProgress.setVisibility(0);
        KasaSquareProgressBarButton btnUpdate = fragmentKasaSubgQsFirmwareBinding.f33158a;
        kotlin.jvm.internal.j.g(btnUpdate, "btnUpdate");
        btnUpdate.setVisibility(8);
    }

    private final void ve() {
        FragmentKasaSubgQsFirmwareBinding fragmentKasaSubgQsFirmwareBinding = (FragmentKasaSubgQsFirmwareBinding) this.f44594a;
        fragmentKasaSubgQsFirmwareBinding.f33166k.q();
        fragmentKasaSubgQsFirmwareBinding.f33160c.c(false);
        ButtonWithProgress buttonWithProgress = fragmentKasaSubgQsFirmwareBinding.f33160c;
        kotlin.jvm.internal.j.g(buttonWithProgress, "buttonWithProgress");
        buttonWithProgress.setVisibility(8);
        KasaSquareProgressBarButton btnUpdate = fragmentKasaSubgQsFirmwareBinding.f33158a;
        kotlin.jvm.internal.j.g(btnUpdate, "btnUpdate");
        btnUpdate.setVisibility(0);
    }

    private final void xe(int i11) {
        KasaSquareProgressBarButton kasaSquareProgressBarButton = ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33158a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        sb2.append('%');
        kasaSquareProgressBarButton.setProgressModeAndTextParams(i11, getString(R.string.fw_downloading_prefix, sb2.toString()));
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public SubGQsFirmwareViewModel gd() {
        return (SubGQsFirmwareViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.mDeviceIdMD5)).get(SubGQsFirmwareViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44606f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_qs_firmware;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.button_with_progress) {
            ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33160c.c(true);
            ((FragmentKasaSubgQsFirmwareBinding) this.f44594a).f33160c.setEnabled(false);
            ((SubGQsFirmwareViewModel) this.f44595b).p0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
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
        initView();
        ne();
    }
}
