package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nv7 {
    public final int a;
    public final Locale b;
    public final boolean c;

    public nv7(int i, Locale locale, boolean z) {
        locale.getClass();
        this.a = i;
        this.b = locale;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv7)) {
            return false;
        }
        nv7 nv7Var = (nv7) obj;
        return this.a == nv7Var.a && oz3.d(this.b, nv7Var.b) && this.c == nv7Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Setup(mode=" + this.a + ", locale=" + this.b + ", downloaded=" + this.c + ")";
    }
}
