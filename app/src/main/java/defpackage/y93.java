package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class y93 extends ee0 implements x93, f34, j93 {
    public final int a0;

    public y93(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.a0 = i;
    }

    @Override // defpackage.ee0
    public final f34 b() {
        m26.a.getClass();
        return this;
    }

    @Override // defpackage.x93
    public final int e() {
        return this.a0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof y93) {
            y93 y93Var = (y93) obj;
            return this.X.equals(y93Var.X) && this.Y.equals(y93Var.Y) && oz3.d(this.V, y93Var.V) && f().equals(y93Var.f());
        }
        if (!(obj instanceof y93)) {
            return false;
        }
        f34 f34Var = this.U;
        if (f34Var == null) {
            b();
            this.U = this;
            this = this;
        } else {
            r2 = f34Var;
        }
        return obj.equals(r2);
    }

    public final int hashCode() {
        f();
        return this.Y.hashCode() + kq5.f(f().hashCode() * 31, 31, this.X);
    }

    public final String toString() {
        f34 f34Var = this.U;
        if (f34Var == null) {
            b();
            this.U = this;
            f34Var = this;
        }
        if (f34Var != this) {
            return f34Var.toString();
        }
        String str = this.X;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : kq5.o("function ", str, " (Kotlin reflection is not available)");
    }

    public y93(int i, Class cls, String str, String str2, int i2) {
        this(i, de0.U, cls, str, str2, i2, 0);
    }
}
