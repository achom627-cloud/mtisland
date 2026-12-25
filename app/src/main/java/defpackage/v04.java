package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class v04 extends f14 implements t04 {
    public final boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(t04 t04Var) {
        super(true);
        boolean z = true;
        Y(t04Var);
        qa1 qa1VarP = P();
        ra1 ra1Var = qa1VarP instanceof ra1 ? (ra1) qa1VarP : null;
        if (ra1Var == null) {
            z = false;
            break;
        }
        f14 f14VarQ = ra1Var.q();
        while (!f14VarQ.M()) {
            qa1 qa1VarP2 = f14VarQ.P();
            ra1 ra1Var2 = qa1VarP2 instanceof ra1 ? (ra1) qa1VarP2 : null;
            if (ra1Var2 == null) {
                z = false;
                break;
            }
            f14VarQ = ra1Var2.q();
        }
        this.Y = z;
    }

    @Override // defpackage.f14
    public final boolean M() {
        return this.Y;
    }

    @Override // defpackage.f14
    public final boolean N() {
        return true;
    }

    public final boolean y0() {
        return e0(mm7.a);
    }
}
