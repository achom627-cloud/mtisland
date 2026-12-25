package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s27 {
    public static final void a(e27 e27Var) {
        e27Var.getClass();
        if ((e27Var instanceof e27 ? e27Var : null) != null) {
            return;
        }
        e83.x(m26.a(e27Var.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
    }

    public static void b(StringBuilder sb, Object obj, z83 z83Var) {
        if (z83Var != null) {
            sb.append((CharSequence) z83Var.n(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static final d27 c(v82 v82Var) {
        v82Var.getClass();
        d27 d27Var = v82Var instanceof d27 ? (d27) v82Var : null;
        if (d27Var != null) {
            return d27Var;
        }
        e83.x(m26.a(v82Var.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    public static final lu4 d(lu4 lu4Var, float f, long j, mo6 mo6Var) {
        return lu4Var.c(new v50(f, new ex6(j), mo6Var));
    }

    public static String e(String str) {
        int i = 1;
        return nl6.e(new y77(new cf1(i, str), new bq5("    ", 6), i), "\n");
    }

    public static final long f(float f, long j) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    public static String g(String str) {
        Comparable comparable;
        List listK = r27.K(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (!r27.G((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!n58.d(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listK.size();
        int size2 = listK.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listK) {
            int i3 = i + 1;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            String str3 = (String) obj3;
            String strY = ((i == 0 || i == size2) && r27.G(str3)) ? null : r27.y(str3, iIntValue);
            if (strY != null) {
                arrayList3.add(strY);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        df1.N(arrayList3, sb, "\n", null, 124);
        return sb.toString();
    }

    public static String h(String str) {
        if (r27.G("|")) {
            ev2.o("marginPrefix must be non-blank string.");
            return null;
        }
        List listK = r27.K(str);
        int length = str.length();
        listK.size();
        int size = listK.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listK) {
            int i2 = i + 1;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && r27.G(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!n58.d(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && y27.s(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        df1.N(arrayList, sb, "\n", null, 124);
        return sb.toString();
    }
}
