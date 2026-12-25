package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k9 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ k9(int i, dt7 dt7Var, oy4 oy4Var, x83 x83Var, z83 z83Var) {
        this.U = 10;
        this.X = i;
        this.V = dt7Var;
        this.Z = oy4Var;
        this.Y = x83Var;
        this.W = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.X;
        Object obj3 = this.V;
        Object obj4 = this.Y;
        Object obj5 = this.Z;
        mm7 mm7Var = mm7.a;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                n9.d((x83) obj4, (lu4) obj3, (qd2) obj5, (ij1) obj6, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                j5a.c((xg7) obj4, (oy4) obj5, (lu4) obj3, (ij1) obj6, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                f58.b((u70) obj4, (g21) obj3, (z83) obj5, (z83) obj6, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((ij1) obj6).j(this.Y, this.V, this.Z, (ra3) obj, hv9.j(i2) | 1);
                break;
            case 4:
                ((Integer) obj2).getClass();
                e2a.c((pg1) obj3, this.X, (qx0) obj5, (ed0) obj6, (x83) obj4, (ra3) obj, hv9.j(4609));
                break;
            case 5:
                ((Integer) obj2).getClass();
                x89.a((lu4) obj3, (a01) obj4, (Integer) obj5, (ef1) obj6, (ra3) obj, hv9.j(1), this.X);
                break;
            case 6:
                ((Integer) obj2).getClass();
                aaa.b((Boolean) obj4, this.V, (fc4) obj5, (z83) obj6, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                r48.b((hs4) obj4, (lu4) obj3, (a01) obj5, (Integer) obj6, (ra3) obj, hv9.j(1), this.X);
                break;
            case 8:
                ((Integer) obj2).getClass();
                cs9.b(this.X, (ArrayList) obj5, (z83) obj6, (x83) obj4, (lu4) obj3, (ra3) obj, hv9.j(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                r3a.a((lu4) obj3, (y31) obj5, (z83) obj6, (x83) obj4, (ra3) obj, hv9.j(i2 | 1));
                break;
            default:
                dt7 dt7Var = (dt7) obj3;
                oy4 oy4Var = (oy4) obj5;
                x83 x83Var = (x83) obj4;
                z83 z83Var = (z83) obj6;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    boolean z = ra3Var.S;
                    e04 e04Var = u64.M0;
                    if (z) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    lu4 lu4VarF = nt6.f(iu4Var, et1.d, Float.NaN);
                    a30 a30Var = ro3.f0;
                    lu4 lu4VarP = nt6.p(lu4VarF, 2);
                    float f = et1.c;
                    nc7.b(p6a.c(R.string.settings_animation_duration, ra3Var) + " (" + i2 + "%)", ze9.j(lu4VarP, f + 4.0f, 10.0f), ((hn4) ra3Var.j(jn4.a)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 2, 0, et1.a(ra3Var), ra3Var, 0, 24960, 109560);
                    k74 k74Var = new k74(1.0f, false);
                    boolean zH = ra3Var.h(dt7Var);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new jd3(dt7Var, oy4Var, 1);
                        ra3Var.k0(objO);
                    }
                    s8a.a(k74Var, null, null, null, null, null, false, null, (z83) objO, ra3Var, 0, 510);
                    lu4 lu4VarK = ze9.k(nt6.e(iu4Var, et1.e), f, 0.0f, 2);
                    f96 f96VarA = e96.a(i18.a, a30Var, ra3Var, 48);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarK);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, f96VarA);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD2);
                    boolean zF = ra3Var.f(x83Var);
                    Object objO2 = ra3Var.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new f55(28, x83Var);
                        ra3Var.k0(objO2);
                    }
                    x7a.c((x83) objO2, null, false, null, null, null, null, b59.a, ra3Var, 805306368, 510);
                    h5a.b(ra3Var, new k74(1.0f, true));
                    boolean zF2 = ra3Var.f(z83Var) | ra3Var.f(x83Var);
                    Object objO3 = ra3Var.O();
                    if (zF2 || objO3 == lo8Var) {
                        objO3 = new sm5(8, z83Var, x83Var, oy4Var);
                        ra3Var.k0(objO3);
                    }
                    x7a.a((x83) objO3, null, false, null, null, null, null, null, b59.b, ra3Var, 805306368, 510);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ k9(int i, ArrayList arrayList, z83 z83Var, x83 x83Var, lu4 lu4Var, int i2) {
        this.U = 8;
        this.X = i;
        this.Z = arrayList;
        this.W = z83Var;
        this.Y = x83Var;
        this.V = lu4Var;
    }

    public /* synthetic */ k9(pg1 pg1Var, int i, qx0 qx0Var, ed0 ed0Var, x83 x83Var, int i2) {
        this.U = 4;
        this.V = pg1Var;
        this.X = i;
        this.Z = qx0Var;
        this.W = ed0Var;
        this.Y = x83Var;
    }

    public /* synthetic */ k9(ij1 ij1Var, Object obj, Object obj2, Object obj3, int i) {
        this.U = 3;
        this.W = ij1Var;
        this.Y = obj;
        this.V = obj2;
        this.Z = obj3;
        this.X = i;
    }

    public /* synthetic */ k9(hs4 hs4Var, lu4 lu4Var, a01 a01Var, Integer num, int i, int i2) {
        this.U = 7;
        this.Y = hs4Var;
        this.V = lu4Var;
        this.Z = a01Var;
        this.W = num;
        this.X = i2;
    }

    public /* synthetic */ k9(lu4 lu4Var, a01 a01Var, Integer num, ef1 ef1Var, int i, int i2) {
        this.U = 5;
        this.V = lu4Var;
        this.Y = a01Var;
        this.Z = num;
        this.W = ef1Var;
        this.X = i2;
    }

    public /* synthetic */ k9(lu4 lu4Var, y31 y31Var, z83 z83Var, x83 x83Var, int i) {
        this.U = 9;
        this.V = lu4Var;
        this.Z = y31Var;
        this.W = z83Var;
        this.Y = x83Var;
        this.X = i;
    }

    public /* synthetic */ k9(xg7 xg7Var, oy4 oy4Var, lu4 lu4Var, ij1 ij1Var, int i) {
        this.U = 1;
        this.Y = xg7Var;
        this.Z = oy4Var;
        this.V = lu4Var;
        this.W = ij1Var;
        this.X = i;
    }

    public /* synthetic */ k9(Object obj, Object obj2, Object obj3, j93 j93Var, int i, int i2) {
        this.U = i2;
        this.Y = obj;
        this.V = obj2;
        this.Z = obj3;
        this.W = j93Var;
        this.X = i;
    }
}
