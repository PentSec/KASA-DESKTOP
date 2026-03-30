package com.tplink.iot.adapter.quicksetup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes4.dex */
public class SelectDeviceModelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KasaUserFormFactors f24620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f24621c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f24622d;

    class a extends com.tplink.iot.view.quicksetup.base.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24623b;

        a(String str) {
            this.f24623b = str;
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            if (SelectDeviceModelAdapter.this.f24622d != null) {
                SelectDeviceModelAdapter.this.f24622d.a(this.f24623b);
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImageView f24625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final TextView f24626b;

        public b(View view) {
            super(view);
            this.f24625a = (ImageView) view.findViewById(R.id.iv_device);
            this.f24626b = (TextView) view.findViewById(R.id.tv_device);
        }
    }

    public interface c {
        void a(String str);
    }

    public SelectDeviceModelAdapter(Context context, List<String> list) {
        this.f24619a = context;
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) i.u().h().get(KasaUserFormFactors.class);
        this.f24620b = kasaUserFormFactors;
        kasaUserFormFactors.init();
        this.f24621c.addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f24621c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(c cVar) {
        this.f24622d = cVar;
    }

    public void o(List<String> list) {
        this.f24621c.clear();
        this.f24621c.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        String str = this.f24621c.get(i11);
        b bVar = (b) viewHolder;
        bVar.f24625a.setImageResource(qp.a.a(str, this.f24620b));
        bVar.f24626b.setText(qp.a.b(str, this.f24619a));
        bVar.itemView.setOnClickListener(new a(str));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24619a).inflate(R.layout.layout_item_select_device_model, viewGroup, false));
    }
}
