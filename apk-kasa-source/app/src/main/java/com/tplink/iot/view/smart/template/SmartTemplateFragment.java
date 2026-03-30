package com.tplink.iot.view.smart.template;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartTemplateAdapter;
import com.tplink.iot.model.smart.SmartTemplateBaseBean;
import com.tplink.iot.view.smart.SmartFragment;
import com.tplink.iot.viewmodel.smart.SmartTemplateViewModel;
import com.tplink.iot.widget.g;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SmartTemplateFragment extends BaseFragment implements SmartTemplateAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PullToRefreshContainer f57740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartTemplateAdapter f57741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartTemplateViewModel f57742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f57743g = false;

    class b implements Observer<List<SmartTemplateBaseBean>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<SmartTemplateBaseBean> list) {
            if (SmartTemplateFragment.this.f57743g) {
                SmartTemplateFragment.this.f57740d.A();
                SmartTemplateFragment.this.f57743g = false;
            }
            SmartTemplateFragment smartTemplateFragment = SmartTemplateFragment.this;
            if (list == null || list.isEmpty()) {
                list = null;
            }
            smartTemplateFragment.cd(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cd(List<SmartTemplateBaseBean> list) {
        this.f57741e.o(list);
        this.f57741e.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd() {
        this.f57742f.t();
    }

    private void initView() {
        SmartTemplateAdapter smartTemplateAdapter = new SmartTemplateAdapter();
        this.f57741e = smartTemplateAdapter;
        smartTemplateAdapter.n(this);
        RecyclerView recyclerView = (RecyclerView) this.f57739c.findViewById(R.id.rv_smart_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(this.f57741e);
        recyclerView.setNestedScrollingEnabled(false);
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) this.f57739c.findViewById(R.id.refresh_layout);
        this.f57740d = pullToRefreshContainer;
        pullToRefreshContainer.setHeader(new g());
        this.f57740d.setEnableFooter(false);
        this.f57740d.setListener(new a());
    }

    private void jd() {
        this.f57742f.B().observe(getViewLifecycleOwner(), new b());
    }

    private void kd(int i11) {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof SmartFragment) {
            ((SmartFragment) parentFragment).ve(i11);
        }
    }

    @Override // com.tplink.iot.adapter.smart.SmartTemplateAdapter.b
    public void i0(int i11) {
        startActivityForResult(SmartTemplateDetailActivity.qh(getContext(), i11), 567);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 567 && i12 == -1) {
            kd(SmartFragment.qd(intent));
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f57739c = layoutInflater.inflate(R.layout.fragment_smart_template_list, viewGroup, false);
        setHasOptionsMenu(true);
        this.f57742f = (SmartTemplateViewModel) ViewModelProviders.of(this).get(SmartTemplateViewModel.class);
        initView();
        jd();
        this.f57740d.e();
        return this.f57739c;
    }

    class a implements PullToRefreshContainer.f {
        a() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            SmartTemplateFragment.this.f57743g = true;
            SmartTemplateFragment.this.gd();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
