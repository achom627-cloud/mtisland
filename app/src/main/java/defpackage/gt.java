package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class gt extends qu4 {
    public final float b;
    public final boolean c;

    public gt(float f, boolean z) {
        this.b = f;
        this.c = z;
        if (f > 0.0f) {
            return;
        }
        tv3.a("aspectRatio " + f + " must be > 0");
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ht htVar = new ht();
        htVar.i0 = this.b;
        htVar.j0 = this.c;
        return htVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        gt gtVar = obj instanceof gt ? (gt) obj : null;
        if (gtVar != null && this.b == gtVar.b) {
            return this.c == ((gt) obj).c;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ht htVar = (ht) ku4Var;
        htVar.i0 = this.b;
        htVar.j0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
