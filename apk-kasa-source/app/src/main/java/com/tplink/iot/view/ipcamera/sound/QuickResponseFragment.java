package com.tplink.iot.view.ipcamera.sound;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.QuickResponseAdapter;
import com.tplink.iot.databinding.FragmentQuickResponseBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import g80.i;
import java.util.List;
import org.apache.commons.lang.b;
import p20.a;

/* JADX INFO: loaded from: classes5.dex */
public class QuickResponseFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentQuickResponseBinding f54886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickRespViewModel f54887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VideoPlayViewModel f54888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RecyclerView f54889g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private QuickResponseAdapter f54890i;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(a aVar) {
        if (aVar.b()) {
            return;
        }
        this.f54890i.u(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(View view) {
        CustomSoundActivity.sh(requireActivity(), this.f54885c, false);
    }

    private void initView() {
        this.f54889g = this.f54886d.f33888b;
        this.f54889g.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        QuickResponseAdapter quickResponseAdapter = new QuickResponseAdapter(requireActivity(), this.f54887e);
        this.f54890i = quickResponseAdapter;
        quickResponseAdapter.s(this.f54885c);
        this.f54889g.setAdapter(this.f54890i);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            ImageView imageView = (ImageView) parentFragment.requireView().findViewById(R.id.right_btn);
            imageView.setImageResource(R.mipmap.edit);
            imageView.setVisibility(0);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: nw.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f83696a.Cd(view);
                }
            });
        }
    }

    private void kd() {
        VideoPlayViewModel videoPlayViewModel = (VideoPlayViewModel) ViewModelProviders.of(requireActivity()).get(VideoPlayViewModel.class);
        this.f54888f = videoPlayViewModel;
        this.f54885c = videoPlayViewModel.f59442r;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        String str = this.f54885c;
        if (str == null) {
            str = "";
        }
        QuickRespViewModel quickRespViewModel = (QuickRespViewModel) ViewModelProviders.of(fragmentActivityRequireActivity, new CameraViewModelFactory(this, str)).get(QuickRespViewModel.class);
        this.f54887e = quickRespViewModel;
        quickRespViewModel.h0();
    }

    private void pd() {
        this.f54887e.f59357o.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83689a.qd((Boolean) obj);
            }
        });
        this.f54887e.f59351e.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83690a.rd((p20.a) obj);
            }
        });
        this.f54887e.f59352f.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83691a.sd((p20.a) obj);
            }
        });
        this.f54887e.f59356k.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83692a.td((p20.a) obj);
            }
        });
        this.f54887e.f59350d.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83693a.ud((List) obj);
            }
        });
        this.f54887e.f59363s.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83694a.yd((p20.a) obj);
            }
        });
        this.f54887e.f59364v.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83695a.Ad((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(Boolean bool) {
        this.f54890i.t(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rd(a aVar) {
        if (b.d((Boolean) aVar.a())) {
            TSnackbar.C(this, getString(R.string.general_failed), -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(a aVar) {
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(getContext(), str, 0).show();
        this.f54887e.g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(a aVar) {
        if (b.d((Boolean) aVar.a())) {
            this.f54886d.f33887a.b();
        } else {
            this.f54886d.f33887a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(List list) {
        this.f54890i.r(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(a aVar) {
        if (aVar.b()) {
            return;
        }
        this.f54890i.u((String) aVar.a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.add_quick_resp) {
            return;
        }
        if (i.j(this.f54887e.f59357o)) {
            this.f54887e.T0();
        } else {
            CustomSoundActivity.sh(requireActivity(), this.f54885c, true);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kd();
        this.f54886d = (FragmentQuickResponseBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_quick_response, viewGroup, true);
        initView();
        pd();
        return this.f54886d.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            ImageView imageView = (ImageView) parentFragment.requireView().findViewById(R.id.right_btn);
            imageView.setImageResource(R.mipmap.permission_ok);
            imageView.setVisibility(8);
        }
        super.onDestroyView();
    }
}
