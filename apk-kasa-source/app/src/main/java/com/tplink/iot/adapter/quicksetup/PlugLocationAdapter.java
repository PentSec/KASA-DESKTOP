package com.tplink.iot.adapter.quicksetup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.kasa_android.R;
import java.util.Iterator;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class PlugLocationAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<SelectLocationBean> f24567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f24568c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24569a;

        a(int i11) {
            this.f24569a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = PlugLocationAdapter.this.f24567b.iterator();
            while (it.hasNext()) {
                ((SelectLocationBean) it.next()).setSelect(false);
            }
            ((SelectLocationBean) PlugLocationAdapter.this.f24567b.get(this.f24569a)).setSelect(true);
            PlugLocationAdapter.this.notifyDataSetChanged();
            if (PlugLocationAdapter.this.f24568c != null) {
                PlugLocationAdapter.this.f24568c.c(view, this.f24569a);
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24572b;

        b(View view) {
            super(view);
            this.f24571a = (TextView) view.findViewById(R.id.tv_device_place);
            this.f24572b = (ImageView) view.findViewById(R.id.image_check);
        }
    }

    public PlugLocationAdapter(Context context, List<SelectLocationBean> list) {
        this.f24566a = context;
        this.f24567b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SelectLocationBean> list = this.f24567b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void o(e eVar) {
        this.f24568c = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = (b) viewHolder;
        SelectLocationBean selectLocationBean = this.f24567b.get(i11);
        bVar.f24571a.setText(EnumDeviceNicknameType.fromType(selectLocationBean.getLocation()));
        bVar.f24572b.setSelected(selectLocationBean.isSelect());
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24566a).inflate(R.layout.item_qs_plug_location, viewGroup, false));
    }
}
