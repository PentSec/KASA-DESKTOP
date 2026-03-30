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
public class DeviceMoveSelectMenuAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<HomeFamilySelectBean> f24206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f24207c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HomeFamilySelectBean f24208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24209b;

        a(HomeFamilySelectBean homeFamilySelectBean, int i11) {
            this.f24208a = homeFamilySelectBean;
            this.f24209b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f24208a.isSelected()) {
                return;
            }
            Iterator it = DeviceMoveSelectMenuAdapter.this.f24206b.iterator();
            while (it.hasNext()) {
                ((HomeFamilySelectBean) it.next()).setSelected(false);
            }
            ((HomeFamilySelectBean) DeviceMoveSelectMenuAdapter.this.f24206b.get(this.f24209b)).setSelected(true);
            DeviceMoveSelectMenuAdapter.this.notifyDataSetChanged();
            if (DeviceMoveSelectMenuAdapter.this.f24207c != null) {
                DeviceMoveSelectMenuAdapter.this.f24207c.c(view, this.f24209b);
            }
        }
    }

    public interface b {
        void c(View view, int i11);
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24213c;

        c(View view) {
            super(view);
            this.f24211a = (TextView) view.findViewById(R.id.tv_family_name);
            this.f24212b = (ImageView) view.findViewById(R.id.img_family_select);
            this.f24213c = (TextView) view.findViewById(R.id.tv_setting);
        }
    }

    public DeviceMoveSelectMenuAdapter(Activity activity, List<HomeFamilySelectBean> list) {
        this.f24205a = activity;
        this.f24206b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<HomeFamilySelectBean> list = this.f24206b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void o(b bVar) {
        this.f24207c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        c cVar = (c) viewHolder;
        HomeFamilySelectBean homeFamilySelectBean = this.f24206b.get(i11);
        cVar.f24211a.setText(homeFamilySelectBean.getFamilyName());
        cVar.f24212b.setImageResource(homeFamilySelectBean.isSelected() ? R.mipmap.radio_button_on : R.mipmap.radio_button_off);
        cVar.itemView.setOnClickListener(new a(homeFamilySelectBean, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f24205a).inflate(R.layout.device_move_pop_menu_item_layout, viewGroup, false));
    }
}
