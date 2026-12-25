package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z80 implements cc7 {
    public final go6 a;
    public final float b;

    public z80(go6 go6Var, float f) {
        this.a = go6Var;
        this.b = f;
    }

    @Override // defpackage.cc7
    public final long a() {
        int i = ef1.k;
        return ef1.j;
    }

    @Override // defpackage.cc7
    public final x80 b() {
        return this.a;
    }

    @Override // defpackage.cc7
    public final float c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z80)) {
            return false;
        }
        z80 z80Var = (z80) obj;
        return oz3.d(this.a, z80Var.a) && Float.compare(this.b, z80Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.a + ", alpha=" + this.b + ")";
    }
}
