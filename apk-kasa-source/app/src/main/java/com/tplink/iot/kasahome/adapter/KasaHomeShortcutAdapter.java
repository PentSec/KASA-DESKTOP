package com.tplink.iot.kasahome.adapter;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.view.smart.utils.g;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import java.util.ArrayList;
import java.util.List;
import nt.j;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class KasaHomeShortcutAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f45695p = "KasaHomeShortcutAdapter";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Long f45696q = Long.valueOf(WorkRequest.MIN_BACKOFF_MILLIS);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f45697a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f45699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation f45700d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<j> f45698b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45701e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f45703g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f45704i = new Runnable() { // from class: ws.c
        @Override // java.lang.Runnable
        public final void run() {
            this.f92262a.w();
        }
    };

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f45706o = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f45702f = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f45705k = new Handler(Looper.getMainLooper());

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f45707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmartInfo f45709c;

        a(j jVar, int i11, SmartInfo smartInfo) {
            this.f45707a = jVar;
            this.f45708b = i11;
            this.f45709c = smartInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaHomeShortcutAdapter.this.f45699c == null || !this.f45707a.c() || this.f45707a.a() != 0 || KasaHomeShortcutAdapter.this.f45701e) {
                return;
            }
            KasaHomeShortcutAdapter.this.f45702f.removeCallbacks(KasaHomeShortcutAdapter.this.f45704i);
            KasaHomeShortcutAdapter kasaHomeShortcutAdapter = KasaHomeShortcutAdapter.this;
            kasaHomeShortcutAdapter.f45703g = true;
            kasaHomeShortcutAdapter.f45702f.postDelayed(KasaHomeShortcutAdapter.this.f45704i, KasaHomeShortcutAdapter.f45696q.longValue());
            this.f45707a.e(1);
            KasaHomeShortcutAdapter.this.notifyItemChanged(this.f45708b);
            KasaHomeShortcutAdapter.this.f45699c.a(view, this.f45708b, this.f45709c.getId());
        }
    }

    public interface b {
        void a(View view, int i11, String str);

        void b();
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f45711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f45712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f45713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f45714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        PAGView f45715e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        PAGView f45716f;

        c(View view) {
            super(view);
            this.f45711a = (TextView) view.findViewById(R.id.tv_name);
            this.f45712b = (ImageView) view.findViewById(R.id.img_icon);
            this.f45713c = view.findViewById(R.id.view_loading);
            this.f45714d = view.findViewById(R.id.view_disable);
            this.f45716f = (PAGView) view.findViewById(R.id.shortcut_loading);
            this.f45715e = (PAGView) view.findViewById(R.id.shortcut_result);
            this.f45716f.setComposition(PAGFile.Load(KasaHomeShortcutAdapter.this.f45697a.getAssets(), "kasa/shortcut/kasa_home_shortcut_loading.pag"));
            this.f45716f.setRepeatCount(0);
            this.f45715e.setComposition(PAGFile.Load(KasaHomeShortcutAdapter.this.f45697a.getAssets(), "kasa/shortcut/kasa_home_shortcut_success.pag"));
            this.f45715e.setRepeatCount(1);
        }

        void k() {
            this.f45713c.setVisibility(8);
            this.f45714d.setVisibility(8);
            this.f45715e.setVisibility(8);
            this.f45716f.setVisibility(8);
            this.f45716f.stop();
            this.f45715e.stop();
        }
    }

    public KasaHomeShortcutAdapter(Activity activity) {
        this.f45697a = activity;
        this.f45700d = AnimationUtils.loadAnimation(activity, R.anim.anim_common_roate);
    }

    private void C(c cVar) {
        cVar.f45713c.setVisibility(8);
        cVar.f45715e.setVisibility(8);
        cVar.f45716f.setVisibility(8);
        cVar.f45715e.stop();
        cVar.f45716f.stop();
    }

    private void D(c cVar, final j jVar, final int i11) {
        cVar.f45713c.setVisibility(0);
        cVar.f45716f.setVisibility(8);
        cVar.f45716f.stop();
        cVar.f45715e.setVisibility(0);
        cVar.f45715e.play();
        this.f45705k.postDelayed(new Runnable() { // from class: ws.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f92263a.y(jVar, i11);
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.f45703g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(View view) {
        b bVar = this.f45699c;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(j jVar, int i11) {
        jVar.e(0);
        notifyItemChanged(i11);
    }

    public void A(b bVar) {
        this.f45699c = bVar;
    }

    public void B(boolean z11) {
        this.f45706o = z11;
    }

    public void E(List<j> list) {
        if (this.f45703g) {
            qb0.a.d(f45695p, "Ignore Update Data");
            return;
        }
        qb0.a.d(f45695p, "updateData");
        this.f45698b.clear();
        if (list != null && !list.isEmpty()) {
            this.f45698b.addAll(list);
        }
        if (this.f45706o) {
            this.f45698b.add(new j(-1, null, false));
        }
        notifyDataSetChanged();
    }

    public void F(RunShortCutResultBean runShortCutResultBean) {
        for (int i11 = 0; i11 < this.f45698b.size(); i11++) {
            j jVar = this.f45698b.get(i11);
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<j> list = this.f45698b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        c cVar = (c) viewHolder;
        j jVar = this.f45698b.get(i11);
        SmartInfo smartInfoB = jVar.b();
        if (smartInfoB == null) {
            if (smartInfoB == null && jVar.a() == -1) {
                cVar.k();
                cVar.f45711a.setText(R.string.view_all);
                cVar.f45712b.setImageResource(R.drawable.ic_view_all_scene);
                cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: ws.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f92261a.x(view);
                    }
                });
                return;
            }
            return;
        }
        g.f(cVar.f45712b, smartInfoB.getAvatarUrl(), true);
        cVar.f45711a.setText(smartInfoB.getName());
        cVar.k();
        if (jVar.c()) {
            cVar.f45714d.setVisibility(8);
            cVar.f45711a.setAlpha(1.0f);
            int iA = jVar.a();
            if (iA == 0) {
                C(cVar);
            } else if (iA == 1) {
                cVar.f45713c.setVisibility(0);
                cVar.f45716f.setVisibility(0);
                cVar.f45716f.play();
                cVar.f45715e.setVisibility(8);
            } else if (iA == 2) {
                D(cVar, jVar, i11);
            }
            C(cVar);
        } else {
            cVar.f45714d.setVisibility(0);
            cVar.f45711a.setAlpha(0.1f);
            jVar.e(0);
            C(cVar);
        }
        cVar.itemView.setOnClickListener(new a(jVar, i11, smartInfoB));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f45697a).inflate(R.layout.layout_kasa_home_shortcut_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    public List<j> v() {
        return this.f45698b;
    }

    public void z(boolean z11) {
        this.f45701e = z11;
    }
}
