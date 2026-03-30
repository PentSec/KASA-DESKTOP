package com.tplink.iot.view.familymanager;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.tplink.iot.adapter.familymanager.FamilyDetailAdapter;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.kasahome.ReorderRoomsActivity;
import com.tplink.iot.viewmodel.familymanager.FamilyViewModel;
import com.tplink.iot.viewmodel.familymanager.RoomViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import java.util.List;
import uo.n;

/* JADX INFO: loaded from: classes5.dex */
public class FamilyDetailFragment extends BaseFragment implements FamilyDetailAdapter.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FamilyViewModel f49973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RoomViewModel f49974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FamilyDetailAdapter f49975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FamilyBean f49976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f49977g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f49978i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<FamilyBean> f49979k;

    @BindView
    Button mDeleteHomeButton;

    @BindView
    RecyclerView mRoomListRecyclerView;

    @BindView
    Toolbar mToolbar;

    @BindView
    TextView mToolbarTitle;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f49980o;

    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            f0.w(FamilyDetailFragment.this.getActivity());
            FamilyDetailFragment.this.f49973c.v(FamilyDetailFragment.this.f49976f.getFamilyId());
        }
    }

    class b implements Observer<List<FamilyBean>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<FamilyBean> list) {
            f0.j();
            if (list == null || list.size() == 0) {
                f0.A(FamilyDetailFragment.this.getActivity(), R.string.common_operation_failed);
            } else if (list.size() == 1) {
                FamilyDetailFragment.this.Zc();
            } else {
                FamilyDetailFragment.this.Pc(FamilyListActivity.class);
                FamilyDetailFragment.this.requireActivity().finish();
            }
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                f0.A(FamilyDetailFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else {
                FamilyDetailFragment.this.getActivity().finish();
            }
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                f0.A(FamilyDetailFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else {
                FamilyDetailFragment.this.f49975e.u(FamilyDataManager.INSTANCE.getCurFamily());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc() {
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        this.f49976f = familyDataManager.getCurFamily();
        List<FamilyBean> familyList = familyDataManager.getFamilyList();
        this.f49979k = familyList;
        if (this.f49976f != null && familyList != null && familyList.size() != 0) {
            jd();
            return;
        }
        this.f49980o = true;
        f0.w(getActivity());
        this.f49973c.D();
    }

    private int cd() {
        return m.i() ? R.layout.home_detail_fragment_kasa : R.layout.home_detail_fragment;
    }

    private void gd() {
        this.f49973c.E().observe(getViewLifecycleOwner(), new b());
        this.f49973c.w().observe(getViewLifecycleOwner(), new c());
        this.f49974d.y().observe(getViewLifecycleOwner(), new d());
    }

    private void initView() {
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
        this.mRoomListRecyclerView.addItemDecoration(new HomeSpaceItemDecoration(getActivity()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.mRoomListRecyclerView.setLayoutManager(linearLayoutManager);
        FamilyDetailAdapter familyDetailAdapter = new FamilyDetailAdapter(getActivity());
        this.f49975e = familyDetailAdapter;
        this.mRoomListRecyclerView.setAdapter(familyDetailAdapter);
        this.f49975e.v(this);
    }

    private void jd() {
        if (this.f49976f.getDefault() && this.f49976f.getFamilyName() != null && this.f49976f.getFamilyName().isEmpty()) {
            this.mToolbarTitle.setText(getResources().getString(R.string.home_default_family));
        } else {
            this.mToolbarTitle.setText(this.f49976f.getFamilyName());
        }
        this.f49975e.u(this.f49976f);
        if (this.f49976f.getDefault() || this.f49978i) {
            this.mDeleteHomeButton.setVisibility(8);
        }
    }

    @Override // com.tplink.iot.adapter.familymanager.FamilyDetailAdapter.g
    public void E5(RoomBean roomBean) {
        f0.w(getActivity());
        this.f49974d.v(FamilyDataManager.INSTANCE.getCurFamily().getFamilyId(), roomBean.getRoomId());
    }

    @OnClick
    void deleteHome() {
        if (this.f49976f == null) {
            f0.A(getActivity(), R.string.operation_failed_try_again);
            return;
        }
        n.o();
        if (this.f49976f.getDeviceCount() != 0 || this.f49974d.G(this.f49976f)) {
            f0.C(getActivity(), getString(R.string.toast_delete_home_V2));
        } else {
            new TPMaterialDialogV2.Builder(getContext()).j(getResources().getString(R.string.confirm_delete)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new a()).g(8, 8).setCancelable(false).c(false).create().show();
        }
    }

    @Override // com.tplink.iot.adapter.familymanager.FamilyDetailAdapter.g
    public void k8(RoomBean roomBean) {
        FamilyDataManager.INSTANCE.updateCurRoomBean(roomBean);
        Pc(RoomDetailActivity.class);
    }

    @Override // com.tplink.iot.adapter.familymanager.FamilyDetailAdapter.g
    public void m9(FamilyBean familyBean) {
        Pc(EditFamilyNameActivity.class);
    }

    @Override // com.tplink.iot.adapter.familymanager.FamilyDetailAdapter.g
    public void mc() {
        if (ky.b.a(this.f49975e.r())) {
            ky.b.b(getContext());
        } else {
            Pc(AddRoomActivity.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getArguments() != null) {
            this.f49977g = getArguments().getBoolean("args_key_need_add_home");
            this.f49978i = getArguments().getBoolean("args_key_need_sort");
        }
        gd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        if (this.f49977g) {
            menuInflater.inflate(R.menu.menu_add, menu);
        } else if (this.f49978i) {
            menuInflater.inflate(R.menu.menu_sort, menu);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(cd(), viewGroup, false);
        setHasOptionsMenu(true);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f49980o) {
            FamilyDataManager.INSTANCE.clearData();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_add == menuItem.getItemId()) {
            Pc(AddFamilyActivity.class);
        } else if (R.id.action_sort == menuItem.getItemId()) {
            startActivity(new Intent(getActivity(), (Class<?>) ReorderRoomsActivity.class));
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(@NonNull Menu menu) {
        super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.action_sort);
        MenuItem menuItemFindItem2 = menu.findItem(R.id.action_add);
        if (menuItemFindItem != null && Build.VERSION.SDK_INT >= 26) {
            menuItemFindItem.setContentDescription(getString(R.string.talkback_reorder_rooms));
        }
        if (menuItemFindItem2 == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        menuItemFindItem2.setContentDescription(getString(R.string.talkback_add_home));
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Zc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f49973c = (FamilyViewModel) ViewModelProviders.of(this).get(FamilyViewModel.class);
        this.f49974d = (RoomViewModel) ViewModelProviders.of(this).get(RoomViewModel.class);
    }
}
