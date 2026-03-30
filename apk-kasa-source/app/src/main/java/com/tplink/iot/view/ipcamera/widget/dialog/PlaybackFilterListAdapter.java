package com.tplink.iot.view.ipcamera.widget.dialog;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.ipcamera.widget.dialog.PlaybackFilterListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PlaybackFilterListAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00025\u001aB)\u0012\u0006\u0010\u001e\u001a\u00020\u0019\u0012\u0018\b\u0002\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!¢\u0006\u0004\b3\u00104J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u0018\u001a\u00020\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR2\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/tplink/iot/view/ipcamera/widget/dialog/PlaybackFilterListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/ipcamera/widget/dialog/PlaybackFilterListAdapter$MultiCheckMarkViewHolder;", "", "mDeviceIdMD5", "Lpf0/j;", "u", "pushEventName", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "n", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "holder", "position", "r", "getItemCount", "Lcom/tplink/iot/view/ipcamera/widget/dialog/PlaybackFilterListAdapter$a;", "onItemClickedListener", "v", "o", "", "q", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/PushEventItem;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "p", "()Ljava/util/ArrayList;", "setTheCameraSupportPlaybackTypes", "(Ljava/util/ArrayList;)V", "theCameraSupportPlaybackTypes", "", "c", "Ljava/util/List;", "theAppSupportPlaybackTypes", "d", "Lcom/tplink/iot/view/ipcamera/widget/dialog/PlaybackFilterListAdapter$a;", "mOnItemClickedListener", "e", "Ljava/lang/String;", "deviceIdMD5", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;)V", "MultiCheckMarkViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PlaybackFilterListAdapter extends RecyclerView.Adapter<MultiCheckMarkViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ArrayList<PushEventItem> theCameraSupportPlaybackTypes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> theAppSupportPlaybackTypes;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a mOnItemClickedListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: compiled from: PlaybackFilterListAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/view/ipcamera/widget/dialog/PlaybackFilterListAdapter$MultiCheckMarkViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "titleView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "checkIcon", "Landroid/util/SparseArray;", "Landroid/view/View;", "c", "Landroid/util/SparseArray;", "views", "view", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class MultiCheckMarkViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TextView titleView;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ImageView checkIcon;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final SparseArray<View> views;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultiCheckMarkViewHolder(View view) {
            super(view);
            j.h(view, "view");
            View viewFindViewById = this.itemView.findViewById(R.id.tv_title);
            j.g(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
            this.titleView = (TextView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.iv_check);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.iv_check)");
            this.checkIcon = (ImageView) viewFindViewById2;
            this.views = new SparseArray<>();
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ImageView getCheckIcon() {
            return this.checkIcon;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final TextView getTitleView() {
            return this.titleView;
        }
    }

    /* JADX INFO: compiled from: PlaybackFilterListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/ipcamera/widget/dialog/PlaybackFilterListAdapter$a;", "", "", "checked", "", "pushType", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(boolean z11, String str);
    }

    public PlaybackFilterListAdapter(Context mContext, ArrayList<PushEventItem> theCameraSupportPlaybackTypes) {
        j.h(mContext, "mContext");
        j.h(theCameraSupportPlaybackTypes, "theCameraSupportPlaybackTypes");
        this.mContext = mContext;
        this.theCameraSupportPlaybackTypes = theCameraSupportPlaybackTypes;
        this.theAppSupportPlaybackTypes = r.l(2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 18, 17, 15, 16, 19);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(PlaybackFilterListAdapter this$0, MultiCheckMarkViewHolder holder, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(holder, "$holder");
        a aVar = this$0.mOnItemClickedListener;
        if (aVar != null) {
            aVar.a(holder.getCheckIcon().getVisibility() != 0, this$0.theCameraSupportPlaybackTypes.get(i11).getName());
        }
        holder.getCheckIcon().setVisibility(holder.getCheckIcon().getVisibility() == 0 ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.theCameraSupportPlaybackTypes.size();
    }

    public final void n(String pushEventName, String enabled) {
        Object next;
        j.h(pushEventName, "pushEventName");
        j.h(enabled, "enabled");
        Iterator<T> it = this.theCameraSupportPlaybackTypes.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (j.c(((PushEventItem) next).getName(), pushEventName)) {
                    break;
                }
            }
        }
        PushEventItem pushEventItem = (PushEventItem) next;
        if (pushEventItem == null) {
            return;
        }
        pushEventItem.setEnabled(enabled);
    }

    public final void o() {
        Iterator<PushEventItem> it = this.theCameraSupportPlaybackTypes.iterator();
        while (it.hasNext()) {
            it.next().setEnabled(Switch.OFF.getValue());
        }
        notifyDataSetChanged();
    }

    public final ArrayList<PushEventItem> p() {
        return this.theCameraSupportPlaybackTypes;
    }

    public final boolean q() {
        Iterator<PushEventItem> it = this.theCameraSupportPlaybackTypes.iterator();
        while (it.hasNext()) {
            if (j.c(Switch.ON.getValue(), it.next().getEnabled())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final MultiCheckMarkViewHolder holder, final int i11) {
        j.h(holder, "holder");
        holder.getCheckIcon().setVisibility(j.c(this.theCameraSupportPlaybackTypes.get(i11).getEnabled(), Switch.ON.getValue()) ? 0 : 4);
        holder.getTitleView().setText(this.mContext.getString(qo.a.c(Integer.parseInt(this.theCameraSupportPlaybackTypes.get(i11).getName()), this.deviceIdMD5)));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: pw.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlaybackFilterListAdapter.s(this.f86787a, holder, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MultiCheckMarkViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_multi_check_mark, parent, false);
        j.g(viewInflate, "from(mContext).inflate(R…heck_mark, parent, false)");
        return new MultiCheckMarkViewHolder(viewInflate);
    }

    public final void u(String mDeviceIdMD5) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        this.deviceIdMD5 = mDeviceIdMD5;
    }

    public final void v(a onItemClickedListener) {
        j.h(onItemClickedListener, "onItemClickedListener");
        this.mOnItemClickedListener = onItemClickedListener;
    }
}
