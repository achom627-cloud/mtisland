package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vp0 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ float V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ vp0(x83 x83Var, x83 x83Var2, ed0 ed0Var, float f, y00 y00Var) {
        this.W = x83Var;
        this.X = x83Var2;
        this.Y = ed0Var;
        this.V = f;
        this.Z = y00Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        Object obj5 = this.W;
        switch (i) {
            case 0:
                ed0 ed0Var = (ed0) obj3;
                y00 y00Var = (y00) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float fFloatValue = ((Number) ((x83) obj5).c()).floatValue();
                float fFloatValue2 = ((Number) ((x83) obj4).c()).floatValue();
                boolean z = ed0Var.Q;
                float fE = q58.e(0.3f, 1.0f, fFloatValue2) * (z ? 1.0f : q58.e(ed0Var.P, 1.0f, fFloatValue));
                v66Var.r(fE);
                v66Var.s(fE);
                v66Var.c(fFloatValue * fFloatValue2);
                y40 y40Var = null;
                float fI = 0.0f;
                if (v66Var.X >= 0.01f) {
                    if (!z) {
                        float f = this.V;
                        fI = ln4.i(((1.0f - fFloatValue2) * f * 1.0f) + (((1.0f - fFloatValue) * f) / 2.0f));
                    }
                    if (fI > 0.5f) {
                        if (fI != y00Var.U) {
                            y00Var.U = fI;
                            y00Var.V = new y40(fI, fI, 3);
                        }
                        y40Var = (y40) y00Var.V;
                    }
                    v66Var.k(y40Var);
                    v66Var.j((v66Var.p0 != null || v66Var.X < 1.0f) ? 1 : 0);
                } else {
                    v66Var.c(0.0f);
                    v66Var.k(null);
                    v66Var.j(0);
                }
                break;
            default:
                long jLongValue = ((Long) obj).longValue();
                Object obj6 = ((j26) obj5).U;
                obj6.getClass();
                p7a.g((wl) obj6, jLongValue, this.V, (pl) obj4, (bm) obj3, (z83) obj2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ vp0(j26 j26Var, float f, pl plVar, bm bmVar, z83 z83Var) {
        this.W = j26Var;
        this.V = f;
        this.X = plVar;
        this.Y = bmVar;
        this.Z = z83Var;
    }
}
