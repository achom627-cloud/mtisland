package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n20 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ pq5 b0;
    public final /* synthetic */ xg7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n20(pq5 pq5Var, xg7 xg7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = pq5Var;
        this.c0 = xg7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((n20) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                n20 n20Var = new n20(this.b0, this.c0, rp1Var, 0);
                n20Var.a0 = obj;
                return n20Var;
            default:
                n20 n20Var2 = new n20(this.b0, this.c0, rp1Var, 1);
                n20Var2.a0 = obj;
                return n20Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        xg7 xg7Var = this.c0;
        pq5 pq5Var = this.b0;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    m20 m20Var = new m20((gr1) this.a0, xg7Var, null);
                    this.Z = 1;
                    return w0a.b(pq5Var, m20Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    p20 p20Var = new p20((gr1) this.a0, xg7Var, rp1Var, 0);
                    this.Z = 1;
                    return ((l67) pq5Var).X0(p20Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
