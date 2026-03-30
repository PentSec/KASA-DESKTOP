package com.tplink.iot.adapter.camera;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.NotificationTypeAdapter;
import com.tplink.iot.view.ipcamera.setting.aidetection.h;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.ComponentType;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes4.dex */
public class NotificationTypeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List<ComponentType> f23699c = Arrays.asList(ComponentType.BABY_CRYING_DETECTION, ComponentType.PET_DETECTION, ComponentType.VEHICLE_DETECTION, ComponentType.ALARM_DETECTION, ComponentType.MEOW_DETECTION, ComponentType.BARK_DETECTION, ComponentType.GLASS_DETECTION, ComponentType.EXPRESSION_DETECTION, ComponentType.HPR_DETECTION, ComponentType.PACKAGE_DETECTION);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h> f23700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23701b;

    public static class FunctionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f23702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f23703b;

        public FunctionViewHolder(@NonNull View view) {
            super(view);
            this.f23702a = (TextView) view.findViewById(R.id.tv_notification_title);
            this.f23703b = (ImageView) view.findViewById(R.id.iv_notification_enable);
        }
    }

    public static class PrivilegeTitleViewHolder extends RecyclerView.ViewHolder {
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23704a;

        static {
            int[] iArr = new int[ComponentType.values().length];
            f23704a = iArr;
            try {
                iArr[ComponentType.PERSON_DETECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23704a[ComponentType.DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23704a[ComponentType.BABY_CRYING_DETECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23704a[ComponentType.PET_DETECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23704a[ComponentType.VEHICLE_DETECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23704a[ComponentType.GLASS_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23704a[ComponentType.MEOW_DETECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23704a[ComponentType.BARK_DETECTION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23704a[ComponentType.ALARM_DETECTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23704a[ComponentType.EXPRESSION_DETECTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23704a[ComponentType.HPR_DETECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23704a[ComponentType.PACKAGE_DETECTION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(FunctionViewHolder functionViewHolder, Boolean bool) {
        if (bool != null) {
            functionViewHolder.f23703b.setVisibility(b.d(bool) ? 0 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(h hVar, View view) {
        hVar.a().removeObservers((LifecycleOwner) this.f23701b);
        q(hVar.b());
    }

    private void q(ComponentType componentType) {
        int i11 = a.f23704a[componentType.ordinal()];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23700a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        final h hVar = this.f23700a.get(i11);
        if (hVar.d()) {
            return;
        }
        final FunctionViewHolder functionViewHolder = (FunctionViewHolder) viewHolder;
        functionViewHolder.f23702a.setText(hVar.c());
        hVar.a().observe((LifecycleOwner) this.f23701b, new Observer() { // from class: ep.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationTypeAdapter.o(functionViewHolder, (Boolean) obj);
            }
        });
        functionViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75315a.p(hVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new FunctionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_notification_type, viewGroup, false));
    }
}
