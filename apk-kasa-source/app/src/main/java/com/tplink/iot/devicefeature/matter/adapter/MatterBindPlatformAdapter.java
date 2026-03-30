package com.tplink.iot.devicefeature.matter.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devicefeature.matter.adapter.MatterBindPlatformAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterBindFabric;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pq.a;

/* JADX INFO: compiled from: MatterBindPlatformAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0017J\u0014\u0010\u0012\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u0016*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u0016*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001c*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u0004\u0018\u00010 *\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/iot/devicefeature/matter/adapter/MatterBindPlatformAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lpq/a;", "", "viewType", "p", "Landroid/view/ViewGroup;", "parent", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "w", "holder", "data", "pos", "Lpf0/j;", "B", "Lrp/a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "H", "d", "Lrp/a;", "mOnRemoveClickListener", "Landroid/widget/TextView;", "G", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/widget/TextView;", "titleTextView", "F", "subtitleTextView", "Landroid/widget/ImageView;", ExifInterface.LONGITUDE_EAST, "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/widget/ImageView;", "iconImageView", "Landroid/view/View;", "D", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/view/View;", "dividerView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterBindPlatformAdapter extends GeneralAdapter<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private rp.a<MatterBindFabric> mOnRemoveClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatterBindPlatformAdapter(Context context) {
        super(context, null, 2, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(MatterBindPlatformAdapter this$0, a data, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        rp.a<MatterBindFabric> aVar = this$0.mOnRemoveClickListener;
        if (aVar != null) {
            aVar.T4(data.getBindFabric());
        }
    }

    private final View D(GeneralAdapter.GeneralVH generalVH) {
        return generalVH.getView(R.id.divider_line);
    }

    private final ImageView E(GeneralAdapter.GeneralVH generalVH) {
        return (ImageView) generalVH.getView(R.id.iv_check);
    }

    private final TextView F(GeneralAdapter.GeneralVH generalVH) {
        return (TextView) generalVH.getView(R.id.tv_subtitle);
    }

    private final TextView G(GeneralAdapter.GeneralVH generalVH) {
        return (TextView) generalVH.getView(R.id.tv_title);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final a data, int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        TextView textViewG = G(holder);
        if (textViewG != null) {
            textViewG.setText(data.getVendorDisplayName());
        }
        TextView textViewF = F(holder);
        if (textViewF != null) {
            String label = data.getBindFabric().getLabel();
            textViewF.setText(label);
            textViewF.setVisibility((label == null || label.length() == 0) ^ true ? 0 : 8);
        }
        ImageView imageViewE = E(holder);
        if (imageViewE != null) {
            imageViewE.setImageResource(R.mipmap.icon_remove);
            imageViewE.setImageTintList(null);
            imageViewE.setVisibility(0);
            z.p(imageViewE);
            imageViewE.setOnClickListener(new View.OnClickListener() { // from class: oq.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MatterBindPlatformAdapter.C(this.f84270a, data, view);
                }
            });
        }
        View viewD = D(holder);
        if (viewD == null) {
            return;
        }
        viewD.setVisibility(i11 == r.k(s()) ? 4 : 0);
    }

    public final void H(rp.a<MatterBindFabric> listener) {
        j.h(listener, "listener");
        this.mOnRemoveClickListener = listener;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return R.layout.item_single_check_mark_with_subtitle;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w */
    public GeneralAdapter.GeneralVH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        GeneralAdapter.GeneralVH generalVHOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
        TextView textViewG = G(generalVHOnCreateViewHolder);
        if (textViewG != null) {
            textViewG.setSingleLine(false);
        }
        return generalVHOnCreateViewHolder;
    }
}
