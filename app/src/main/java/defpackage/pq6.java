package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pq6 {
    public static final /* synthetic */ int a = 0;

    static {
        u2a.f(300, 0, nm2.a, 2);
    }

    public static final void a(lu4 lu4Var, n93 n93Var, ra3 ra3Var, int i) {
        ra3Var.c0(1361920385);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.h(n93Var) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            String strB = w6a.b(R.string.m3c_bottom_sheet_drag_handle_description, ra3Var);
            lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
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
            float f = qg7.a;
            wf5 wf5Var = ug7.a;
            int iW = ((dc2) ra3Var.j(ol1.h)).W(4.0f);
            long jA = ((ab4) ((dy7) ra3Var.j(ol1.u))).a();
            boolean zD = ra3Var.d(iW) | ra3Var.d(1) | ra3Var.e(jA);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zD || objO == obj) {
                objO = new vg7(iW, jA);
                ra3Var.k0(objO);
            }
            vg7 vg7Var = (vg7) objO;
            az4 az4Var = i20.a;
            boolean zG = ra3Var.g(false) | ra3Var.f(az4Var);
            Object objO2 = ra3Var.O();
            if (zG || objO2 == obj) {
                objO2 = new xg7(az4Var);
                ra3Var.k0(objO2);
            }
            ug7.c(vg7Var, i29.c(1497042086, new lq6(i3, strB), ra3Var), (xg7) objO2, lu4Var, false, n93Var, ra3Var, ((i2 << 9) & 7168) | 48 | ((i2 << 21) & 234881024));
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new zd(lu4Var, n93Var, i, i4);
        }
    }

    public static final sq6 b(Set set, z83 z83Var, ra3 ra3Var, int i, int i2) {
        boolean z = true;
        boolean z2 = (i2 & 32) != 0;
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        boolean zF = ra3Var.f(dc2Var) | ((((i & 7168) ^ 3072) > 2048 && ra3Var.c(56.0f)) || (i & 3072) == 2048);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (zF || objO == obj) {
            objO = new ea(dc2Var, 2);
            ra3Var.k0(objO);
        }
        x83 x83Var = (x83) objO;
        boolean zF2 = ra3Var.f(dc2Var) | ((((57344 & i) ^ 24576) > 16384 && ra3Var.c(125.0f)) || (i & 24576) == 16384);
        Object objO2 = ra3Var.O();
        if (zF2 || objO2 == obj) {
            objO2 = new ea(dc2Var, 3);
            ra3Var.k0(objO2);
        }
        x83 x83Var2 = (x83) objO2;
        Object[] objArr = {set, z83Var, Boolean.valueOf(z2)};
        e26 e26Var = new e26(4, new nj6(23), new wg(set, x83Var, x83Var2, z83Var, z2));
        boolean zH = ra3Var.h(set) | ra3Var.f(x83Var) | ra3Var.f(x83Var2) | ((((i & 896) ^ 384) > 256 && ra3Var.d(tq6.U.ordinal())) || (i & 384) == 256) | ((((i & 112) ^ 48) > 32 && ra3Var.f(z83Var)) || (i & 48) == 32);
        if ((((458752 & i) ^ 196608) <= 131072 || !ra3Var.g(z2)) && (i & 196608) != 131072) {
            z = false;
        }
        boolean z3 = zH | z;
        Object objO3 = ra3Var.O();
        if (z3 || objO3 == obj) {
            Object s7Var = new s7(set, x83Var, x83Var2, z83Var, z2);
            ra3Var.k0(s7Var);
            objO3 = s7Var;
        }
        return (sq6) iw9.d(objArr, e26Var, (x83) objO3, ra3Var, 0);
    }
}
