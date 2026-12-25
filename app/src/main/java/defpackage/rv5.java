package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rv5 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q05 V;
    public final /* synthetic */ vd6 W;
    public final /* synthetic */ yv5 X;

    public /* synthetic */ rv5(q05 q05Var, vd6 vd6Var, yv5 yv5Var) {
        this.U = 1;
        this.V = q05Var;
        this.W = vd6Var;
        this.X = yv5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.V;
        yv5 yv5Var = this.X;
        vd6 vd6Var = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                gs9.c(vd6Var, yv5Var, q05Var, (ra3) obj, hv9.j(583));
                break;
            case 1:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = 0;
                int i3 = 1;
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    int i4 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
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
                    lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zH = ra3Var.h(q05Var);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new ak4(q05Var, 12);
                        ra3Var.k0(objO);
                    }
                    kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var, 0);
                    String strD = p6a.d(R.string.profile_title_resolution_px, new Object[]{Integer.valueOf(vd6Var != null ? vd6Var.c : 0), Integer.valueOf(vd6Var != null ? vd6Var.d : 0)}, ra3Var);
                    lu4 lu4VarP = nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2);
                    i07 i07Var = jn4.a;
                    nc7.b(strD, lu4VarP, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.g, ra3Var, 1572864, 0, 131000);
                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    boolean zH2 = ra3Var.h(yv5Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new mv5(yv5Var, i2);
                        ra3Var.k0(objO2);
                    }
                    kk8.a(lu4VarM, R.drawable.ic_info, (x83) objO2, ra3Var, 6);
                    lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                    boolean z = vd6Var != null ? vd6Var.b : false;
                    boolean zH3 = ra3Var.h(yv5Var);
                    Object objO3 = ra3Var.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new mv5(yv5Var, i3);
                        ra3Var.k0(objO3);
                    }
                    is9.a(0, (x83) objO3, ra3Var, lu4VarM2, z);
                    ra3Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                gs9.d(vd6Var, yv5Var, q05Var, (ra3) obj, hv9.j(583));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ rv5(vd6 vd6Var, yv5 yv5Var, q05 q05Var, int i, int i2) {
        this.U = i2;
        this.W = vd6Var;
        this.X = yv5Var;
        this.V = q05Var;
    }
}
