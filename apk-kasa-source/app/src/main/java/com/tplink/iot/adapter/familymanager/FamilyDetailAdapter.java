package com.tplink.iot.adapter.familymanager;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.iot.Utils.c1;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FamilyDetailAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23953a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23954b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23955c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23956d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23957e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f23958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<RoomBean> f23959g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FamilyBean f23960i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f23961k;

    class CommonViewHolder extends RecyclerView.ViewHolder {

        @BindView
        ImageView mDetailArrowIv;

        @BindView
        View mDivider;

        @BindView
        TextView mNameTv;

        @BindView
        TextView mTitleTv;

        public CommonViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class CommonViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CommonViewHolder f23963b;

        @UiThread
        public CommonViewHolder_ViewBinding(CommonViewHolder commonViewHolder, View view) {
            this.f23963b = commonViewHolder;
            commonViewHolder.mTitleTv = (TextView) b.c.d(view, R.id.tv_home_detail_title, "field 'mTitleTv'", TextView.class);
            commonViewHolder.mNameTv = (TextView) b.c.d(view, R.id.tv_home_detail_name, "field 'mNameTv'", TextView.class);
            commonViewHolder.mDetailArrowIv = (ImageView) b.c.d(view, R.id.iv_home_detail_arrow, "field 'mDetailArrowIv'", ImageView.class);
            commonViewHolder.mDivider = b.c.c(view, R.id.divider, "field 'mDivider'");
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            CommonViewHolder commonViewHolder = this.f23963b;
            if (commonViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23963b = null;
            commonViewHolder.mTitleTv = null;
            commonViewHolder.mNameTv = null;
            commonViewHolder.mDetailArrowIv = null;
            commonViewHolder.mDivider = null;
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FamilyDetailAdapter.this.f23961k != null) {
                FamilyDetailAdapter.this.f23961k.m9(FamilyDetailAdapter.this.f23960i);
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23965a;

        b(int i11) {
            this.f23965a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FamilyDetailAdapter.this.f23961k != null) {
                FamilyDetailAdapter.this.f23961k.k8((RoomBean) FamilyDetailAdapter.this.f23959g.get(this.f23965a));
            }
        }
    }

    class c implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23968b;

        c(int i11, int i12) {
            this.f23967a = i11;
            this.f23968b = i12;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            FamilyDetailAdapter familyDetailAdapter = FamilyDetailAdapter.this;
            familyDetailAdapter.w(view, (RoomBean) familyDetailAdapter.f23959g.get(this.f23967a), this.f23968b);
            return true;
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FamilyDetailAdapter.this.f23961k.mc();
        }
    }

    class e implements c1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23971a;

        class a implements TPMaterialDialogV2.d {
            a() {
            }

            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public void onClick(View view) {
                RoomBean roomBean = (RoomBean) FamilyDetailAdapter.this.f23959g.get(e.this.f23971a - 3);
                if (FamilyDetailAdapter.this.f23961k != null) {
                    FamilyDetailAdapter.this.f23961k.E5(roomBean);
                }
            }
        }

        e(int i11) {
            this.f23971a = i11;
        }

        @Override // com.tplink.iot.Utils.c1.d
        public void a(View view, int i11) {
            if (((RoomBean) FamilyDetailAdapter.this.f23959g.get(this.f23971a - 3)).getDeviceCount() > 0) {
                new TPMaterialDialogV2.Builder(FamilyDetailAdapter.this.f23958f).j(FamilyDetailAdapter.this.f23958f.getResources().getString(R.string.confirm_delete_room)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new a()).g(8, 8).setCancelable(false).c(false).create().show();
                return;
            }
            RoomBean roomBean = (RoomBean) FamilyDetailAdapter.this.f23959g.get(this.f23971a - 3);
            if (FamilyDetailAdapter.this.f23961k != null) {
                FamilyDetailAdapter.this.f23961k.E5(roomBean);
            }
        }
    }

    class f extends RecyclerView.ViewHolder {
        public f(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public interface g {
        void E5(RoomBean roomBean);

        void k8(RoomBean roomBean);

        void m9(FamilyBean familyBean);

        void mc();
    }

    class h extends RecyclerView.ViewHolder {
        public h(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public FamilyDetailAdapter(Context context) {
        this.f23958f = context;
    }

    private void s(CommonViewHolder commonViewHolder) {
        View view;
        if (commonViewHolder == null || (view = commonViewHolder.mDivider) == null) {
            return;
        }
        view.setVisibility(8);
    }

    private boolean t() {
        return m.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(View view, RoomBean roomBean, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f23958f.getString(R.string.common_delete).toUpperCase());
        c1 c1Var = new c1((Activity) this.f23958f, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f23958f.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new e(i11));
        c1Var.j(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RoomBean> list = this.f23959g;
        if (list == null) {
            return 4;
        }
        return 4 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 1;
        }
        if (i11 == 2) {
            return 2;
        }
        return i11 == getItemCount() - 1 ? 4 : 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        if (this.f23960i == null) {
            return;
        }
        int i12 = i11 - 3;
        if (!(viewHolder instanceof CommonViewHolder)) {
            if (viewHolder instanceof h) {
                return;
            } else {
                if (viewHolder instanceof f) {
                    f fVar = (f) viewHolder;
                    fVar.itemView.setOnClickListener(new d());
                    com.tplink.libbaseui.base.utils.d.g(fVar.itemView);
                    return;
                }
                return;
            }
        }
        int itemViewType = getItemViewType(i11);
        CommonViewHolder commonViewHolder = (CommonViewHolder) viewHolder;
        if (itemViewType == 0) {
            if (this.f23960i.getDefault() && this.f23960i.getFamilyName() != null && this.f23960i.getFamilyName().isEmpty()) {
                commonViewHolder.mNameTv.setText(this.f23958f.getResources().getString(R.string.home_default_family));
            } else {
                commonViewHolder.mNameTv.setText(this.f23960i.getFamilyName());
            }
            commonViewHolder.itemView.setOnClickListener(new a());
            com.tplink.libbaseui.base.utils.d.i(commonViewHolder.itemView);
            return;
        }
        if (itemViewType == 1) {
            s(commonViewHolder);
            commonViewHolder.mTitleTv.setText(R.string.total_devices);
            int deviceCount = this.f23960i.getDeviceCount();
            if (deviceCount == 0) {
                commonViewHolder.mNameTv.setText(this.f23958f.getResources().getString(R.string.no_devices));
            } else {
                commonViewHolder.mNameTv.setText(this.f23958f.getResources().getQuantityString(R.plurals.devices_num, deviceCount, Integer.valueOf(deviceCount)));
            }
            commonViewHolder.mDetailArrowIv.setVisibility(8);
            com.tplink.libbaseui.base.utils.d.b(commonViewHolder.itemView);
            return;
        }
        if (itemViewType == 3) {
            int deviceCount2 = this.f23959g.get(i12).getDeviceCount();
            commonViewHolder.mTitleTv.setText(this.f23959g.get(i12).getRoomName());
            if (deviceCount2 == 0) {
                commonViewHolder.mNameTv.setText(this.f23958f.getResources().getString(R.string.no_devices));
            } else {
                commonViewHolder.mNameTv.setText(this.f23958f.getResources().getQuantityString(R.plurals.devices_num, deviceCount2, Integer.valueOf(deviceCount2)));
            }
            commonViewHolder.itemView.setOnClickListener(new b(i12));
            commonViewHolder.itemView.setOnLongClickListener(new c(i12, i11));
            if (this.f23959g.size() == 1) {
                com.tplink.libbaseui.base.utils.d.g(commonViewHolder.itemView);
                s(commonViewHolder);
            } else if (i12 == 0) {
                com.tplink.libbaseui.base.utils.d.i(commonViewHolder.itemView);
            } else if (i12 != this.f23959g.size() - 1) {
                com.tplink.libbaseui.base.utils.d.e(commonViewHolder.itemView);
            } else {
                com.tplink.libbaseui.base.utils.d.b(commonViewHolder.itemView);
                s(commonViewHolder);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(@androidx.annotation.NonNull android.view.ViewGroup r6, int r7) {
        /*
            r5 = this;
            r0 = 2131560271(0x7f0d074f, float:1.874591E38)
            r1 = 2131560270(0x7f0d074e, float:1.8745908E38)
            r2 = 0
            if (r7 == 0) goto L67
            r3 = 1
            if (r7 == r3) goto L67
            r3 = 2
            if (r7 == r3) goto L4a
            r3 = 3
            if (r7 == r3) goto L67
            r3 = 4
            if (r7 == r3) goto L2d
            com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$CommonViewHolder r7 = new com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$CommonViewHolder
            android.content.Context r3 = r5.f23958f
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            boolean r4 = r5.t()
            if (r4 == 0) goto L24
            goto L25
        L24:
            r0 = r1
        L25:
            android.view.View r6 = r3.inflate(r0, r6, r2)
            r7.<init>(r6)
            goto L7e
        L2d:
            com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$f r7 = new com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$f
            android.content.Context r0 = r5.f23958f
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            boolean r1 = r5.t()
            if (r1 == 0) goto L3f
            r1 = 2131560177(0x7f0d06f1, float:1.8745719E38)
            goto L42
        L3f:
            r1 = 2131560176(0x7f0d06f0, float:1.8745717E38)
        L42:
            android.view.View r6 = r0.inflate(r1, r6, r2)
            r7.<init>(r6)
            goto L7e
        L4a:
            com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$h r7 = new com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$h
            android.content.Context r0 = r5.f23958f
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            boolean r1 = r5.t()
            if (r1 == 0) goto L5c
            r1 = 2131560294(0x7f0d0766, float:1.8745956E38)
            goto L5f
        L5c:
            r1 = 2131560293(0x7f0d0765, float:1.8745954E38)
        L5f:
            android.view.View r6 = r0.inflate(r1, r6, r2)
            r7.<init>(r6)
            goto L7e
        L67:
            com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$CommonViewHolder r7 = new com.tplink.iot.adapter.familymanager.FamilyDetailAdapter$CommonViewHolder
            android.content.Context r3 = r5.f23958f
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            boolean r4 = r5.t()
            if (r4 == 0) goto L76
            goto L77
        L76:
            r0 = r1
        L77:
            android.view.View r6 = r3.inflate(r0, r6, r2)
            r7.<init>(r6)
        L7e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.adapter.familymanager.FamilyDetailAdapter.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public int r() {
        List<RoomBean> list = this.f23959g;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void u(FamilyBean familyBean) {
        if (familyBean != null) {
            this.f23960i = familyBean;
            if (this.f23959g == null) {
                this.f23959g = new ArrayList();
            }
            this.f23959g.clear();
            if (this.f23960i.getRoomList() != null) {
                this.f23959g.addAll(this.f23960i.getRoomList());
            }
        }
        notifyDataSetChanged();
    }

    public void v(g gVar) {
        this.f23961k = gVar;
    }
}
