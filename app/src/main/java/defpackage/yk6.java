package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yk6 {
    public final String a;
    public final n93 b;
    public final boolean c;

    public /* synthetic */ yk6(String str) {
        this(str, new nj6(19));
    }

    public final String toString() {
        return hi0.k("AccessibilityKey: ", this.a);
    }

    public yk6(String str, n93 n93Var) {
        this.a = str;
        this.b = n93Var;
    }

    public yk6(String str, int i) {
        this(str);
        this.c = true;
    }

    public yk6(String str, boolean z, n93 n93Var) {
        this(str, n93Var);
        this.c = z;
    }
}
