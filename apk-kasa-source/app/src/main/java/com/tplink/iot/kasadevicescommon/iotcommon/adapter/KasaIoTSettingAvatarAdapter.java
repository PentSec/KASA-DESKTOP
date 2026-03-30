package com.tplink.iot.kasadevicescommon.iotcommon.adapter;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.view.ipcamera.setting.i3;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import es.g;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaIoTSettingAvatarAdapter extends RecyclerView.Adapter<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ot.a> f45377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f45379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumDeviceType f45380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f45381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f45382f;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f45383a;

        a(int i11) {
            this.f45383a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaIoTSettingAvatarAdapter.this.t(this.f45383a);
            KasaIoTSettingAvatarAdapter.this.f45378b = this.f45383a;
            if (KasaIoTSettingAvatarAdapter.this.f45379c != null) {
                KasaIoTSettingAvatarAdapter.this.f45379c.x(this.f45383a);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45385a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f45385a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f45385a[EnumDeviceType.TAPO_CAMERA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f45386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f45387b;

        public c(View view) {
            super(view);
            this.f45386a = (ImageView) view.findViewById(R.id.iv_avatar);
            this.f45387b = (ImageView) view.findViewById(R.id.iv_selected_flag);
        }
    }

    public interface d {
        void x(int i11);
    }

    public KasaIoTSettingAvatarAdapter(List<ot.a> list, EnumDeviceType enumDeviceType, String str, String str2) {
        this.f45377a = list;
        this.f45380d = enumDeviceType;
        this.f45381e = str;
        this.f45382f = str2;
    }

    public static int p(EnumDeviceType enumDeviceType, String str, String str2, String str3, boolean z11) {
        if (enumDeviceType != null) {
            switch (b.f45385a[enumDeviceType.ordinal()]) {
                case 1:
                case 2:
                    return y.p(EnumIoTAvatarType.fromString(str), str2, str3);
                case 3:
                    return jr.b.i(str2) ? jr.b.d(EnumLightStripAvatarType.fromString(str)) : com.tplink.iot.Utils.iot.a.g(EnumBulbAvatarType.fromString(str), str2);
                case 4:
                    return v.h(EnumHubAvatarType.fromString(str), str2);
                case 5:
                    return bs.a.a(EnumKasaHubAvatarType.fromString(str), z11);
                case 6:
                    return a0.l(str, str2, str3);
                case 7:
                case 8:
                    return pr.a.f(EnumSwitchAvatarType.fromString(str), str2);
                case 9:
                    return tr.a.k(EnumSubGCommonAvatarType.fromString(str));
                case 10:
                    return g.a(EnumKasaTRVAvatarType.fromString(str), str2, z11);
                case 11:
                    return i3.a(AppContext.f64084c, str);
            }
        }
        return y.p(EnumIoTAvatarType.fromString(str), str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(int i11) {
        for (int i12 = 0; i12 < getItemCount(); i12++) {
            this.f45377a.get(i12).c(false);
        }
        this.f45377a.get(i11).c(true);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ot.a> list = this.f45377a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String q() {
        return this.f45377a.get(this.f45378b).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull c cVar, @SuppressLint({"RecyclerView"}) int i11) {
        ot.a aVar = this.f45377a.get(i11);
        if (m.i()) {
            cVar.f45387b.setImageTintList(ColorStateList.valueOf(-328966));
        } else {
            cVar.f45387b.setImageTintList(ColorStateList.valueOf(-1705481));
        }
        cVar.f45386a.setImageResource(p(this.f45380d, aVar.a(), this.f45381e, this.f45382f, aVar.b()));
        if (aVar.b()) {
            cVar.f45387b.setVisibility(0);
            cVar.f45386a.setSelected(true);
            this.f45378b = i11;
        } else {
            cVar.f45387b.setVisibility(8);
            cVar.f45386a.setSelected(false);
        }
        cVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_setting_avatar, viewGroup, false));
    }

    public void u(d dVar) {
        this.f45379c = dVar;
    }
}
