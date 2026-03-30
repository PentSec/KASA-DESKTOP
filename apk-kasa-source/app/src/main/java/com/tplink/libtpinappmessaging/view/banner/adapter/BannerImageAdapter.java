package com.tplink.libtpinappmessaging.view.banner.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtpinappmessaging.view.banner.holder.BannerImageHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BannerImageAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/adapter/BannerImageAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtpinappmessaging/view/banner/adapter/BannerAdapter;", "Lcom/tplink/libtpinappmessaging/view/banner/holder/BannerImageHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public abstract class BannerImageAdapter<T> extends BannerAdapter<T, BannerImageHolder> {
    @Override // p70.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public BannerImageHolder b(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new BannerImageHolder(imageView);
    }
}
