package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ w Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(w wVar, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = wVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((v) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((v) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        w wVar = this.Z;
        switch (i) {
            case 0:
                return new v(wVar, rp1Var, 0);
            default:
                return new v(wVar, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        w wVar = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                if (wVar.x0 == null) {
                    ol3 ol3Var = new ol3();
                    nx4 nx4Var = wVar.k0;
                    if (nx4Var != null) {
                        t7a.e(wVar.L0(), null, null, new o(nx4Var, ol3Var, rp1Var, 0), 3);
                    }
                    wVar.x0 = ol3Var;
                }
                break;
            default:
                fy9.e(obj);
                ol3 ol3Var2 = wVar.x0;
                if (ol3Var2 != null) {
                    pl3 pl3Var = new pl3(ol3Var2);
                    nx4 nx4Var2 = wVar.k0;
                    if (nx4Var2 != null) {
                        t7a.e(wVar.L0(), null, null, new o(nx4Var2, pl3Var, rp1Var, 1), 3);
                    }
                    wVar.x0 = null;
                }
                break;
        }
        return mm7Var;
    }
}
