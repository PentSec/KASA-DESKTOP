package com.tplink.iot.adapter.about;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.Chart;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.tplink.iot.view.about.LicenseItemActivity;
import com.tplink.kasa_android.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class LicenseListAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f23663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Integer> f23664b;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23665a;

        a(String str) {
            this.f23665a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(LicenseListAdapter.this.f23663a.getContext(), (Class<?>) LicenseItemActivity.class);
            intent.putExtra("toolbar_title", this.f23665a);
            intent.putExtra(FirebaseAnalytics.Param.CONTENT, (Serializable) LicenseListAdapter.this.f23664b.get(this.f23665a));
            LicenseListAdapter.this.f23663a.getContext().startActivity(intent);
        }
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f23667a;

        b(View view) {
            super(view);
            this.f23667a = (TextView) view.findViewById(R.id.license_item_title);
        }
    }

    public LicenseListAdapter(Context context) {
        this.f23663a = LayoutInflater.from(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f23664b = linkedHashMap;
        linkedHashMap.put("BottomBar", Integer.valueOf(R.string.about_license_bottom_bar));
        this.f23664b.put("CircularReveal", Integer.valueOf(R.string.about_license_circularreveal));
        this.f23664b.put("DiscreteScrollView", Integer.valueOf(R.string.about_license_discrete_scroll_view));
        this.f23664b.put("EventBus", Integer.valueOf(R.string.about_license_eventbus));
        this.f23664b.put("EasyPermissions", Integer.valueOf(R.string.about_license_easy_permissions));
        Map<String, Integer> map = this.f23664b;
        Integer numValueOf = Integer.valueOf(R.string.about_license_gcm);
        map.put(Constants.MessageTypes.MESSAGE, numValueOf);
        this.f23664b.put("greenDAO", Integer.valueOf(R.string.about_license_greendao));
        this.f23664b.put("Gson", numValueOf);
        this.f23664b.put("Logger", Integer.valueOf(R.string.about_license_logger));
        this.f23664b.put("lottie-android", Integer.valueOf(R.string.about_license_lottie));
        this.f23664b.put("MagicIndicator", Integer.valueOf(R.string.about_license_magic_indicator));
        this.f23664b.put("Material DateTime Picker", Integer.valueOf(R.string.about_license_material_datetime_picker));
        this.f23664b.put("Mosby", Integer.valueOf(R.string.about_license_mosby));
        this.f23664b.put("MySnackBar", Integer.valueOf(R.string.about_license_mysnackbar));
        this.f23664b.put("NativeStackBlur", Integer.valueOf(R.string.about_license_nativestackblur));
        this.f23664b.put("OkHttp", Integer.valueOf(R.string.about_license_ok_http));
        this.f23664b.put("RippleBackground", Integer.valueOf(R.string.about_license_ripplebackground));
        this.f23664b.put("RippleEffect", Integer.valueOf(R.string.about_license_rippleeffect));
        this.f23664b.put("RoundedImageView", Integer.valueOf(R.string.about_license_rounded_image_view));
        this.f23664b.put("WheelPicker", Integer.valueOf(R.string.about_license_wheel_picker));
        this.f23664b.put("RxJava", Integer.valueOf(R.string.about_license_rxjava));
        this.f23664b.put("RxAndroid", Integer.valueOf(R.string.about_license_rxandroid));
        this.f23664b.put("ReactiveNetwork", Integer.valueOf(R.string.about_license_reactive_network));
        this.f23664b.put("Retrofit", Integer.valueOf(R.string.about_license_retrofit));
        this.f23664b.put("ButterKnife", Integer.valueOf(R.string.about_license_butterknife));
        this.f23664b.put("PhotoView", Integer.valueOf(R.string.about_license_photoview));
        this.f23664b.put(Chart.LOG_TAG, Integer.valueOf(R.string.about_license_mpandroidchart));
        this.f23664b.put("SmartRefreshLayout", Integer.valueOf(R.string.about_license_smartrefreshlayout));
        this.f23664b.put("Okio", Integer.valueOf(R.string.about_license_okio));
        this.f23664b.put("ScrollLayout", Integer.valueOf(R.string.about_license_scrolllayout));
        this.f23664b.put("Netty", Integer.valueOf(R.string.about_license_netty));
        this.f23664b.put("Mqtt", Integer.valueOf(R.string.about_license_mqtt));
        this.f23664b.put("JavaHamcrest", Integer.valueOf(R.string.about_license_javahamcrest));
        this.f23664b.put("JUnit 4", Integer.valueOf(R.string.about_license_junit));
        this.f23664b.put("Mockito", Integer.valueOf(R.string.about_license_mockito));
        this.f23664b.put("Android-skin-support", Integer.valueOf(R.string.about_license_skinsupport));
        this.f23664b.put("CalendarView", Integer.valueOf(R.string.about_license_calendar_view));
        this.f23664b.put("PAG", Integer.valueOf(R.string.about_license_pag));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23664b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        String str = (String) this.f23664b.keySet().toArray()[i11];
        bVar.f23667a.setText(str);
        bVar.itemView.setOnClickListener(new a(str));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(this.f23663a.inflate(R.layout.layout_license_item, viewGroup, false));
    }
}
