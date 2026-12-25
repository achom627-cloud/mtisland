package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s44 {
    public final Integer a;
    public final Set b;
    public final e04 c;

    public s44(Set set, e04 e04Var) {
        set.getClass();
        this.a = 5;
        this.b = set;
        this.c = e04Var;
    }

    public final boolean equals(Object obj) {
        return obj instanceof s44;
    }

    public final int hashCode() {
        return Long.hashCode(398591036L);
    }

    public final String toString() {
        Integer num = this.a;
        if (num == null) {
            return "398591036 without alias";
        }
        return "398591036 with alias " + num.intValue();
    }
}
