package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class si3 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ qz6 b0;

    public /* synthetic */ si3(cg1 cg1Var, oy4 oy4Var, oy4 oy4Var2, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, dt7 dt7Var) {
        this.V = oy4Var;
        this.W = fi5Var;
        this.X = dt7Var;
        this.Y = cg1Var;
        this.Z = fi5Var2;
        this.a0 = fi5Var3;
        this.b0 = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        qz6 qz6Var = this.b0;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.a0;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                pi3 pi3Var = (pi3) obj6;
                vi3 vi3Var = (vi3) obj5;
                ih1 ih1Var = (ih1) obj4;
                qz6 qz6Var2 = (qz6) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else if (pi3Var != null) {
                    xz2 xz2Var = nt6.c;
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 22.0f, 7);
                    boolean zD = ra3Var.d(pi3Var.ordinal()) | ra3Var.h(vi3Var) | ra3Var.f(ih1Var);
                    qz6 qz6Var3 = this.Z;
                    boolean zF = zD | ra3Var.f(qz6Var3) | ra3Var.f(qz6Var2);
                    qz6 qz6Var4 = this.b0;
                    boolean zF2 = zF | ra3Var.f(qz6Var4);
                    Object objO = ra3Var.O();
                    if (zF2 || objO == wk1.a) {
                        objO = new is0(ih1Var, pi3Var, vi3Var, this.V, qz6Var3, qz6Var2, qz6Var4);
                        ra3Var.k0(objO);
                    }
                    s8a.a(xz2Var, null, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 6, 506);
                }
                break;
            case 1:
                fi5 fi5Var = (fi5) obj6;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                this.V.setValue(null);
                d19.d((dt7) obj5, (cg1) obj4, fi5Var, (fi5) this.Z, (fi5) obj3, (oy4) qz6Var, fi5Var.i(), fFloatValue, fFloatValue2);
                break;
            default:
                u10 u10Var = (u10) obj6;
                q05 q05Var = (q05) obj5;
                oy4 oy4Var = (oy4) obj4;
                List list = (List) obj3;
                oy4 oy4Var2 = (oy4) qz6Var;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    g69.a(i29.c(719351479, new jn6(this.Z, this.V, u10Var, q05Var, oy4Var, list, oy4Var2), ra3Var2), ra3Var2, 6);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ si3(ih1 ih1Var, pi3 pi3Var, vi3 vi3Var, oy4 oy4Var, qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3) {
        this.W = pi3Var;
        this.X = vi3Var;
        this.Y = ih1Var;
        this.Z = qz6Var;
        this.a0 = qz6Var2;
        this.b0 = qz6Var3;
        this.V = oy4Var;
    }

    public /* synthetic */ si3(oy4 oy4Var, oy4 oy4Var2, u10 u10Var, q05 q05Var, oy4 oy4Var3, List list, oy4 oy4Var4) {
        this.Z = oy4Var;
        this.V = oy4Var2;
        this.W = u10Var;
        this.X = q05Var;
        this.Y = oy4Var3;
        this.a0 = list;
        this.b0 = oy4Var4;
    }
}
