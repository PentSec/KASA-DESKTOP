package com.tplink.iot.adapter.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPointView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ColorLightEffectAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<LightStateBean> f24811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f24812c;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ColorPointView f24813a;

        public a(View view) {
            super(view);
            this.f24813a = (ColorPointView) view.findViewById(R.id.item_color_circle_add);
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ColorPointView f24815a;

        public b(View view) {
            super(view);
            this.f24815a = (ColorPointView) view.findViewById(R.id.item_color_circle);
        }
    }

    public interface c {
        void a(int i11, boolean z11);
    }

    public ColorLightEffectAdapter(Context context, List<LightStateBean> list) {
        this.f24810a = context;
        this.f24811b = list;
    }

    private boolean n(int i11) {
        List<LightStateBean> list;
        return (i11 != getItemCount() - 1 || (list = this.f24811b) == null || list.size() == 8) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(int i11, View view) {
        c cVar = this.f24812c;
        if (cVar != null) {
            cVar.a(i11, n(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<LightStateBean> list = this.f24811b;
        if (list != null && list.size() >= 8) {
            return this.f24811b.size();
        }
        List<LightStateBean> list2 = this.f24811b;
        if (list2 == null) {
            return 1;
        }
        return 1 + list2.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        List<LightStateBean> list;
        return (i11 != getItemCount() - 1 || (list = this.f24811b) == null || list.size() >= 8) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        if (viewHolder instanceof b) {
            b bVar = (b) viewHolder;
            bVar.f24815a.setInnerCircleColor(com.tplink.libbaseui.base.utils.b.d(this.f24811b.get(i11)));
            bVar.f24815a.setOutlineColor(-1315861);
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: vp.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f91708a.o(i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_color_light_effect_add, viewGroup, false)) : new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_color_light_effect, viewGroup, false));
    }

    public void p(c cVar) {
        this.f24812c = cVar;
    }
}
