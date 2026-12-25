package defpackage;

import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zn8 implements ao8 {
    public final URI a;

    public /* synthetic */ zn8(URI uri) {
        uri.getClass();
        this.a = uri;
    }

    @Override // defpackage.ao8
    public final ce8 a(de8 de8Var, g84 g84Var) {
        return de8Var.a(this.a, g84Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zn8)) {
            return false;
        }
        return this.a.equals(((zn8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
