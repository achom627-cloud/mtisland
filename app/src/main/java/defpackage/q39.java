package defpackage;

import android.content.res.Resources;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q39 {
    public static final ij1 a = new ij1(-102046180, false, new yj1(12));
    public static kt3 b;

    public static final pd4 a(dm1 dm1Var) {
        pd4 pd4VarG = qz8.g();
        pd4VarG.add(jq3.V);
        if (taa.g(dm1Var.c)) {
            pd4VarG.add(jq3.W);
        }
        if (f(dm1Var)) {
            pd4VarG.add(jq3.X);
        }
        return qz8.f(pd4VarG);
    }

    public static final jq3 b(dm1 dm1Var) {
        pd4 pd4VarA = a(dm1Var);
        jq3 jq3Var = dm1Var.j;
        if (jq3Var != null && pd4VarA.contains(jq3Var)) {
            return jq3Var;
        }
        jq3 jq3Var2 = jq3.W;
        return pd4VarA.contains(jq3Var2) ? jq3Var2 : jq3.V;
    }

    public static final long c(List list) {
        Object next;
        Object next2;
        list.getClass();
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((dm1) next).l);
        dm1 dm1Var = (dm1) next;
        if (dm1Var != null) {
            return dm1Var.a;
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((dm1) next2).a != 0);
        dm1 dm1Var2 = (dm1) next2;
        if (dm1Var2 != null) {
            return dm1Var2.a;
        }
        dm1 dm1Var3 = (dm1) df1.H(list);
        Long lValueOf = dm1Var3 != null ? Long.valueOf(dm1Var3.a) : null;
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    public static final ArrayList d(long j, List list) {
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dm1 dm1Var = (dm1) it.next();
            arrayList.add(dm1.a(dm1Var, 0L, null, null, null, null, null, dm1Var.a == j, 2047));
        }
        return arrayList;
    }

    public static final float e(jq3 jq3Var, float f) {
        jq3Var.getClass();
        if (jq3Var == jq3.V) {
            return 0.0f;
        }
        return xu9.b(f, 0.3f, 1.3f);
    }

    public static final boolean f(dm1 dm1Var) {
        boolean zBooleanValue;
        iu0 iu0Var;
        iu0 iu0Var2 = dm1Var.c;
        Boolean bool = dm1Var.g;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = !taa.h(iu0Var2);
        }
        if (zBooleanValue) {
            iu0Var2.getClass();
            int iOrdinal = iu0Var2.ordinal();
            if (iOrdinal != 0) {
                iu0Var = iOrdinal != 5 ? null : iu0.a0;
            } else {
                iu0Var = iu0.V;
            }
            if (iu0Var != null || taa.h(iu0Var2)) {
                return true;
            }
        }
        return false;
    }

    public static final kt3 g() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.WbIridescent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(6.0f, 15.0f, 12.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-3.95f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.h(6.0f, 9.05f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.h(5.0f, 14.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        kq5.u(bj5VarV, 11.0f, 2.0f, 1.05f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 0.95f, 1.0f, 0.95f);
        bj5VarV.m(1.0f, -0.4f, 1.0f, -0.95f);
        bj5VarV.h(13.0f, 2.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.m(-1.0f, 0.45f, -1.0f, 1.0f);
        kq5.C(bj5VarV, 18.34f, 4.3f, -0.38f, 0.38f);
        bj5VarV.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarV.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarV.i(0.38f, -0.38f);
        bj5VarV.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarV.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        kq5.u(bj5VarV, 13.0f, 22.0f, -0.96f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.h(11.0f, 22.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.m(1.0f, -0.45f, 1.0f, -1.0f);
        kq5.C(bj5VarV, 19.74f, 18.39f, -0.39f, -0.39f);
        bj5VarV.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarV.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarV.i(0.38f, 0.39f);
        bj5VarV.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarV.i(0.01f, -0.01f);
        bj5VarV.e(0.39f, -0.38f, 0.39f, -1.02f, 0.0f, -1.4f);
        kq5.C(bj5VarV, 4.25f, 5.71f, 0.39f, 0.39f);
        bj5VarV.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarV.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarV.i(-0.39f, -0.39f);
        bj5VarV.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarV.e(-0.38f, 0.39f, -0.38f, 1.03f, 0.0f, 1.41f);
        kq5.C(bj5VarV, 5.67f, 19.79f, 0.38f, -0.38f);
        bj5VarV.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarV.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarV.i(-0.38f, 0.38f);
        bj5VarV.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarV.e(0.38f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final boolean h(long j, List list) {
        return l(j, list) == c(list);
    }

    public static final String i(Resources resources, x25 x25Var) {
        resources.getClass();
        x25Var.getClass();
        List listL = x25Var == x25.U ? qz8.l(Integer.valueOf(R.string.net_speed_kbit), Integer.valueOf(R.string.net_speed_mbit), Integer.valueOf(R.string.net_speed_gbit)) : qz8.l(Integer.valueOf(R.string.net_speed_kbyte), Integer.valueOf(R.string.net_speed_mbyte), Integer.valueOf(R.string.net_speed_gbyte));
        ArrayList arrayList = new ArrayList(ye1.r(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(resources.getString(((Number) it.next()).intValue()));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            e83.b();
            return null;
        }
        Object next = it2.next();
        if (it2.hasNext()) {
            int length = ((String) next).length();
            do {
                Object next2 = it2.next();
                int length2 = ((String) next2).length();
                if (length < length2) {
                    next = next2;
                    length = length2;
                }
            } while (it2.hasNext());
        }
        return "000 " + next;
    }

    public static final w25 j(long j, x25 x25Var, boolean z) {
        double d;
        ch5 ch5Var;
        String strValueOf;
        x25Var.getClass();
        int iOrdinal = x25Var.ordinal();
        if (iOrdinal == 0) {
            d = j * 8.0d;
        } else {
            if (iOrdinal != 1) {
                ev2.m();
                return null;
            }
            d = j;
        }
        double d2 = d / 1000000.0d;
        x25 x25Var2 = x25.U;
        if (d2 >= 1000.0d) {
            ch5Var = new ch5(Double.valueOf(d2 / 1000.0d), Integer.valueOf(x25Var == x25Var2 ? R.string.net_speed_gbit : R.string.net_speed_gbyte));
        } else if (d2 >= 1.0d || !z) {
            ch5Var = new ch5(Double.valueOf(d2), Integer.valueOf(x25Var == x25Var2 ? R.string.net_speed_mbit : R.string.net_speed_mbyte));
        } else {
            ch5Var = new ch5(Double.valueOf(d2 * 1000.0d), Integer.valueOf(x25Var == x25Var2 ? R.string.net_speed_kbit : R.string.net_speed_kbyte));
        }
        double dDoubleValue = ((Number) ch5Var.U).doubleValue();
        int iIntValue = ((Number) ch5Var.V).intValue();
        if (dDoubleValue < 10.0d) {
            strValueOf = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
        } else {
            int i = (int) dDoubleValue;
            if (i > 999) {
                i = 999;
            }
            strValueOf = String.valueOf(i);
        }
        return new w25(strValueOf, iIntValue);
    }

    public static final jq3 k(dm1 dm1Var, jq3 jq3Var) {
        jq3Var.getClass();
        return (jq3Var == jq3.U || !a(dm1Var).contains(jq3Var)) ? b(dm1Var) : jq3Var;
    }

    public static final long l(long j, List list) {
        list.getClass();
        if (j != -1 && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((dm1) it.next()).a == j) {
                    return j;
                }
            }
        }
        return c(list);
    }

    public static final ch2 m(dm1 dm1Var) {
        ch2 ch2Var = dm1Var.h;
        if (ch2Var != null) {
            return ch2Var;
        }
        if (taa.h(dm1Var.c)) {
            return null;
        }
        return new ch2(20.0f);
    }

    public static final dm1 n(dm1 dm1Var, jq3 jq3Var) {
        iu0 iu0Var;
        jq3Var.getClass();
        if (k(dm1Var, jq3Var) == jq3.X && f(dm1Var)) {
            iu0 iu0Var2 = dm1Var.c;
            iu0Var2.getClass();
            int iOrdinal = iu0Var2.ordinal();
            if (iOrdinal != 0) {
                iu0Var = iOrdinal != 5 ? null : iu0.a0;
            } else {
                iu0Var = iu0.V;
            }
            iu0 iu0Var3 = iu0Var;
            if (iu0Var3 != null) {
                return dm1.a(dm1Var, 0L, iu0Var3, null, null, null, null, false, 4091);
            }
        }
        return dm1Var;
    }
}
