package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gb7 extends e67 implements o93 {
    public int Y;
    public /* synthetic */ ss5 Z;
    public /* synthetic */ long a0;
    public final /* synthetic */ gr1 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ nx4 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb7(gr1 gr1Var, oy4 oy4Var, nx4 nx4Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.b0 = gr1Var;
        this.c0 = oy4Var;
        this.d0 = nx4Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        long j = ((p95) obj2).a;
        oy4 oy4Var = this.c0;
        nx4 nx4Var = this.d0;
        gb7 gb7Var = new gb7(this.b0, oy4Var, nx4Var, (rp1) obj3);
        gb7Var.Z = (ss5) obj;
        gb7Var.a0 = j;
        return gb7Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        gr1 gr1Var = this.b0;
        if (i == 0) {
            fy9.e(obj);
            ss5 ss5Var = this.Z;
            t7a.e(gr1Var, null, null, new r(this.c0, this.a0, this.d0, (rp1) null, 5), 3);
            this.Y = 1;
            obj = ss5Var.g(this);
            hr1 hr1Var = hr1.U;
            if (obj == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        t7a.e(gr1Var, null, null, new on(this.c0, ((Boolean) obj).booleanValue(), this.d0, null), 3);
        return mm7.a;
    }
}
