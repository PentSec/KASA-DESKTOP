package com.tplink.hellotp.features.onboarding.roomsetting.custom;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.roomsetting.RoomSettingActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.LineBreakLayout;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import java.util.ArrayList;
import java.util.List;
import ok.b;
import ok.c;
import u7.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CustomLocationFragment extends AbstractMvpFragment<b, ok.a> implements b, View.OnClickListener, LineBreakLayout.b, nk.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f19344i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DrawableEditText f19345k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f19346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LineBreakLayout f19347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<String> f19348q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f19349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private FamilyManagerRepository f19350s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private nk.a f19351v;

    private void Wd() {
        if (getArguments() == null || !getArguments().containsKey("device_id")) {
            return;
        }
        this.f19349r = getArguments().getString("device_id");
    }

    private void fe() {
        nk.a aVar = this.f19351v;
        if (aVar == null || !this.f21519c) {
            return;
        }
        aVar.b0();
    }

    private void je() {
        this.f19350s = (FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class);
    }

    private void le(View view) {
        view.findViewById(i.image_nav_icon).setOnClickListener(this);
        View viewFindViewById = view.findViewById(i.button_with_progress);
        this.f19344i = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f19344i.setEnabled(false);
        this.f19344i.setAlpha(0.4f);
        DrawableEditText drawableEditText = (DrawableEditText) view.findViewById(i.edit_custom_location);
        this.f19345k = drawableEditText;
        drawableEditText.f(new a());
        this.f19345k.m();
        this.f19347p = (LineBreakLayout) view.findViewById(i.lineBreakLayout);
        this.f19348q.add(getString(p.location_living_room));
        this.f19348q.add(getString(p.location_bedroom));
        this.f19348q.add(getString(p.location_hallway));
        this.f19348q.add(getString(p.location_kitchen));
        this.f19348q.add(getString(p.location_master_bedroom));
        this.f19348q.add(getString(p.location_office));
        this.f19348q.add(getString(p.location_study));
        this.f19347p.setSingleSelectionLables(this.f19348q);
        this.f19347p.setListener(this);
    }

    public static CustomLocationFragment me(String str) {
        CustomLocationFragment customLocationFragment = new CustomLocationFragment();
        Bundle bundle = new Bundle();
        bundle.putString("device_id", str);
        customLocationFragment.setArguments(bundle);
        return customLocationFragment;
    }

    private void ne() {
        f0.A(getActivity(), p.operation_failed_try_again);
        fe();
    }

    private void pe() {
        new TPMaterialDialogV2.Builder(getActivity()).j(getString(p.room_num_out_of_range, 32)).o(p.action_got_it, f.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    @Override // ok.b
    public void O1() {
        ne();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public ok.a i1() {
        return new c((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class));
    }

    @Override // nk.b
    public void a2(nk.a aVar) {
        this.f19351v = aVar;
    }

    public List<RoomInfo> ce() {
        if (this.f19350s.d0() != null) {
            return this.f19350s.d0().getRooms();
        }
        return null;
    }

    public String de(String str) {
        List<RoomInfo> listCe = ce();
        if (listCe == null || listCe.isEmpty()) {
            return null;
        }
        for (RoomInfo roomInfo : listCe) {
            if (TextUtils.equals(roomInfo.getName(), str)) {
                return roomInfo.getId();
            }
        }
        return null;
    }

    @Override // com.tplink.libbaseui.base.widget.LineBreakLayout.b
    public void e5() {
        List<String> selectedLables = this.f19347p.getSelectedLables();
        if (selectedLables == null || selectedLables.size() <= 0) {
            return;
        }
        this.f19345k.setText(selectedLables.get(0));
        this.f19345k.setSelection(selectedLables.get(0).length());
    }

    @Override // nk.b
    public String f() {
        return "CustomLocationFragment";
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.image_nav_icon) {
            if (getActivity() instanceof RoomSettingActivity) {
                ((RoomSettingActivity) getActivity()).onBackPressed();
            }
        } else if (view.getId() == i.button_with_progress) {
            String strTrim = this.f19345k.getText().toString().trim();
            if (!TextUtils.isEmpty(de(strTrim))) {
                f0.C(getActivity(), getString(p.same_name_home_exist));
            } else {
                f0.w(getActivity());
                getPresenter().k7(strTrim);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_layout_setting_location_custom, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Wd();
        je();
        le(view);
    }

    @Override // ok.b
    public void p0() {
        fe();
    }

    @Override // ok.b
    public void ua(int i11, RoomBean roomBean) {
        if (i11 != 0) {
            if (i11 != 15009) {
                ne();
                return;
            } else {
                pe();
                return;
            }
        }
        if (roomBean == null || roomBean.getRoomId() == null) {
            ne();
        } else {
            getPresenter().N(this.f19349r, roomBean.getRoomId(), roomBean.getRoomName());
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(CustomLocationFragment.this.f19346o.length() - 1, CustomLocationFragment.this.f19346o.length());
                CustomLocationFragment.this.f19345k.setText(editable);
                CustomLocationFragment.this.f19345k.setSelection(editable.length());
            }
            boolean z11 = !TextUtils.isEmpty(editable);
            CustomLocationFragment.this.f19344i.setEnabled(z11);
            CustomLocationFragment.this.f19344i.setAlpha(z11 ? 1.0f : 0.4f);
            if (CustomLocationFragment.this.f19348q.contains(editable.toString())) {
                return;
            }
            CustomLocationFragment.this.f19347p.d();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            CustomLocationFragment.this.f19346o = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
