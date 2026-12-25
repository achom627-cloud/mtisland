package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jx0 extends e67 implements r93 {
    public /* synthetic */ List Y;
    public /* synthetic */ er0 Z;
    public /* synthetic */ Map a0;
    public /* synthetic */ int b0;
    public /* synthetic */ List c0;
    public final /* synthetic */ qx0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx0(qx0 qx0Var, rp1 rp1Var) {
        super(6, rp1Var);
        this.d0 = qx0Var;
    }

    @Override // defpackage.r93
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int iIntValue = ((Number) obj4).intValue();
        jx0 jx0Var = new jx0(this.d0, (rp1) obj6);
        jx0Var.Y = (List) obj;
        jx0Var.Z = (er0) obj2;
        jx0Var.a0 = (Map) obj3;
        jx0Var.b0 = iIntValue;
        jx0Var.c0 = (List) obj5;
        mm7 mm7Var = mm7.a;
        jx0Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        hr0 hr0VarH;
        dm1 dm1VarD;
        dm1 dm1VarD2;
        tz6 tz6Var = this.d0.x0;
        List list = this.Y;
        Object gr0Var = this.Z;
        Map map = this.a0;
        int i = this.b0;
        List list2 = this.c0;
        fy9.e(obj);
        os6 os6Var = (os6) df1.H(list2);
        boolean z = false;
        boolean z2 = i == 2;
        if (z2 || (i == 1 && list2.size() > 1)) {
            z = true;
        }
        if (gr0Var != null) {
            if (z2) {
                if (gr0Var instanceof hr0) {
                    hr0 hr0Var = (hr0) gr0Var;
                    gr0Var = hr0.h(hr0Var, hr0Var.a.i());
                } else if (gr0Var instanceof gr0) {
                    gr0 gr0Var2 = (gr0) gr0Var;
                    nv2 nv2VarA = gr0Var2.a;
                    nv2VarA.getClass();
                    List listB = st9.b(nv2VarA);
                    Long lValueOf = (listB == null || (dm1VarD2 = ym1.d(listB, st9.d(nv2VarA).c, true)) == null) ? null : Long.valueOf(dm1VarD2.a);
                    List listC = st9.c(nv2VarA);
                    Long lValueOf2 = (listC == null || (dm1VarD = ym1.d(listC, st9.f(nv2VarA).c, true)) == null) ? null : Long.valueOf(dm1VarD.a);
                    if (lValueOf != null || lValueOf2 != null) {
                        nv2VarA = nv2.a(nv2VarA, null, null, null, null, 0L, 0L, 0L, 0L, false, false, false, false, lValueOf != null ? (int) lValueOf.longValue() : nv2VarA.o, lValueOf2 != null ? (int) lValueOf2.longValue() : nv2VarA.p, null, null, null, null, 0L, 0L, false, false, null, null, 1073692671);
                    }
                    gr0Var = new gr0(nv2VarA, gr0Var2.b);
                }
            }
            tz6Var.getClass();
            tz6Var.l(null, gr0Var);
        } else if (os6Var instanceof ns6) {
            if (z) {
                hr0 hr0Var2 = ((ns6) os6Var).a;
                hr0VarH = hr0.h(hr0Var2, hr0Var2.a.i());
            } else {
                hr0VarH = ((ns6) os6Var).a;
            }
            tz6Var.getClass();
            tz6Var.l(null, hr0VarH);
        } else {
            y31 y31Var = (y31) df1.H(list);
            if (y31Var != null) {
                k21 k21Var = y31Var.a;
                k21 k21VarO = z ? ym1.o(k21Var) : k21Var;
                fs4 fs4Var = (fs4) map.get(k21Var.c);
                if (fs4Var == null) {
                    fs4Var = new fs4(false, null, null, null, null, false, 63);
                }
                fr0 fr0VarE = ym1.e(k21VarO, fs4Var);
                tz6Var.getClass();
                tz6Var.l(null, fr0VarE);
            } else {
                tz6Var.k(null);
            }
        }
        return mm7.a;
    }
}
