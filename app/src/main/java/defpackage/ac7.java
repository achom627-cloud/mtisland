package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ac7 {
    public final nm a;
    public final long b;
    public final ad7 c;

    public ac7(nm nmVar, long j, ad7 ad7Var) {
        ad7 ad7Var2;
        this.a = nmVar;
        this.b = faa.b(nmVar.V.length(), j);
        if (ad7Var != null) {
            ad7Var2 = new ad7(faa.b(nmVar.V.length(), ad7Var.a));
        } else {
            ad7Var2 = null;
        }
        this.c = ad7Var2;
    }

    public static ac7 a(ac7 ac7Var, nm nmVar, long j, int i) {
        if ((i & 1) != 0) {
            nmVar = ac7Var.a;
        }
        if ((i & 2) != 0) {
            j = ac7Var.b;
        }
        ad7 ad7Var = (i & 4) != 0 ? ac7Var.c : null;
        ac7Var.getClass();
        return new ac7(nmVar, j, ad7Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac7)) {
            return false;
        }
        ac7 ac7Var = (ac7) obj;
        return ad7.b(this.b, ac7Var.b) && oz3.d(this.c, ac7Var.c) && oz3.d(this.a, ac7Var.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = ad7.c;
        int iC = uq1.c(iHashCode, 31, this.b);
        ad7 ad7Var = this.c;
        return iC + (ad7Var != null ? Long.hashCode(ad7Var.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ad7.h(this.b) + ", composition=" + this.c + ")";
    }

    public ac7(String str, long j, int i) {
        this(new nm((i & 1) != 0 ? "" : str), (i & 2) != 0 ? ad7.b : j, (ad7) null);
    }
}
