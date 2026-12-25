package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hz9 {
    public static kt3 a;

    public static final void a(a01 a01Var, a01 a01Var2, ht0 ht0Var, float f, ra3 ra3Var, int i) {
        int i2;
        ht0 ht0Var2;
        ra3 ra3Var2;
        ht0Var.getClass();
        ra3Var.c0(552142401);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            ht0Var2 = ht0Var;
            ra3Var2 = ra3Var;
            r19.a(ht0Var2, a01Var.e, a01Var2.e, i29.c(679769458, new t03(a01Var, ht0Var, f), ra3Var), i29.c(562132689, new t03(f, a01Var2, ht0Var), ra3Var), ra3Var2, 27648 | ((i2 >> 6) & 14));
        } else {
            ht0Var2 = ht0Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new u03(a01Var, a01Var2, ht0Var2, f, i);
        }
    }

    public static final void b(fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        int i2;
        oy4 oy4VarC;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(-1014059605);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 32 : 16;
        }
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            boolean zD = j89.d(ra3Var);
            if (fr0Var.a.c == x31.Z) {
                ra3Var.a0(446307387);
                oy4VarC = a5a.c(qx0Var.l0, ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(446308827);
                oy4VarC = a5a.c(qx0Var.j0, ra3Var);
                ra3Var.p(false);
            }
            a(fr0Var.b(context, zD, pg1Var), fr0Var.c(context, zD, pg1Var), ht0Var, ((Number) oy4VarC.getValue()).floatValue(), ra3Var, (i2 << 3) & 896);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd1(fr0Var, ht0Var, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[RETURN] */
    public static final int c(s96 s96Var, String str) {
        s96Var.getClass();
        int columnCount = s96Var.getColumnCount();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(s96Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strI = uq1.i('`', "`", str);
        int columnCount2 = s96Var.getColumnCount();
        while (i < columnCount2) {
            if (strI.equals(s96Var.getColumnName(i))) {
                if (i >= 0) {
                    return i;
                }
                return -1;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.AccountCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(7.35f, 18.5f);
        bj5VarI.d(8.66f, 17.56f, 10.26f, 17.0f, 12.0f, 17.0f);
        bj5VarI.m(3.34f, 0.56f, 4.65f, 1.5f);
        bj5VarI.d(15.34f, 19.44f, 13.74f, 20.0f, 12.0f, 20.0f);
        bj5VarI.l(8.66f, 19.44f, 7.35f, 18.5f);
        hi0.y(bj5VarI, 18.14f, 17.12f, 18.14f, 17.12f);
        bj5VarI.d(16.45f, 15.8f, 14.32f, 15.0f, 12.0f, 15.0f);
        bj5VarI.m(-4.45f, 0.8f, -6.14f, 2.12f);
        bj5VarI.i(0.0f, 0.0f);
        bj5VarI.d(4.7f, 15.73f, 4.0f, 13.95f, 4.0f, 12.0f);
        bj5VarI.e(0.0f, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.d(20.0f, 13.95f, 19.3f, 15.73f, 18.14f, 17.12f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarI2 = j33.i(12.0f, 6.0f);
        bj5VarI2.e(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        bj5VarI2.l(10.07f, 13.0f, 12.0f, 13.0f);
        bj5VarI2.m(3.5f, -1.57f, 3.5f, -3.5f);
        bj5VarI2.l(13.93f, 6.0f, 12.0f, 6.0f);
        bj5VarI2.c();
        bj5VarI2.j(12.0f, 11.0f);
        bj5VarI2.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI2.l(11.17f, 8.0f, 12.0f, 8.0f);
        bj5VarI2.m(1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI2.l(12.83f, 11.0f, 12.0f, 11.0f);
        bj5VarI2.c();
        jt3.a(jt3Var, bj5VarI2.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final int e(s96 s96Var, String str) {
        s96Var.getClass();
        int iC = c(s96Var, str);
        if (iC >= 0) {
            return iC;
        }
        int columnCount = s96Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(s96Var.getColumnName(i));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + df1.O(arrayList, null, null, null, null, 63) + ']');
    }
}
