package com.tplink.hellotp.model;

import android.content.Context;
import android.text.TextUtils;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.a;
import org.json.b;

/* JADX INFO: loaded from: classes3.dex */
public class OnboardingParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f21682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[][] f21686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[][] f21687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f21688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f21689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<String> f21691j;

    public OnboardingParser(Context context, String str) {
        this.f21682a = context;
        e(str);
    }

    private byte a(int i11, String str) {
        byte[] bArrB = b(str.getBytes());
        String str2 = this.f21683b + ".";
        this.f21691j.add(str2 + i11 + ".0." + bArrB.length);
        int i12 = 0;
        while (i12 < bArrB.length) {
            byte b11 = bArrB[i12];
            List<String> list = this.f21691j;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(i11);
            sb2.append(".");
            i12++;
            sb2.append(i12);
            sb2.append(".");
            sb2.append(b11 & 255);
            list.add(sb2.toString());
        }
        Byte bValueOf = Byte.valueOf(bArrB[0]);
        for (int i13 = 1; i13 < bArrB.length; i13++) {
            bValueOf = Byte.valueOf((byte) (bValueOf.byteValue() ^ bArrB[i13]));
        }
        return bValueOf.byteValue();
    }

    private byte[] b(byte[] bArr) {
        byte b11 = -85;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            b11 = (byte) (b11 ^ bArr[i11]);
            bArr[i11] = b11;
        }
        return bArr;
    }

    private String c(String str) {
        try {
            InputStream inputStreamOpen = this.f21682a.getAssets().open(str);
            int iAvailable = inputStreamOpen.available();
            if (iAvailable <= 0) {
                return null;
            }
            byte[] bArr = new byte[iAvailable];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, "UTF-8");
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private void e(String str) {
        try {
            b bVar = new b(c(str));
            b bVar2 = (b) bVar.get(RtspHeaders.Values.MULTICAST);
            this.f21683b = bVar2.get("block").toString();
            this.f21684c = Integer.parseInt(bVar2.get("2g_packets").toString());
            String strOptString = bVar2.optString("5g_packets");
            if (!TextUtils.isEmpty(strOptString)) {
                this.f21685d = Integer.parseInt(strOptString);
            }
            this.f21688g = Integer.parseInt(bVar2.get(RtspHeaders.Values.PORT).toString());
            a jSONArray = bVar2.getJSONArray("payload");
            this.f21686e = (String[][]) Array.newInstance((Class<?>) String.class, jSONArray.g(), 2);
            for (int i11 = 0; i11 < jSONArray.g(); i11++) {
                b bVar3 = (b) jSONArray.a(i11);
                this.f21686e[i11][0] = bVar3.get("element").toString();
                this.f21686e[i11][1] = bVar3.get("type").toString();
            }
            b jSONObject = bVar2.getJSONObject("payload_int_mapping");
            this.f21687f = new String[jSONObject.length()][];
            Iterator itKeys = jSONObject.keys();
            int i12 = 0;
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                a jSONArray2 = jSONObject.getJSONArray(str2);
                this.f21687f[i12] = new String[jSONArray2.g() + 1];
                this.f21687f[i12][0] = str2;
                int i13 = 0;
                while (i13 < jSONArray2.g()) {
                    int i14 = i13 + 1;
                    this.f21687f[i12][i14] = jSONArray2.a(i13).toString();
                    i13 = i14;
                }
                i12++;
            }
            this.f21689h = Double.parseDouble(bVar.get("gap").toString());
            this.f21690i = Integer.parseInt(bVar.get("repeat").toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public List<String> d(b bVar, WirelessBand wirelessBand) {
        this.f21691j = new ArrayList();
        byte bA = a(73, bVar.optString("ssid"));
        if (TextUtils.isEmpty(bVar.optString("passphrase"))) {
            this.f21691j.add(this.f21683b + ".74.0.0");
        } else {
            bA = (byte) (bA ^ a(74, bVar.optString("passphrase")));
        }
        this.f21691j.add(this.f21683b + ".75.0.0");
        String string = Integer.toString(Integer.parseInt(bVar.optString(RtspHeaders.Values.PORT)), 16);
        int i11 = Integer.parseInt(string.substring(0, 2), 16);
        int i12 = Integer.parseInt(string.substring(2, 4), 16);
        this.f21691j.add(this.f21683b + ".70." + Integer.parseInt(string.substring(0, 2), 16) + "." + Integer.parseInt(string.substring(2, 4), 16));
        byte b11 = (byte) (((byte) (bA ^ i11)) ^ i12);
        String strOptString = bVar.optString("ip_address");
        int iIndexOf = strOptString.indexOf(".");
        int i13 = iIndexOf + 1;
        int iIndexOf2 = strOptString.indexOf(".", i13);
        int i14 = iIndexOf2 + 1;
        int iIndexOf3 = strOptString.indexOf(".", i14);
        this.f21691j.add(this.f21683b + ".71." + strOptString.substring(0, iIndexOf2));
        this.f21691j.add(this.f21683b + ".72" + strOptString.substring(iIndexOf2));
        byte b12 = (byte) (Integer.parseInt(strOptString.substring(iIndexOf3 + 1)) ^ ((byte) (((byte) (((byte) (b11 ^ Integer.parseInt(strOptString.substring(0, iIndexOf)))) ^ Integer.parseInt(strOptString.substring(i13, iIndexOf2)))) ^ Integer.parseInt(strOptString.substring(i14, iIndexOf3)))));
        this.f21691j.add(this.f21683b + ".80.0." + (b12 & 255));
        return this.f21691j;
    }

    public int getPort() {
        return this.f21688g;
    }

    public double getSendDelay() {
        return this.f21689h;
    }

    public int getSendRepeat() {
        return this.f21690i;
    }
}
