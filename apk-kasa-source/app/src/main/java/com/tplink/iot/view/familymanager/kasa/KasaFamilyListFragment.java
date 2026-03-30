package com.tplink.iot.view.familymanager.kasa;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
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
import com.tplink.iot.adapter.familymanager.kasa.KasaFamilyListAdapter;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.view.familymanager.AddFamilyActivity;
import com.tplink.iot.view.familymanager.FamilyDetailActivity;
import com.tplink.iot.viewmodel.familymanager.FamilyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import java.util.List;
import uo.n;

/* JADX INFO: loaded from: classes5.dex */
public class KasaFamilyListFragment extends BaseFragment implements KasaFamilyListAdapter.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaFamilyListAdapter f50008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FamilyViewModel f50009d;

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
                f0.A(KasaFamilyListFragment.this.getActivity(), R.string.common_operation_failed);
            } else {
                KasaFamilyListFragment.this.f50008c.o(list);
            }
        }
    }

    class b implements Observer<List<FamilyInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<FamilyInfo> list) {
            List<FamilyBean> listA = KasaFamilyListFragment.this.f50009d.A(list);
            if (listA == null) {
                f0.A(KasaFamilyListFragment.this.getActivity(), R.string.common_operation_failed);
            } else {
                KasaFamilyListFragment.this.f50008c.o(listA);
            }
        }
    }

    private void Wc() {
        if (this.f50008c.n() >= 8) {
            Zc();
        } else {
            Pc(AddFamilyActivity.class);
        }
    }

    private void Yc(boolean z11) {
        Intent intent = new Intent(getActivity(), (Class<?>) FamilyDetailActivity.class);
        intent.putExtra("args_key_need_add_home", z11);
        startActivity(intent);
    }

    private void Zc() {
        new TPMaterialDialogV2.Builder(getActivity()).j(getString(R.string.family_num_out_of_range, 8)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void cd() {
        this.f50009d.E().observe(getViewLifecycleOwner(), new a());
        this.f50009d.C().observe(getViewLifecycleOwner(), new b());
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
        KasaFamilyListAdapter kasaFamilyListAdapter = new KasaFamilyListAdapter(getActivity());
        this.f50008c = kasaFamilyListAdapter;
        this.mHomeListRecyclerView.setAdapter(kasaFamilyListAdapter);
        this.f50008c.q(this);
    }

    @Override // com.tplink.iot.adapter.familymanager.kasa.KasaFamilyListAdapter.c
    public void hb(FamilyBean familyBean) {
        FamilyDataManager.INSTANCE.updateCurFamilybean(familyBean);
        Yc(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f50009d = (FamilyViewModel) ViewModelProviders.of(this).get(FamilyViewModel.class);
        FamilyDataManager.INSTANCE.clearData();
        cd();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.home_list_fragment_kasa, viewGroup, false);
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
    public void onResume() {
        super.onResume();
        if (FamilyDataManager.INSTANCE.getFamilyList().size() == 0) {
            f0.w(getActivity());
        }
        this.f50009d.D();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.tplink.iot.adapter.familymanager.kasa.KasaFamilyListAdapter.c
    public void y4() {
        Wc();
        n.h();
    }
}
