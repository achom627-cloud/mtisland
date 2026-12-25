package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dt2 extends aq5 {
    public final vl6 l;
    public final g77 m;

    public dt2(String str, int i) {
        super(str, null, i);
        this.l = vl6.b;
        this.m = new g77(new ct2(i, str, this, 0));
    }

    @Override // defpackage.aq5, defpackage.rl6
    public final c2a c() {
        return this.l;
    }

    @Override // defpackage.aq5
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof rl6)) {
            return false;
        }
        rl6 rl6Var = (rl6) obj;
        return rl6Var.c() == vl6.b && this.a.equals(rl6Var.b()) && oz3.d(hg9.a(this), hg9.a(rl6Var));
    }

    @Override // defpackage.aq5
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        i0 i0Var = new i0(this);
        int iHashCode2 = 1;
        while (i0Var.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) i0Var.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.aq5, defpackage.rl6
    public final rl6 j(int i) {
        return ((rl6[]) this.m.getValue())[i];
    }

    @Override // defpackage.aq5
    public final String toString() {
        return df1.O(new mu3(2, this), ", ", this.a.concat("("), ")", null, 56);
    }
}
