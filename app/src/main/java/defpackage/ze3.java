package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ze3 implements bx3 {
    public final /* synthetic */ int a;
    public String b;
    public String c;

    public ze3(int i, String str, String str2) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = str;
                this.c = str2;
                return;
            default:
                Object[] objArr = {str, 23};
                if (!(str.length() <= 23)) {
                    throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
                }
                this.b = str;
                this.c = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
        }
    }

    public String a(String str) {
        String str2 = this.c;
        return str2 == null ? str : str2.concat(str);
    }

    public boolean equals(Object obj) {
        switch (this.a) {
            case 2:
                if (!(obj instanceof dh5)) {
                    return false;
                }
                dh5 dh5Var = (dh5) obj;
                Object obj2 = dh5Var.a;
                String str = this.b;
                if (obj2 != str && !obj2.equals(str)) {
                    return false;
                }
                Object obj3 = dh5Var.b;
                String str2 = this.c;
                return obj3 == str2 || obj3.equals(str2);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.a) {
            case 2:
                String str = this.b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.bx3
    public yw3 toInstant() {
        throw new kr3(this.b + " when parsing an Instant from \"" + h99.j(this.c, 64) + '\"');
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "Pair{" + ((Object) this.b) + " " + ((Object) this.c) + "}";
            default:
                return super.toString();
        }
    }
}
