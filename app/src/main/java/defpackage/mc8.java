package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mc8 extends uc8 {
    public final pc8 a;

    public mc8(pc8 pc8Var) {
        c89.n(pc8Var, "result");
        this.a = pc8Var;
    }

    @Override // defpackage.uc8
    public final pc8 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mc8) {
            return this.a.equals(((mc8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String string = this.a.toString();
        StringBuilder sb = new StringBuilder(string.length() + 19);
        sb.append("FixedResultPicker(");
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }
}
