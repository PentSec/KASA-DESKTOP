package com.tplink.libtpcontrols.horizontalpageview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TPHorizontalRecycleAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f68764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f68765b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f68766c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f68767d = null;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f68768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LinearLayout f68769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f68770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ImageView f68771d;

        public ViewHolder(View view) {
            super(view);
            this.f68768a = view;
            this.f68769b = (LinearLayout) view.findViewById(i.layout);
            this.f68770c = (TextView) view.findViewById(i.tv_name);
            this.f68771d = (ImageView) view.findViewById(i.image);
        }
    }

    public interface a {
        void a(int i11);
    }

    public TPHorizontalRecycleAdapter(Context context, List<String> list, List<String> list2) {
        this.f68764a = context;
        this.f68765b.clear();
        this.f68766c.clear();
        this.f68765b.addAll(list);
        this.f68766c.addAll(list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(int i11, View view) {
        a aVar = this.f68767d;
        if (aVar != null) {
            aVar.a(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f68765b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i11) {
        String str = this.f68765b.get(i11);
        String str2 = this.f68766c.get(i11);
        viewHolder.f68769b.setOnClickListener(new View.OnClickListener() { // from class: r50.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f87659a.n(i11, view);
            }
        });
        viewHolder.f68770c.setText(str);
        viewHolder.f68771d.setImageResource(this.f68764a.getResources().getIdentifier(str2, "mipmap", this.f68764a.getPackageName()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(j.location_recyclew_adapter, viewGroup, false);
        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) viewInflate.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = viewGroup.getWidth() / 4;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = viewGroup.getHeight() / 2;
        viewInflate.setLayoutParams(layoutParams);
        return new ViewHolder(viewInflate);
    }

    public void q(a aVar) {
        this.f68767d = aVar;
    }
}
