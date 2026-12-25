package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class is6 extends e67 implements n93 {
    public long Y;
    public int Z;
    public final /* synthetic */ os6 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ ed0 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is6(os6 os6Var, oy4 oy4Var, boolean z, lj ljVar, lj ljVar2, ed0 ed0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = os6Var;
        this.b0 = oy4Var;
        this.c0 = z;
        this.d0 = ljVar;
        this.e0 = ljVar2;
        this.f0 = ed0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((is6) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new is6(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        long j;
        int i = this.Z;
        ed0 ed0Var = this.f0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (i == 0) {
            fy9.e(obj);
            os6 os6Var = this.a0;
            if (os6Var != null) {
                long id = os6Var.getId();
                oy4 oy4Var = this.b0;
                Long l = (Long) oy4Var.getValue();
                oy4Var.setValue(new Long(id));
                if (l != null && l.longValue() != id && !this.c0 && ((Number) this.d0.e()).floatValue() >= 0.5f) {
                    Float f = new Float(1.0f);
                    lj7 lj7VarF = u2a.f(ln4.i(x3a.e(ed0Var) * 90.0f), 0, nm2.a, 2);
                    this.Y = id;
                    this.Z = 1;
                    if (lj.c(this.e0, f, lj7VarF, null, null, this, 12) != hr1Var) {
                        j = id;
                    }
                }
            }
        }
        if (i != 1) {
            if (i == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = this.Y;
        fy9.e(obj);
        Float f2 = new Float(0.0f);
        xy6 xy6VarE = u2a.e(0.42f, 520.0f / (x3a.e(ed0Var) * x3a.e(ed0Var)), null, 4);
        this.Y = j;
        this.Z = 2;
        return lj.c(this.e0, f2, xy6VarE, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
    }
}
