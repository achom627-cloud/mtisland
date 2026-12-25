package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oo5 {
    public static final Set d = bt.K(new zm5[]{zm5.V, zm5.W, zm5.X, zm5.Y});
    public static final List e;
    public static final List f;
    public static final qr2 g;
    public static final qr2 h;
    public static final List i;
    public static final List j;
    public final rz5 a = rz5.U;
    public final ArrayList b;
    public final ArrayList c;

    static {
        er3 er3Var = er3.W;
        er3 er3Var2 = er3.o0;
        er3 er3Var3 = er3.Z;
        e = qz8.l(er3Var, er3Var2, er3Var3);
        f = qz8.l(er3Var, er3.X, er3Var3, er3.a0, er3.c0, er3.h0, er3.i0, er3.n0, er3Var2, er3.q0, er3.r0, er3.s0, er3.t0, er3.v0);
        qr2 qr2Var = qr2.U;
        g = qr2Var;
        h = qr2Var;
        mo5 mo5Var = mo5.V;
        ch5 ch5Var = new ch5(mo5Var, 4);
        mo5 mo5Var2 = mo5.a0;
        ch5 ch5Var2 = new ch5(mo5Var2, 3);
        mo5 mo5Var3 = mo5.d0;
        ch5 ch5Var3 = new ch5(mo5Var3, 3);
        mo5 mo5Var4 = mo5.Z;
        ch5 ch5Var4 = new ch5(mo5Var4, 3);
        mo5 mo5Var5 = mo5.b0;
        ch5 ch5Var5 = new ch5(mo5Var5, 1);
        mo5 mo5Var6 = mo5.c0;
        i = qz8.l(ch5Var, ch5Var2, ch5Var3, ch5Var4, ch5Var5, new ch5(mo5Var6, 1));
        j = qz8.l(new ch5(mo5Var, 4), new ch5(mo5.X, 3), new ch5(mo5Var3, 2), new ch5(mo5Var4, 1), new ch5(mo5Var2, 1), new ch5(mo5.Y, 1), new ch5(mo5Var5, 1), new ch5(mo5Var6, 1));
    }

    public oo5() {
        ArrayList arrayList = new ArrayList();
        List list = f;
        for (Object obj : list) {
            g.getClass();
            arrayList.add(obj);
        }
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            h.getClass();
            arrayList2.add(obj2);
        }
        this.c = arrayList2;
    }

    public final boolean a(float f2) {
        return this.a.c() < f2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    public final k21 b(k21 k21Var, no5 no5Var) {
        er3 er3Var;
        zm5 zm5Var;
        ch5 ch5Var;
        boolean z = no5Var.a;
        boolean zA = a(0.4f);
        er3 er3Var2 = er3.U;
        rz5 rz5Var = this.a;
        er3 er3Var3 = zA ? er3Var2 : (er3) df1.W(this.b, rz5Var);
        if (a(0.2f)) {
            er3Var = er3Var2;
        } else {
            float fC = rz5Var.c();
            ArrayList arrayList = this.c;
            if (er3Var3 != er3Var2 && fC < 0.35f && arrayList.contains(er3Var3)) {
                er3Var = er3Var3;
            } else if (fC < 0.6f) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : e) {
                    if (arrayList.contains((er3) obj)) {
                        arrayList2.add(obj);
                    }
                }
                er3Var = (er3) df1.X(arrayList2, rz5Var);
                if (er3Var == null) {
                    er3Var = (er3) df1.W(arrayList, rz5Var);
                }
            } else {
                er3Var = (er3) df1.W(arrayList, rz5Var);
            }
        }
        boolean z2 = er3Var3 != er3Var2;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : zm5.e0) {
            zm5 zm5Var2 = (zm5) obj2;
            if (zm5Var2 != zm5.c0 || z) {
                if (((Boolean) no5Var.c.k(zm5Var2, Boolean.TRUE)).booleanValue()) {
                    arrayList3.add(obj2);
                }
            }
        }
        zm5 zm5Var3 = zm5.U;
        if (z2 || !a(0.8f)) {
            zm5Var = (zm5) df1.X(arrayList3, rz5Var);
            if (zm5Var == null) {
                zm5Var = zm5Var3;
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                if (d.contains((zm5) obj3)) {
                    arrayList4.add(obj3);
                }
            }
            zm5Var = (zm5) df1.X(arrayList4, rz5Var);
            if (zm5Var == null) {
                zm5Var = (zm5) df1.X(arrayList3, rz5Var);
                if (zm5Var == null) {
                    zm5Var = zm5Var3;
                }
            }
        }
        Float fValueOf = Float.valueOf(0.0f);
        switch (zm5Var.ordinal()) {
            case 0:
                ch5Var = new ch5(Float.valueOf(1.0f), fValueOf);
                break;
            case 1:
            case 2:
                ch5Var = new ch5(Float.valueOf(c(0.2f, 0.5f)), Float.valueOf(c(0.0f, 0.7f)));
                break;
            case 3:
            case 4:
                ch5Var = new ch5(Float.valueOf(c(0.3f, 0.7f)), Float.valueOf(c(0.0f, 0.7f)));
                break;
            case 5:
                ch5Var = new ch5(Float.valueOf(c(0.3f, 0.8f)), Float.valueOf(c(0.0f, 0.3f)));
                break;
            case 6:
                ch5Var = new ch5(Float.valueOf(c(0.3f, 0.7f)), Float.valueOf(c(0.0f, 0.2f)));
                break;
            case 7:
                ch5Var = new ch5(Float.valueOf(c(0.3f, 0.7f)), fValueOf);
                break;
            case 8:
                ch5Var = new ch5(Float.valueOf(c(0.8f, 1.0f)), Float.valueOf(c(0.0f, 0.1f)));
                break;
            default:
                ev2.m();
                return null;
        }
        float fFloatValue = ((Number) ch5Var.U).floatValue();
        float fFloatValue2 = ((Number) ch5Var.V).floatValue();
        mo5 mo5Var = mo5.V;
        mo5 mo5VarD = (zm5Var == zm5Var3 || !z) ? mo5Var : d(i);
        mo5 mo5VarD2 = z ? d(j) : mo5Var;
        mo5 mo5Var2 = z2 ? mo5VarD2 : mo5Var;
        mo5 mo5Var3 = mo5.W;
        mo5 mo5Var4 = mo5.X;
        boolean z3 = mo5Var2 == mo5Var3 || mo5Var2 == mo5Var4;
        if (z && a(0.5f)) {
            int iOrdinal = mo5VarD2.ordinal();
            if (iOrdinal == 1 || iOrdinal == 2) {
                mo5Var = mo5Var4;
            } else if (iOrdinal == 3 || iOrdinal == 4) {
                mo5Var = mo5.Z;
            } else if (iOrdinal == 5) {
                mo5Var = mo5.a0;
            } else if (iOrdinal != 8) {
                int iOrdinal2 = mo5VarD.ordinal();
                if (iOrdinal2 == 4 || iOrdinal2 == 5 || iOrdinal2 == 8) {
                    mo5Var = mo5VarD;
                }
            } else {
                mo5Var = mo5.d0;
            }
        }
        ArrayList arrayList5 = new ArrayList();
        ft2 ft2Var = dn5.g0;
        ft2Var.getClass();
        er3 er3Var4 = er3Var3;
        boolean z4 = z2;
        i0 i0Var = new i0(0, ft2Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            i0 i0Var2 = i0Var;
            zm5 zm5Var4 = zm5Var;
            if (((Boolean) no5Var.d.k((dn5) next, Boolean.TRUE)).booleanValue()) {
                arrayList5.add(next);
            }
            i0Var = i0Var2;
            zm5Var = zm5Var4;
        }
        zm5 zm5Var5 = zm5Var;
        ArrayList arrayList6 = new ArrayList();
        ft2 ft2Var2 = cn5.Z;
        ft2Var2.getClass();
        i0 i0Var3 = new i0(0, ft2Var2);
        while (i0Var3.hasNext()) {
            Object next2 = i0Var3.next();
            i0 i0Var4 = i0Var3;
            er3 er3Var5 = er3Var;
            if (((Boolean) no5Var.e.k((cn5) next2, Boolean.TRUE)).booleanValue()) {
                arrayList6.add(next2);
            }
            i0Var3 = i0Var4;
            er3Var = er3Var5;
        }
        er3 er3Var6 = er3Var;
        ArrayList arrayList7 = new ArrayList();
        ft2 ft2Var3 = gp5.e0;
        ft2Var3.getClass();
        i0 i0Var5 = new i0(0, ft2Var3);
        while (i0Var5.hasNext()) {
            Object next3 = i0Var5.next();
            i0 i0Var6 = i0Var5;
            mo5 mo5Var5 = mo5VarD;
            if (((Boolean) no5Var.f.k((gp5) next3, Boolean.TRUE)).booleanValue()) {
                arrayList7.add(next3);
            }
            i0Var5 = i0Var6;
            mo5VarD = mo5Var5;
        }
        xo5 xo5Var = (xo5) df1.W(xo5.X, rz5Var);
        pq3 pq3VarA = mo5VarD.a();
        pr1 pr1Var = z4 ? (z3 || rz5Var.b()) ? pr1.W : pr1.V : pr1.U;
        pq3 pq3VarA2 = mo5Var2.a();
        boolean zB = z3 ? false : rz5Var.b();
        dn5 dn5Var = (dn5) df1.X(arrayList5, rz5Var);
        if (dn5Var == null) {
            dn5Var = k21Var.g0;
        }
        cn5 cn5Var = (cn5) df1.X(arrayList6, rz5Var);
        if (cn5Var == null) {
            cn5Var = k21Var.f0;
        }
        cn5 cn5Var2 = cn5Var;
        pq3 pq3VarA3 = mo5VarD2.a();
        gp5 gp5Var = (gp5) df1.X(arrayList7, rz5Var);
        if (gp5Var == null) {
            gp5Var = k21Var.T0;
        }
        gp5 gp5Var2 = gp5Var;
        pq3 pq3VarA4 = mo5VarD2.a();
        pq3 pq3VarA5 = mo5Var.a();
        boolean zB2 = rz5Var.b();
        boolean zB3 = rz5Var.b();
        Long l = (Long) df1.X(no5Var.b, rz5Var);
        return k21.a(k21Var, 0, null, l != null ? l.longValue() : k21Var.u, er3Var4, er3Var6, zm5Var5, cn5Var2, dn5Var, pq3VarA2, pq3VarA5, pq3VarA4, pq3VarA, pq3VarA3, fFloatValue, fFloatValue2, zB, zB3, zB2, false, pr1Var, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, xo5Var, gp5Var2, null, null, null, -68157441, 553647935, -576, 32764);
    }

    public final float c(float f2, float f3) {
        int iF;
        ox3 ox3Var = new ox3(ln4.i(f2 * 10.0f), ln4.i(f3 * 10.0f), 1);
        rz5 rz5Var = this.a;
        rz5Var.getClass();
        try {
            rz5Var.getClass();
            if (ox3Var.isEmpty()) {
                e83.y(ox3Var, "Cannot get random in empty range: ");
                iF = 0;
            } else {
                int i2 = ox3Var.V;
                int i3 = ox3Var.U;
                if (i2 < Integer.MAX_VALUE) {
                    iF = rz5Var.f(i3, i2 + 1);
                } else {
                    iF = i3 > Integer.MIN_VALUE ? rz5Var.f(i3 - 1, i2) + 1 : rz5Var.d();
                }
            }
            return iF / 10.0f;
        } catch (IllegalArgumentException e2) {
            b66.l(e2.getMessage());
            return 0.0f;
        }
    }

    public final mo5 d(List list) {
        Iterator it = list.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) ((ch5) it.next()).V).intValue();
        }
        int iE = this.a.e(iIntValue);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ch5 ch5Var = (ch5) it2.next();
            mo5 mo5Var = (mo5) ch5Var.U;
            int iIntValue2 = ((Number) ch5Var.V).intValue();
            if (iE < iIntValue2) {
                return mo5Var;
            }
            iE -= iIntValue2;
        }
        return (mo5) ((ch5) df1.F(list)).U;
    }
}
