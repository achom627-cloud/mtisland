package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i24 extends s24 {
    public final boolean U;
    public final String V;

    public i24(String str, boolean z) {
        str.getClass();
        this.U = z;
        this.V = str.toString();
    }

    @Override // defpackage.s24
    public final String b() {
        return this.V;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i24.class != obj.getClass()) {
            return false;
        }
        i24 i24Var = (i24) obj;
        return this.U == i24Var.U && oz3.d(this.V, i24Var.V);
    }

    public final int hashCode() {
        return this.V.hashCode() + (Boolean.hashCode(this.U) * 31);
    }

    @Override // defpackage.s24
    public final String toString() {
        boolean z = this.U;
        String str = this.V;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        k27.a(sb, str);
        return sb.toString();
    }
}
