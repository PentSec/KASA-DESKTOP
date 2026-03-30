package com.tplink.iot.view.ipcamera.play.doorbell;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.QuickResponseAdapter;
import com.tplink.iot.databinding.DialogFragmentQuickRespBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.kasa_android.R;
import java.util.List;
import java.util.Objects;
import org.apache.commons.lang.b;
import vv.f;

/* JADX INFO: loaded from: classes5.dex */
public class QuickRespDialogFragment extends DialogFragment implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogFragmentQuickRespBinding f52547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickRespViewModel f52548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DoorbellViewModel f52549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView f52550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QuickResponseAdapter f52551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52552g;

    class a implements Observer<p20.a<String>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<String> aVar) {
            String strA = aVar.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Toast.makeText(QuickRespDialogFragment.this.getContext(), strA, 0).show();
            QuickRespDialogFragment.this.f52548c.g0();
        }
    }

    private void Vc() {
        DoorbellViewModel doorbellViewModel = (DoorbellViewModel) ViewModelProviders.of(requireActivity()).get(DoorbellViewModel.class);
        this.f52549d = doorbellViewModel;
        this.f52546a = doorbellViewModel.f59079a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        String str = this.f52546a;
        if (str == null) {
            str = "";
        }
        this.f52548c = (QuickRespViewModel) ViewModelProviders.of(fragmentActivityRequireActivity, new CameraViewModelFactory(this, str)).get(QuickRespViewModel.class);
    }

    private void Wc() {
        this.f52548c.f59356k.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f874a.Yc((p20.a) obj);
            }
        });
        this.f52548c.f59351e.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f875a.Zc((p20.a) obj);
            }
        });
        this.f52548c.f59350d.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f876a.cd((List) obj);
            }
        });
        this.f52548c.f59352f.observe(getViewLifecycleOwner(), new a());
        this.f52548c.f59363s.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f877a.gd((p20.a) obj);
            }
        });
        this.f52548c.f59364v.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f878a.jd((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yc(p20.a aVar) {
        if (b.d((Boolean) aVar.a())) {
            this.f52547b.f30830b.b();
        } else {
            this.f52547b.f30830b.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(p20.a aVar) {
        if (b.d((Boolean) aVar.a())) {
            TSnackbar.y(requireActivity(), getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(List list) {
        this.f52551f.r(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(p20.a aVar) {
        if (aVar.b()) {
            return;
        }
        this.f52551f.u((String) aVar.a());
    }

    private void initView() {
        this.f52550e = this.f52547b.f30832d;
        this.f52550e.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        QuickResponseAdapter quickResponseAdapter = new QuickResponseAdapter(requireActivity(), this.f52548c, 1);
        this.f52551f = quickResponseAdapter;
        quickResponseAdapter.s(this.f52546a);
        this.f52550e.setAdapter(this.f52551f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(p20.a aVar) {
        if (aVar.b()) {
            return;
        }
        this.f52551f.u(null);
    }

    public void kd(int i11) {
        this.f52552g = i11;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.nav_close) {
            return;
        }
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Vc();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Dialog dialog = getDialog();
        Objects.requireNonNull(dialog);
        dialog.requestWindowFeature(1);
        DialogFragmentQuickRespBinding dialogFragmentQuickRespBinding = (DialogFragmentQuickRespBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_fragment_quick_resp, viewGroup, true);
        this.f52547b = dialogFragmentQuickRespBinding;
        dialogFragmentQuickRespBinding.e(this.f52548c);
        this.f52547b.d(this);
        initView();
        Wc();
        this.f52548c.g0();
        return this.f52547b.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            getDialog().setCanceledOnTouchOutside(false);
            Window window = getDialog().getWindow();
            if (window != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) requireContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                window.setDimAmount(0.0f);
                window.setBackgroundDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.bg_round_corner_light_grey));
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 80;
                attributes.windowAnimations = R.style.CustomBottomSheetDialogAnimation;
                attributes.width = -1;
                attributes.height = displayMetrics.heightPixels - this.f52552g;
                window.setAttributes(attributes);
            }
        }
    }
}
