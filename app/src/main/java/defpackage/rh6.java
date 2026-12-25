package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rh6 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ pg1 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ dt7 a0;
    public final /* synthetic */ n93 b0;

    public rh6(List list, long j, boolean z, pg1 pg1Var, long j2, boolean z2, dt7 dt7Var, n93 n93Var) {
        this.U = list;
        this.V = j;
        this.W = z;
        this.X = pg1Var;
        this.Y = j2;
        this.Z = z2;
        this.a0 = dt7Var;
        this.b0 = n93Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        iu4 iu4Var;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            ff1 ff1Var = (ff1) this.U.get(iIntValue);
            ra3Var.a0(1666015414);
            boolean z = ff1Var.a == this.V && this.W;
            String strC = p6a.c(z ? R.string.accessibility_selected : R.string.accessibility_not_selected, ra3Var);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            List list = this.X.g;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = mg.h0;
                ra3Var.k0(objO);
            }
            boolean zC = jh5.c((z83) objO, list, iIntValue);
            if (zC) {
                ra3Var.a0(-325326347);
                iu4Var = iu4Var2;
                jh5.a(this.Y, ze9.m(iu4Var, jh5.a, 0.0f, 0.0f, 0.0f, 14), ra3Var, 0);
            } else {
                iu4Var = iu4Var2;
                ra3Var.a0(-1495099517);
            }
            ra3Var.p(false);
            lu4 lu4VarM = ze9.m(iu4Var, zC ? jh5.a : 16.0f, 0.0f, 0.0f, 0.0f, 14);
            boolean zF = ((((i & 112) ^ 48) > 32 && ra3Var.d(iIntValue)) || (i & 48) == 32) | ra3Var.f(strC);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == lo8Var) {
                objO2 = new ph6(strC, iIntValue);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarB = pk6.b(lu4VarM, false, (z83) objO2);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = px.c0;
                ra3Var.k0(objO3);
            }
            x83 x83Var = (x83) objO3;
            dt7 dt7Var = this.a0;
            boolean zH = ra3Var.h(dt7Var);
            n93 n93Var = this.b0;
            boolean zF2 = zH | ra3Var.f(n93Var) | ra3Var.h(ff1Var);
            Object objO4 = ra3Var.O();
            if (zF2 || objO4 == lo8Var) {
                objO4 = new c81(dt7Var, n93Var, ff1Var, 2);
                ra3Var.k0(objO4);
            }
            jf9.a(lu4VarB, ff1Var, true, this.Z, z, x83Var, (x83) objO4, null, ra3Var, 197056, 128);
            ra3Var.p(true);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
