package com.tplink.iot.kasahome.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.HomeFamilySelectBean;
import com.tplink.kasa_android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaHomeFamilySelectMenuAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f45685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<HomeFamilySelectBean> f45686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f45687c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HomeFamilySelectBean f45688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45689b;

        a(HomeFamilySelectBean homeFamilySelectBean, int i11) {
            this.f45688a = homeFamilySelectBean;
            this.f45689b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.f45688a.isSelected() || dn.a.a(KasaHomeFamilySelectMenuAdapter.this.f45685a)) {
                Iterator it = KasaHomeFamilySelectMenuAdapter.this.f45686b.iterator();
                while (it.hasNext()) {
                    ((HomeFamilySelectBean) it.next()).setSelected(false);
                }
                ((HomeFamilySelectBean) KasaHomeFamilySelectMenuAdapter.this.f45686b.get(this.f45689b)).setSelected(true);
                KasaHomeFamilySelectMenuAdapter.this.notifyDataSetChanged();
                if (KasaHomeFamilySelectMenuAdapter.this.f45687c != null) {
                    KasaHomeFamilySelectMenuAdapter.this.f45687c.c(view, this.f45689b);
                }
            }
        }
    }

    public interface b {
        void c(View view, int i11);
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f45691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f45692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f45693c;

        c(View view) {
            super(view);
            this.f45691a = (TextView) view.findViewById(R.id.tv_family_name);
            this.f45692b = (ImageView) view.findViewById(R.id.img_family_select);
            this.f45693c = (TextView) view.findViewById(R.id.tv_setting);
        }
    }

    public KasaHomeFamilySelectMenuAdapter(Activity activity, List<HomeFamilySelectBean> list) {
        this.f45685a = activity;
        this.f45686b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<HomeFamilySelectBean> list = this.f45686b;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f45686b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        c cVar = (c) viewHolder;
        HomeFamilySelectBean homeFamilySelectBean = this.f45686b.get(i11);
        cVar.f45691a.setText(homeFamilySelectBean.getFamilyName());
        cVar.f45692b.setImageResource(homeFamilySelectBean.isSelected() ? 2131233318 : R.mipmap.home_radio_off);
        cVar.itemView.setOnClickListener(new a(homeFamilySelectBean, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f45685a).inflate(R.layout.kasa_home_pop_menu_item_layout, viewGroup, false));
    }

    public void p(b bVar) {
        this.f45687c = bVar;
    }
}
