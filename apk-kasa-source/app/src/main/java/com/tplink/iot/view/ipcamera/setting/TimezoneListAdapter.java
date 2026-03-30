package com.tplink.iot.view.ipcamera.setting;

import a30.f;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TimezoneListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<f.b> f53697a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.b f53698b;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RelativeLayout f53699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f53700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f53701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f53702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        View f53703e;

        public a(View view) {
            super(view);
            this.f53703e = view;
            this.f53699a = (RelativeLayout) view.findViewById(R.id.item_wrapper);
            this.f53700b = (TextView) view.findViewById(R.id.item_timezone_gmt);
            this.f53701c = (TextView) view.findViewById(R.id.item_timezone_area);
            this.f53702d = (ImageView) view.findViewById(R.id.item_timezone_selected);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(int i11, View view) {
        this.f53698b = this.f53697a.get(i11);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<f.b> list = this.f53697a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public f.b n() {
        return this.f53698b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, final int i11) {
        f.b bVar = this.f53697a.get(i11);
        aVar.f53700b.setText(n00.a.c(bVar.c()));
        aVar.f53701c.setText(bVar.d());
        if (this.f53698b != null) {
            aVar.f53702d.setVisibility(bVar.d().equals(this.f53698b.d()) ? 0 : 8);
        }
        aVar.f53699a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.xb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54818a.o(i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_device_setting_timezone_new_ipc, viewGroup, false));
    }

    public void r(List<f.b> list, f.b bVar) {
        this.f53697a.clear();
        this.f53697a.addAll(list);
        this.f53698b = bVar;
        notifyDataSetChanged();
    }
}
