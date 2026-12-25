package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x24 extends f66 implements o93 {
    public int W;
    public /* synthetic */ y82 X;
    public final /* synthetic */ f Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(f fVar, rp1 rp1Var) {
        super(3, rp1Var);
        this.Y = fVar;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        x24 x24Var = new x24(this.Y, (rp1) obj3);
        x24Var.X = (y82) obj;
        return x24Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        f fVar = this.Y;
        h0 h0Var = (h0) fVar.c;
        y82 y82Var = this.X;
        int i = this.W;
        if (i == 0) {
            fy9.e(obj);
            byte bW = h0Var.w();
            if (bW == 1) {
                return fVar.g(true);
            }
            if (bW == 0) {
                return fVar.g(false);
            }
            if (bW != 6) {
                if (bW == 8) {
                    return fVar.f();
                }
                h0.r(h0Var, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.X = null;
            this.W = 1;
            obj = f.d(fVar, y82Var, this);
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
        return (z14) obj;
    }
}
