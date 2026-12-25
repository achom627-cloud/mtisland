package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eb8 {
    public final db8 a;
    public final pe8 b;

    public eb8(db8 db8Var, pe8 pe8Var) {
        this.a = db8Var;
        c89.n(pe8Var, "status is null");
        this.b = pe8Var;
    }

    public static eb8 a(db8 db8Var) {
        c89.e("state is TRANSIENT_ERROR. Use forError() instead", db8Var != db8.W);
        return new eb8(db8Var, pe8.e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eb8)) {
            return false;
        }
        eb8 eb8Var = (eb8) obj;
        return this.a.equals(eb8Var.a) && this.b.equals(eb8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    public final String toString() {
        pe8 pe8Var = this.b;
        boolean zF = pe8Var.f();
        db8 db8Var = this.a;
        if (zF) {
            return db8Var.toString();
        }
        String string = db8Var.toString();
        String string2 = pe8Var.toString();
        StringBuilder sb = new StringBuilder(string.length() + 1 + string2.length() + 1);
        sb.append(string);
        sb.append('(');
        sb.append(string2);
        sb.append(')');
        return sb.toString();
    }
}
