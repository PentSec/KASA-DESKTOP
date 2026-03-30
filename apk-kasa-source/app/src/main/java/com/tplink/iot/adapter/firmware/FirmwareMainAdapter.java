package com.tplink.iot.adapter.firmware;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.model.firmware.EnumIoTSeriesState;
import com.tplink.iot.model.firmware.FirmwareUpdateManager;
import com.tplink.iot.model.firmware.IotSeriesBean;
import com.tplink.iot.view.firmware.FirmwareSlideDetailActivity;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.ArrayList;
import java.util.List;
import lt.h0;
import uo.l;
import x7.i;

/* JADX INFO: loaded from: classes4.dex */
public class FirmwareMainAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<IotSeriesBean> f24082a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaUserFormFactors f24084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f24085d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24086a;

        static {
            int[] iArr = new int[EnumIoTSeriesState.values().length];
            f24086a = iArr;
            try {
                iArr[EnumIoTSeriesState.CHECKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24086a[EnumIoTSeriesState.DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24086a[EnumIoTSeriesState.INSTALLING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24086a[EnumIoTSeriesState.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24086a[EnumIoTSeriesState.IDLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f24087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ProgressBarButton f24088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f24090d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f24091e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f24092f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        TextView f24093g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        TextView f24094i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        TextView f24095k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        TextView f24096o;

        public b(View view) {
            super(view);
            this.f24087a = (ImageView) view.findViewById(R.id.iot_series_avatar);
            this.f24089c = (TextView) view.findViewById(R.id.tv_iot_series_name);
            this.f24090d = (TextView) view.findViewById(R.id.tv_new_icon);
            this.f24088b = (ProgressBarButton) view.findViewById(R.id.btn_update);
            this.f24091e = (TextView) view.findViewById(R.id.tv_new_version);
            this.f24092f = (TextView) view.findViewById(R.id.tv_iot_series_update_instr);
            this.f24093g = (TextView) view.findViewById(R.id.tv_iot_series_update_failed_tip);
            this.f24094i = (TextView) view.findViewById(R.id.tv_update_battery_disallow_tip);
            this.f24095k = (TextView) view.findViewById(R.id.tv_wait_transfer_tip);
            this.f24096o = (TextView) view.findViewById(R.id.tv_update_transfer_failed_tip);
            this.f24088b.setProgressBarButtonWidth();
        }
    }

    public interface c {
        void a();
    }

    public FirmwareMainAdapter(Context context, List<IotSeriesBean> list) {
        this.f24083b = context;
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) i.u().h().get(KasaUserFormFactors.class);
        this.f24084c = kasaUserFormFactors;
        kasaUserFormFactors.init();
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f24082a.addAll(list);
    }

    private int o() {
        return m.i() ? R.layout.item_firmware_slide_update_kasa : R.layout.item_firmware_slide_update;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(IotSeriesBean iotSeriesBean, View view) {
        Intent intent = new Intent(this.f24083b, (Class<?>) FirmwareSlideDetailActivity.class);
        intent.putExtra("series_key", iotSeriesBean.getId());
        this.f24083b.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(IotSeriesBean iotSeriesBean, int i11, int i12, View view) {
        EnumIoTSeriesState currentState = iotSeriesBean.getCurrentState();
        EnumIoTSeriesState enumIoTSeriesState = EnumIoTSeriesState.IDLE;
        if (currentState == enumIoTSeriesState || (iotSeriesBean.getCurrentState() == EnumIoTSeriesState.SUCCESS && i11 < i12)) {
            ((FirmwareUpdateManager) s7.b.a(u10.a.g(), FirmwareUpdateManager.class)).X0(iotSeriesBean.getId(), iotSeriesBean.getCurrentState() != enumIoTSeriesState, true);
            l.a();
            c cVar = this.f24085d;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<IotSeriesBean> list = this.f24082a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        final IotSeriesBean iotSeriesBean = this.f24082a.get(i11);
        bVar.f24087a.setImageResource(q.k(iotSeriesBean.getCountrySpecs(), iotSeriesBean.getModel(), h0.b(iotSeriesBean), this.f24084c));
        bVar.f24089c.setText(iotSeriesBean.getModel());
        bVar.f24091e.setText(iotSeriesBean.getNewVersion());
        if (n00.a.d(this.f24083b)) {
            bVar.f24091e.setTextDirection(3);
        }
        bVar.f24090d.setVisibility(0);
        bVar.f24092f.setVisibility(0);
        final int size = iotSeriesBean.getIoTDeviceStateList().size();
        final int successCount = iotSeriesBean.getSuccessCount();
        int i12 = size - successCount;
        String strA = h0.a(this.f24083b, iotSeriesBean, true);
        String strA2 = h0.a(this.f24083b, iotSeriesBean, false);
        EnumIoTSeriesState currentState = iotSeriesBean.getCurrentState();
        EnumIoTSeriesState enumIoTSeriesState = EnumIoTSeriesState.SUCCESS;
        if (currentState != enumIoTSeriesState) {
            bVar.f24092f.setVisibility(0);
            bVar.f24092f.setTextColor(ContextCompat.getColor(this.f24083b, R.color.common_iot_dark_black));
            bVar.f24092f.setText(size == 1 ? String.format(this.f24083b.getString(R.string.firmware_series_update_text_format_2), strA) : String.format(this.f24083b.getString(R.string.firmware_series_update_text_format), Integer.valueOf(size), strA2));
            bVar.f24092f.setVisibility(0);
        } else if (i12 > 0) {
            bVar.f24092f.setVisibility(0);
            bVar.f24092f.setText(i12 == 1 ? String.format(this.f24083b.getString(R.string.firmware_series_update_text_format_2), strA) : String.format(this.f24083b.getString(R.string.firmware_series_update_text_format), Integer.valueOf(i12), strA2));
        } else {
            bVar.f24092f.setVisibility(8);
        }
        if (iotSeriesBean.getCurrentState() != enumIoTSeriesState || i12 <= 0) {
            bVar.f24093g.setVisibility(8);
            bVar.f24094i.setVisibility(8);
            bVar.f24096o.setVisibility(8);
        } else {
            int size2 = iotSeriesBean.getDownloadFailedList().size();
            int size3 = iotSeriesBean.getBatteryDisallowList().size();
            int size4 = iotSeriesBean.getTransferFailedList().size();
            if (size2 > 0) {
                bVar.f24093g.setVisibility(0);
                if (successCount == 0 && size3 == 0 && size4 == 0) {
                    bVar.f24093g.setText(R.string.firmware_update_failed);
                } else {
                    bVar.f24093g.setText(this.f24083b.getString(R.string.update_part_update_failure, Integer.valueOf(size2)));
                }
            } else {
                bVar.f24093g.setVisibility(8);
            }
            if (size3 > 0) {
                bVar.f24094i.setVisibility(0);
                bVar.f24094i.setText(this.f24083b.getString(R.string.update_part_battery_disallow, Integer.valueOf(size3)));
            } else {
                bVar.f24094i.setVisibility(8);
            }
            if (size4 > 0) {
                bVar.f24096o.setVisibility(0);
                bVar.f24096o.setText(this.f24083b.getString(R.string.update_part_transfer_failed, Integer.valueOf(size4)));
            } else {
                bVar.f24096o.setVisibility(8);
            }
        }
        int size5 = iotSeriesBean.getDownloadedButNotTransferredList().size();
        if (iotSeriesBean.getCurrentState() != enumIoTSeriesState || size5 <= 0) {
            bVar.f24095k.setVisibility(8);
        } else {
            bVar.f24095k.setText(this.f24083b.getString(R.string.update_part_downloaded_but_not_transferred, Integer.valueOf(size5)));
            bVar.f24095k.setVisibility(0);
        }
        int i13 = a.f24086a[iotSeriesBean.getCurrentState().ordinal()];
        if (i13 == 1) {
            bVar.f24088b.setModeAndTextParams(2, this.f24083b.getString(R.string.firmware_checking));
        } else if (i13 == 2) {
            bVar.f24088b.setProgressModeAndTextParams(iotSeriesBean.getProgress(), iotSeriesBean.getProgress() + "%");
        } else if (i13 == 3) {
            bVar.f24088b.setModeAndTextParams(2, this.f24083b.getString(R.string.fw_installing));
        } else if (i13 != 4) {
            bVar.f24088b.setModeAndTextParams(0, this.f24083b.getString(R.string.update));
        } else if (i12 > 0) {
            bVar.f24088b.setModeAndTextParams(0, this.f24083b.getString(R.string.update_again));
        } else {
            if (size5 == 0) {
                bVar.f24088b.setModeAndTextParams(3, this.f24083b.getString(R.string.up_to_date));
            } else {
                bVar.f24088b.setModeAndTextParams(4, this.f24083b.getString(R.string.common_waiting));
            }
        }
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: jp.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80251a.p(iotSeriesBean, view);
            }
        });
        bVar.f24088b.setOnClickListener(new View.OnClickListener() { // from class: jp.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80253a.q(iotSeriesBean, successCount, size, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(o(), viewGroup, false));
    }

    public void t(List<IotSeriesBean> list) {
        this.f24082a.clear();
        if (list != null && list.size() > 0) {
            this.f24082a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void u(c cVar) {
        this.f24085d = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return i11;
    }
}
