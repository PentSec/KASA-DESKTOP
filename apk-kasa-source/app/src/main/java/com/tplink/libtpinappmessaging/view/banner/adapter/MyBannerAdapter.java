package com.tplink.libtpinappmessaging.view.banner.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.h;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import com.tplink.libtpinappmessaging.databinding.LayoutBannerRecyclerBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MyBannerAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J,\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter;", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/BannerAdapter;", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/BannerMaterial;", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "holder", "data", "position", "size", "Lpf0/j;", "t", "Landroid/content/Context;", "e", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", "f", "Ljava/util/List;", "dataList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "ViewHolder", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class MyBannerAdapter extends BannerAdapter<BannerMaterial, ViewHolder> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<BannerMaterial> dataList;

    /* JADX INFO: compiled from: MyBannerAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "context", "", "url", "Lpf0/j;", "k", "Lcom/tplink/libtpinappmessaging/databinding/LayoutBannerRecyclerBinding;", "a", "Lcom/tplink/libtpinappmessaging/databinding/LayoutBannerRecyclerBinding;", "binding", "<init>", "(Lcom/tplink/libtpinappmessaging/databinding/LayoutBannerRecyclerBinding;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutBannerRecyclerBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(LayoutBannerRecyclerBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.binding = binding;
        }

        public final void k(Context context, String str) {
            j.h(context, "context");
            c.u(context).v(str).p0(false).j(h.f2865b).I0(this.binding.f69685b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MyBannerAdapter(Context context, List<? extends BannerMaterial> list) {
        super(list);
        j.h(context, "context");
        this.context = context;
        this.dataList = list;
    }

    @Override // p70.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void a(ViewHolder viewHolder, BannerMaterial bannerMaterial, int i11, int i12) {
        BannerMaterial bannerMaterial2;
        if (viewHolder != null) {
            Context context = this.context;
            List<BannerMaterial> list = this.dataList;
            viewHolder.k(context, (list == null || (bannerMaterial2 = list.get(i11)) == null) ? null : bannerMaterial2.getFilePath());
        }
    }

    @Override // p70.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ViewHolder b(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        LayoutBannerRecyclerBinding layoutBannerRecyclerBindingC = LayoutBannerRecyclerBinding.c(LayoutInflater.from(parent.getContext()), parent, false);
        j.g(layoutBannerRecyclerBindingC, "inflate(\n            Lay…          false\n        )");
        return new ViewHolder(layoutBannerRecyclerBindingC);
    }
}
