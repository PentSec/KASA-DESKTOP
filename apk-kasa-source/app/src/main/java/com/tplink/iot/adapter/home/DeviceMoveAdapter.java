package com.tplink.iot.adapter.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import nt.e;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceMoveAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<e> f24198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f24199c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f24200a;

        a(e eVar) {
            this.f24200a = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceMoveAdapter.this.f24199c != null) {
                DeviceMoveAdapter.this.f24199c.hc(this.f24200a);
            }
        }
    }

    public interface b {
        void hc(e eVar);
    }

    class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24203b;

        public c(View view) {
            super(view);
            this.f24202a = (TextView) view.findViewById(R.id.tv_room_name);
            this.f24203b = (TextView) view.findViewById(R.id.tv_room_numbers);
        }
    }

    public DeviceMoveAdapter(Context context) {
        this.f24197a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<e> list = this.f24198b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(List<e> list) {
        if (this.f24198b == null) {
            this.f24198b = new ArrayList();
        }
        this.f24198b.clear();
        if (list != null && !list.isEmpty()) {
            this.f24198b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void o(b bVar) {
        this.f24199c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        e eVar = this.f24198b.get(i11);
        c cVar = (c) viewHolder;
        cVar.f24202a.setText(eVar.c());
        int iA = eVar.a();
        if (iA == 0) {
            cVar.f24203b.setText(this.f24197a.getResources().getString(R.string.no_devices));
        } else {
            cVar.f24203b.setText(this.f24197a.getResources().getQuantityString(R.plurals.devices_num, iA, Integer.valueOf(iA)));
        }
        cVar.itemView.setOnClickListener(new a(eVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f24197a).inflate(R.layout.item_device_move_list, viewGroup, false));
    }
}
