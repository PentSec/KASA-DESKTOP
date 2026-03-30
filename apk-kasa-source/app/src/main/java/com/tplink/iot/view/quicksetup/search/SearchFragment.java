package com.tplink.iot.view.quicksetup.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.view.quicksetup.base.d;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.FurtherSelectDeviceModelActivity;
import com.tplink.iot.view.quicksetup.search.SearchAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SearchFragment extends BaseFragment implements SearchAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f56490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f56491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SearchAdapter f56492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f56493f;

    class a extends RecyclerView.OnScrollListener {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            if (i11 != 0) {
                j.O(SearchFragment.this.getActivity());
            }
        }
    }

    public interface b {
        void d();
    }

    private void Vc(View view) {
        this.f56491d = (RecyclerView) view.findViewById(R.id.recycle_search_result_list);
        this.f56491d.addItemDecoration(new HomeSpaceItemDecoration(getActivity()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f56491d.setLayoutManager(linearLayoutManager);
        SearchAdapter searchAdapter = new SearchAdapter(getActivity(), this);
        this.f56492e = searchAdapter;
        this.f56491d.setAdapter(searchAdapter);
        this.f56491d.setOnScrollListener(new a());
        this.f56490c = view.findViewById(R.id.search_empty_view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(View view) {
        b bVar = this.f56493f;
        if (bVar != null) {
            bVar.d();
        }
    }

    public static SearchFragment Yc() {
        Bundle bundle = new Bundle();
        SearchFragment searchFragment = new SearchFragment();
        searchFragment.setArguments(bundle);
        return searchFragment;
    }

    private void cd(boolean z11) {
        if (getView() == null) {
            return;
        }
        if (z11) {
            getView().setBackgroundColor(getResources().getColor(R.color.search_background_color));
            getView().setAlpha(0.5f);
            getView().setOnClickListener(new View.OnClickListener() { // from class: ox.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f86082a.Wc(view);
                }
            });
        } else {
            getView().setBackgroundColor(getResources().getColor(R.color.color_F5F7FA));
            getView().setAlpha(1.0f);
            getView().setOnClickListener(null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.search.SearchAdapter.b
    public void G(String str) {
        if (d.x(str)) {
            FurtherSelectDeviceModelActivity.jh(requireActivity(), str);
        } else {
            d.r(getActivity(), str);
        }
    }

    public void Zc(b bVar) {
        this.f56493f = bVar;
    }

    public void gd(List<String> list) {
        if (list == null) {
            this.f56491d.setVisibility(8);
            this.f56490c.setVisibility(8);
            cd(true);
            return;
        }
        cd(false);
        if (list.isEmpty()) {
            this.f56491d.setVisibility(8);
            this.f56490c.setVisibility(0);
        } else {
            this.f56491d.setVisibility(0);
            this.f56490c.setVisibility(8);
            this.f56492e.n(list);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.category_search_fragment, viewGroup, false);
        Vc(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gd(null);
    }
}
