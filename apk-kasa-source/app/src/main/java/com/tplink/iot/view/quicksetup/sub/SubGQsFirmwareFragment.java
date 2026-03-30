package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubgQsFirmwareBinding;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGQsFirmwareFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0012\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGQsFirmwareFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgQsFirmwareBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareViewModel;", "Lpf0/j;", "ce", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "downloadStatus", "Gd", "fe", "", NotificationCompat.CATEGORY_PROGRESS, "je", "le", "Sd", "Od", "Ld", "Wd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "getLayoutId", "Ed", "Landroid/view/View;", "v", "onClick", "view", "onViewCreated", "", "e", "Ljava/lang/String;", "mDeviceIdMD5", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGQsFirmwareFragment extends SubGBaseFragment<FragmentSubgQsFirmwareBinding, SubGQsFirmwareViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f56558f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gd(FwDownloadStatus fwDownloadStatus) {
        if (fwDownloadStatus == null) {
            Od();
        }
        switch (fwDownloadStatus.getErrorCode()) {
            case 2:
                fe();
                je(0);
                break;
            case 3:
            default:
                Od();
                break;
            case 4:
                je(fwDownloadStatus.getDownloadProgress());
                break;
            case 5:
                le();
                break;
            case 6:
                Sd();
                break;
            case 7:
                Ld();
                break;
            case 8:
                Wd();
                break;
        }
    }

    private final void Ld() {
        this.f56518d.M.set(2);
        this.f56517c.Od("SubGQsFirmwareDoneFragment.TAG", null);
    }

    private final void Od() {
        this.f56518d.M.set(1);
        this.f56517c.Od("SubGQsFirmwareDoneFragment.TAG", null);
    }

    private final void Sd() {
        this.f56518d.M.set(0);
        this.f56517c.Od("SubGQsFirmwareDoneFragment.TAG", null);
    }

    private final void Wd() {
        this.f56518d.M.set(3);
        this.f56517c.Od("SubGQsFirmwareTransferFailFragment.TAG", null);
    }

    private final void ce() {
        LiveData<FwDownloadStatus> liveDataC0 = ((SubGQsFirmwareViewModel) this.f56516b).c0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final SubGQsFirmwareFragment$subscribeToViewModel$1 subGQsFirmwareFragment$subscribeToViewModel$1 = new SubGQsFirmwareFragment$subscribeToViewModel$1(this);
        liveDataC0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubGQsFirmwareFragment.de(subGQsFirmwareFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void fe() {
        TPRefreshableButton2 tPRefreshableButton2 = ((FragmentSubgQsFirmwareBinding) this.f56515a).f35461a;
        kotlin.jvm.internal.j.g(tPRefreshableButton2, "binding.btnUpdate");
        tPRefreshableButton2.setVisibility(4);
        ProgressBarButton progressBarButton = ((FragmentSubgQsFirmwareBinding) this.f56515a).f35464d;
        kotlin.jvm.internal.j.g(progressBarButton, "binding.progressButton");
        progressBarButton.setVisibility(0);
    }

    private final void je(int i11) {
        ProgressBarButton progressBarButton = ((FragmentSubgQsFirmwareBinding) this.f56515a).f35464d;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        progressBarButton.setProgressModeAndTextParams(i11, getString(R.string.fw_downloading_prefix, str));
    }

    private final void le() {
        ((FragmentSubgQsFirmwareBinding) this.f56515a).f35464d.setModeAndTextParams(2, getString(R.string.fw_installing));
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public SubGQsFirmwareViewModel cd() {
        return (SubGQsFirmwareViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.mDeviceIdMD5)).get(SubGQsFirmwareViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56558f.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_qs_firmware;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_update) {
            ((SubGQsFirmwareViewModel) this.f56516b).p0();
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
        ((FragmentSubgQsFirmwareBinding) this.f56515a).f35462b.setImageResource(this.f56518d.Y0().f());
        TextView textView = ((FragmentSubgQsFirmwareBinding) this.f56515a).f35465e;
        String string = getString(R.string.quicksetup_plug_connect_complete);
        kotlin.jvm.internal.j.g(string, "getString(R.string.quick…up_plug_connect_complete)");
        textView.setText(kotlin.text.t.y(string, "Kasa", "Tapo", false, 4, null));
        this.f56517c.Le();
        ce();
    }
}
