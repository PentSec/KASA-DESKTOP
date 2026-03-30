package com.tplink.iot.view.ipcamera.widget.scollitem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.VodPlayRate;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ScrollPlayRateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<VodPlayRate> f55013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f55014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55015c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f55016d;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f55017a;

        public a(View view) {
            super(view);
            this.f55017a = (TextView) view.findViewById(R.id.rate);
        }
    }

    public interface b {
        void P(VodPlayRate vodPlayRate);
    }

    public ScrollPlayRateAdapter(Context context, List<VodPlayRate> list) {
        this.f55014b = context;
        this.f55013a = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        if (this.f55016d != null) {
            this.f55016d.P((VodPlayRate) view.getTag());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<VodPlayRate> list = this.f55013a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void o() {
        this.f55015c = -1;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        a aVar = (a) viewHolder;
        List<VodPlayRate> list = this.f55013a;
        if (list == null || i11 < 0 || i11 >= list.size()) {
            return;
        }
        VodPlayRate vodPlayRate = this.f55013a.get(i11);
        aVar.f55017a.setTag(vodPlayRate);
        aVar.f55017a.setText(vodPlayRate.getDisplayValue());
        if (this.f55015c == i11) {
            aVar.f55017a.setTextColor(this.f55014b.getResources().getColor(R.color.common_iot_main_blue));
        } else {
            aVar.f55017a.setTextColor(this.f55014b.getResources().getColor(R.color.common_white));
        }
        aVar.f55017a.setOnClickListener(new View.OnClickListener() { // from class: uw.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f90980a.n(view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(this.f55014b).inflate(R.layout.item_playback_play_rate, viewGroup, false));
    }

    public void p(b bVar) {
        this.f55016d = bVar;
    }

    public void q(int i11) {
        List<VodPlayRate> list = this.f55013a;
        if (list == null || i11 < 0 || i11 >= list.size()) {
            return;
        }
        this.f55015c = i11;
        notifyDataSetChanged();
    }
}
