package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oy6 extends ry6 {
    public final String a;
    public final ArrayList b;

    public oy6(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oy6)) {
            return false;
        }
        oy6 oy6Var = (oy6) obj;
        return this.a.equals(oy6Var.a) && this.b.equals(oy6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str = this.a;
        int length = str.length();
        ArrayList arrayList = this.b;
        StringBuilder sb = new StringBuilder(length + 37 + String.valueOf(arrayList).length() + 1);
        sb.append("FinalTextResponse(text=");
        sb.append(str);
        sb.append(", wordTimings=");
        sb.append(arrayList);
        sb.append(')');
        return sb.toString();
    }
}
