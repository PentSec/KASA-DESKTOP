package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubgRemoveCoverBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGEmptyViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGRemoveCoverFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGRemoveCoverFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgRemoveCoverBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGEmptyViewModel;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "", "getLayoutId", "Cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGRemoveCoverFragment extends SubGBaseFragment<FragmentSubgRemoveCoverBinding, SubGEmptyViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56566e = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public SubGEmptyViewModel cd() {
        return (SubGEmptyViewModel) new ViewModelProvider(this).get(SubGEmptyViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56566e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_remove_cover;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_next) {
            uo.y.V(this.f56518d.J0().value());
            this.f56517c.Od("SubGGuideFirstFragment.TAG", null);
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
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
        uo.y.W(this.f56518d.J0().value());
        ((FragmentSubgRemoveCoverBinding) this.f56515a).f35541g.setText(this.f56518d.Y0().a());
        ((FragmentSubgRemoveCoverBinding) this.f56515a).f35540f.setText(this.f56518d.Y0().b());
        ((FragmentSubgRemoveCoverBinding) this.f56515a).f35537c.setImageResource(this.f56518d.Y0().r());
    }
}
