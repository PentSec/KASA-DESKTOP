package com.tplink.iot.view.home.message.filter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationFilterAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<nv.b> f50893a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f50894b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f50895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f50896d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f50897a;

        a(c cVar) {
            this.f50897a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = "" + view.getTag();
            boolean zContains = NotificationFilterAdapter.this.f50894b.contains(str);
            this.f50897a.f50900b.setImageResource(!zContains ? R.mipmap.home_radio_on : R.mipmap.home_radio_off);
            if (zContains) {
                NotificationFilterAdapter.this.f50894b.remove(str);
            } else {
                NotificationFilterAdapter.this.f50894b.add(str);
            }
            if (NotificationFilterAdapter.this.f50896d != null) {
                NotificationFilterAdapter.this.f50896d.a();
            }
        }
    }

    public interface b {
        void a();
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f50899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f50900b;

        public c(View view) {
            super(view);
            this.f50899a = (TextView) view.findViewById(R.id.notification_category);
            this.f50900b = (ImageView) view.findViewById(R.id.item_select);
        }
    }

    public NotificationFilterAdapter() {
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<nv.b> list = this.f50893a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void o() {
        this.f50894b.clear();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        nv.b bVar = this.f50893a.get(i11);
        c cVar = (c) viewHolder;
        cVar.f50899a.setText(bVar.a());
        cVar.itemView.setTag(bVar.b());
        cVar.itemView.setOnClickListener(new a(cVar));
        cVar.f50900b.setImageResource(this.f50894b.contains(bVar.b()) ? R.mipmap.home_radio_on : R.mipmap.home_radio_off);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        this.f50895c = viewGroup.getContext();
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_notification_type_filter, viewGroup, false));
    }

    public List<String> p() {
        return new ArrayList(this.f50894b);
    }

    public void q(List<nv.b> list, List<String> list2) {
        this.f50893a.clear();
        if (list != null && !list.isEmpty()) {
            this.f50893a.addAll(list);
        }
        this.f50894b.clear();
        if (list2 != null && !list2.isEmpty()) {
            this.f50894b.addAll(list2);
        }
        notifyDataSetChanged();
    }

    public void r(b bVar) {
        this.f50896d = bVar;
    }
}
