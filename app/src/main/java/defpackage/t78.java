package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t78 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i, String str, Object obj) {
        byte[] bArr;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        c(i, sb);
        int i2 = 0;
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append('_');
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            String string = (String) obj;
            String[] strArr = d88.a;
            int length = string.length();
            StringBuilder sb3 = null;
            int i4 = 0;
            while (i2 < length) {
                char cCharAt2 = string.charAt(i2);
                if (cCharAt2 > 127) {
                    string = d88.a(string.getBytes(StandardCharsets.UTF_8));
                    sb.append(string);
                    sb.append('\"');
                    return;
                }
                int i5 = i2 + 1;
                String str2 = d88.a[cCharAt2];
                if (str2 != null) {
                    if (sb3 == null) {
                        sb3 = new StringBuilder(length + 16);
                    }
                    if (i4 < i2) {
                        sb3.append((CharSequence) string, i4, i2);
                    }
                    sb3.append(str2);
                    i4 = i5;
                }
                i2 = i5;
            }
            if (sb3 != null) {
                if (i4 < length) {
                    sb3.append((CharSequence) string, i4, length);
                }
                string = sb3.toString();
            }
            sb.append(string);
            sb.append('\"');
            return;
        }
        if (obj instanceof l68) {
            sb.append(": \"");
            l68 l68Var = (l68) obj;
            String[] strArr2 = d88.a;
            int iB = l68Var.b();
            if (iB == 0) {
                bArr = i78.a;
            } else {
                byte[] bArr2 = new byte[iB];
                l68Var.e(iB, bArr2);
                bArr = bArr2;
            }
            sb.append(d88.a(bArr));
            sb.append('\"');
            return;
        }
        if (obj instanceof f78) {
            sb.append(" {");
            b((f78) obj, sb, i + 2);
            sb.append('\n');
            c(i, sb);
            sb.append('}');
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i6 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i6, "key", entry.getKey());
        a(sb, i6, "value", entry.getValue());
        sb.append('\n');
        c(i, sb);
        sb.append('}');
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180  */
    public static void b(f78 f78Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = f78Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i, strSubstring.substring(0, strSubstring.length() - 4), f78.f(method2, f78Var, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i, strSubstring.substring(0, strSubstring.length() - 3), f78.f(method, f78Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objF = f78.f(method4, f78Var, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) f78.f(method5, f78Var, new Object[0])).booleanValue();
                    } else if (objF instanceof Boolean) {
                        if (((Boolean) objF).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objF instanceof Integer) {
                        if (((Integer) objF).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objF instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objF).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objF instanceof Double)) {
                        if (objF instanceof String) {
                            zEquals = objF.equals("");
                        } else if (objF instanceof l68) {
                            zEquals = objF.equals(l68.V);
                        } else if (!(objF instanceof h68) ? !((objF instanceof Enum) && ((Enum) objF).ordinal() == 0) : objF != ((f78) ((f78) ((h68) objF)).h(6, null))) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objF).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        a(sb, i, strSubstring, objF);
                    }
                }
            }
            i2 = i3;
        }
        if (f78Var instanceof b78) {
            Iterator itC = ((b78) f78Var).zzb.c();
            if (itC.hasNext()) {
                ((Map.Entry) itC.next()).getKey().getClass();
                e83.s();
                return;
            }
        }
        f88 f88Var = f78Var.zzc;
        if (f88Var != null) {
            for (int i5 = 0; i5 < f88Var.a; i5++) {
                a(sb, i, String.valueOf(f88Var.b[i5] >>> 3), f88Var.c[i5]);
            }
        }
    }

    public static void c(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(a, 0, i2);
            i -= i2;
        }
    }
}
