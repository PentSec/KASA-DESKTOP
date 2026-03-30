package com.tplink.iot.view.familymanager;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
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
import com.tplink.iot.adapter.familymanager.FamilyListAdapter;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.viewmodel.familymanager.FamilyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FamilyListFragment extends BaseFragment implements FamilyListAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FamilyListAdapter f49989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FamilyViewModel f49990d;

    @BindView
    RecyclerView mHomeListRecyclerView;

    @BindView
    Toolbar mToolbar;

    @BindView
    TextView mToolbarTitle;

    class a implements Observer<List<FamilyBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<FamilyBean> list) {
            f0.j();
            if (list == null) {
                f0.A(FamilyListFragment.this.getActivity(), R.string.common_operation_failed);
            } else {
                FamilyListFragment.this.f49989c.n(list);
            }
        }
    }

    class b implements Observer<List<FamilyInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<FamilyInfo> list) {
            List<FamilyBean> listA = FamilyListFragment.this.f49990d.A(list);
            if (listA == null) {
                f0.A(FamilyListFragment.this.getActivity(), R.string.common_operation_failed);
            } else {
                FamilyListFragment.this.f49989c.n(listA);
            }
        }
    }

    private void Wc(boolean z11) {
        Intent intent = new Intent(getActivity(), (Class<?>) FamilyDetailActivity.class);
        intent.putExtra("args_key_need_add_home", z11);
        startActivity(intent);
    }

    private void Yc() {
        new TPMaterialDialogV2.Builder(getActivity()).j(getString(R.string.family_num_out_of_range, 8)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void Zc() {
        this.f49990d.E().observe(this, new a());
        this.f49990d.C().observe(this, new b());
    }

    private void initView() {
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
        this.mToolbarTitle.setText(R.string.home_manager_settings);
        this.mHomeListRecyclerView.addItemDecoration(new HomeSpaceItemDecoration(getActivity()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.mHomeListRecyclerView.setLayoutManager(linearLayoutManager);
        FamilyListAdapter familyListAdapter = new FamilyListAdapter(getActivity());
        this.f49989c = familyListAdapter;
        this.mHomeListRecyclerView.setAdapter(familyListAdapter);
        this.f49989c.p(this);
    }

    @Override // com.tplink.iot.adapter.familymanager.FamilyListAdapter.b
    public void f6(FamilyBean familyBean) {
        FamilyDataManager.INSTANCE.updateCurFamilybean(familyBean);
        Wc(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f49990d = (FamilyViewModel) ViewModelProviders.of(this).get(FamilyViewModel.class);
        FamilyDataManager.INSTANCE.clearData();
        Zc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_add, menu);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.home_list_fragment, viewGroup, false);
        setHasOptionsMenu(true);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        FamilyDataManager.INSTANCE.clearData();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_add == menuItem.getItemId()) {
            if (this.f49989c.getItemCount() >= 8) {
                Yc();
            } else {
                Pc(AddFamilyActivity.class);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (FamilyDataManager.INSTANCE.getFamilyList().size() == 0) {
            f0.w(getActivity());
        }
        this.f49990d.D();
        if (this.f49990d.E().getValue() != null) {
            this.f49989c.n(this.f49990d.E().getValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
