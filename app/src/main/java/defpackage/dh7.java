package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dh7 {
    public static final s86 a = t86.a(100);
    public static final s86 b = new s86(y59.a(0), y59.a(0), y59.a(50), y59.a(50));

    static {
        ef1.b(0.45f, ef1.f);
    }

    public static final void a(qx0 qx0Var, z83 z83Var, ra3 ra3Var, int i) {
        boolean z;
        final boolean z2;
        lu4 lu4VarA;
        boolean z3;
        ra3Var.c0(-1278139839);
        int i2 = (ra3Var.h(qx0Var) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            oy4 oy4VarN = a5a.n(z83Var, ra3Var);
            lu4 lu4VarD = nt6.c;
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            x83 x83Var = u64.M0;
            if (z4) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            if (((Boolean) a5a.c(qx0Var.Y, ra3Var).getValue()).booleanValue()) {
                ra3Var.a0(-780358987);
                sn4 sn4VarD2 = o70.d(b30Var, false);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(x83Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, sn4VarD2);
                t58.e(xj1Var2, ra3Var, qk5VarL2);
                hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD3);
                oy4 oy4VarC = a5a.c(qx0Var.I, ra3Var);
                oy4 oy4VarC2 = a5a.c(qx0Var.v, ra3Var);
                oy4 oy4VarC3 = a5a.c(qx0Var.R, ra3Var);
                oy4 oy4VarC4 = a5a.c(qx0Var.T, ra3Var);
                oy4 oy4VarC5 = a5a.c(qx0Var.U, ra3Var);
                b01 b01Var = (b01) a5a.c(qx0Var.E0, ra3Var).getValue();
                zz0 zz0Var = (zz0) oy4VarC.getValue();
                if (oz3.d(zz0Var, wz0.a) || oz3.d(zz0Var, yz0.a)) {
                    z2 = true;
                } else {
                    if (!(zz0Var instanceof xz0)) {
                        ev2.m();
                        return;
                    }
                    z2 = false;
                }
                final boolean z5 = oy4VarC2.getValue() == j21.W || ((xc3) oy4VarC3.getValue()).a;
                final boolean z6 = ((xc3) oy4VarC4.getValue()).a;
                final boolean z7 = ((xc3) oy4VarC5.getValue()).a;
                final boolean zBooleanValue = ((Boolean) a5a.c(qx0Var.x, ra3Var).getValue()).booleanValue();
                String strC = p6a.c(R.string.accessibility_open_capsule, ra3Var);
                int i3 = 10;
                iu4 iu4Var = iu4.b;
                Object obj = wk1.a;
                if (z2) {
                    ra3Var.a0(-1847755746);
                    boolean zF = ra3Var.f(strC);
                    Object objO = ra3Var.O();
                    if (zF || objO == obj) {
                        objO = new bq5(strC, i3);
                        ra3Var.k0(objO);
                    }
                    lu4VarA = pk6.b(iu4Var, false, (z83) objO);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-1847566863);
                    Object objO2 = ra3Var.O();
                    if (objO2 == obj) {
                        objO2 = new wa7(5);
                        ra3Var.k0(objO2);
                    }
                    lu4VarA = pk6.a(iu4Var, (z83) objO2);
                    ra3Var.p(false);
                }
                lu4 lu4Var = lu4VarA;
                s86 s86Var = ((Configuration) ra3Var.j(id.a)).orientation == 1 ? b : a;
                int i4 = 7;
                int i5 = 6;
                if (b01Var != null) {
                    px3 px3Var = b01Var.a;
                    lu4VarD = ia9.d(bd9.c(iu4Var, new y97(i5, px3Var)), new lq6(i4, px3Var));
                }
                lu4 lu4VarC = ln8.e(lu4VarD, s86Var).c(iu4Var);
                boolean zF2 = ra3Var.f(oy4VarN);
                Object objO3 = ra3Var.O();
                if (zF2 || objO3 == obj) {
                    objO3 = new i60(oy4VarN, 2);
                    ra3Var.k0(objO3);
                }
                lu4 lu4VarA2 = h67.a(lu4VarC, mm7.a, (PointerInputEventHandler) objO3);
                int i6 = i2 & 14;
                boolean z8 = i6 == 4 || ra3Var.h(qx0Var);
                Object objO4 = ra3Var.O();
                if (z8 || objO4 == obj) {
                    objO4 = new oz(qx0Var, 10);
                    ra3Var.k0(objO4);
                }
                final x83 x83Var2 = (x83) objO4;
                boolean z9 = i6 == 4 || ra3Var.h(qx0Var);
                Object objO5 = ra3Var.O();
                if (z9 || objO5 == obj) {
                    objO5 = new oz(qx0Var, 11);
                    ra3Var.k0(objO5);
                }
                final x83 x83Var3 = (x83) objO5;
                boolean z10 = i6 == 4 || ra3Var.h(qx0Var);
                Object objO6 = ra3Var.O();
                if (z10 || objO6 == obj) {
                    objO6 = new oz(qx0Var, 12);
                    ra3Var.k0(objO6);
                }
                final x83 x83Var4 = (x83) objO6;
                boolean z11 = i6 == 4 || ra3Var.h(qx0Var);
                Object objO7 = ra3Var.O();
                if (z11 || objO7 == obj) {
                    objO7 = new zq(qx0Var, 10);
                    ra3Var.k0(objO7);
                }
                final z83 z83Var2 = (z83) objO7;
                lu4VarA2.getClass();
                o70.a(x29.a(lu4VarA2, new o93() { // from class: jt1
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        lu4 lu4Var2 = (lu4) obj2;
                        ra3 ra3Var2 = (ra3) obj3;
                        ((Integer) obj4).getClass();
                        lu4Var2.getClass();
                        ra3Var2.a0(825007839);
                        boolean z12 = z2;
                        if (!z12) {
                            ra3Var2.p(false);
                            return lu4Var2;
                        }
                        oy4 oy4VarN2 = a5a.n(x83Var2, ra3Var2);
                        oy4 oy4VarN3 = a5a.n(x83Var3, ra3Var2);
                        oy4 oy4VarN4 = a5a.n(x83Var4, ra3Var2);
                        oy4 oy4VarN5 = a5a.n(z83Var2, ra3Var2);
                        dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                        float fC = dc2Var.C(32.0f);
                        float fC2 = dc2Var.C(6.0f);
                        float fC3 = dc2Var.C(40.0f);
                        Boolean boolValueOf = Boolean.valueOf(z12);
                        boolean z13 = z5;
                        Boolean boolValueOf2 = Boolean.valueOf(z13);
                        boolean z14 = z6;
                        Boolean boolValueOf3 = Boolean.valueOf(z14);
                        boolean z15 = z7;
                        Boolean boolValueOf4 = Boolean.valueOf(z15);
                        boolean z16 = zBooleanValue;
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, Boolean.valueOf(z16)};
                        boolean zF3 = ra3Var2.f(oy4VarN2) | ra3Var2.g(z16) | ra3Var2.c(fC2) | ra3Var2.f(oy4VarN4) | ra3Var2.g(z15) | ra3Var2.c(fC) | ra3Var2.g(z14) | ra3Var2.f(oy4VarN5) | ra3Var2.g(z13) | ra3Var2.c(fC3) | ra3Var2.f(oy4VarN3);
                        Object objO8 = ra3Var2.O();
                        if (zF3 || objO8 == wk1.a) {
                            ut1 ut1Var = new ut1(z13, fC3, fC2, oy4VarN2, z16, z15, fC, z14, oy4VarN4, oy4VarN5, oy4VarN3);
                            ra3Var2.k0(ut1Var);
                            objO8 = ut1Var;
                        }
                        lu4 lu4VarB = h67.b(lu4Var2, objArr, (PointerInputEventHandler) objO8);
                        ra3Var2.p(false);
                        return lu4VarB;
                    }
                }).c(lu4Var), ra3Var, 0);
                if (!z2 || b01Var == null) {
                    z3 = false;
                    ra3Var.a0(-1844003878);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-1844939892);
                    String strC2 = p6a.c(R.string.accessibility_side_card_swap, ra3Var);
                    ArrayList arrayList = b01Var.b;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ch5 ch5Var = (ch5) obj2;
                        long jLongValue = ((Number) ch5Var.U).longValue();
                        px3 px3Var2 = (px3) ch5Var.V;
                        ra3Var.Y(365110289, Long.valueOf(jLongValue));
                        ArrayList arrayList2 = arrayList;
                        lu4 lu4VarC2 = ln8.e(ia9.d(bd9.c(iu4Var, new y97(6, px3Var2)), new lq6(7, px3Var2)), t86.a).c(iu4Var);
                        y76 y76Var = new y76(0);
                        boolean zE = (i6 == 4 || ra3Var.h(qx0Var)) | ra3Var.e(jLongValue);
                        Object objO8 = ra3Var.O();
                        if (zE || objO8 == obj) {
                            objO8 = new th(1, jLongValue, qx0Var);
                            ra3Var.k0(objO8);
                        }
                        lu4 lu4VarA3 = u58.a(lu4VarC2, null, null, false, y76Var, (x83) objO8, 12);
                        boolean zF3 = ra3Var.f(strC2);
                        Object objO9 = ra3Var.O();
                        if (zF3 || objO9 == obj) {
                            objO9 = new bq5(strC2, 11);
                            ra3Var.k0(objO9);
                        }
                        o70.a(pk6.b(lu4VarA3, false, (z83) objO9), ra3Var, 0);
                        ra3Var.p(false);
                        arrayList = arrayList2;
                    }
                    z3 = false;
                    ra3Var.p(false);
                }
                z = true;
                ra3Var.p(true);
                ra3Var.p(z3);
            } else {
                z = true;
                ra3Var.a0(1583824219);
                ra3Var.p(false);
            }
            ra3Var.p(z);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, qx0Var, z83Var, 11);
        }
    }
}
