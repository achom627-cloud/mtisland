package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o61 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ p61 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o61(p61 p61Var, boolean z, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = p61Var;
        this.a0 = z;
        this.b0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((o61) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new o61(this.Z, this.a0, this.b0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        Object value;
        if1 if1VarA;
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            p61 p61Var = this.Z;
            boolean z = ((l61) p61Var.k.U.getValue()).b;
            tz6 tz6Var = p61Var.i;
            do {
                value = tz6Var.getValue();
                if1VarA = if1.a((if1) value, 31);
                boolean z2 = this.a0;
                int i2 = this.b0;
                if (z2) {
                    if (z) {
                        if1VarA.d = Integer.valueOf(i2);
                    } else {
                        if1VarA.b = i2;
                    }
                } else if (z) {
                    if1VarA.e = Integer.valueOf(i2);
                } else {
                    if1VarA.c = i2;
                }
            } while (!tz6Var.j(value, if1VarA));
            dq6 dq6Var = p61Var.f;
            this.Y = 1;
            Object objB = dq6Var.b(pl7.a, this);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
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
