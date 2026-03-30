package com.tplink.libtpcontrols.horizontalscrollpage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f68812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<?> f68813b;

    static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f68814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f68815b;

        public a(View view) {
            super(view);
            this.f68814a = view;
            this.f68815b = (TextView) view.findViewById(i.text);
        }
    }

    public SimpleAdapter(Context context, List<?> list) {
        this.f68812a = context;
        this.f68813b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<?> list = this.f68813b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        a aVar = (a) viewHolder;
        if (i11 < 0 || i11 >= this.f68813b.size() || !(this.f68813b.get(i11) instanceof String)) {
            return;
        }
        aVar.f68815b.setText((String) this.f68813b.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(this.f68812a).inflate(j.page_recycle_select_item, viewGroup, false));
    }
}
