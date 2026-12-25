package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gi4 extends ii4 {
    public final Integer a;
    public final Integer b;
    public final Integer c;

    public gi4(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
        this.c = num2;
    }

    @Override // defpackage.ii4
    public final float a(ji4 ji4Var) {
        ji4Var.getClass();
        Integer num = this.c;
        if (num == null) {
            return 1.0f;
        }
        return xu9.b(num.intValue() / ji4Var.m, 0.0f, 1.0f);
    }

    @Override // defpackage.ii4
    public final float b(ji4 ji4Var) {
        ji4Var.getClass();
        return xu9.b(this.a.intValue() / ji4Var.m, 0.0f, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi4)) {
            return false;
        }
        gi4 gi4Var = (gi4) obj;
        return this.a.equals(gi4Var.a) && this.b.equals(gi4Var.b);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Frame(min=" + this.a + ", max=" + this.b + ", maxInclusive=true)";
    }
}
