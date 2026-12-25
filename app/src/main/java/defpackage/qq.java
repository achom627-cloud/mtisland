package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qq {
    public final String a;
    public final ye b;
    public final ye c;

    public qq(String str, ye yeVar, ye yeVar2) {
        str.getClass();
        this.a = str;
        this.b = yeVar;
        this.c = yeVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qq) {
            qq qqVar = (qq) obj;
            if (oz3.d(this.a, qqVar.a) && this.b == qqVar.b && oz3.d(this.c, qqVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        ye yeVar = this.c;
        return iHashCode + (yeVar == null ? 0 : yeVar.hashCode());
    }

    public final String toString() {
        return "AppIcons(packageName=" + this.a + ", icon=" + this.b + ", monochromeIcon=" + this.c + ")";
    }
}
