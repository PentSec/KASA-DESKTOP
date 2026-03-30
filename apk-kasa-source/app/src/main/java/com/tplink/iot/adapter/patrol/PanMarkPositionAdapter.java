package com.tplink.iot.adapter.patrol;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class PanMarkPositionAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CloudTerracePresetViewModel f24485a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f24487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24488d = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MarkedPositionInfo> f24486b = new ArrayList<>();

    protected static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f24489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinearLayout f24491c;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.f24491c = (LinearLayout) view.findViewById(R.id.ll_mark_point);
            this.f24489a = (ImageView) view.findViewById(R.id.iv_mark_position);
            this.f24490b = (TextView) view.findViewById(R.id.tv_mark_position);
        }
    }

    public PanMarkPositionAdapter(Context context, CloudTerracePresetViewModel cloudTerracePresetViewModel) {
        this.f24487c = context;
        this.f24485a = cloudTerracePresetViewModel;
    }

    private void n(int i11) {
        this.f24488d = i11;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(MarkedPositionInfo markedPositionInfo, int i11, View view) {
        this.f24485a.u0(markedPositionInfo.getId());
        n(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24486b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i11) {
        final MarkedPositionInfo markedPositionInfo = this.f24486b.get(i11);
        File file = (File) markedPositionInfo.getFileOrBitmap();
        if (this.f24488d == i11) {
            viewHolder.f24491c.setBackgroundResource(R.drawable.bg_mark_point_with_stoke);
        } else {
            viewHolder.f24491c.setBackgroundResource(R.drawable.bg_mark_point);
        }
        if (file.exists()) {
            c.u(this.f24487c).u(markedPositionInfo.getFileOrBitmap()).b0().I0(viewHolder.f24489a);
        } else {
            c.u(this.f24487c).t(Integer.valueOf(R.drawable.bg_empty_large)).b0().I0(viewHolder.f24489a);
        }
        viewHolder.f24490b.setText(markedPositionInfo.getName());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: op.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84267a.o(markedPositionInfo, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_pan_mark_position, viewGroup, false));
    }

    public void r(ArrayList<MarkedPositionInfo> arrayList) {
        this.f24486b.clear();
        this.f24486b.addAll(arrayList);
        notifyDataSetChanged();
    }
}
