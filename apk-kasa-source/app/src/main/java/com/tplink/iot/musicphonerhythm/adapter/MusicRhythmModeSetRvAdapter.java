package com.tplink.iot.musicphonerhythm.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmModeSetRvAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f46720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f46721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f46722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f46723d;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f46724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ImageView f46725b;

        public ViewHolder(View view) {
            super(view);
            this.f46724a = (TextView) view.findViewById(R.id.music_rhythm_tv_choose_name);
            this.f46725b = (ImageView) view.findViewById(R.id.music_rhythm_iv_choose_icon);
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewHolder f46726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f46727b;

        a(ViewHolder viewHolder, View view) {
            this.f46726a = viewHolder;
            this.f46727b = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MusicRhythmModeSetRvAdapter.this.f46722c = this.f46726a.getAdapterPosition();
            MusicRhythmModeSetRvAdapter.this.notifyDataSetChanged();
            if (MusicRhythmModeSetRvAdapter.this.f46723d != null) {
                b bVar = MusicRhythmModeSetRvAdapter.this.f46723d;
                View view2 = this.f46727b;
                bVar.c(view2, ((Integer) view2.getTag()).intValue());
            }
        }
    }

    public interface b {
        void c(View view, int i11);
    }

    public MusicRhythmModeSetRvAdapter(Context context, ArrayList<String> arrayList, int i11, b bVar) {
        this.f46722c = -1;
        this.f46720a = LayoutInflater.from(context);
        this.f46721b = arrayList;
        this.f46722c = i11;
        this.f46723d = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f46721b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i11) {
        viewHolder.f46724a.setText(this.f46721b.get(i11));
        if (viewHolder.getAdapterPosition() == this.f46722c) {
            viewHolder.f46725b.setVisibility(0);
        } else {
            viewHolder.f46725b.setVisibility(8);
        }
        viewHolder.itemView.setTag(Integer.valueOf(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        View viewInflate = this.f46720a.inflate(R.layout.music_rhythm_rv_item, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(viewInflate);
        viewInflate.setOnClickListener(new a(viewHolder, viewInflate));
        return viewHolder;
    }
}
