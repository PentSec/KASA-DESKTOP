package com.tplink.iot.view.ipcamera.memories;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.b0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import com.tplink.libtpmediaother.memory.MemoryBean;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import y70.r;
import z70.t;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f51746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f51747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f51748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f51749g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51750i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f51751k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f51752o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f51743a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51744b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<y70.b> f51745c = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<MemoryBean> f51754q = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Set<String> f51753p = new HashSet();

    class TitleViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mTitleTv;

        public TitleViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class TitleViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TitleViewHolder f51756b;

        @UiThread
        public TitleViewHolder_ViewBinding(TitleViewHolder titleViewHolder, View view) {
            this.f51756b = titleViewHolder;
            titleViewHolder.mTitleTv = (TextView) b.c.d(view, R.id.tv_title, "field 'mTitleTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            TitleViewHolder titleViewHolder = this.f51756b;
            if (titleViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f51756b = null;
            titleViewHolder.mTitleTv = null;
        }
    }

    class a extends GridLayoutManager.SpanSizeLookup {
        a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return ((y70.b) MemoriesAdapter.this.f51745c.get(i11)).b() == 1 ? 1 : 2;
        }
    }

    interface b {
        void Fc(int i11, MemoryBean memoryBean);

        void T1(View view, int i11, MemoryBean memoryBean);

        void v5(View view, int i11, MemoryBean memoryBean);
    }

    interface c {
        void C4(List<MemoryBean> list);

        void r8(List<MemoryBean> list);
    }

    interface d {
        void onDataChanged();
    }

    class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f51758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f51759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f51760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f51761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CheckBox f51762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f51763f;

        public e(@NonNull View view) {
            super(view);
            this.f51758a = (ImageView) view.findViewById(R.id.item_photo_cover_iv);
            this.f51759b = (ImageView) view.findViewById(R.id.item_photo_label_pano);
            this.f51760c = (ImageView) view.findViewById(R.id.item_photo_like_iv);
            this.f51761d = (TextView) view.findViewById(R.id.item_photo_video_length_tv);
            this.f51762e = (CheckBox) view.findViewById(R.id.item_photo_selector);
            this.f51763f = (TextView) view.findViewById(R.id.tv_memory_item_category_label);
        }
    }

    public MemoriesAdapter(Context context) {
        this.f51749g = context;
        this.f51752o = n00.a.d(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(int i11, e eVar, MemoryBean memoryBean, View view) {
        if (!this.f51750i) {
            b bVar = this.f51746d;
            if (bVar != null) {
                bVar.T1(view, i11, memoryBean);
                return;
            }
            return;
        }
        String strValueOf = String.valueOf(i11);
        boolean zContains = this.f51753p.contains(strValueOf);
        eVar.itemView.setSelected(!zContains);
        eVar.f51762e.setChecked(!zContains);
        if (zContains) {
            this.f51753p.remove(strValueOf);
        } else {
            this.f51753p.add(strValueOf);
        }
        b bVar2 = this.f51746d;
        if (bVar2 != null) {
            bVar2.Fc(i11, memoryBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean D(int i11, e eVar, MemoryBean memoryBean, View view) {
        if (this.f51746d != null && !A()) {
            G(true);
            String strValueOf = String.valueOf(i11);
            eVar.itemView.setSelected(true);
            eVar.f51762e.setChecked(true);
            this.f51753p.add(strValueOf);
            this.f51746d.v5(view, i11, memoryBean);
        }
        return true;
    }

    private void O(List<MemoryBean> list) {
        if (list == null) {
            return;
        }
        Map<String, List<MemoryBean>> mapW = w(list);
        this.f51745c.clear();
        this.f51754q.clear();
        for (Map.Entry<String, List<MemoryBean>> entry : mapW.entrySet()) {
            this.f51745c.add(new y70.b(0, entry.getKey()));
            for (MemoryBean memoryBean : entry.getValue()) {
                this.f51745c.add(new y70.b(1, memoryBean));
                this.f51754q.add(memoryBean);
            }
        }
    }

    private int P(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    private void p(View view, MemoryBean memoryBean) {
        String viewRatio = memoryBean.getViewRatio();
        int iD = (((this.f51749g.getResources().getConfiguration().orientation == 1 ? t.d(this.f51749g) : t.c(this.f51749g)) - (t.a(this.f51749g, 10.0f) * 2)) - t.a(this.f51749g, 8.0f)) / 2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!this.f51751k) {
            layoutParams.height = (iD * 9) / 16;
        } else if (TextUtils.equals(viewRatio, VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
            layoutParams.height = (iD * 3) / 4;
        } else {
            layoutParams.height = (iD * 9) / 16;
        }
    }

    private String t(int i11) {
        int i12;
        int i13 = i11 / 60;
        int i14 = i11 % 60;
        if (i13 >= 60) {
            i12 = i13 / 60;
            i13 %= 60;
        } else {
            i12 = 0;
        }
        String str = String.format(Locale.getDefault(), "%s:%s:%s", i12 < 10 ? "0".concat(String.valueOf(i12)) : String.valueOf(i12), i13 < 10 ? "0".concat(String.valueOf(i13)) : String.valueOf(i13), i14 < 10 ? "0".concat(String.valueOf(i14)) : String.valueOf(i14));
        return this.f51752o ? n00.a.b(str) : str;
    }

    private int u() {
        int i11 = 0;
        if (getItemCount() == 0) {
            return 0;
        }
        for (y70.b bVar : this.f51745c) {
            if (bVar != null && bVar.b() == 1) {
                i11++;
            }
        }
        return i11;
    }

    private Map<String, List<MemoryBean>> w(List<MemoryBean> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null && !list.isEmpty()) {
            for (MemoryBean memoryBean : list) {
                long timestamp = memoryBean.getTimestamp();
                String strI = y.i(timestamp);
                Timestamp timestamp2 = new Timestamp(timestamp);
                if (b0.e(timestamp2)) {
                    strI = this.f51749g.getString(R.string.today);
                } else if (b0.f(timestamp2)) {
                    strI = this.f51749g.getString(R.string.memories_yesterday);
                }
                if (linkedHashMap.containsKey(strI)) {
                    ((List) linkedHashMap.get(strI)).add(memoryBean);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(memoryBean);
                    linkedHashMap.put(strI, arrayList);
                }
            }
        }
        return linkedHashMap;
    }

    public boolean A() {
        return this.f51750i;
    }

    public int B() {
        return this.f51753p.size();
    }

    void E(boolean z11) {
        if (this.f51753p.size() <= 0) {
            return;
        }
        Iterator<String> it = this.f51753p.iterator();
        while (it.hasNext()) {
            int iP = P(it.next());
            if (iP < this.f51745c.size() && getItemViewType(iP) == 2) {
                MemoryBean memoryBean = (MemoryBean) this.f51745c.get(iP).a();
                memoryBean.setMark(z11);
                r.w().Q(memoryBean);
            }
        }
        notifyDataSetChanged();
    }

    public void F() {
        for (int i11 = 0; i11 < this.f51745c.size(); i11++) {
            if (getItemViewType(i11) == 2) {
                this.f51753p.add(String.valueOf(i11));
            }
        }
        notifyDataSetChanged();
    }

    public void G(boolean z11) {
        this.f51750i = z11;
        if (!z11) {
            this.f51753p.clear();
        }
        notifyDataSetChanged();
    }

    public void H(b bVar) {
        this.f51746d = bVar;
    }

    public void I(List<MemoryBean> list) {
        O(list);
        notifyDataSetChanged();
        d dVar = this.f51747e;
        if (dVar != null) {
            dVar.onDataChanged();
        }
    }

    public void J(c cVar) {
        this.f51748f = cVar;
    }

    public void K(d dVar) {
        this.f51747e = dVar;
    }

    public void L(boolean z11) {
        this.f51751k = z11;
    }

    void M() {
        if (this.f51753p.size() <= 0) {
            c cVar = this.f51748f;
            if (cVar != null) {
                cVar.r8(new ArrayList());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f51753p.iterator();
        while (it.hasNext()) {
            int iP = P(it.next());
            if (iP < this.f51745c.size() && getItemViewType(iP) == 2) {
                arrayList.add((MemoryBean) this.f51745c.get(iP).a());
            }
        }
        c cVar2 = this.f51748f;
        if (cVar2 != null) {
            cVar2.r8(arrayList);
        }
        this.f51753p.clear();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<y70.b> list = this.f51745c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f51745c.get(i11).b() == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        ((GridLayoutManager) recyclerView.getLayoutManager()).setSpanSizeLookup(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        if (viewHolder instanceof TitleViewHolder) {
            ((TitleViewHolder) viewHolder).mTitleTv.setText((String) this.f51745c.get(i11).a());
            return;
        }
        if (viewHolder instanceof e) {
            final MemoryBean memoryBean = (MemoryBean) this.f51745c.get(i11).a();
            final e eVar = (e) viewHolder;
            p(eVar.itemView, memoryBean);
            eVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.memories.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f51855a.C(i11, eVar, memoryBean, view);
                }
            });
            eVar.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.view.ipcamera.memories.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.f51859a.D(i11, eVar, memoryBean, view);
                }
            });
            boolean zContains = this.f51753p.contains(String.valueOf(i11));
            eVar.itemView.setSelected(zContains);
            eVar.f51762e.setChecked(zContains);
            eVar.f51762e.setVisibility(this.f51750i ? 0 : 8);
            com.bumptech.glide.c.u(this.f51749g).v(memoryBean.getThumbnailPath()).I0(eVar.f51758a);
            eVar.f51759b.setVisibility(8);
            if (memoryBean.getImageAngle() > 0) {
                eVar.f51759b.setVisibility(0);
            }
            if (memoryBean.getVideoPath() == null) {
                eVar.f51761d.setVisibility(8);
            } else {
                eVar.f51761d.setVisibility(0);
                eVar.f51761d.setText(t(memoryBean.getVideoLength()));
            }
            eVar.f51760c.setVisibility(org.apache.commons.lang.b.d(Boolean.valueOf(memoryBean.isMark())) ? 0 : 8);
            eVar.f51763f.setVisibility((this.f51750i || memoryBean.getFileCategory() != FileMemoryInfo.FileCategory.CATEGORY_SUMMARY_VIDEO) ? 4 : 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new TitleViewHolder(LayoutInflater.from(this.f51749g).inflate(R.layout.item_memory_title, viewGroup, false)) : new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_photo, viewGroup, false));
    }

    public void q() {
        this.f51753p.clear();
        notifyDataSetChanged();
    }

    void r() {
        if (this.f51753p.size() <= 0) {
            return;
        }
        Iterator<String> it = this.f51753p.iterator();
        while (it.hasNext()) {
            int iP = P(it.next());
            if (iP < this.f51745c.size() && getItemViewType(iP) == 2) {
                r.w().O((MemoryBean) this.f51745c.get(iP).a());
            }
        }
        this.f51753p.clear();
        notifyDataSetChanged();
    }

    void s() {
        if (this.f51753p.size() <= 0) {
            c cVar = this.f51748f;
            if (cVar != null) {
                cVar.C4(new ArrayList());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f51753p.iterator();
        while (it.hasNext()) {
            int iP = P(it.next());
            if (iP < this.f51745c.size() && getItemViewType(iP) == 2) {
                arrayList.add((MemoryBean) this.f51745c.get(iP).a());
            }
        }
        c cVar2 = this.f51748f;
        if (cVar2 != null) {
            cVar2.C4(arrayList);
        }
        this.f51753p.clear();
        notifyDataSetChanged();
    }

    public List<MemoryBean> v() {
        return this.f51754q;
    }

    boolean x() {
        return this.f51753p.size() > 0;
    }

    public boolean y() {
        int iU;
        return this.f51753p.size() > 0 && (iU = u()) > 0 && this.f51753p.size() == iU;
    }

    boolean z() {
        if (this.f51753p.size() <= 0) {
            return false;
        }
        Iterator<String> it = this.f51753p.iterator();
        while (it.hasNext()) {
            int iP = P(it.next());
            if (iP < this.f51745c.size() && getItemViewType(iP) == 2 && !((MemoryBean) this.f51745c.get(iP).a()).isMark()) {
                return false;
            }
        }
        return true;
    }
}
