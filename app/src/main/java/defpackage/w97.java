package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w97 extends o97 {
    public final String b;
    public final int c;
    public final z83 d;

    public w97(Object obj, String str, int i, z83 z83Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = z83Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return hi0.j(this.c, ")", sb);
    }
}
