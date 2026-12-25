package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zl7 implements vx3 {
    public final ji5 U;

    public zl7(ji5 ji5Var) {
        this.U = ji5Var;
    }

    @Override // defpackage.vx3
    public final int a() {
        return ((Number) this.U.getValue()).intValue();
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return (Integer) this.U.getValue();
    }

    public final String toString() {
        return "UnboxedIntState(baseState=" + this.U + ")@" + hashCode();
    }
}
