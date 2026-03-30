package com.tplink.iot.adapter.playback;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.c0;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.request.g;
import com.tplink.iot.adapter.playback.DownloadAdapter;
import com.tplink.iot.widget.camerasetting.SimpleProcessBarNewIpc;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<qt.a> f24493b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f24494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24495d;

    /* JADX INFO: Access modifiers changed from: private */
    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f24496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f24499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f24500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        SimpleProcessBarNewIpc f24501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f24502g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ImageView f24503i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        ImageView f24504k;

        public a(@NonNull View view) {
            super(view);
            this.f24496a = view.findViewById(R.id.cl_item);
            this.f24497b = (TextView) view.findViewById(R.id.tv_time_pic);
            this.f24498c = (TextView) view.findViewById(R.id.tv_time);
            this.f24499d = (TextView) view.findViewById(R.id.tv_download_status);
            this.f24500e = (TextView) view.findViewById(R.id.tv_download_process);
            SimpleProcessBarNewIpc simpleProcessBarNewIpc = (SimpleProcessBarNewIpc) view.findViewById(R.id.download_process_bar);
            this.f24501f = simpleProcessBarNewIpc;
            simpleProcessBarNewIpc.setBgColor(ContextCompat.getColor(view.getContext(), R.color.common_iot_divider));
            this.f24501f.setNormalColor(ContextCompat.getColor(view.getContext(), R.color.common_iot_main_blue));
            this.f24502g = (ImageView) view.findViewById(R.id.iv_pic);
            this.f24503i = (ImageView) view.findViewById(R.id.iv_retry);
            this.f24504k = (ImageView) view.findViewById(R.id.iv_close);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void o(b bVar, View view) {
            if (bVar != null) {
                bVar.F9((qt.a) view.getTag());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void p(b bVar, View view) {
            if (bVar != null) {
                bVar.Rc((qt.a) view.getTag());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void q(b bVar, View view) {
            if (bVar != null) {
                bVar.Ld((qt.a) view.getTag());
            }
        }

        private void r(qt.a aVar) {
            if (aVar.k() != null) {
                VodMediaAPI.downloadImageIntoView(new x60.d(aVar.k().a(), aVar.k().g(), TextUtils.isEmpty(aVar.k().d()) ? String.valueOf(aVar.k().e()) : aVar.k().d()), this.f24502g, 2131232507);
            } else if (aVar.j() != null) {
                com.bumptech.glide.c.t(DownloadAdapter.this.f24492a).v(aVar.j()).d(new g().g0(2131232507)).u0(new j(), new c0(5)).I0(this.f24502g);
            }
        }

        private String s(int i11) {
            if (i11 <= 0) {
                return "00:00";
            }
            int i12 = i11 / 60;
            if (i12 < 60) {
                return w(i12) + SSLClient.COLON + w(i11 % 60);
            }
            int i13 = i12 / 60;
            if (i13 > 99) {
                return "99:59:59";
            }
            int i14 = i12 % 60;
            return w(i13) + SSLClient.COLON + w(i14) + SSLClient.COLON + w((i11 - (i13 * 3600)) - (i14 * 60));
        }

        private void t(qt.a aVar) {
            this.f24500e.setText(aVar.i() + "%");
            this.f24501f.setProcess(aVar.i());
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void u(qt.a r5) {
            /*
                Method dump skipped, instruction units count: 255
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.adapter.playback.DownloadAdapter.a.u(qt.a):void");
        }

        private void v(qt.a aVar) {
            this.f24498c.setText(aVar.e());
            String strS = s((int) (aVar.f() - aVar.l()));
            if (DownloadAdapter.this.f24495d) {
                this.f24497b.setText(n00.a.b(strS));
            } else {
                this.f24497b.setText(strS);
            }
        }

        private String w(int i11) {
            if (i11 < 0 || i11 >= 10) {
                return "" + i11;
            }
            return "0" + i11;
        }

        public void n(qt.a aVar, final b bVar) {
            r(aVar);
            v(aVar);
            u(aVar);
            t(aVar);
            this.f24496a.setTag(aVar);
            this.f24503i.setTag(aVar);
            this.f24504k.setTag(aVar);
            this.f24496a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.playback.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadAdapter.a.o(bVar, view);
                }
            });
            this.f24503i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.playback.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadAdapter.a.p(bVar, view);
                }
            });
            this.f24504k.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.playback.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadAdapter.a.q(bVar, view);
                }
            });
        }

        public void x(qt.a aVar) {
            u(aVar);
            t(aVar);
        }
    }

    public interface b {
        void F9(qt.a aVar);

        void Ld(qt.a aVar);

        void Rc(qt.a aVar);
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24506a;

        public c(@NonNull View view) {
            super(view);
            this.f24506a = (TextView) view.findViewById(R.id.download_device_title);
        }

        void k(qt.a aVar) {
            this.f24506a.setText(aVar.o());
        }
    }

    public DownloadAdapter(Activity activity, b bVar) {
        this.f24495d = false;
        this.f24492a = activity;
        this.f24494c = bVar;
        this.f24495d = n00.a.d(activity);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<qt.a> list = this.f24493b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        qt.a aVar;
        List<qt.a> list = this.f24493b;
        if (list == null || (aVar = list.get(i11)) == null) {
            return 0;
        }
        return !aVar.s() ? 1 : 0;
    }

    public void o(qt.a aVar) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f24493b.size()) {
                i11 = -1;
                break;
            } else if (this.f24493b.get(i11).equals(aVar)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            this.f24493b.remove(i11);
            notifyItemRemoved(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List list) {
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i11);
        } else {
            ((a) viewHolder).x(this.f24493b.get(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new c(LayoutInflater.from(this.f24492a).inflate(R.layout.item_memory_download_title, viewGroup, false)) : new a(LayoutInflater.from(this.f24492a).inflate(R.layout.item_memory_download, viewGroup, false));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void p(List<qt.a> list) {
        this.f24493b.clear();
        if (list != null) {
            this.f24493b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void q(qt.a aVar) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f24493b.size()) {
                i11 = -1;
                break;
            } else if (this.f24493b.get(i11).equals(aVar)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            notifyItemChanged(i11, Boolean.TRUE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (getItemViewType(i11) == 0) {
            ((c) viewHolder).k(this.f24493b.get(i11));
        } else {
            ((a) viewHolder).n(this.f24493b.get(i11), this.f24494c);
        }
    }
}
