package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ia extends e67 implements p93 {
    public int Y;
    public /* synthetic */ cb Z;
    public /* synthetic */ c92 a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ gb c0;
    public final /* synthetic */ yl d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(gb gbVar, yl ylVar, rp1 rp1Var) {
        super(4, rp1Var);
        this.c0 = gbVar;
        this.d0 = ylVar;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        ia iaVar = new ia(this.c0, this.d0, (rp1) obj4);
        iaVar.Z = (cb) obj;
        iaVar.a0 = (c92) obj2;
        iaVar.b0 = obj3;
        return iaVar.x(mm7.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0070  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objA;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        if (i == 0) {
            fy9.e(obj);
            cb cbVar = this.Z;
            c92 c92Var = this.a0;
            Object obj2 = this.b0;
            gb gbVar = this.c0;
            float fI = ((fi5) gbVar.j).i();
            this.Z = null;
            this.a0 = null;
            this.Y = 1;
            float f = c92Var.f(obj2);
            g26 g26Var = new g26();
            g26Var.U = Float.isNaN(((fi5) gbVar.i).i()) ? 0.0f : ((fi5) gbVar.i).i();
            boolean zIsNaN = Float.isNaN(f);
            hr1 hr1Var = hr1.U;
            if (zIsNaN) {
                objA = mm7Var;
            } else {
                float f2 = g26Var.U;
                if (f2 == f) {
                    objA = mm7Var;
                } else {
                    objA = p7a.a(f2, f, fI, this.d0, new ud0(18, cbVar, g26Var), this);
                    if (objA != hr1Var) {
                        objA = mm7Var;
                    }
                }
            }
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
        return mm7Var;
    }
}
