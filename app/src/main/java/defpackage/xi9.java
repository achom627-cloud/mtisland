package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xi9 implements wr2 {
    public static final s14 U = new s14(2);

    public static final void a(bx2 bx2Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1116544691);
        int i2 = (ra3Var2.d(bx2Var.ordinal()) ? 32 : 16) | i | (ra3Var2.h(z83Var) ? 256 : 128);
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.profile_settings_width_mode_title, kr2.U, null, null, ra3Var2, 384, 24);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.string.profile_settings_capsule_width_mode_full);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(null, numValueOf, null, r67Var, null, null, null, 501), new p67(null, Integer.valueOf(R.string.profile_settings_capsule_width_mode_content), null, r67Var, null, null, null, 501));
                ra3Var2.k0(objO);
            }
            List list = (List) objO;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i3 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            int iOrdinal = bx2Var.ordinal();
            ra4 ra4Var = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
            boolean z = (i2 & 896) == 256;
            Object objO2 = ra3Var2.O();
            if (z || objO2 == lo8Var) {
                objO2 = new u4(22, z83Var);
                ra3Var2.k0(objO2);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4Var, false, false, false, (z83) objO2, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, bx2Var, z83Var, 29);
        }
    }

    public static void c(Object obj) {
        if (obj != null) {
            return;
        }
        b66.d("Cannot return null from a non-@Nullable @Provides method");
    }
}
