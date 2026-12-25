package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ha extends e67 implements p93 {
    public int Y;
    public /* synthetic */ bb Z;
    public /* synthetic */ ll4 a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ fb c0;
    public final /* synthetic */ float d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(fb fbVar, float f, rp1 rp1Var) {
        super(4, rp1Var);
        this.c0 = fbVar;
        this.d0 = f;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        ha haVar = new ha(this.c0, this.d0, (rp1) obj4);
        haVar.Z = (bb) obj;
        haVar.a0 = (ll4) obj2;
        haVar.b0 = obj3;
        return haVar.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            bb bbVar = this.Z;
            float fD = this.a0.d(this.b0);
            if (!Float.isNaN(fD)) {
                g26 g26Var = new g26();
                fb fbVar = this.c0;
                float fI = Float.isNaN(fbVar.j.i()) ? 0.0f : fbVar.j.i();
                g26Var.U = fI;
                yl ylVar = fbVar.c;
                ud0 ud0Var = new ud0(19, bbVar, g26Var);
                this.Z = null;
                this.a0 = null;
                this.Y = 1;
                Object objA = p7a.a(fI, fD, this.d0, ylVar, ud0Var, this);
                hr1 hr1Var = hr1.U;
                if (objA == hr1Var) {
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
