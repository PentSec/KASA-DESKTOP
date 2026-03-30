package com.tplink.iot.kasadevices.onboarding.subg.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.KasaDeviceModelAdapter;
import com.tplink.kasa_android.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import od.k;
import rp.a;

/* JADX INFO: compiled from: KasaDeviceModelAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0014\u0010\u000e\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/KasaDeviceModelAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lod/k;", "", "viewType", "p", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "data", "pos", "Lpf0/j;", "B", "Lrp/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "D", "d", "Lrp/a;", "mItemClickListener", "Landroid/content/Context;", "context", "", "deviceViewModels", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaDeviceModelAdapter extends GeneralAdapter<k> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a<k> mItemClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaDeviceModelAdapter(Context context, List<k> deviceViewModels) {
        super(context, CollectionsKt___CollectionsKt.q0(deviceViewModels));
        j.h(context, "context");
        j.h(deviceViewModels, "deviceViewModels");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(KasaDeviceModelAdapter this$0, k data, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        a<k> aVar = this$0.mItemClickListener;
        if (aVar != null) {
            aVar.T4(data);
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final k data, int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        ImageView imageView = (ImageView) holder.getView(R.id.iv_device_image);
        if (imageView != null) {
            imageView.setImageResource(data.getAddDeviceViewType().getPrimaryImageResId());
        }
        TextView textView = (TextView) holder.getView(R.id.tv_name);
        if (textView != null) {
            textView.setText(data.getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: hs.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaDeviceModelAdapter.C(this.f77517a, data, view);
            }
        });
    }

    public final void D(a<k> listener) {
        j.h(listener, "listener");
        this.mItemClickListener = listener;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return R.layout.item_kasa_device_model;
    }
}
