package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cj6 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ lj c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj6(boolean z, int i, float f, lj ljVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = i;
        this.b0 = f;
        this.c0 = ljVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((cj6) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new cj6(this.Z, this.a0, this.b0, this.c0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            if (this.Z) {
                float f = (-this.a0) * this.b0 * 35.0f;
                xy6 xy6VarE = u2a.e(0.78f, 150.0f, null, 4);
                Float f2 = new Float(0.0f);
                Float f3 = new Float(f);
                this.Y = 1;
                Object objC = lj.c(this.c0, f2, xy6VarE, f3, null, this, 8);
                hr1 hr1Var = hr1.U;
                if (objC == hr1Var) {
                    return hr1Var;
                }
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
