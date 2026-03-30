package com.google.android.gms.internal.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzbe {
    private static zzbf zza(File file) {
        BufferedReader bufferedReader;
        HashMap map;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                map = new HashMap();
            } finally {
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                String strValueOf = String.valueOf(file);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
                sb2.append("Parsed ");
                sb2.append(strValueOf);
                Log.i("HermeticFileOverrides", sb2.toString());
                zzbf zzbfVar = new zzbf(map);
                bufferedReader.close();
                return zzbfVar;
            }
            String[] strArrSplit = line.split(SSLClient.WHITE_SPACE, 3);
            if (strArrSplit.length != 3) {
                Log.e("HermeticFileOverrides", line.length() != 0 ? "Invalid: ".concat(line) : new String("Invalid: "));
            } else {
                String str = strArrSplit[0];
                String strDecode = Uri.decode(strArrSplit[1]);
                String strDecode2 = Uri.decode(strArrSplit[2]);
                if (!map.containsKey(str)) {
                    map.put(str, new HashMap());
                }
                ((Map) map.get(str)).put(strDecode, strDecode2);
            }
            throw new RuntimeException(e11);
        }
    }

    public static zzcs<zzbf> zzf(Context context) {
        String str = Build.TYPE;
        String str2 = Build.TAGS;
        boolean z11 = false;
        if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
            z11 = true;
        }
        if (!z11) {
            return zzcs.zzby();
        }
        if (zzas.zzt() && !context.isDeviceProtectedStorage()) {
            context = context.createDeviceProtectedStorageContext();
        }
        zzcs<File> zzcsVarZzg = zzg(context);
        return zzcsVarZzg.isPresent() ? zzcs.zzc(zza(zzcsVarZzg.get())) : zzcs.zzby();
    }

    private static zzcs<File> zzg(Context context) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? zzcs.zzc(file) : zzcs.zzby();
        } catch (RuntimeException e11) {
            Log.e("HermeticFileOverrides", "no data dir", e11);
            return zzcs.zzby();
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
