package defpackage;

import android.view.Display;
import android.view.RoundedCorner;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gc9 {
    public static final void a(q05 q05Var, ij1 ij1Var, ra3 ra3Var, int i) {
        oy4 oy4VarC;
        j05 j05Var;
        j05 j05Var2;
        q05Var.getClass();
        ra3Var.c0(895862727);
        int i2 = (ra3Var.h(q05Var) ? 4 : 2) | i;
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            oy4 oy4VarB = a5a.b(pz9.a(q05Var.b.z), null, null, ra3Var, 48, 2);
            uz4 uz4Var = (uz4) oy4VarB.getValue();
            ic4 ic4Var = uz4Var != null ? uz4Var.b0.j : null;
            if (ic4Var == null) {
                ra3Var.a0(-280068315);
                ra3Var.p(false);
                oy4VarC = null;
            } else {
                ra3Var.a0(1930628188);
                oy4VarC = a5a.c(pz9.b(ic4Var.i), ra3Var);
                ra3Var.p(false);
            }
            boolean z = (oy4VarC != null ? (sb4) oy4VarC.getValue() : null) != sb4.Y;
            uz4 uz4Var2 = (uz4) oy4VarB.getValue();
            String str = (uz4Var2 == null || (j05Var2 = uz4Var2.V) == null) ? null : (String) j05Var2.V.e;
            uz4 uz4VarA = q05Var.a();
            String str2 = (uz4VarA == null || (j05Var = uz4VarA.V) == null) ? null : (String) j05Var.V.e;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(null);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var3 = (oy4) objO3;
            boolean zF = ra3Var.f(str) | ra3Var.f(str2);
            Object objO4 = ra3Var.O();
            if (zF || objO4 == lo8Var) {
                i80 i80Var = new i80(str, str2, oy4Var, oy4Var2, oy4Var3, null, 2);
                ra3Var.k0(i80Var);
                objO4 = i80Var;
            }
            f79.d(str, str2, (n93) objO4, ra3Var);
            boolean z2 = z && ((Boolean) oy4Var3.getValue()).booleanValue();
            xz2 xz2Var = nt6.c;
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, xz2Var);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ij1Var.k(ra3Var, 6);
            if (z2) {
                ra3Var.a0(-1213416341);
                lu4 lu4VarB = t70.a.b(iu4.b);
                Object objO5 = ra3Var.O();
                if (objO5 == lo8Var) {
                    objO5 = q15.b;
                    ra3Var.k0(objO5);
                }
                o70.a(h67.a(lu4VarB, mm7.a, (PointerInputEventHandler) objO5), ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1213056927);
                ra3Var.p(false);
            }
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new p15(q05Var, ij1Var, i, i3);
        }
    }

    public static final void b(lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        lu4 lu4Var2;
        ij1 ij1Var2;
        ra3Var.c0(790527681);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                ji5 ji5Var = new ji5(null, lo8.Z);
                ra3Var.k0(ji5Var);
                objO = ji5Var;
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new l84(oy4Var, 21);
                ra3Var.k0(objO2);
            }
            x83 x83Var = (x83) objO2;
            pr5 pr5Var = ta2.a;
            b20 b20VarC = h5a.c(xp8.b, ra3Var, 6);
            lu4Var2 = lu4Var;
            ij1Var2 = ij1Var;
            e39.b(new gx5[]{aa7.b.a(n2a.e(x83Var, ra3Var, 2)), aa7.a.a(b20VarC)}, i29.c(1070596993, new c7(lu4Var2, oy4Var, ij1Var2, b20VarC, x83Var), ra3Var), ra3Var, 56);
        } else {
            lu4Var2 = lu4Var;
            ij1Var2 = ij1Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qh(lu4Var2, ij1Var2, i, i3);
        }
    }

    public static final void c(lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(155925518);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        int i3 = 3;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ra3Var.j(aa7.a) != null;
            boolean z2 = ra3Var.j(aa7.b) != null;
            if (z && z2) {
                ra3Var.a0(-1977187922);
                sn4 sn4VarD = o70.d(ro3.V, true);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4Var);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4VarD);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD);
                ij1Var.k(ra3Var, Integer.valueOf((i2 >> 3) & 14));
                ra3Var.p(true);
                ra3Var.p(false);
            } else if (z) {
                ra3Var.a0(-1976997706);
                n2a.b(lu4Var, ij1Var, ra3Var, i2 & 126);
                ra3Var.p(false);
            } else if (z2) {
                ra3Var.a0(-1976846922);
                ta2.d(lu4Var, ij1Var, ra3Var, i2 & 126);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1976716505);
                b(lu4Var, ij1Var, ra3Var, i2 & 126);
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qh(lu4Var, ij1Var, i, i3);
        }
    }

    public static r86 d(Display display, int i) {
        int i2;
        RoundedCorner roundedCorner = display.getRoundedCorner(i);
        if (roundedCorner == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        ev2.o(kq5.n("Invalid position: ", position));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new r86(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }
}
