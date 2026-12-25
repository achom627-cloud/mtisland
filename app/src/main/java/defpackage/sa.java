package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sa extends e67 implements o93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ ta a0;
    public final /* synthetic */ g26 b0;
    public final /* synthetic */ float c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(ta taVar, g26 g26Var, float f, rp1 rp1Var) {
        super(3, rp1Var);
        this.a0 = taVar;
        this.b0 = g26Var;
        this.c0 = f;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        g26 g26Var = this.b0;
        float f = this.c0;
        sa saVar = new sa(this.a0, g26Var, f, (rp1) obj3);
        saVar.Z = (cb) obj;
        return saVar.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        g26 g26Var;
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            cb cbVar = (cb) this.Z;
            ta taVar = this.a0;
            ra raVar = new ra(0, taVar, cbVar);
            v03 v03Var = taVar.F0;
            if (v03Var == null) {
                oz3.i("resolvedFlingBehavior");
                throw null;
            }
            g26 g26Var2 = this.b0;
            this.Z = g26Var2;
            this.Y = 1;
            obj = v03Var.a(raVar, this.c0, this);
            hr1 hr1Var = hr1.U;
            if (obj == hr1Var) {
                return hr1Var;
            }
            g26Var = g26Var2;
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g26Var = (g26) this.Z;
            fy9.e(obj);
        }
        g26Var.U = ((Number) obj).floatValue();
        return mm7.a;
    }
}
