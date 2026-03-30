package com.tplink.iot.robot.tab.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.h;
import com.tplink.iot.databinding.LayoutBannerRecyclerBinding;
import com.tplink.iot.robot.tab.banner.adapter.BannerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import lu.BannerModel;

/* JADX INFO: compiled from: RobotBannerAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/tab/adapter/RobotBannerAdapter;", "Lcom/tplink/iot/robot/tab/banner/adapter/BannerAdapter;", "Llu/a;", "Lcom/tplink/iot/robot/tab/adapter/RobotBannerAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "holder", "bannerModel", "position", "size", "Lpf0/j;", "t", "Landroid/content/Context;", "e", "Landroid/content/Context;", "context", "", "dataList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotBannerAdapter extends BannerAdapter<BannerModel, ViewHolder> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: compiled from: RobotBannerAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/tab/adapter/RobotBannerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "drawable", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/LayoutBannerRecyclerBinding;", "a", "Lcom/tplink/iot/databinding/LayoutBannerRecyclerBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/LayoutBannerRecyclerBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutBannerRecyclerBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(LayoutBannerRecyclerBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.binding = binding;
        }

        public final void k(Context context, Drawable drawable) {
            j.h(context, "context");
            c.u(context).r(drawable).p0(true).j(h.f2865b).I0(this.binding.f36844a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotBannerAdapter(Context context, List<BannerModel> list) {
        super(list);
        j.h(context, "context");
        this.context = context;
    }

    @Override // ou.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void a(ViewHolder holder, BannerModel bannerModel, int i11, int i12) {
        j.h(holder, "holder");
        j.h(bannerModel, "bannerModel");
        Context context = this.context;
        holder.k(context, ContextCompat.getDrawable(context, bannerModel.getImgResId()));
    }

    @Override // ou.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ViewHolder b(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        LayoutBannerRecyclerBinding layoutBannerRecyclerBindingD = LayoutBannerRecyclerBinding.d(LayoutInflater.from(parent.getContext()), parent, false);
        j.g(layoutBannerRecyclerBindingD, "inflate(\n            Lay…          false\n        )");
        return new ViewHolder(layoutBannerRecyclerBindingD);
    }
}
