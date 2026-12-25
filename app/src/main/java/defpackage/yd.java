package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yd implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ yd(int i, ij1 ij1Var, x83 x83Var, x83 x83Var2) {
        this.U = 15;
        this.W = i;
        this.V = ij1Var;
        this.X = x83Var;
        this.Y = x83Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        int i2 = this.W;
        Object obj3 = this.V;
        Object obj4 = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj5 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                f2a.a((x83) obj5, (qd2) obj4, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                l2a.a((u95) obj5, (o9) obj4, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ok4.a((z83) obj5, (lu4) obj4, (z83) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                h5a.a((lu4) obj5, (dx5) obj4, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((ij1) obj3).i(obj5, obj4, (ra3) obj, hv9.j(i2) | 1);
                break;
            case 5:
                ((Integer) obj2).getClass();
                op1.b((lu4) obj5, (lp1) obj4, (z83) obj3, (ra3) obj, hv9.j(1), this.W);
                break;
            case 6:
                ((Integer) obj2).getClass();
                op1.a((lp1) obj5, (lu4) obj4, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 7:
                ((Integer) obj2).intValue();
                ta2.c((ca7) obj4, (q97) obj3, (x83) obj5, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                lg9.f((lu4) obj4, this.W, (String) obj3, (x83) obj5, (ra3) obj, hv9.j(1));
                break;
            case 9:
                oy4 oy4Var = (oy4) obj5;
                ih1 ih1Var = (ih1) obj4;
                qc3 qc3Var = (qc3) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean zF = ra3Var.f((Boolean) oy4Var.getValue()) | ra3Var.d(i2);
                    Object objO = ra3Var.O();
                    if (zF || objO == lo8Var) {
                        Boolean bool = (Boolean) oy4Var.getValue();
                        objO = Boolean.valueOf(bool != null ? bool.booleanValue() : true ? false : gn1.f.contains(Integer.valueOf(i2)));
                        ra3Var.k0(objO);
                    }
                    do4.b(ih1Var, ((Boolean) objO).booleanValue(), null, null, null, null, i29.c(-686603317, new o1(qc3Var, 3), ra3Var), ra3Var, 1572864, 30);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                e2a.b((pg1) obj5, this.W, (qx0) obj4, (ed0) obj3, (ra3) obj, hv9.j(4609));
                break;
            case 11:
                ((Integer) obj2).getClass();
                f9a.d((k84) obj5, this.Y, this.W, this.V, (ra3) obj, hv9.j(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ((aa4) obj5).b(obj4, (ij1) obj3, (ra3) obj, hv9.j(1 | i2));
                break;
            case 13:
                ((Integer) obj2).intValue();
                aaa.c((fc4) obj5, (nc4) obj4, (z83) obj3, (ra3) obj, hv9.j(1 | i2));
                break;
            case 14:
                ((Integer) obj2).getClass();
                r19.b((uz4) obj5, (ha6) obj4, (ij1) obj3, (ra3) obj, hv9.j(1 | i2));
                break;
            case 15:
                ij1 ij1Var = (ij1) obj3;
                x83 x83Var = (x83) obj5;
                x83 x83Var2 = (x83) obj4;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    ViewParent parent = ((View) ra3Var2.j(id.f)).getParent();
                    be2 be2Var = parent instanceof be2 ? (be2) parent : null;
                    Window window = be2Var != null ? be2Var.getWindow() : null;
                    boolean zH = ra3Var2.h(window);
                    Object objO2 = ra3Var2.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new nz2(28, window);
                        ra3Var2.k0(objO2);
                    }
                    f79.g((x83) objO2, ra3Var2);
                    nr7 nr7Var = iw9.d;
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarF = iw9.f(iu4Var, nr7Var);
                    z20 z20Var = ro3.h0;
                    js jsVar = i18.c;
                    hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarF);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    boolean z = ra3Var2.S;
                    e04 e04Var = u64.M0;
                    if (z) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var2, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var2, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var2, numValueOf);
                    t58.d(ra3Var2);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var2, lu4VarD);
                    lu4 lu4VarP = nt6.p(ze9.l(nt6.f(iu4Var, et1.d, Float.NaN), et1.c + 4.0f, 8.0f, 4.0f, 8.0f), 2);
                    String strC = p6a.c(i2, ra3Var2);
                    hd7 hd7VarA = et1.a(ra3Var2);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 2, 0, hd7VarA, ra3Var2, 0, 24576, 114680);
                    long jV = rc9.v(((hn4) ra3Var2.j(i07Var)).b.g);
                    long jV2 = rc9.v(((hn4) ra3Var2.j(i07Var)).b.j);
                    lu4 lu4VarC = hi0.c(1.0f, ze9.k(iu4Var, et1.b, 0.0f, 2), false);
                    boolean zE = ra3Var2.e(jV) | ra3Var2.e(jV2);
                    Object objO3 = ra3Var2.O();
                    if (zE || objO3 == lo8Var) {
                        fn0 fn0Var = new fn0(2, jV, jV2);
                        ra3Var2.k0(fn0Var);
                        objO3 = fn0Var;
                    }
                    lu4 lu4VarJ = ze9.j(ak9.d(r48.d(ln8.e(ia9.d(lu4VarC, (o93) objO3), sq1.Y.U), ((hn4) ra3Var2.j(i07Var)).a.D, ej9.a), ak9.c(ra3Var2)), 16.0f, 14.0f);
                    hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, 0);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarJ);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, hh1VarA2);
                    t58.e(xj1Var2, ra3Var2, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD2);
                    j33.r(0, ij1Var, ra3Var2, true);
                    lu4 lu4VarJ2 = ze9.j(iu4Var, 20.0f, 16.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var2, 0);
                    int iHashCode3 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL3 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarJ2);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, f96VarA);
                    t58.e(xj1Var2, ra3Var2, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD3);
                    x7a.c(x83Var, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, t29.i, ra3Var2, 805306368, 508);
                    h5a.b(ra3Var2, new k74(1.0f, true));
                    boolean zF2 = ra3Var2.f(x83Var2) | ra3Var2.f(x83Var);
                    Object objO4 = ra3Var2.O();
                    if (zF2 || objO4 == lo8Var) {
                        objO4 = new ld0(x83Var2, x83Var, 4);
                        ra3Var2.k0(objO4);
                    }
                    x7a.a((x83) objO4, null, false, null, null, null, null, null, t29.j, ra3Var2, 805306368, 510);
                    ra3Var2.p(true);
                    ra3Var2.p(true);
                }
                break;
            case 16:
                ((Integer) obj2).intValue();
                lu9.c((String) obj5, (z83) obj4, (r43) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                ((ia6) obj5).b(obj4, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                cs9.d((List) obj5, (u10) obj4, (q05) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 19:
                ((Integer) obj2).intValue();
                is9.d((lu4) obj5, (y31) obj4, (pg1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                s3a.a((y31) obj4, (z83) obj3, (x83) obj5, (ra3) obj, hv9.j(i2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                at9.b((m37) obj5, (lu4) obj4, (n93) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ yd(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.U = i2;
        this.X = obj;
        this.Y = obj2;
        this.V = obj3;
        this.W = i;
    }

    public /* synthetic */ yd(y31 y31Var, z83 z83Var, x83 x83Var, int i) {
        this.U = 20;
        this.Y = y31Var;
        this.V = z83Var;
        this.X = x83Var;
        this.W = i;
    }

    public /* synthetic */ yd(pg1 pg1Var, int i, qx0 qx0Var, ed0 ed0Var, int i2) {
        this.U = 10;
        this.X = pg1Var;
        this.W = i;
        this.Y = qx0Var;
        this.V = ed0Var;
    }

    public /* synthetic */ yd(ij1 ij1Var, Object obj, Object obj2, int i) {
        this.U = 4;
        this.V = ij1Var;
        this.X = obj;
        this.Y = obj2;
        this.W = i;
    }

    public /* synthetic */ yd(k84 k84Var, Object obj, int i, Object obj2, int i2) {
        this.U = 11;
        this.X = k84Var;
        this.Y = obj;
        this.W = i;
        this.V = obj2;
    }

    public /* synthetic */ yd(lu4 lu4Var, int i, String str, x83 x83Var, int i2) {
        this.U = 8;
        this.Y = lu4Var;
        this.W = i;
        this.V = str;
        this.X = x83Var;
    }

    public /* synthetic */ yd(lu4 lu4Var, lp1 lp1Var, z83 z83Var, int i, int i2) {
        this.U = 5;
        this.X = lu4Var;
        this.Y = lp1Var;
        this.V = z83Var;
        this.W = i2;
    }

    public /* synthetic */ yd(oy4 oy4Var, int i, ih1 ih1Var, qc3 qc3Var) {
        this.U = 9;
        this.X = oy4Var;
        this.W = i;
        this.Y = ih1Var;
        this.V = qc3Var;
    }

    public /* synthetic */ yd(ca7 ca7Var, q97 q97Var, x83 x83Var, int i) {
        this.U = 7;
        this.Y = ca7Var;
        this.V = q97Var;
        this.X = x83Var;
        this.W = i;
    }
}
