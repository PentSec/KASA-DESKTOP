package com.tplink.iot.adapter.camera;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.adapter.camera.FrameRateAdapter;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: FrameRateAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0015\u001eB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\b\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/adapter/camera/FrameRateAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/camera/FrameRateAdapter$ViewHolder;", "Ljava/util/ArrayList;", "", "dataList", "selectIndex", "Lpf0/j;", "q", "s", "Lcom/tplink/iot/adapter/camera/FrameRateAdapter$a;", "lister", "r", "Landroid/view/ViewGroup;", "parent", "viewType", "p", "holder", "position", "n", "getItemCount", "a", "Ljava/util/ArrayList;", "b", "I", "c", "Lcom/tplink/iot/adapter/camera/FrameRateAdapter$a;", "itemClickLister", "<init>", "()V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FrameRateAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Integer> dataList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int selectIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a itemClickLister;

    /* JADX INFO: compiled from: FrameRateAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/adapter/camera/FrameRateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "setTvContext", "(Landroid/widget/TextView;)V", "tvContext", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "setIvImageCheck", "(Landroid/widget/ImageView;)V", "ivImageCheck", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private TextView tvContext;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private ImageView ivImageCheck;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            j.h(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.tv_content);
            j.g(viewFindViewById, "itemView.findViewById(R.id.tv_content)");
            this.tvContext = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.iv_checked);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.iv_checked)");
            this.ivImageCheck = (ImageView) viewFindViewById2;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ImageView getIvImageCheck() {
            return this.ivImageCheck;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final TextView getTvContext() {
            return this.tvContext;
        }
    }

    /* JADX INFO: compiled from: FrameRateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/adapter/camera/FrameRateAdapter$a;", "", "", "position", "frameRate", "oldSelectPosition", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11, int i12, int i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(FrameRateAdapter this$0, ViewHolder holder, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(holder, "$holder");
        a aVar = this$0.itemClickLister;
        if (aVar != null) {
            aVar.a(holder.getLayoutPosition(), i11, this$0.selectIndex);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<Integer> arrayList = this.dataList;
        if (arrayList == null) {
            j.y("dataList");
            arrayList = null;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final ViewHolder holder, int i11) {
        j.h(holder, "holder");
        ArrayList<Integer> arrayList = this.dataList;
        if (arrayList == null) {
            j.y("dataList");
            arrayList = null;
        }
        Integer num = arrayList.get(i11);
        j.g(num, "dataList[position]");
        final int iIntValue = num.intValue();
        TextView tvContext = holder.getTvContext();
        StringBuilder sb2 = new StringBuilder();
        p pVar = p.f81172a;
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue - 65536)}, 1));
        j.g(str, "format(format, *args)");
        sb2.append(str);
        sb2.append(holder.getTvContext().getContext().getString(R.string.unit_fps));
        tvContext.setText(sb2.toString());
        holder.getIvImageCheck().setVisibility(this.selectIndex != i11 ? 8 : 0);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FrameRateAdapter.o(this.f75303a, holder, iIntValue, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_frame_rate, parent, false);
        j.g(viewInflate, "from(parent.context).inf…rame_rate, parent, false)");
        return new ViewHolder(viewInflate);
    }

    public final void q(ArrayList<Integer> dataList, int i11) {
        j.h(dataList, "dataList");
        this.dataList = dataList;
        this.selectIndex = i11;
    }

    public final void r(a lister) {
        j.h(lister, "lister");
        this.itemClickLister = lister;
    }

    public final void s(int i11) {
        this.selectIndex = i11;
        notifyDataSetChanged();
    }
}
