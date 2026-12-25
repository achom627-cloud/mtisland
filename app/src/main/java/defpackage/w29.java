package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w29 implements n49 {
    public static final Object W = new Object();
    public volatile Object U = W;
    public volatile n49 V;

    public w29(n49 n49Var) {
        this.V = n49Var;
    }

    @Override // defpackage.n49, defpackage.hl8
    public final Object zza() {
        Object objZza;
        Object obj = this.U;
        Object obj2 = W;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.U;
                if (objZza == obj2) {
                    objZza = this.V.zza();
                    this.U = objZza;
                    this.V = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}
