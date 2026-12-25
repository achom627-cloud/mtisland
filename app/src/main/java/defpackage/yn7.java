package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class yn7 extends qu4 {
    public final float b;
    public final float c;

    public yn7(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        zn7 zn7Var = new zn7();
        zn7Var.i0 = this.b;
        zn7Var.j0 = this.c;
        return zn7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yn7)) {
            return false;
        }
        yn7 yn7Var = (yn7) obj;
        return ch2.b(this.b, yn7Var.b) && ch2.b(this.c, yn7Var.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        zn7 zn7Var = (zn7) ku4Var;
        zn7Var.i0 = this.b;
        zn7Var.j0 = this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
