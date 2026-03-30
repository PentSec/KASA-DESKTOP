package com.tplink.iot.adapter.iot;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.view.ipcamera.setting.i3;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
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
public class IoTSettingAvatarAdapter extends RecyclerView.Adapter<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ot.a> f24356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f24358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumDeviceType f24359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f24361f;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24362a;

        a(int i11) {
            this.f24362a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IoTSettingAvatarAdapter.this.u(this.f24362a);
            IoTSettingAvatarAdapter.this.f24357b = this.f24362a;
            if (IoTSettingAvatarAdapter.this.f24358c != null) {
                IoTSettingAvatarAdapter.this.f24358c.x(this.f24362a);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24364a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f24364a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_HUB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_CAMERA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f24364a[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f24364a[EnumDeviceType.ROBOVAC.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f24365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f24366b;

        public c(View view) {
            super(view);
            this.f24365a = (ImageView) view.findViewById(R.id.iv_avatar);
            this.f24366b = (ImageView) view.findViewById(R.id.iv_selected_flag);
        }
    }

    public interface d {
        void x(int i11);
    }

    public IoTSettingAvatarAdapter(@NonNull List<ot.a> list, EnumDeviceType enumDeviceType, String str, String str2) {
        this.f24356a = list;
        this.f24359d = enumDeviceType;
        this.f24360e = str;
        this.f24361f = str2;
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).b()) {
                this.f24357b = i11;
                return;
            }
        }
    }

    public static int p(EnumDeviceType enumDeviceType, String str, String str2, String str3) {
        return q(enumDeviceType, str, str2, str3, true);
    }

    public static int q(EnumDeviceType enumDeviceType, String str, String str2, String str3, boolean z11) {
        if (enumDeviceType != null) {
            switch (b.f24364a[enumDeviceType.ordinal()]) {
                case 1:
                    return y.p(EnumIoTAvatarType.fromString(str), str2, str3);
                case 2:
                    return jr.b.i(str2) ? jr.b.d(EnumLightStripAvatarType.fromString(str)) : com.tplink.iot.Utils.iot.a.g(EnumBulbAvatarType.fromString(str), str2);
                case 3:
                    return v.h(EnumHubAvatarType.fromString(str), str2);
                case 4:
                    return bs.a.a(EnumKasaHubAvatarType.fromString(str), true);
                case 5:
                    return a0.l(str, str2, str3);
                case 6:
                case 7:
                    return pr.a.f(EnumSwitchAvatarType.fromString(str), str2);
                case 8:
                    return tr.a.k(EnumSubGCommonAvatarType.fromString(str));
                case 9:
                    return g.a(EnumKasaTRVAvatarType.fromString(str), str2, true);
                case 10:
                case 11:
                    return i3.a(AppContext.f64084c, str);
                case 12:
                    return RobotUtils.m(EnumIoTAvatarType.fromString(str), str2, str3);
            }
        }
        return y.p(EnumIoTAvatarType.fromString(str), str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(int i11) {
        for (int i12 = 0; i12 < getItemCount(); i12++) {
            this.f24356a.get(i12).c(false);
        }
        this.f24356a.get(i11).c(true);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ot.a> list = this.f24356a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String r() {
        return this.f24356a.get(this.f24357b).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull c cVar, int i11) {
        ot.a aVar = this.f24356a.get(i11);
        cVar.f24365a.setImageResource(p(this.f24359d, aVar.a(), this.f24360e, this.f24361f));
        if (aVar.b()) {
            cVar.f24366b.setVisibility(0);
            this.f24357b = i11;
        } else {
            cVar.f24366b.setVisibility(8);
        }
        cVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_setting_avatar, viewGroup, false));
    }

    public void v(d dVar) {
        this.f24358c = dVar;
    }
}
