package com.tplink.libtpcontrols.horizontalpageview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.tplink.libtpcontrols.horizontalpageview.TPHorizontalRecycleAdapter;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TPHorizontalPagerAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f68758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f68759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f68760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f68761d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f68762e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f68763f = null;

    public interface a {
        void a(int i11);
    }

    public TPHorizontalPagerAdapter(Context context, String str, String str2) {
        this.f68758a = context;
        this.f68759b = str;
        this.f68760c = str2;
        this.f68761d.add(str);
        this.f68762e.add(this.f68760c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i11, int i12) {
        a aVar = this.f68763f;
        if (aVar != null) {
            aVar.a((i11 * 8) + i12);
        }
    }

    public void c(a aVar) {
        this.f68763f = aVar;
    }

    public void d(List<String> list) {
        this.f68761d.clear();
        this.f68761d.addAll(list);
        this.f68761d.add(this.f68759b);
        this.f68762e.clear();
        for (String str : list) {
            this.f68762e.add(this.f68758a.getString(l.space_custom_mipmap_icon));
        }
        this.f68762e.add(this.f68760c);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i11, @NonNull Object obj) {
        viewGroup.removeView((View) obj);
    }

    public void e(List<String> list) {
        this.f68761d.clear();
        this.f68761d.addAll(list);
        this.f68762e.clear();
        for (String str : list) {
            this.f68762e.add(this.f68758a.getString(l.space_custom_mipmap_icon));
        }
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (this.f68761d.size() == 0) {
            return 0;
        }
        return ((this.f68761d.size() - 1) / 8) + 1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(ViewGroup viewGroup, final int i11) {
        List<String> listSubList;
        List<String> listSubList2;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(j.location_pager_adapter, (ViewGroup) null, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(i.recycle_view);
        recyclerView.setLayoutManager(new TPHorizontalGridLayoutManager(viewGroup.getContext(), 2, 0, false));
        int i12 = (i11 + 1) * 8;
        if (i12 > this.f68761d.size()) {
            List<String> list = this.f68761d;
            int i13 = i11 * 8;
            listSubList2 = list.subList(i13, list.size());
            List<String> list2 = this.f68762e;
            listSubList = list2.subList(i13, list2.size());
        } else {
            int i14 = i11 * 8;
            List<String> listSubList3 = this.f68761d.subList(i14, i12);
            listSubList = this.f68762e.subList(i14, i12);
            listSubList2 = listSubList3;
        }
        TPHorizontalRecycleAdapter tPHorizontalRecycleAdapter = new TPHorizontalRecycleAdapter(this.f68758a, listSubList2, listSubList);
        recyclerView.setAdapter(tPHorizontalRecycleAdapter);
        tPHorizontalRecycleAdapter.q(new TPHorizontalRecycleAdapter.a() { // from class: r50.b
            @Override // com.tplink.libtpcontrols.horizontalpageview.TPHorizontalRecycleAdapter.a
            public final void a(int i15) {
                this.f87657a.b(i11, i15);
            }
        });
        viewGroup.addView(viewInflate, -1, -1);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }
}
