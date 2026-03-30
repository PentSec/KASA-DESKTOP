package com.google.android.gms.internal.measurement;

import io.netty.util.internal.StringUtil;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzle {
    static String zza(zzlc zzlcVar, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zzd(zzlcVar, sb2, 0);
        return sb2.toString();
    }

    static final void zzb(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            sb2.append(' ');
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(zzlz.zza(zzix.zzm((String) obj)));
            sb2.append(StringUtil.DOUBLE_QUOTE);
            return;
        }
        if (obj instanceof zzix) {
            sb2.append(": \"");
            sb2.append(zzlz.zza((zzix) obj));
            sb2.append(StringUtil.DOUBLE_QUOTE);
            return;
        }
        if (obj instanceof zzjx) {
            sb2.append(" {");
            zzd((zzjx) obj, sb2, i11 + 2);
            sb2.append("\n");
            while (i12 < i11) {
                sb2.append(' ');
                i12++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i14 = i11 + 2;
        zzb(sb2, i14, "key", entry.getKey());
        zzb(sb2, i14, "value", entry.getValue());
        sb2.append("\n");
        while (i12 < i11) {
            sb2.append(' ');
            i12++;
        }
        sb2.append("}");
    }

    private static final String zzc(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    private static void zzd(zzlc zzlcVar, StringBuilder sb2, int i11) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : zzlcVar.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strValueOf = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf2 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 4));
                String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    zzb(sb2, i11, zzc(strConcat), zzjx.zzbE(method2, zzlcVar, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strValueOf3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf4 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 3));
                String strConcat2 = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    zzb(sb2, i11, zzc(strConcat2), zzjx.zzbE(method3, zzlcVar, new Object[0]));
                }
            }
            if (((Method) map2.get(strSubstring.length() != 0 ? "set".concat(strSubstring) : new String("set"))) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    String strValueOf5 = String.valueOf(strSubstring.substring(0, strSubstring.length() - 5));
                    if (!map.containsKey(strValueOf5.length() != 0 ? "get".concat(strValueOf5) : new String("get"))) {
                    }
                }
                String strValueOf6 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf7 = String.valueOf(strSubstring.substring(1));
                String strConcat3 = strValueOf7.length() != 0 ? strValueOf6.concat(strValueOf7) : new String(strValueOf6);
                Method method4 = (Method) map.get(strSubstring.length() != 0 ? "get".concat(strSubstring) : new String("get"));
                Method method5 = (Method) map.get(strSubstring.length() != 0 ? "has".concat(strSubstring) : new String("has"));
                if (method4 != null) {
                    Object objZzbE = zzjx.zzbE(method4, zzlcVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzbE instanceof Boolean) {
                            if (((Boolean) objZzbE).booleanValue()) {
                                zzb(sb2, i11, zzc(strConcat3), objZzbE);
                            }
                        } else if (objZzbE instanceof Integer) {
                            if (((Integer) objZzbE).intValue() != 0) {
                                zzb(sb2, i11, zzc(strConcat3), objZzbE);
                            }
                        } else if (objZzbE instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzbE).floatValue()) != 0) {
                                zzb(sb2, i11, zzc(strConcat3), objZzbE);
                            }
                        } else if (!(objZzbE instanceof Double)) {
                            if (objZzbE instanceof String) {
                                zEquals = objZzbE.equals("");
                            } else if (objZzbE instanceof zzix) {
                                zEquals = objZzbE.equals(zzix.zzb);
                            } else if (objZzbE instanceof zzlc) {
                                if (objZzbE != ((zzlc) objZzbE).zzbL()) {
                                    zzb(sb2, i11, zzc(strConcat3), objZzbE);
                                }
                            } else if (!(objZzbE instanceof Enum) || ((Enum) objZzbE).ordinal() != 0) {
                                zzb(sb2, i11, zzc(strConcat3), objZzbE);
                            }
                            if (!zEquals) {
                                zzb(sb2, i11, zzc(strConcat3), objZzbE);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzbE).doubleValue()) != 0) {
                            zzb(sb2, i11, zzc(strConcat3), objZzbE);
                        }
                    } else if (((Boolean) zzjx.zzbE(method5, zzlcVar, new Object[0])).booleanValue()) {
                        zzb(sb2, i11, zzc(strConcat3), objZzbE);
                    }
                }
            }
        }
        if (zzlcVar instanceof zzju) {
            throw null;
        }
        zzmc zzmcVar = ((zzjx) zzlcVar).zzc;
        if (zzmcVar != null) {
            zzmcVar.zzg(sb2, i11);
        }
    }
}
