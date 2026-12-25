package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uh6 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ long Y;

    public /* synthetic */ uh6(long j, boolean z, lj ljVar, ao5 ao5Var) {
        this.U = 2;
        this.Y = j;
        this.V = z;
        this.W = ljVar;
        this.X = ao5Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i = this.U;
        lu4 lu4VarB = iu4.b;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj4 = this.X;
        Object obj5 = this.W;
        switch (i) {
            case 0:
                q05 q05Var = (q05) obj5;
                oy4 oy4Var = (oy4) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    boolean zH = ra3Var.h(q05Var);
                    boolean z2 = this.V;
                    boolean zG = zH | ra3Var.g(z2) | ra3Var.f(oy4Var);
                    long j = this.Y;
                    boolean zE = ra3Var.e(j) | zG;
                    Object objO = ra3Var.O();
                    if (zE || objO == lo8Var) {
                        th6 th6Var = new th6(1, j, oy4Var, q05Var, z2);
                        ra3Var.k0(th6Var);
                        objO = th6Var;
                    }
                    uf9.a(z2, (x83) objO, ra3Var, 0);
                }
                break;
            case 1:
                q05 q05Var2 = (q05) obj5;
                oy4 oy4Var2 = (oy4) obj4;
                q74 q74Var = (q74) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(q74Var) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarA = q74.a(q74Var, lu4VarB);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    boolean zH2 = ra3Var2.h(q05Var2);
                    boolean z3 = this.V;
                    boolean zG2 = zH2 | ra3Var2.g(z3) | ra3Var2.f(oy4Var2);
                    long j2 = this.Y;
                    boolean zE2 = ra3Var2.e(j2) | zG2;
                    Object objO2 = ra3Var2.O();
                    if (zE2 || objO2 == lo8Var) {
                        th6 th6Var2 = new th6(3, j2, oy4Var2, q05Var2, z3);
                        z = z3;
                        ra3Var2.k0(th6Var2);
                        objO2 = th6Var2;
                    } else {
                        z = z3;
                    }
                    uf9.a(z, (x83) objO2, ra3Var2, 0);
                    ra3Var2.p(true);
                }
                break;
            default:
                lj ljVar = (lj) obj5;
                ao5 ao5Var = (ao5) obj4;
                Bitmap bitmap = (Bitmap) obj;
                ra3 ra3Var3 = (ra3) obj2;
                ((Integer) obj3).getClass();
                if (bitmap != null) {
                    ra3Var3.a0(-1980024006);
                    boolean zF = ra3Var3.f(bitmap);
                    Object objO3 = ra3Var3.O();
                    if (zF || objO3 == lo8Var) {
                        objO3 = new m40(new ye(bitmap));
                        ra3Var3.k0(objO3);
                    }
                    m40 m40Var = (m40) objO3;
                    lu4 lu4VarD2 = ia9.d(lu4VarB, new ch3(3, this.V));
                    boolean zH3 = ra3Var3.h(ljVar);
                    Object objO4 = ra3Var3.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new wq(ljVar, 4);
                        ra3Var3.k0(objO4);
                    }
                    lu4 lu4VarB2 = j89.b(lu4VarD2, (z83) objO4);
                    if (ao5Var != null && ao5Var.a) {
                        lu4VarB = g0a.b(lu4VarB, 1.3f, 1.3f);
                    }
                    e5a.b(m40Var, null, lu4VarB2.c(lu4VarB), null, yo1.a, 0.0f, null, ra3Var3, 24632, 104);
                    ra3Var3.p(false);
                } else {
                    ra3Var3.a0(-1980529988);
                    e5a.b(r89.b(R.drawable.ic_cover_preview_wide, ra3Var3, 0), null, nt6.c, null, yo1.f, 0.0f, new o40(5, this.Y), ra3Var3, 25016, 40);
                    ra3Var3.p(false);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ uh6(int i, long j, oy4 oy4Var, q05 q05Var, boolean z) {
        this.U = i;
        this.V = z;
        this.W = q05Var;
        this.X = oy4Var;
        this.Y = j;
    }
}
