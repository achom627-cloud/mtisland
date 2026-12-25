package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rq6 extends e67 implements o93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ g26 a0;
    public final /* synthetic */ v03 b0;
    public final /* synthetic */ sq6 c0;
    public final /* synthetic */ float d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq6(g26 g26Var, v03 v03Var, sq6 sq6Var, float f, rp1 rp1Var) {
        super(3, rp1Var);
        this.a0 = g26Var;
        this.b0 = v03Var;
        this.c0 = sq6Var;
        this.d0 = f;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        sq6 sq6Var = this.c0;
        float f = this.d0;
        rq6 rq6Var = new rq6(this.a0, this.b0, sq6Var, f, (rp1) obj3);
        rq6Var.Z = (cb) obj;
        return rq6Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        g26 g26Var;
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            int i2 = 2;
            ra raVar = new ra(i2, this.c0, (cb) this.Z);
            g26 g26Var2 = this.a0;
            this.Z = g26Var2;
            this.Y = 1;
            Object objA = this.b0.a(raVar, this.d0, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
            obj = objA;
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
