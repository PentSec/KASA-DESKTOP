package com.tplink.iot.adapter.playback;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.adapter.playback.SnapshotAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SnapshotAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24515a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f24518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f24519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VideoRatio f24520f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24522i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<qt.d> f24516b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<qt.d> f24517c = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24521g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f24523k = null;

    public interface a {
        void a(qt.d dVar);

        void b(qt.d dVar);
    }

    public interface b {
        void y1(int i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f24527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        View f24528e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ImageView f24529f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f24530g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ConstraintLayout f24531i;

        c(View view) {
            super(view);
            this.f24527d = (ImageView) view.findViewById(R.id.iv_pic);
            this.f24524a = (TextView) view.findViewById(R.id.tv_time_pic);
            this.f24525b = (TextView) view.findViewById(R.id.tv_time);
            this.f24526c = (TextView) view.findViewById(R.id.tv_type);
            this.f24528e = view.findViewById(R.id.v_color_dec);
            this.f24529f = (ImageView) view.findViewById(R.id.iv_detection_type);
            this.f24530g = (ImageView) view.findViewById(R.id.iv_more);
            this.f24531i = (ConstraintLayout) view.findViewById(R.id.cl_item);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void n(a aVar, View view) {
            if (aVar != null) {
                aVar.a((qt.d) view.getTag());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(View view) {
            SnapshotAdapter.this.y(view, (qt.d) view.getTag());
        }

        private void p(qt.d dVar, int i11) {
            x60.d dVar2 = new x60.d(dVar.a(), dVar.g(), TextUtils.isEmpty(dVar.d()) ? String.valueOf(dVar.e()) : dVar.d());
            VodMediaAPI.downloadImageIntoView(dVar2, this.f24527d, 2131232507);
            qb0.a.e("loadImage:" + i11 + "--image:" + dVar2.c());
        }

        private String q(int i11) {
            if (i11 <= 0) {
                return "00:00";
            }
            int i12 = i11 / 60;
            if (i12 < 60) {
                return t(i12) + SSLClient.COLON + t(i11 % 60);
            }
            int i13 = i12 / 60;
            if (i13 > 99) {
                return "99:59:59";
            }
            int i14 = i12 % 60;
            return t(i13) + SSLClient.COLON + t(i14) + SSLClient.COLON + t((i11 - (i13 * 3600)) - (i14 * 60));
        }

        private void r(qt.d dVar) {
            this.f24525b.setText(dVar.b());
            String strQ = q((int) (dVar.c() - dVar.e()));
            if (SnapshotAdapter.this.f24522i) {
                this.f24524a.setText(n00.a.b(strQ));
            } else {
                this.f24524a.setText(strQ);
            }
        }

        private void s(qt.d dVar) {
            this.f24528e.setBackgroundResource(R.drawable.level_list_detect_type);
            this.f24528e.getBackground().setLevel(qo.a.a(dVar.f()));
            int iB = qo.a.b(dVar.f());
            if (iB == 0) {
                this.f24529f.setVisibility(8);
            } else {
                this.f24529f.setImageResource(iB);
                this.f24529f.setVisibility(0);
            }
            this.f24526c.setText(SnapshotAdapter.this.f24515a.getString(qo.a.c(dVar.f(), SnapshotAdapter.this.f24523k)));
        }

        private String t(int i11) {
            if (i11 < 0 || i11 >= 10) {
                return "" + i11;
            }
            return "0" + i11;
        }

        public void m(qt.d dVar, int i11, final a aVar) {
            p(dVar, i11);
            r(dVar);
            s(dVar);
            this.f24530g.setVisibility(SnapshotAdapter.this.f24521g ? 0 : 8);
            this.f24531i.setTag(dVar);
            this.f24530g.setTag(dVar);
            this.f24531i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.playback.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SnapshotAdapter.c.n(aVar, view);
                }
            });
            this.f24530g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.playback.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24537a.o(view);
                }
            });
        }
    }

    public SnapshotAdapter(Activity activity, VideoRatio videoRatio, a aVar) {
        this.f24522i = false;
        this.f24515a = activity;
        this.f24522i = n00.a.d(activity);
        this.f24518d = aVar;
        this.f24520f = videoRatio;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(qt.d dVar, View view, int i11) {
        a aVar = this.f24518d;
        if (aVar != null) {
            aVar.b(dVar);
        }
    }

    private void u(List<qt.d> list) {
        this.f24516b.clear();
        if (list != null) {
            this.f24516b.addAll(list);
        }
        b bVar = this.f24519e;
        if (bVar != null) {
            bVar.y1(this.f24516b.size());
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(View view, final qt.d dVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24515a.getString(R.string.memory_download).toUpperCase());
        c1 c1Var = new c1(this.f24515a, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f24515a.getResources().getColor(R.color.common_iot_main_blue));
        c1Var.g(new c1.d() { // from class: pp.a
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i11) {
                this.f86747a.s(dVar, view2, i11);
            }
        });
        c1Var.j(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<qt.d> list = this.f24516b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((c) viewHolder).m(this.f24516b.get(i11), i11, this.f24518d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        c cVar = new c(LayoutInflater.from(this.f24515a).inflate(R.layout.item_playback_snapshot_list, viewGroup, false));
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) cVar.f24527d.getLayoutParams();
        if (VideoRatio.WIDTH_HEIGHT_4_3 == this.f24520f) {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = (((ViewGroup.MarginLayoutParams) layoutParams).width / 4) * 3;
        }
        return cVar;
    }

    public void t(List<qt.d> list) {
        this.f24516b.clear();
        this.f24517c.clear();
        if (list != null) {
            this.f24516b.addAll(list);
            this.f24517c.addAll(list);
        }
        b bVar = this.f24519e;
        if (bVar != null) {
            bVar.y1(this.f24516b.size());
        }
        notifyDataSetChanged();
    }

    public void v(String str) {
        this.f24523k = str;
    }

    public void w(b bVar) {
        this.f24519e = bVar;
    }

    public void x(boolean z11) {
        this.f24521g = z11;
    }

    public void z(int i11) {
        ArrayList arrayList = new ArrayList();
        for (qt.d dVar : this.f24517c) {
            if ((i11 & 1) == 1 && dVar.f() == 2) {
                arrayList.add(dVar);
            }
            if ((i11 & 2) == 2 && dVar.f() == 6) {
                arrayList.add(dVar);
            }
            if ((i11 & 4) == 4 && dVar.f() == 7) {
                arrayList.add(dVar);
            }
            if ((i11 & 8) == 8 && dVar.f() == 5) {
                arrayList.add(dVar);
            }
            if ((i11 & 16) == 16 && dVar.f() == 4) {
                arrayList.add(dVar);
            }
            if ((i11 & 32) == 32 && dVar.f() == 3) {
                arrayList.add(dVar);
            }
        }
        u(arrayList);
    }
}
