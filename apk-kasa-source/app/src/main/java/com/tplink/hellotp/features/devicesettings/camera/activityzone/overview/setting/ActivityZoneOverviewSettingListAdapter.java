package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingListAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "getItemCount", "holder", "position", "Lpf0/j;", "n", "", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "a", "Ljava/util/List;", "m", "()Ljava/util/List;", "p", "(Ljava/util/List;)V", "overviewViewModels", "<init>", "()V", "ViewHolder", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverviewSettingListAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<ActivityZoneOverviewItemViewModel> overviewViewModels = new ArrayList();

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            j.h(itemView, "itemView");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.overviewViewModels.size();
    }

    public final List<ActivityZoneOverviewItemViewModel> m() {
        return this.overviewViewModels;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        j.h(holder, "holder");
        View view = holder.itemView;
        j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingItemView");
        ((ActivityZoneOverviewSettingItemView) view).b(this.overviewViewModels.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View overViewItemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.view_overview_setting_item, parent, false);
        j.g(overViewItemView, "overViewItemView");
        return new ViewHolder(overViewItemView);
    }

    public final void p(List<ActivityZoneOverviewItemViewModel> list) {
        j.h(list, "<set-?>");
        this.overviewViewModels = list;
    }
}
