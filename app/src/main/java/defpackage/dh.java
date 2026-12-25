package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dh implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ x83 W;

    public /* synthetic */ dh(x83 x83Var, boolean z) {
        this.U = 0;
        this.W = x83Var;
        this.V = z;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        boolean z = this.V;
        x83 x83Var = this.W;
        switch (i) {
            case 0:
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var = (ra3) obj2;
                ((Integer) obj3).getClass();
                ra3Var.a0(-196777734);
                long j = ((bd7) ra3Var.j(cd7.a)).a;
                boolean zE = ra3Var.e(j) | ra3Var.f(x83Var) | ra3Var.g(z);
                Object objO = ra3Var.O();
                if (zE || objO == lo8Var) {
                    objO = new eh(j, x83Var, z);
                    ra3Var.k0(objO);
                }
                lu4 lu4VarC = d79.c(lu4Var, (z83) objO);
                ra3Var.p(false);
                return lu4VarC;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_sun_scaled);
                        r67 r67Var = r67.V;
                        objO2 = qz8.l(new p67(numValueOf, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_moon_scaled), null, null, r67Var, null, null, null, 502));
                        ra3Var2.k0(objO2);
                    }
                    List list = (List) objO2;
                    lu4 lu4VarE = nt6.e(nt6.n(ze9.l(iu4Var, 8.0f, 0.0f, 8.0f, 0.0f), 80.0f), 40.0f);
                    i07 i07Var = jn4.a;
                    ra4 ra4Var = new ra4(new ef1(((hn4) ra3Var2.j(i07Var)).a.b), new ef1(((hn4) ra3Var2.j(i07Var)).a.q), new ef1(((hn4) ra3Var2.j(i07Var)).a.a), new ef1(((hn4) ra3Var2.j(i07Var)).a.H), new ch2(20.0f), new ch2(4.0f), null, false, 416);
                    boolean zF = ra3Var2.f(x83Var);
                    Object objO3 = ra3Var2.O();
                    if (zF || objO3 == lo8Var) {
                        objO3 = new cq0(1, x83Var);
                        ra3Var2.k0(objO3);
                    }
                    gt9.b(lu4VarE, list, this.V ? 1 : 0, ra4Var, false, false, false, (z83) objO3, ra3Var2, 6, 112);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                q74 q74Var = (q74) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var3.f(q74Var) ? 4 : 2;
                }
                if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    lu4 lu4VarA = q74.a(q74Var, iu4Var);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL = ra3Var3.l();
                    lu4 lu4VarD = x29.d(ra3Var3, lu4VarA);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(u64.M0);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, sn4VarD);
                    t58.e(m7a.Z, ra3Var3, qk5VarL);
                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD);
                    uf9.a(z, x83Var, ra3Var3, 0);
                    ra3Var3.p(true);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            default:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uf9.a(z, x83Var, ra3Var4, 0);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ dh(boolean z, x83 x83Var, int i) {
        this.U = i;
        this.V = z;
        this.W = x83Var;
    }
}
