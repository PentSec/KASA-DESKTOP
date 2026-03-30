package com.tplink.iot.adapter.home;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HomeFamilySelectMenuAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<HomeFamilySelectBean> f24216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f24217c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HomeFamilySelectBean f24218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24219b;

        a(HomeFamilySelectBean homeFamilySelectBean, int i11) {
            this.f24218a = homeFamilySelectBean;
            this.f24219b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f24218a.isSelected()) {
                return;
            }
            Iterator it = HomeFamilySelectMenuAdapter.this.f24216b.iterator();
            while (it.hasNext()) {
                ((HomeFamilySelectBean) it.next()).setSelected(false);
            }
            ((HomeFamilySelectBean) HomeFamilySelectMenuAdapter.this.f24216b.get(this.f24219b)).setSelected(true);
            HomeFamilySelectMenuAdapter.this.notifyDataSetChanged();
            if (HomeFamilySelectMenuAdapter.this.f24217c != null) {
                HomeFamilySelectMenuAdapter.this.f24217c.c(view, this.f24219b);
            }
        }
    }

    public interface b {
        void c(View view, int i11);
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24223c;

        c(View view) {
            super(view);
            this.f24221a = (TextView) view.findViewById(R.id.tv_family_name);
            this.f24222b = (ImageView) view.findViewById(R.id.img_family_select);
            this.f24223c = (TextView) view.findViewById(R.id.tv_setting);
        }
    }

    public HomeFamilySelectMenuAdapter(Activity activity, List<HomeFamilySelectBean> list) {
        this.f24215a = activity;
        this.f24216b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<HomeFamilySelectBean> list = this.f24216b;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f24216b.size();
    }

    public void o(b bVar) {
        this.f24217c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        c cVar = (c) viewHolder;
        HomeFamilySelectBean homeFamilySelectBean = this.f24216b.get(i11);
        cVar.f24221a.setText(homeFamilySelectBean.getFamilyName());
        cVar.f24222b.setImageResource(homeFamilySelectBean.isSelected() ? R.mipmap.home_radio_on : R.mipmap.home_radio_off);
        cVar.itemView.setOnClickListener(new a(homeFamilySelectBean, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f24215a).inflate(R.layout.home_pop_menu_item_layout, viewGroup, false));
    }
}
