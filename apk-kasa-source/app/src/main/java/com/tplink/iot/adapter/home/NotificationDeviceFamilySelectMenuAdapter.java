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
public class NotificationDeviceFamilySelectMenuAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<HomeFamilySelectBean> f24271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f24272c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HomeFamilySelectBean f24273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24274b;

        a(HomeFamilySelectBean homeFamilySelectBean, int i11) {
            this.f24273a = homeFamilySelectBean;
            this.f24274b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f24273a.isSelected()) {
                return;
            }
            Iterator it = NotificationDeviceFamilySelectMenuAdapter.this.f24271b.iterator();
            while (it.hasNext()) {
                ((HomeFamilySelectBean) it.next()).setSelected(false);
            }
            ((HomeFamilySelectBean) NotificationDeviceFamilySelectMenuAdapter.this.f24271b.get(this.f24274b)).setSelected(true);
            NotificationDeviceFamilySelectMenuAdapter.this.notifyDataSetChanged();
            if (NotificationDeviceFamilySelectMenuAdapter.this.f24272c != null) {
                NotificationDeviceFamilySelectMenuAdapter.this.f24272c.c(view, this.f24274b);
            }
        }
    }

    public interface b {
        void c(View view, int i11);
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f24278c;

        c(View view) {
            super(view);
            this.f24276a = (TextView) view.findViewById(R.id.tv_family_name);
            this.f24277b = (ImageView) view.findViewById(R.id.img_family_select);
            this.f24278c = view.findViewById(R.id.view_divider);
        }
    }

    public NotificationDeviceFamilySelectMenuAdapter(Activity activity, List<HomeFamilySelectBean> list) {
        this.f24270a = activity;
        this.f24271b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<HomeFamilySelectBean> list = this.f24271b;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f24271b.size();
    }

    public void o(b bVar) {
        this.f24272c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        c cVar = (c) viewHolder;
        HomeFamilySelectBean homeFamilySelectBean = this.f24271b.get(i11);
        cVar.f24276a.setText(homeFamilySelectBean.getFamilyName());
        cVar.f24277b.setImageResource(homeFamilySelectBean.isSelected() ? R.mipmap.home_radio_on : R.mipmap.home_radio_off);
        cVar.itemView.setOnClickListener(new a(homeFamilySelectBean, i11));
        List<HomeFamilySelectBean> list = this.f24271b;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (i11 == this.f24271b.size() - 1) {
            cVar.f24278c.setVisibility(8);
        } else {
            cVar.f24278c.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f24270a).inflate(R.layout.notification_device_family_pop_menu_item_layout, viewGroup, false));
    }
}
