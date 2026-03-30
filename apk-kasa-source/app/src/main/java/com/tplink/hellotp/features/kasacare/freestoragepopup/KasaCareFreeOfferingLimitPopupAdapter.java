package com.tplink.hellotp.features.kasacare.freestoragepopup;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.os.ConfigurationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.kasacare.planview.featurelistview.KasaCareFeatureListView;
import com.tplinkra.db.android.model.Device;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "getItemCount", "holder", "position", "Lpf0/j;", "m", "", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/d;", "a", "Ljava/util/List;", "getViewModels", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "viewModels", "<init>", "()V", "ViewHolder", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeOfferingLimitPopupAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<KasaCareFreeOfferingViewModel> viewModels = new ArrayList();

    /* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "timeStamp", "", "l", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/d;", "viewModel", "Lpf0/j;", "k", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", Device.DEVICE_ALIAS, "b", "expiresOnView", "Lcom/tplink/hellotp/features/kasacare/planview/featurelistview/KasaCareFeatureListView;", "c", "Lcom/tplink/hellotp/features/kasacare/planview/featurelistview/KasaCareFeatureListView;", "featureListView", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TextView deviceAlias;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final TextView expiresOnView;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final KasaCareFeatureListView featureListView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            j.h(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(i.view_device_alias);
            j.g(viewFindViewById, "itemView.findViewById(R.id.view_device_alias)");
            this.deviceAlias = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(i.view_free_offering_expires_date);
            j.g(viewFindViewById2, "itemView.findViewById(R.…ee_offering_expires_date)");
            this.expiresOnView = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(i.kasa_care_feature_list_view);
            j.g(viewFindViewById3, "itemView.findViewById(R.…a_care_feature_list_view)");
            this.featureListView = (KasaCareFeatureListView) viewFindViewById3;
        }

        private final String l(long timeStamp) {
            String str = new SimpleDateFormat("MM/dd/yyyy", ConfigurationCompat.getLocales(this.itemView.getResources().getConfiguration()).get(0)).format(Long.valueOf(timeStamp));
            j.g(str, "format.format(timeStamp)");
            return str;
        }

        public final void k(KasaCareFreeOfferingViewModel viewModel) {
            pf0.j jVar;
            j.h(viewModel, "viewModel");
            this.deviceAlias.setText(viewModel.getDeviceContext().getDeviceAlias());
            Long expiresOn = viewModel.getExpiresOn();
            if (expiresOn != null) {
                this.expiresOnView.setText(this.itemView.getContext().getString(p.kasa_care_free_service_expires_ends_on, l(expiresOn.longValue())));
                jVar = pf0.j.f86523a;
            } else {
                jVar = null;
            }
            if (jVar == null) {
                this.expiresOnView.setText(this.itemView.getContext().getString(p.kasa_care_free_service_expires_ends_on, this.itemView.getContext().getString(p.text_tbd)));
            }
            this.expiresOnView.setVisibility(0);
            this.featureListView.G(viewModel.c(), Boolean.TRUE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.viewModels.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.k(this.viewModels.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.view_device_kasa_care_free_offering_details, parent, false);
        j.g(itemView, "itemView");
        return new ViewHolder(itemView);
    }

    public final void o(List<KasaCareFreeOfferingViewModel> list) {
        j.h(list, "<set-?>");
        this.viewModels = list;
    }
}
