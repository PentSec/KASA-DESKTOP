package com.google.android.gms.internal.clearcut;

import android.content.Context;
import android.util.Log;
import androidx.core.location.LocationRequestCompat;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.clearcut.zzgw;
import com.google.android.gms.phenotype.Phenotype;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp implements ClearcutLogger.zza {
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final zzao zzaq;
    private static final zzao zzar;
    private static final ConcurrentHashMap<String, zzae<zzgw.zza>> zzas;
    private static final HashMap<String, zzae<String>> zzat;

    @VisibleForTesting
    private static Boolean zzau;

    @VisibleForTesting
    private static Long zzav;

    @VisibleForTesting
    private static final zzae<Boolean> zzaw;
    private final Context zzh;

    static {
        zzao zzaoVarZzd = new zzao(Phenotype.getContentProviderUri("com.google.android.gms.clearcut.public")).zzc("gms:playlog:service:samplingrules_").zzd("LogSamplingRules__");
        zzaq = zzaoVarZzd;
        zzar = new zzao(Phenotype.getContentProviderUri("com.google.android.gms.clearcut.public")).zzc("gms:playlog:service:sampling_").zzd("LogSampling__");
        zzas = new ConcurrentHashMap<>();
        zzat = new HashMap<>();
        zzau = null;
        zzav = null;
        zzaw = zzaoVarZzd.zzc("enable_log_sampling_rules", false);
    }

    public zzp(Context context) {
        this.zzh = context;
        if (context != null) {
            zzae.maybeInit(context);
        }
    }

    @VisibleForTesting
    private static long zza(String str, long j11) {
        if (str == null || str.isEmpty()) {
            return zzk.zza(ByteBuffer.allocate(8).putLong(j11).array());
        }
        byte[] bytes = str.getBytes(UTF_8);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 8);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.putLong(j11);
        return zzk.zza(byteBufferAllocate.array());
    }

    @VisibleForTesting
    private static boolean zzb(long j11, long j12, long j13) {
        if (j12 < 0 || j13 <= 0) {
            return true;
        }
        return ((j11 > 0L ? 1 : (j11 == 0L ? 0 : -1)) >= 0 ? j11 % j13 : (((LocationRequestCompat.PASSIVE_INTERVAL % j13) + 1) + ((j11 & LocationRequestCompat.PASSIVE_INTERVAL) % j13)) % j13) < j12;
    }

    private static boolean zzc(Context context) {
        if (zzau == null) {
            zzau = Boolean.valueOf(Wrappers.packageManager(context).checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return zzau.booleanValue();
    }

    @VisibleForTesting
    private static long zzd(Context context) {
        if (zzav == null) {
            if (context == null) {
                return 0L;
            }
            zzav = Long.valueOf(zzc(context) ? zzy.getLong(context.getContentResolver(), "android_id", 0L) : 0L);
        }
        return zzav.longValue();
    }

    @VisibleForTesting
    private static zzgw.zza.zzb zza(String str) {
        String strSubstring;
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(44);
        int i11 = 0;
        if (iIndexOf >= 0) {
            i11 = iIndexOf + 1;
            strSubstring = str.substring(0, iIndexOf);
        } else {
            strSubstring = "";
        }
        int iIndexOf2 = str.indexOf(47, i11);
        if (iIndexOf2 <= 0) {
            Log.e("LogSamplerImpl", str.length() != 0 ? "Failed to parse the rule: ".concat(str) : new String("Failed to parse the rule: "));
            return null;
        }
        try {
            long j11 = Long.parseLong(str.substring(i11, iIndexOf2));
            long j12 = Long.parseLong(str.substring(iIndexOf2 + 1));
            if (j11 >= 0 && j12 >= 0) {
                return zzgw.zza.zzb.zzfz().zzn(strSubstring).zzr(j11).zzs(j12).zzbh();
            }
            StringBuilder sb2 = new StringBuilder(72);
            sb2.append("negative values not supported: ");
            sb2.append(j11);
            sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
            sb2.append(j12);
            Log.e("LogSamplerImpl", sb2.toString());
            return null;
        } catch (NumberFormatException e11) {
            Log.e("LogSamplerImpl", str.length() != 0 ? "parseLong() failed while parsing: ".concat(str) : new String("parseLong() failed while parsing: "), e11);
            return null;
        }
    }

    @Override // com.google.android.gms.clearcut.ClearcutLogger.zza
    public final boolean zza(com.google.android.gms.clearcut.zze zzeVar) {
        List<zzgw.zza.zzb> listZzfs;
        zzae<zzgw.zza> zzaeVarPutIfAbsent;
        zzr zzrVar = zzeVar.zzag;
        String strValueOf = zzrVar.zzj;
        int i11 = zzrVar.zzk;
        zzha zzhaVar = zzeVar.zzaa;
        int i12 = zzhaVar != null ? zzhaVar.zzbji : 0;
        String str = null;
        if (!zzaw.get().booleanValue()) {
            if (strValueOf == null || strValueOf.isEmpty()) {
                strValueOf = i11 >= 0 ? String.valueOf(i11) : null;
            }
            if (strValueOf == null) {
                return true;
            }
            Context context = this.zzh;
            if (context != null && zzc(context)) {
                HashMap<String, zzae<String>> map = zzat;
                zzae<String> zzaeVarZza = map.get(strValueOf);
                if (zzaeVarZza == null) {
                    zzaeVarZza = zzar.zza(strValueOf, null);
                    map.put(strValueOf, zzaeVarZza);
                }
                str = zzaeVarZza.get();
            }
            zzgw.zza.zzb zzbVarZza = zza(str);
            if (zzbVarZza != null) {
                return zzb(zza(zzbVarZza.zzfw(), zzd(this.zzh)), zzbVarZza.zzfx(), zzbVarZza.zzfy());
            }
            return true;
        }
        if (strValueOf == null || strValueOf.isEmpty()) {
            strValueOf = i11 >= 0 ? String.valueOf(i11) : null;
        }
        if (strValueOf == null) {
            return true;
        }
        if (this.zzh == null) {
            listZzfs = Collections.emptyList();
        } else {
            ConcurrentHashMap<String, zzae<zzgw.zza>> concurrentHashMap = zzas;
            zzae<zzgw.zza> zzaeVarZza2 = concurrentHashMap.get(strValueOf);
            if (zzaeVarZza2 == null && (zzaeVarPutIfAbsent = concurrentHashMap.putIfAbsent(strValueOf, (zzaeVarZza2 = zzaq.zza(strValueOf, zzgw.zza.zzft(), zzq.zzax)))) != null) {
                zzaeVarZza2 = zzaeVarPutIfAbsent;
            }
            listZzfs = zzaeVarZza2.get().zzfs();
        }
        for (zzgw.zza.zzb zzbVar : listZzfs) {
            if (!zzbVar.zzfv() || zzbVar.getEventCode() == 0 || zzbVar.getEventCode() == i12) {
                if (!zzb(zza(zzbVar.zzfw(), zzd(this.zzh)), zzbVar.zzfx(), zzbVar.zzfy())) {
                    return false;
                }
            }
        }
        return true;
    }
}
