package com.tplink.iot.adapter.camera;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.ipcamera.sound.AutoProgressView;
import com.tplink.iot.view.ipcamera.sound.CustomSoundActivity;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import g80.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QuickResponseAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<QuickRespItem> f23717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QuickRespItem f23718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final QuickRespViewModel f23719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f23720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f23722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23723g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f23724i;

    public static class AddViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f23725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f23726b;

        public AddViewHolder(@NonNull View view) {
            super(view);
            this.f23725a = (ImageView) view.findViewById(R.id.iv_add_sound);
            this.f23726b = (TextView) view.findViewById(R.id.tv_add_sound);
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AutoProgressView f23727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23728b;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.f23728b = 1;
            this.f23727a = (AutoProgressView) view.findViewById(R.id.auto_progress);
        }
    }

    class a implements AutoProgressView.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewHolder f23729a;

        a(ViewHolder viewHolder) {
            this.f23729a = viewHolder;
        }

        @Override // com.tplink.iot.view.ipcamera.sound.AutoProgressView.c
        public void a() {
            this.f23729a.f23728b = 0;
            QuickResponseAdapter.this.f23722f = null;
        }

        @Override // com.tplink.iot.view.ipcamera.sound.AutoProgressView.c
        public void onAnimationEnd() {
            this.f23729a.f23728b = 1;
        }
    }

    public QuickResponseAdapter(Context context, QuickRespViewModel quickRespViewModel) {
        this(context, quickRespViewModel, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(ViewHolder viewHolder, QuickRespItem quickRespItem, View view) {
        if (viewHolder.f23728b == 0) {
            this.f23719c.Y0(quickRespItem.getId());
        } else {
            this.f23719c.M0(quickRespItem.getId(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(View view) {
        if (i.j(this.f23719c.f59357o)) {
            this.f23719c.T0();
        } else {
            CustomSoundActivity.sh((Activity) this.f23720d, this.f23724i, true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23717a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (this.f23717a.get(i11).equals(this.f23718b)) {
            return 2;
        }
        return this.f23721e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (!(viewHolder instanceof ViewHolder)) {
            AddViewHolder addViewHolder = (AddViewHolder) viewHolder;
            addViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f75331a.q(view);
                }
            });
            if (this.f23723g) {
                addViewHolder.f23725a.setBackgroundResource(R.mipmap.ic_add_gray);
                addViewHolder.f23726b.setTextColor(this.f23720d.getResources().getColor(R.color.text_grey));
                return;
            } else {
                addViewHolder.f23725a.setBackgroundResource(R.mipmap.ic_add);
                addViewHolder.f23726b.setTextColor(this.f23720d.getResources().getColor(R.color.text_blue));
                return;
            }
        }
        final ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        AutoProgressView autoProgressView = viewHolder2.f23727a;
        autoProgressView.setText(this.f23717a.get(i11).getName());
        autoProgressView.setAnimListener(new a(viewHolder2));
        final QuickRespItem quickRespItem = this.f23717a.get(i11);
        int i12 = (quickRespItem.getDuration() == null || TextUtils.isEmpty(quickRespItem.getDuration())) ? 0 : Integer.parseInt(quickRespItem.getDuration());
        if (TextUtils.equals(quickRespItem.getId(), this.f23722f)) {
            autoProgressView.g(i12);
        } else {
            autoProgressView.e();
        }
        viewHolder2.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75328a.p(viewHolder2, quickRespItem, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        if (i11 == 2) {
            return new AddViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_add_custom_sound_with_round_corner, viewGroup, false));
        }
        return new ViewHolder(i11 == 0 ? LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_quick_response, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_quick_response_dark, viewGroup, false));
    }

    public void r(List<QuickRespItem> list) {
        this.f23717a.clear();
        this.f23717a.addAll(list);
        if (this.f23721e == 0) {
            this.f23717a.add(this.f23718b);
        }
        this.f23722f = null;
        notifyDataSetChanged();
    }

    public void s(String str) {
        this.f23724i = str;
    }

    public void t(boolean z11) {
        this.f23723g = z11;
        notifyItemChanged(this.f23717a.indexOf(this.f23718b));
    }

    public void u(String str) {
        this.f23722f = str;
        notifyDataSetChanged();
    }

    public QuickResponseAdapter(Context context, QuickRespViewModel quickRespViewModel, int i11) {
        this.f23717a = new ArrayList();
        this.f23718b = new QuickRespItem();
        this.f23720d = context;
        this.f23719c = quickRespViewModel;
        this.f23721e = i11;
    }
}
