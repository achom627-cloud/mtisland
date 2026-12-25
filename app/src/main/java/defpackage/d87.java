package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d87 extends f66 implements n93 {
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ gr1 Y;
    public final /* synthetic */ ss5 Z;
    public final /* synthetic */ z83 a0;
    public final /* synthetic */ z83 b0;
    public final /* synthetic */ o93 c0;
    public final /* synthetic */ z83 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d87(gr1 gr1Var, ss5 ss5Var, z83 z83Var, z83 z83Var2, o93 o93Var, z83 z83Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = gr1Var;
        this.Z = ss5Var;
        this.a0 = z83Var;
        this.b0 = z83Var2;
        this.c0 = o93Var;
        this.d0 = z83Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((d87) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        d87 d87Var = new d87(this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
        d87Var.X = obj;
        return d87Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.W;
        if (i == 0) {
            fy9.e(obj);
            k67 k67Var = (k67) this.X;
            this.W = 1;
            Object objG = i87.g(k67Var, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this);
            hr1 hr1Var = hr1.U;
            if (objG == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
