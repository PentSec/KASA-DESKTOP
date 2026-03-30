package com.tplink.iot.adapter.smart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.smart.utils.g;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmartAvatarAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24699b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f24701d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f24698a = new ArrayList(Arrays.asList(SmartRepository.G));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24700c = -1;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f24702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f24703b;

        a(View view) {
            super(view);
            this.f24703b = view.findViewById(R.id.iv_selected_flag);
            this.f24702a = (ImageView) view.findViewById(R.id.iv_avatar);
        }
    }

    public interface b {
        void H4(String str);
    }

    public SmartAvatarAdapter(String str) {
        q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(int i11, String str, View view) {
        this.f24700c = i11;
        b bVar = this.f24701d;
        if (bVar != null) {
            bVar.H4(str);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f24698a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, final int i11) {
        final String str = this.f24698a.get(i11);
        g.f(aVar.f24702a, str, true);
        aVar.f24703b.setVisibility(i11 == this.f24700c ? 0 : 4);
        aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: sp.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f89383a.n(i11, str, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        this.f24699b = viewGroup.getContext();
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_smart_shortcut_avatar, viewGroup, false));
    }

    public void q(String str) {
        for (int i11 = 0; i11 < this.f24698a.size(); i11++) {
            if (this.f24698a.get(i11).equals(str)) {
                this.f24700c = i11;
                return;
            }
        }
    }

    public void r(b bVar) {
        this.f24701d = bVar;
    }
}
