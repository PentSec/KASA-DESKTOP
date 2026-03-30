package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import com.tplinkra.db.android.model.Location;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CVREventListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0018\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "Lpf0/j;", "m", "", "list", "submitList", "Ljava/util/TimeZone;", Location.TIMEZONE, "o", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;", "a", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;", "imageDownloadDelegate", "", "b", "Ljava/util/List;", "viewModels", "c", "Ljava/util/TimeZone;", "<init>", "(Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVREventListAdapter extends ListAdapter<CVREventItemViewModel, CVREventViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h imageDownloadDelegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<CVREventItemViewModel> viewModels;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TimeZone timezone;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CVREventListAdapter(h imageDownloadDelegate) {
        super(new CVREventDiffItemCallback());
        j.h(imageDownloadDelegate, "imageDownloadDelegate");
        this.imageDownloadDelegate = imageDownloadDelegate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CVREventViewHolder holder, int i11) {
        j.h(holder, "holder");
        try {
            List<CVREventItemViewModel> list = this.viewModels;
            CVREventItemViewModel cVREventItemViewModel = list != null ? list.get(i11) : null;
            if (cVREventItemViewModel != null) {
                holder.p(this.imageDownloadDelegate);
                holder.k(cVREventItemViewModel, this.timezone);
            }
        } catch (IndexOutOfBoundsException e11) {
            qb0.a.f("CVREventListAdapter", e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public CVREventViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.cvr_event_item_view, parent, false);
        j.g(itemView, "itemView");
        return new CVREventViewHolder(itemView);
    }

    public final void o(TimeZone timeZone) {
        this.timezone = timeZone;
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(List<CVREventItemViewModel> list) {
        this.viewModels = list;
        super.submitList(list != null ? new ArrayList(list) : null);
    }
}
