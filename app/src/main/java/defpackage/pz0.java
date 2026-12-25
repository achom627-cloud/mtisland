package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pz0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ lj Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ up0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz0(lj ljVar, boolean z, float f, float f2, up0 up0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ljVar;
        this.a0 = z;
        this.b0 = f;
        this.c0 = f2;
        this.d0 = up0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((pz0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new pz0(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            g26 g26Var = new g26();
            lj ljVar = this.Z;
            g26Var.U = ((Number) ljVar.e()).floatValue();
            f26 f26Var = new f26();
            tw0 tw0VarO = a5a.o(new nz0(ljVar, 0));
            oz0 oz0Var = new oz0(f26Var, this.a0, this.b0, this.c0, g26Var, this.Z, this.d0);
            this.Y = 1;
            Object objA = tw0VarO.a(oz0Var, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
