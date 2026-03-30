package com.tplink.iot.view.ipcamera.setting.patrolmode;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.FragmentEditViewpointBinding;
import com.tplink.iot.view.ipcamera.setting.WheelPicker;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import df0.g;
import java.util.ArrayList;
import uo.h;
import vo.d;
import x40.f;

/* JADX INFO: loaded from: classes5.dex */
public class MarkPositionEditFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewPointSettingViewModel f54538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PatrolModeViewModel f54539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FragmentEditViewpointBinding f54540g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f54541i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.a f54542k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final TextWatcher f54543o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final WheelPicker.a f54544p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f0.h f54545q = new c();

    class b implements WheelPicker.a {
        b() {
        }

        @Override // com.tplink.iot.view.ipcamera.setting.WheelPicker.a
        public void a(WheelPicker wheelPicker, Object obj, int i11) {
            MarkPositionEditFragment.this.f54538e.H(((Integer) obj).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(String str) {
        this.f54540g.f32743r.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(Boolean bool) {
        if (bool.booleanValue()) {
            Sd();
            requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(Boolean bool) {
        if (bool.booleanValue()) {
            Sd();
            requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed(f fVar) {
        Od(fVar.b() != null ? (String) ((Pair) fVar.b()).second : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd(View view) {
        if (this.f54538e.f61362i.get() && this.f54537d != -1) {
            this.f54538e.I();
        }
        this.f54538e.f61373z.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(Bitmap bitmap) throws Exception {
        if (bitmap != null) {
            this.f54540g.f32738i.setImageBitmap(bitmap);
            this.f54540g.f32739k.setVisibility(4);
        }
    }

    private void Od(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f54540g.f32739k.setVisibility(0);
            com.bumptech.glide.c.w(this).t(Integer.valueOf(R.color.black)).I0(this.f54540g.f32738i);
        } else {
            this.f54542k.c(d.c(getContext(), str).o0(bf0.a.a()).M0(new g() { // from class: kw.p
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f81629a.Ld((Bitmap) obj);
                }
            }));
        }
    }

    private void Sd() {
        h.z(this.f54536c, this.f54539f.D(), this.f54539f.E(), this.f54539f.H(), this.f54539f.G());
    }

    public static MarkPositionEditFragment Wd(String str, int i11) {
        MarkPositionEditFragment markPositionEditFragment = new MarkPositionEditFragment();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        bundle.putInt(FirebaseAnalytics.Param.INDEX, i11);
        markPositionEditFragment.setArguments(bundle);
        return markPositionEditFragment;
    }

    private void ce() {
        f0.C(requireActivity(), getString(R.string.can_not_sort_when_patrol_mode_on));
    }

    private void de() {
        f0.t(getContext(), R.string.patrol_point_delete_note, this.f54545q);
    }

    private void initView() {
        this.f54540g.f32734d.setNavigationOnClickListener(new View.OnClickListener() { // from class: kw.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81622a.Gd(view);
            }
        });
        if (this.f54538e.f61362i.get()) {
            this.f54540g.f32735e.setText(R.string.new_mark);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 <= 60; i11++) {
            arrayList.add(Integer.valueOf(i11));
        }
        this.f54540g.f32740o.setData(arrayList);
        this.f54540g.f32740o.setOnItemSelectedListener(this.f54544p);
        this.f54540g.f32740o.setVisibleItemCount(5);
        this.f54540g.f32743r.f(this.f54543o);
        this.f54540g.f32741p.getPaint().setFlags(8);
        this.f54540g.d(this);
        this.f54540g.e(this.f54538e);
        if (this.f54538e.f61362i.get()) {
            this.f54540g.f32743r.setText(getResources().getString(R.string.default_viewpoint_name, Integer.valueOf(this.f54537d)));
        }
    }

    private void sd() {
        this.f54538e = (ViewPointSettingViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(this, this.f54536c)).get(ViewPointSettingViewModel.class);
        this.f54539f = (PatrolModeViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(this, this.f54536c)).get(PatrolModeViewModel.class);
        if (!this.f54538e.f61362i.get()) {
            this.f54538e.K(this.f54537d);
        }
        this.f54542k = new io.reactivex.disposables.a();
    }

    private void td() {
        this.f54538e.f61367r.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81623a.ud((Boolean) obj);
            }
        });
        this.f54538e.f61368s.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81624a.yd((Boolean) obj);
            }
        });
        this.f54538e.f61366q.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81625a.Ad((String) obj);
            }
        });
        this.f54538e.f61370w.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81626a.Cd((Boolean) obj);
            }
        });
        this.f54538e.f61369v.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81627a.Dd((Boolean) obj);
            }
        });
        if (this.f54538e.f61362i.get()) {
            this.f54538e.f61371x.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.o
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f81628a.Ed((x40.f) obj);
                }
            });
            return;
        }
        MarkPointInfo markPointInfo = this.f54539f.C().get(this.f54537d - 1);
        if (markPointInfo == null || markPointInfo.getId() == null) {
            return;
        }
        Od(r10.d.H0().p0(this.f54536c, Integer.parseInt(markPointInfo.getId())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(Boolean bool) {
        if (bool.booleanValue()) {
            this.f54540g.f32733c.b();
        } else {
            this.f54540g.f32733c.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(requireActivity(), getString(R.string.general_failed), 3000).O();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (this.f54538e.f61362i.get() && this.f54537d != -1) {
            this.f54538e.I();
        }
        this.f54538e.f61373z.postValue(Boolean.TRUE);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.patrol_set_time) {
            this.f54538e.G();
            return;
        }
        if (id2 == R.id.tv_patrol_delete_viewpoint) {
            if (this.f54538e.L()) {
                ce();
                return;
            } else {
                de();
                return;
            }
        }
        if (id2 != R.id.tv_patrol_save) {
            return;
        }
        if (this.f54538e.f61362i.get()) {
            this.f54538e.E(this.f54537d);
        } else if (this.f54538e.L()) {
            f0.C(requireActivity(), getString(R.string.can_not_delete_viewpoint_note));
        } else {
            this.f54538e.b0();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f54536c = getArguments().getString("device_id_md5");
            this.f54537d = getArguments().getInt(FirebaseAnalytics.Param.INDEX);
        } else {
            this.f54536c = "";
            this.f54537d = 1;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        sd();
        this.f54540g = (FragmentEditViewpointBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_edit_viewpoint, viewGroup, false);
        initView();
        td();
        return this.f54540g.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f54542k.dispose();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            String string = charSequence.toString();
            if (MarkPositionEditFragment.this.f54541i == null) {
                MarkPositionEditFragment markPositionEditFragment = MarkPositionEditFragment.this;
                markPositionEditFragment.f54541i = markPositionEditFragment.f54540g.f32742q;
            }
            if (string.isEmpty()) {
                MarkPositionEditFragment.this.f54541i.setClickable(false);
                MarkPositionEditFragment.this.f54541i.setAlpha(0.5f);
            } else {
                MarkPositionEditFragment.this.f54541i.setClickable(true);
                MarkPositionEditFragment.this.f54541i.setAlpha(1.0f);
            }
            MarkPositionEditFragment.this.f54538e.d0(string);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    class c implements f0.h {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.f0.h
        public void b() {
            MarkPositionEditFragment.this.f54538e.J();
        }

        @Override // com.tplink.libbaseui.base.utils.f0.h
        public void a() {
        }
    }
}
