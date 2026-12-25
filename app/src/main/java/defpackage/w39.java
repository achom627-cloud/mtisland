package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w39 implements u13 {
    public final /* synthetic */ f26 U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ boolean W;

    public w39(f26 f26Var, u13 u13Var, boolean z) {
        this.U = f26Var;
        this.V = u13Var;
        this.W = z;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        Object objB;
        ah2 ah2Var = (ah2) obj;
        Object[] objArr = {wg2.class, xg2.class};
        hr1 hr1Var = hr1.U;
        u13 u13Var = this.V;
        mm7 mm7Var = mm7.a;
        if (ah2Var != null) {
            int i = 0;
            while (i < 2) {
                Object obj2 = objArr[i];
                if (obj2 instanceof Class) {
                    if (((Class) obj2).isInstance(ah2Var)) {
                        break;
                    }
                    i++;
                } else {
                    if (obj2.equals(ah2Var)) {
                        break;
                    }
                    i++;
                }
            }
            if (i == 0) {
                this.U.U = true;
                return mm7Var;
            }
            if (i == 1) {
                Object objB2 = u13Var.b(ah2Var, rp1Var);
                if (objB2 == hr1Var) {
                    return objB2;
                }
            } else if (this.W) {
            }
        } else if (this.W && (objB = u13Var.b(ah2Var, rp1Var)) == hr1Var) {
            return objB;
        }
        return mm7Var;
    }
}
