package defpackage;

import android.app.Activity;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l21 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ l21(oy4 oy4Var, di7 di7Var, di7 di7Var2, qz6 qz6Var, ij1 ij1Var, wg7 wg7Var) {
        this.U = 2;
        this.V = oy4Var;
        this.W = di7Var;
        this.X = di7Var2;
        this.Y = qz6Var;
        this.a0 = ij1Var;
        this.Z = wg7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        e04 e04Var = u64.M0;
        iu4 iu4Var = iu4.b;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.W;
        Object obj8 = this.V;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                cu1.b((lu4) obj8, (mo6) obj7, (u11) obj6, (i21) obj5, (w50) obj4, (ij1) obj3, (ra3) obj, hv9.j(196609));
                break;
            case 1:
                ((Integer) obj2).getClass();
                d55.c((a55) obj8, (List) obj7, (j21) obj6, (z83) obj5, (x83) obj4, (x83) obj3, (ra3) obj, hv9.j(196609));
                break;
            case 2:
                oy4 oy4Var = (oy4) obj8;
                qz6 qz6Var = (qz6) obj7;
                qz6 qz6Var2 = (qz6) obj6;
                qz6 qz6Var3 = (qz6) obj5;
                ij1 ij1Var = (ij1) obj3;
                wg7 wg7Var = (wg7) obj4;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new sh(oy4Var, 27);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarC = ed9.c(iu4Var, (z83) objO);
                    b30 b30Var = ro3.V;
                    sn4 sn4VarD = o70.d(b30Var, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var, sn4VarD);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    ra3Var.Y(-1350495383, Integer.valueOf(((Number) qz6Var3.getValue()).intValue()));
                    boolean zF = ra3Var.f(qz6Var) | ra3Var.f(qz6Var2);
                    Object objO2 = ra3Var.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new qp5(23, qz6Var, qz6Var2);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarB = j89.b(iu4Var, (z83) objO2);
                    sn4 sn4VarD2 = o70.d(b30Var, false);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarB);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, sn4VarD2);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD2);
                    ij1Var.h(wg7Var, ra3Var, 6);
                    ra3Var.p(true);
                    ra3Var.p(false);
                    ra3Var.p(true);
                }
                break;
            default:
                q05 q05Var = (q05) obj8;
                qz6 qz6Var4 = (qz6) obj7;
                en7 en7Var = (en7) obj6;
                qz6 qz6Var5 = (qz6) obj5;
                dt7 dt7Var = (dt7) obj4;
                Activity activity = (Activity) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                    int iHashCode3 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL3 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, iu4Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL3);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD3);
                    boolean zH = ra3Var2.h(q05Var);
                    Object objO3 = ra3Var2.O();
                    if (zH || objO3 == lo8Var) {
                        objO3 = new ak4(q05Var, 27);
                        ra3Var2.k0(objO3);
                    }
                    yg7.c(R.drawable.ic_crown_2, R.string.dialog_unlock_title, (x83) objO3, ra3Var2, 6);
                    om7 om7Var = (om7) qz6Var4.getValue();
                    String str = om7Var != null ? om7Var.a : null;
                    lu4 lu4VarO = x79.o(new k74(1.0f, false), st6.d / 2.0f);
                    z20 z20Var = ro3.i0;
                    boolean zH2 = ra3Var2.h(en7Var) | ra3Var2.f(qz6Var5) | ra3Var2.f(str) | ra3Var2.h(dt7Var) | ra3Var2.f(qz6Var4) | ra3Var2.h(activity);
                    Object objO4 = ra3Var2.O();
                    if (zH2 || objO4 == lo8Var) {
                        objO4 = new q70(qz6Var5, en7Var, str, dt7Var, qz6Var4, activity, 6);
                        ra3Var2.k0(objO4);
                    }
                    s8a.a(lu4VarO, null, null, null, z20Var, null, false, null, (z83) objO4, ra3Var2, 196608, 478);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ l21(q05 q05Var, oy4 oy4Var, en7 en7Var, oy4 oy4Var2, dt7 dt7Var, Activity activity) {
        this.U = 3;
        this.V = q05Var;
        this.W = oy4Var;
        this.X = en7Var;
        this.Y = oy4Var2;
        this.Z = dt7Var;
        this.a0 = activity;
    }

    public /* synthetic */ l21(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, j93 j93Var, int i, int i2) {
        this.U = i2;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
        this.Z = obj5;
        this.a0 = j93Var;
    }
}
