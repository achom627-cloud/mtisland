package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j7a extends x8a {
    public final jh9 Z;

    public /* synthetic */ j7a(jh9 jh9Var) {
        super(false, null, null, 0);
        this.Z = jh9Var;
    }

    @Override // defpackage.x8a
    public final String u() {
        try {
            return (String) this.Z.call();
        } catch (Exception e) {
            e83.r(e);
            return null;
        }
    }
}
