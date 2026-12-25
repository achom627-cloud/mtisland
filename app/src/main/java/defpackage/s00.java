package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s00 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ pc2 Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s00(pc2 pc2Var, float f, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = pc2Var;
        this.a0 = f;
        this.b0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((s00) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new s00(this.Z, this.a0, this.b0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        pc2 pc2Var = this.Z;
        lj ljVar = pc2Var.u0;
        if (ljVar != null) {
            float f = this.a0;
            Float f2 = new Float(f);
            float f3 = f + 1.0f;
            ljVar.j(f2, new Float(f3));
            Float f4 = new Float(f3);
            iv3 iv3VarB = u2a.b(u2a.f(this.b0, 0, nm2.d, 2), c46.U, 0L, 4);
            r00 r00Var = new r00(pc2Var, 0);
            this.Y = 1;
            Object objC = lj.c(ljVar, f4, iv3VarB, null, r00Var, this, 4);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        }
        return mm7Var;
    }
}
