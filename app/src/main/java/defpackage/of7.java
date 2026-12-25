package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class of7 {
    public final int a;
    public final Integer b;
    public final pf7 c;
    public final List d;

    public of7(int i, Integer num, pf7 pf7Var, List list, int i2) {
        list = (i2 & 8) != 0 ? null : list;
        this.a = i;
        this.b = num;
        this.c = pf7Var;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of7)) {
            return false;
        }
        of7 of7Var = (of7) obj;
        return this.a == of7Var.a && oz3.d(this.b, of7Var.b) && this.c.equals(of7Var.c) && oz3.d(this.d, of7Var.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        List list = this.d;
        return (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "TipContent(title=" + this.a + ", descriptionResource=" + this.b + ", icon=" + this.c + ", menuSteps=" + this.d + ", buttonAction=null)";
    }
}
