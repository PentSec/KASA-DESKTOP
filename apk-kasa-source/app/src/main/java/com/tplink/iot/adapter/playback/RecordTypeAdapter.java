package com.tplink.iot.adapter.playback;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.o;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RecordTypeAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24510c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Integer> f24508a = new ArrayList();

    private class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f24511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24513c;

        a(View view) {
            super(view);
            this.f24511a = view.findViewById(R.id.f64064bg);
            this.f24512b = (ImageView) view.findViewById(R.id.iv_record_type);
            this.f24513c = (TextView) view.findViewById(R.id.tv_record_type);
        }

        private void l(int i11) {
            int iC;
            int iB;
            int i12;
            this.f24511a.setBackgroundResource(R.drawable.level_list_video_type);
            if (i11 == 1) {
                this.f24511a.getBackground().setLevel(0);
                iB = 2131233756;
                iC = R.string.playback_type_timing;
                i12 = R.color.color_333333;
            } else {
                this.f24511a.getBackground().setLevel(qo.a.a(i11));
                iC = qo.a.c(i11, RecordTypeAdapter.this.f24510c);
                iB = qo.a.b(i11);
                i12 = R.color.white;
            }
            this.f24512b.setImageResource(iB);
            this.f24513c.setText(RecordTypeAdapter.this.f24509b.getString(iC));
            this.f24513c.setTextColor(RecordTypeAdapter.this.f24509b.getResources().getColor(i12));
        }

        public void k(Integer num) {
            l(num.intValue());
        }
    }

    public RecordTypeAdapter(Context context) {
        this.f24509b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24508a.size();
    }

    public void o(List<Integer> list) {
        this.f24508a.clear();
        if (!o.b(list)) {
            this.f24508a.addAll(list);
        }
        Collections.sort(this.f24508a);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((a) viewHolder).k(this.f24508a.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(this.f24509b).inflate(R.layout.item_playback_record_type, viewGroup, false));
    }

    public void p(String str) {
        this.f24510c = str;
    }
}
