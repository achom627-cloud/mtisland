package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class a17 {
    public static final z07 Companion = new z07();
    public final p07 a;
    public final p07 b;
    public final p07 c;

    public /* synthetic */ a17(int i, p07 p07Var, p07 p07Var2, p07 p07Var3) {
        this.a = (i & 1) == 0 ? new p07(false, false, false) : p07Var;
        if ((i & 2) == 0) {
            this.b = new p07(false, false, false);
        } else {
            this.b = p07Var2;
        }
        if ((i & 4) == 0) {
            this.c = new p07(false, false, false);
        } else {
            this.c = p07Var3;
        }
    }

    public static a17 a(a17 a17Var, p07 p07Var, p07 p07Var2, p07 p07Var3, int i) {
        if ((i & 1) != 0) {
            p07Var = a17Var.a;
        }
        if ((i & 2) != 0) {
            p07Var2 = a17Var.b;
        }
        if ((i & 4) != 0) {
            p07Var3 = a17Var.c;
        }
        a17Var.getClass();
        p07Var.getClass();
        p07Var2.getClass();
        p07Var3.getClass();
        return new a17(p07Var, p07Var2, p07Var3);
    }

    public final p07 b(l07 l07Var) {
        l07Var.getClass();
        int iOrdinal = l07Var.ordinal();
        if (iOrdinal == 0) {
            return this.a;
        }
        if (iOrdinal == 1) {
            return this.b;
        }
        if (iOrdinal == 2) {
            return this.c;
        }
        ev2.m();
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a17)) {
            return false;
        }
        a17 a17Var = (a17) obj;
        return oz3.d(this.a, a17Var.a) && oz3.d(this.b, a17Var.b) && oz3.d(this.c, a17Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "StatusBarHidingSettings(collapsed=" + this.a + ", mini=" + this.b + ", expanded=" + this.c + ")";
    }

    public a17(p07 p07Var, p07 p07Var2, p07 p07Var3) {
        this.a = p07Var;
        this.b = p07Var2;
        this.c = p07Var3;
    }

    public /* synthetic */ a17() {
        this(new p07(false, false, false), new p07(false, false, false), new p07(false, false, false));
    }
}
