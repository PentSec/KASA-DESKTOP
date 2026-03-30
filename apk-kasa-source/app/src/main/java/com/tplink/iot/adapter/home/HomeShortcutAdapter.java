package com.tplink.iot.adapter.home;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.view.smart.utils.g;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import java.util.ArrayList;
import java.util.List;
import nt.j;

/* JADX INFO: loaded from: classes4.dex */
public class HomeShortcutAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24235a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f24237c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<j> f24236b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24238d = false;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f24239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmartInfo f24241c;

        a(j jVar, int i11, SmartInfo smartInfo) {
            this.f24239a = jVar;
            this.f24240b = i11;
            this.f24241c = smartInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (HomeShortcutAdapter.this.f24237c == null || !this.f24239a.c() || this.f24239a.a() != 0 || HomeShortcutAdapter.this.f24238d) {
                return;
            }
            this.f24239a.e(1);
            HomeShortcutAdapter.this.notifyItemChanged(this.f24240b);
            HomeShortcutAdapter.this.f24237c.a(view, this.f24240b, this.f24241c.getId());
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f24243a;

        b(j jVar) {
            this.f24243a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f24243a.e(0);
            HomeShortcutAdapter.this.notifyDataSetChanged();
        }
    }

    public interface c {
        void a(View view, int i11, String str);
    }

    private class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f24247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f24248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        LottieAnimationView f24249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ImageView f24250f;

        d(View view) {
            super(view);
            this.f24245a = (TextView) view.findViewById(R.id.tv_name);
            this.f24246b = (ImageView) view.findViewById(R.id.img_icon);
            this.f24247c = view.findViewById(R.id.view_loading);
            this.f24248d = view.findViewById(R.id.view_disable);
            this.f24249e = (LottieAnimationView) view.findViewById(R.id.iv_shortcut_loading);
            this.f24250f = (ImageView) view.findViewById(R.id.iv_shortcut_result);
        }
    }

    public HomeShortcutAdapter(Activity activity) {
        this.f24235a = activity;
    }

    private void r(d dVar) {
        dVar.f24247c.setVisibility(8);
        dVar.f24250f.setVisibility(8);
        dVar.f24249e.setVisibility(8);
    }

    private void s(d dVar, j jVar) {
        dVar.f24247c.setVisibility(0);
        dVar.f24249e.setVisibility(8);
        dVar.f24250f.setVisibility(0);
        dVar.f24250f.postDelayed(new b(jVar), 1000L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<j> list = this.f24236b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<j> o() {
        return this.f24236b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        d dVar = (d) viewHolder;
        j jVar = this.f24236b.get(i11);
        SmartInfo smartInfoB = jVar.b();
        g.f(dVar.f24246b, smartInfoB.getAvatarUrl(), true);
        dVar.f24245a.setText(smartInfoB.getName());
        if (jVar.c()) {
            dVar.f24248d.setVisibility(8);
            int iA = jVar.a();
            if (iA == 0) {
                r(dVar);
            } else if (iA == 1) {
                dVar.f24247c.setVisibility(0);
                dVar.f24249e.setVisibility(0);
                dVar.f24250f.setVisibility(8);
            } else if (iA == 2) {
                s(dVar, jVar);
            }
            r(dVar);
        } else {
            dVar.f24248d.setVisibility(0);
            jVar.e(0);
            r(dVar);
        }
        dVar.itemView.setOnClickListener(new a(jVar, i11, smartInfoB));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new d(LayoutInflater.from(this.f24235a).inflate(R.layout.layout_home_shortcut_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    public void p(boolean z11) {
        this.f24238d = z11;
    }

    public void q(c cVar) {
        this.f24237c = cVar;
    }

    public void t(List<j> list) {
        this.f24236b.clear();
        if (list != null && !list.isEmpty()) {
            this.f24236b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void u(RunShortCutResultBean runShortCutResultBean) {
        for (int i11 = 0; i11 < this.f24236b.size(); i11++) {
            j jVar = this.f24236b.get(i11);
            if (jVar.b() != null && jVar.b().getId() != null && jVar.b().getId().equals(runShortCutResultBean.getSmartId()) && jVar.a() == 1) {
                if (runShortCutResultBean.isSuccess()) {
                    jVar.e(2);
                } else {
                    jVar.e(0);
                }
                notifyItemChanged(i11);
            }
        }
    }
}
