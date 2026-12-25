package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n09 {
    public static final ij1 a = new ij1(1137781027, false, new lj1(18));
    public static kt3 b;

    public static final int a(int i, List list) {
        int i2;
        byte b2;
        int i3 = ((uh5) df1.P(list)).c;
        if (i > ((uh5) df1.P(list)).c) {
            wv3.a("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            uh5 uh5Var = (uh5) list.get(i2);
            if (uh5Var.b > i) {
                b2 = 1;
            } else {
                b2 = uh5Var.c <= i ? (byte) -1 : (byte) 0;
            }
            if (b2 >= 0) {
                if (b2 <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        int size2 = list.size();
        String strA = je4.a(list, null, new ib4(16), 31);
        StringBuilder sbN = hi0.n(i2, size2, "Found paragraph index ", " should be in range [0, ", ").\nDebug info: index=");
        sbN.append(i);
        sbN.append(", paragraphs=[");
        sbN.append(strA);
        sbN.append("]");
        wv3.a(sbN.toString());
        return i2;
    }

    public static final int b(int i, List list) {
        byte b2;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            uh5 uh5Var = (uh5) list.get(i3);
            if (uh5Var.d > i) {
                b2 = 1;
            } else {
                b2 = uh5Var.e <= i ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int c(ArrayList arrayList, float f) {
        byte b2;
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((uh5) df1.P(arrayList)).g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            uh5 uh5Var = (uh5) arrayList.get(i2);
            if (uh5Var.f > f) {
                b2 = 1;
            } else {
                b2 = uh5Var.g <= f ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i = i2 + 1;
            } else {
                if (b2 <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void d(ArrayList arrayList, long j, z83 z83Var) {
        int size = arrayList.size();
        for (int iA = a(ad7.f(j), arrayList); iA < size; iA++) {
            uh5 uh5Var = (uh5) arrayList.get(iA);
            if (uh5Var.b >= ad7.e(j)) {
                return;
            }
            if (uh5Var.b != uh5Var.c) {
                z83Var.n(uh5Var);
            }
        }
    }

    public static final kt3 e() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ViewSidebar", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(15.0f, 20.0f, 3.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarJ.g(12.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarJ.o(14.0f);
        bj5VarJ.d(16.0f, 19.55f, 15.55f, 20.0f, 15.0f, 20.0f);
        hi0.t(bj5VarJ, 19.0f, 8.0f, 2.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarJ.g(-2.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarJ.o(2.0f);
        bj5VarJ.d(18.0f, 7.55f, 18.45f, 8.0f, 19.0f, 8.0f);
        hi0.t(bj5VarJ, 19.0f, 20.0f, 2.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarJ.o(-2.0f);
        bj5VarJ.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarJ.g(-2.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarJ.o(2.0f);
        bj5VarJ.d(18.0f, 19.55f, 18.45f, 20.0f, 19.0f, 20.0f);
        hi0.t(bj5VarJ, 19.0f, 14.0f, 2.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarJ.o(-2.0f);
        bj5VarJ.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarJ.g(-2.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarJ.o(2.0f);
        bj5VarJ.d(18.0f, 13.55f, 18.45f, 14.0f, 19.0f, 14.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final List f(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(df1.F(list));
        }
        return kr2.U;
    }

    public static final Map g(Map map) {
        int size = map.size();
        if (size == 0) {
            return lr2.U;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) df1.E(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
