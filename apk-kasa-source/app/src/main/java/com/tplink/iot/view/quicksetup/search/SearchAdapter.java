package com.tplink.iot.view.quicksetup.search;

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

/* JADX INFO: loaded from: classes5.dex */
public class SearchAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f56481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KasaUserFormFactors f56482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f56483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f56484d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f56485a;

        a(String str) {
            this.f56485a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SearchAdapter.this.f56483c != null) {
                SearchAdapter.this.f56483c.G(this.f56485a);
            }
        }
    }

    public interface b {
        void G(String str);
    }

    class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f56487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f56488b;

        public c(View view) {
            super(view);
            this.f56487a = (ImageView) view.findViewById(R.id.iv_search_category_icon);
            this.f56488b = (TextView) view.findViewById(R.id.tv_category_name);
        }
    }

    public SearchAdapter(Context context, b bVar) {
        this.f56481a = context;
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) i.u().h().get(KasaUserFormFactors.class);
        this.f56482b = kasaUserFormFactors;
        kasaUserFormFactors.init();
        this.f56483c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f56484d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f56484d == null) {
            this.f56484d = new ArrayList();
        }
        this.f56484d.clear();
        this.f56484d.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        String str = this.f56484d.get(i11);
        c cVar = (c) viewHolder;
        cVar.f56488b.setText(qp.a.b(str, this.f56481a));
        cVar.f56487a.setImageResource(qp.a.a(str, this.f56482b));
        cVar.itemView.setOnClickListener(new a(str));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f56481a).inflate(R.layout.item_category_search, viewGroup, false));
    }
}
