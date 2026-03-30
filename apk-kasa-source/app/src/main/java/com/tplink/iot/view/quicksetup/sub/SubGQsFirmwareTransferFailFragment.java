package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubgQsFirmwareTransferFailBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGQsFirmwareTransferFailFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGQsFirmwareTransferFailFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgQsFirmwareTransferFailBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onViewCreated", "v", "onClick", "", "getLayoutId", "cd", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGQsFirmwareTransferFailFragment extends SubGBaseFragment<FragmentSubgQsFirmwareTransferFailBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56563e = new LinkedHashMap();

    public void _$_clearFindViewByIdCache() {
        this.f56563e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_qs_firmware_transfer_fail;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_restart) {
            this.f56517c.Od("SubGQsFirmwareRestartGuideFragment.TAG", Zc(this.f56518d.P0()));
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_later) {
            pd();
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
        this.f56517c.Le();
        ((FragmentSubgQsFirmwareTransferFailBinding) this.f56515a).f35507c.setImageResource(this.f56518d.Y0().m());
    }
}
