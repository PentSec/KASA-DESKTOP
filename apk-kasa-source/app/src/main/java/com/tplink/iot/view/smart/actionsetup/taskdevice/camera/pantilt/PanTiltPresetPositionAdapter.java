package com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;

/* JADX INFO: compiled from: PanTiltPresetPositionAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001CB\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\bA\u0010BJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0007J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0016\u001a\u00020\u0003J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0018\u0010\u001a\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018H\u0007R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R*\u00104\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R0\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R0\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0005\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;¨\u0006D"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/PanTiltPresetPositionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/PanTiltPresetPositionAdapter$ViewHolder;", "", "posId", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "s", "p", "Landroid/view/ViewGroup;", "parent", "viewType", "x", "holder", "position", "t", "", "editMode", "D", "getItemCount", "Lcom/tplink/libtapocameranetwork/model/MarkedPositionInfo;", "r", "q", "z", "", "markedPositionList", "y", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerracePresetViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerracePresetViewModel;", "mPresetVM", "", "c", "Ljava/util/List;", "markedPositionInfos", "d", "I", "mSelectedInfoId", "e", "Z", "mInEditMode", "Lrp/a;", "f", "Lrp/a;", "getOnItemClickListener", "()Lrp/a;", "setOnItemClickListener", "(Lrp/a;)V", "onItemClickListener", "Lkotlin/Function1;", "g", "Lyf0/l;", "getOnSelectedStatusChanged", "()Lyf0/l;", "C", "(Lyf0/l;)V", "onSelectedStatusChanged", "i", "getOnDeleteMarkedPositionInfo", "B", "onDeleteMarkedPositionInfo", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerracePresetViewModel;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PanTiltPresetPositionAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CloudTerracePresetViewModel mPresetVM;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<MarkedPositionInfo> markedPositionInfos;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mSelectedInfoId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mInEditMode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private rp.a<MarkedPositionInfo> onItemClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private yf0.l<? super Boolean, pf0.j> onSelectedStatusChanged;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private yf0.l<? super MarkedPositionInfo, pf0.j> onDeleteMarkedPositionInfo;

    /* JADX INFO: compiled from: PanTiltPresetPositionAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/PanTiltPresetPositionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "l", "()Landroid/widget/ImageView;", "ivMarkPosition", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "n", "()Landroid/widget/TextView;", "tvMarkPosition", "Landroid/view/View;", "c", "Landroid/view/View;", "m", "()Landroid/view/View;", "selectedBgView", "d", "k", "ivDelete", "itemView", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ImageView ivMarkPosition;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final TextView tvMarkPosition;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final View selectedBgView;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final View ivDelete;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            kotlin.jvm.internal.j.h(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.iv_mark_position);
            kotlin.jvm.internal.j.g(viewFindViewById, "itemView.findViewById(R.id.iv_mark_position)");
            this.ivMarkPosition = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.tv_mark_position);
            kotlin.jvm.internal.j.g(viewFindViewById2, "itemView.findViewById(R.id.tv_mark_position)");
            this.tvMarkPosition = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.bg_selected);
            kotlin.jvm.internal.j.g(viewFindViewById3, "itemView.findViewById(R.id.bg_selected)");
            this.selectedBgView = viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.iv_delete);
            kotlin.jvm.internal.j.g(viewFindViewById4, "itemView.findViewById(R.id.iv_delete)");
            this.ivDelete = viewFindViewById4;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final View getIvDelete() {
            return this.ivDelete;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final ImageView getIvMarkPosition() {
            return this.ivMarkPosition;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final View getSelectedBgView() {
            return this.selectedBgView;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final TextView getTvMarkPosition() {
            return this.tvMarkPosition;
        }
    }

    public PanTiltPresetPositionAdapter(Context mContext, CloudTerracePresetViewModel mPresetVM) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        kotlin.jvm.internal.j.h(mPresetVM, "mPresetVM");
        this.mContext = mContext;
        this.mPresetVM = mPresetVM;
        this.markedPositionInfos = new ArrayList();
        this.mSelectedInfoId = -1;
    }

    private final void A(int i11) {
        Iterator<MarkedPositionInfo> it = this.markedPositionInfos.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            } else {
                if (it.next().getId() == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        Iterator<MarkedPositionInfo> it2 = this.markedPositionInfos.iterator();
        int i13 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i13 = -1;
                break;
            } else {
                if (it2.next().getId() == this.mSelectedInfoId) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.mSelectedInfoId = i11;
        if (i12 != -1) {
            notifyItemChanged(i12);
        }
        if (i13 != -1) {
            notifyItemChanged(i13);
        }
    }

    private final void p() {
        if (r() == null) {
            this.mSelectedInfoId = -1;
        }
    }

    private final void s() {
        yf0.l<? super Boolean, pf0.j> lVar = this.onSelectedStatusChanged;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(r() != null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(PanTiltPresetPositionAdapter this$0, MarkedPositionInfo markedPositionInfo, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(markedPositionInfo, "$markedPositionInfo");
        this$0.mPresetVM.u0(markedPositionInfo.getId());
        this$0.A(markedPositionInfo.getId());
        this$0.s();
        rp.a<MarkedPositionInfo> aVar = this$0.onItemClickListener;
        if (aVar != null) {
            aVar.T4(markedPositionInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(PanTiltPresetPositionAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.D(!this$0.mInEditMode);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(PanTiltPresetPositionAdapter this$0, MarkedPositionInfo markedPositionInfo, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(markedPositionInfo, "$markedPositionInfo");
        yf0.l<? super MarkedPositionInfo, pf0.j> lVar = this$0.onDeleteMarkedPositionInfo;
        if (lVar != null) {
            lVar.invoke(markedPositionInfo);
        }
    }

    public final void B(yf0.l<? super MarkedPositionInfo, pf0.j> lVar) {
        this.onDeleteMarkedPositionInfo = lVar;
    }

    public final void C(yf0.l<? super Boolean, pf0.j> lVar) {
        this.onSelectedStatusChanged = lVar;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void D(boolean z11) {
        if (this.mInEditMode == z11) {
            return;
        }
        this.mInEditMode = z11;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.markedPositionInfos.size();
    }

    public final int q() {
        Iterator<MarkedPositionInfo> it = this.markedPositionInfos.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getId() == this.mSelectedInfoId) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public final MarkedPositionInfo r() {
        Object next;
        Iterator<T> it = this.markedPositionInfos.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MarkedPositionInfo) next).getId() == this.mSelectedInfoId) {
                break;
            }
        }
        return (MarkedPositionInfo) next;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        final MarkedPositionInfo markedPositionInfo = this.markedPositionInfos.get(i11);
        Object fileOrBitmap = markedPositionInfo.getFileOrBitmap();
        kotlin.jvm.internal.j.f(fileOrBitmap, "null cannot be cast to non-null type java.io.File");
        File file = (File) fileOrBitmap;
        if (file.exists()) {
            com.bumptech.glide.c.u(this.mContext).s(file).b0().I0(holder.getIvMarkPosition());
        } else {
            com.bumptech.glide.c.u(this.mContext).t(Integer.valueOf(R.drawable.bg_empty_large)).b0().I0(holder.getIvMarkPosition());
        }
        holder.getTvMarkPosition().setText(markedPositionInfo.getName());
        holder.getSelectedBgView().setVisibility(markedPositionInfo.getId() == this.mSelectedInfoId ? 0 : 8);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PanTiltPresetPositionAdapter.u(this.f57523a, markedPositionInfo, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.m
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return PanTiltPresetPositionAdapter.v(this.f57525a, view);
            }
        });
        View ivDelete = holder.getIvDelete();
        ivDelete.setVisibility(this.mInEditMode ? 0 : 8);
        ivDelete.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PanTiltPresetPositionAdapter.w(this.f57526a, markedPositionInfo, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pan_tilt_preset_position, parent, false);
        kotlin.jvm.internal.j.g(view, "view");
        return new ViewHolder(view);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void y(List<MarkedPositionInfo> list) {
        this.markedPositionInfos.clear();
        List<MarkedPositionInfo> list2 = this.markedPositionInfos;
        if (list == null) {
            list = r.i();
        }
        list2.addAll(list);
        notifyDataSetChanged();
        p();
        s();
    }

    public final void z(int i11) {
        A(i11);
        s();
    }
}
