package com.tplink.iot.dailysummary.view.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.model.SummaryClipItem;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClipVideo;
import com.tplink.iot.dailysummary.network.bean.common.SummaryImage;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.view.SummaryClipListActivity;
import com.tplink.iot.dailysummary.view.viewhodlder.SummaryClipTitleViewHolder;
import com.tplink.iot.dailysummary.view.viewhodlder.SummaryClipVideoViewHolder;
import com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel;
import com.tplink.iot.databinding.ItemSummaryClipTitleBinding;
import com.tplink.iot.databinding.ItemSummaryClipVideoBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: SummaryClipAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010*\u001a\u00020\u0019\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010+\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0006\u0010\u0016\u001a\u00020\u0003J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0007R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR&\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006/"}, d2 = {"Lcom/tplink/iot/dailysummary/view/adapter/SummaryClipAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "newIndex", "Lpf0/j;", "o", "", "eventLocalTime", "q", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "position", "getItemViewType", "getItemCount", "holder", "onBindViewHolder", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "r", "initUuid", "p", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel;", "b", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel;", "mViewModel", "Ljava/util/ArrayList;", "Lcom/tplink/iot/dailysummary/model/SummaryClipItem;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mSummaryClipAdapterList", "d", "I", "mCurrentChoosedIndex", "context", "viewModel", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel;)V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryClipAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SummaryClipListViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ArrayList<SummaryClipItem> mSummaryClipAdapterList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mCurrentChoosedIndex;

    public SummaryClipAdapter(Context context, String initUuid, SummaryClipListViewModel viewModel) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(initUuid, "initUuid");
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        this.mContext = context;
        this.mViewModel = viewModel;
        this.mCurrentChoosedIndex = -1;
        p(initUuid);
    }

    private final void o(int i11) {
        int i12 = this.mCurrentChoosedIndex;
        if (i11 == i12) {
            return;
        }
        ArrayList<SummaryClipItem> arrayList = null;
        if (i12 >= 0) {
            ArrayList<SummaryClipItem> arrayList2 = this.mSummaryClipAdapterList;
            if (arrayList2 == null) {
                kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
                arrayList2 = null;
            }
            arrayList2.get(this.mCurrentChoosedIndex).setChoosed(false);
            notifyItemChanged(this.mCurrentChoosedIndex);
        }
        this.mCurrentChoosedIndex = i11;
        ArrayList<SummaryClipItem> arrayList3 = this.mSummaryClipAdapterList;
        if (arrayList3 == null) {
            kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
        } else {
            arrayList = arrayList3;
        }
        SummaryClipItem summaryClipItem = arrayList.get(i11);
        kotlin.jvm.internal.j.g(summaryClipItem, "mSummaryClipAdapterList[newIndex]");
        SummaryClipItem summaryClipItem2 = summaryClipItem;
        summaryClipItem2.setChoosed(true);
        notifyItemChanged(i11);
        SummaryClipVideo video = summaryClipItem2.getVideo();
        if (video != null && !TextUtils.isEmpty(video.getUri()) && !TextUtils.isEmpty(video.getM3u8())) {
            Context context = this.mContext;
            kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type com.tplink.iot.dailysummary.view.SummaryClipListActivity");
            ((SummaryClipListActivity) context).qi(video);
        }
        this.mViewModel.s0(summaryClipItem2.getUuid());
    }

    private final int q(String eventLocalTime) {
        String[] strArr = (String[]) StringsKt__StringsKt.m0(eventLocalTime, new String[]{SSLClient.WHITE_SPACE}, false, 0, 6, null).toArray(new String[0]);
        if (strArr.length != 2) {
            return -1;
        }
        String[] strArr2 = (String[]) StringsKt__StringsKt.m0(strArr[1], new String[]{SSLClient.COLON}, false, 0, 6, null).toArray(new String[0]);
        if (strArr2.length == 3) {
            return Integer.parseInt(strArr2[0]);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(SummaryClipAdapter this$0, SummaryClipVideoViewHolder this_apply, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this$0.o(this_apply.getBindingAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<SummaryClipItem> arrayList = this.mSummaryClipAdapterList;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
            arrayList = null;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ArrayList<SummaryClipItem> arrayList = this.mSummaryClipAdapterList;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
            arrayList = null;
        }
        return arrayList.get(position).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.j.h(recyclerView, "recyclerView");
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        if (gridLayoutManager == null) {
            return;
        }
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.tplink.iot.dailysummary.view.adapter.SummaryClipAdapter.onAttachedToRecyclerView.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                ArrayList arrayList = SummaryClipAdapter.this.mSummaryClipAdapterList;
                if (arrayList == null) {
                    kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
                    arrayList = null;
                }
                return ((SummaryClipItem) arrayList.get(position)).getType() == 2 ? 1 : 2;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        ArrayList<SummaryClipItem> arrayList = this.mSummaryClipAdapterList;
        ArrayList<SummaryClipItem> arrayList2 = null;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
            arrayList = null;
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (holder instanceof SummaryClipTitleViewHolder) {
            SummaryClipTitleViewHolder summaryClipTitleViewHolder = (SummaryClipTitleViewHolder) holder;
            ArrayList<SummaryClipItem> arrayList3 = this.mSummaryClipAdapterList;
            if (arrayList3 == null) {
                kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
            } else {
                arrayList2 = arrayList3;
            }
            summaryClipTitleViewHolder.k(arrayList2.get(i11).getDisplayHour());
            return;
        }
        SummaryClipVideoViewHolder summaryClipVideoViewHolder = (SummaryClipVideoViewHolder) holder;
        ArrayList<SummaryClipItem> arrayList4 = this.mSummaryClipAdapterList;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
        } else {
            arrayList2 = arrayList4;
        }
        SummaryClipItem summaryClipItem = arrayList2.get(i11);
        kotlin.jvm.internal.j.g(summaryClipItem, "mSummaryClipAdapterList[position]");
        summaryClipVideoViewHolder.k(summaryClipItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        if (viewType == 1) {
            ItemSummaryClipTitleBinding binding = (ItemSummaryClipTitleBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_summary_clip_title, parent, false);
            kotlin.jvm.internal.j.g(binding, "binding");
            return new SummaryClipTitleViewHolder(binding);
        }
        ItemSummaryClipVideoBinding binding2 = (ItemSummaryClipVideoBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_summary_clip_video, parent, false);
        kotlin.jvm.internal.j.g(binding2, "binding");
        final SummaryClipVideoViewHolder summaryClipVideoViewHolder = new SummaryClipVideoViewHolder(binding2);
        summaryClipVideoViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryClipAdapter.s(this.f25063a, summaryClipVideoViewHolder, view);
            }
        });
        return summaryClipVideoViewHolder;
    }

    public final void p(String initUuid) {
        SummaryClipVideo summaryClipVideo;
        SummaryImage summaryImage;
        kotlin.jvm.internal.j.h(initUuid, "initUuid");
        this.mSummaryClipAdapterList = new ArrayList<>();
        List<SummaryClip> listD = SummaryManager.f24937a.d();
        if (listD != null) {
            int i11 = -1;
            for (SummaryClip summaryClip : listD) {
                List<SummaryClipVideo> video = summaryClip.getVideo();
                ArrayList<SummaryClipItem> arrayList = null;
                if (video != null) {
                    kotlin.jvm.internal.j.g(video, "video");
                    summaryClipVideo = (SummaryClipVideo) CollectionsKt___CollectionsKt.N(video);
                } else {
                    summaryClipVideo = null;
                }
                List<SummaryImage> image = summaryClip.getImage();
                if (image != null) {
                    kotlin.jvm.internal.j.g(image, "image");
                    summaryImage = (SummaryImage) CollectionsKt___CollectionsKt.N(image);
                } else {
                    summaryImage = null;
                }
                String eventLocalTime = summaryClip.getEventLocalTime();
                if ((summaryClipVideo != null && summaryImage != null && eventLocalTime != null ? summaryClip : null) != null) {
                    kotlin.jvm.internal.j.e(eventLocalTime);
                    int iQ = q(eventLocalTime);
                    if (i11 != iQ) {
                        ArrayList<SummaryClipItem> arrayList2 = this.mSummaryClipAdapterList;
                        if (arrayList2 == null) {
                            kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
                            arrayList2 = null;
                        }
                        String strB = a0.b(iQ);
                        kotlin.jvm.internal.j.g(strB, "generateDisplayHour(hour)");
                        arrayList2.add(new SummaryClipItem(null, null, 0L, null, null, false, 1, strB, 63, null));
                        i11 = iQ;
                    }
                    String uuid = summaryClip.getUuid();
                    kotlin.jvm.internal.j.g(uuid, "clip.uuid");
                    Long splitPoint = summaryClip.getSplitPoint();
                    kotlin.jvm.internal.j.g(splitPoint, "clip.splitPoint");
                    SummaryClipItem summaryClipItem = new SummaryClipItem(uuid, eventLocalTime, splitPoint.longValue(), summaryClipVideo, summaryImage, false, 0, null, BR.visible, null);
                    ArrayList<SummaryClipItem> arrayList3 = this.mSummaryClipAdapterList;
                    if (arrayList3 == null) {
                        kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
                        arrayList3 = null;
                    }
                    arrayList3.add(summaryClipItem);
                    if (initUuid.equals(summaryClip.getUuid())) {
                        ArrayList<SummaryClipItem> arrayList4 = this.mSummaryClipAdapterList;
                        if (arrayList4 == null) {
                            kotlin.jvm.internal.j.y("mSummaryClipAdapterList");
                        } else {
                            arrayList = arrayList4;
                        }
                        int iIndexOf = arrayList.indexOf(summaryClipItem);
                        this.mCurrentChoosedIndex = -1;
                        o(iIndexOf);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getMCurrentChoosedIndex() {
        return this.mCurrentChoosedIndex;
    }
}
