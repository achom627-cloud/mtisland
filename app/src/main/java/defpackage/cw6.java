package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cw6 implements sk2 {
    public final int a;

    public cw6(int i) {
        this.a = i;
    }

    @Override // defpackage.yl
    public final gs7 a(oj7 oj7Var) {
        return new ko6(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cw6) && ((cw6) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }
}
