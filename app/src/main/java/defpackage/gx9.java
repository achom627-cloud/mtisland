package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gx9 {
    public static final g68 a = new g68(27);

    public static final void a(b46 b46Var, String str, lu4 lu4Var, boolean z, boolean z2, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        boolean z3;
        boolean z4;
        b46Var.getClass();
        ra3Var.c0(1129341741);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(b46Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z3 = z;
            i2 |= ra3Var.g(z3) ? 2048 : 1024;
        } else {
            z3 = z;
        }
        if ((i & 24576) == 0) {
            z4 = z2;
            i2 |= ra3Var.g(z4) ? 16384 : 8192;
        } else {
            z4 = z2;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((74899 & i2) == 74898 && ra3Var.D()) {
            ra3Var.U();
        } else {
            ra3Var.a0(-1931603123);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(new p95(0L));
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            ra3Var.p(false);
            ra3Var.a0(-1931600257);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new tk(i3, oy4Var);
                ra3Var.k0(objO2);
            }
            ra3Var.p(false);
            lu4 lu4VarC = ed9.c(lu4Var, (z83) objO2);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iB = l29.b(ra3Var);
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
            xj1 xj1Var = m7a.b0;
            if (ra3Var.S || !oz3.d(ra3Var.O(), Integer.valueOf(iB))) {
                ra3Var.k0(Integer.valueOf(iB));
                ra3Var.b(xj1Var, Integer.valueOf(iB));
            }
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ra3Var.a0(872013070);
            int i4 = i2 & 14;
            int i5 = 1;
            boolean zF = (i4 == 4) | ra3Var.f(str);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new p36(b46Var, str, new gl(i5, oy4Var));
                ra3Var.k0(objO3);
            }
            ra3Var.p(false);
            ij1Var.s((p36) objO3, Boolean.valueOf(z4), ra3Var, Integer.valueOf((i2 >> 9) & 1008));
            ra3Var.p(true);
            HashSet hashSet = b46Var.r;
            Boolean boolValueOf = Boolean.valueOf(z3);
            ra3Var.a0(-1931586729);
            int i6 = ((i2 & 7168) == 2048 ? 1 : 0) | (i4 != 4 ? 0 : 1) | (ra3Var.h(str) ? 1 : 0);
            Object objO4 = ra3Var.O();
            if (i6 != 0 || objO4 == lo8Var) {
                r10 r10Var = new r10(z, b46Var, str, null, 6);
                ra3Var.k0(r10Var);
                objO4 = r10Var;
            }
            ra3Var.p(false);
            f79.d(hashSet, boolValueOf, (n93) objO4, ra3Var);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new q36(b46Var, str, lu4Var, z, z4, ij1Var, i);
        }
    }

    public static final Object b(ct3 ct3Var, yx2 yx2Var) {
        Object obj = ct3Var.r.a.get(yx2Var);
        if (obj != null) {
            return obj;
        }
        Object obj2 = ct3Var.t.n.a.get(yx2Var);
        return obj2 == null ? yx2Var.a : obj2;
    }

    public static final Object c(sd5 sd5Var, yx2 yx2Var) {
        Object obj = sd5Var.j.a.get(yx2Var);
        return obj == null ? yx2Var.a : obj;
    }
}
