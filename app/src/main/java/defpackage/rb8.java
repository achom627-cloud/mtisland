package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rb8 {
    public static final nn1 d;
    public static final nn1 e;
    public static final nn1 f;
    public static final nn1 g;
    public final List a;
    public final fa8 b;
    public final int c;

    static {
        int i = 4;
        d = new nn1("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE", i);
        e = new nn1("io.grpc.EquivalentAddressGroup.LOCALITY", i);
        f = new nn1("io.grpc.EquivalentAddressGroup.BACKEND_SERVICE", i);
        g = new nn1("io.grpc.EquivalentAddressGroup.ATTR_WEIGHT", i);
    }

    public rb8(List list, fa8 fa8Var) {
        c89.e("addrs is empty", !list.isEmpty());
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.a = listUnmodifiableList;
        c89.n(fa8Var, "attrs");
        this.b = fa8Var;
        this.c = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb8)) {
            return false;
        }
        rb8 rb8Var = (rb8) obj;
        List list = this.a;
        int size = list.size();
        List list2 = rb8Var.a;
        if (size != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!((SocketAddress) list.get(i)).equals(list2.get(i))) {
                return false;
            }
        }
        return this.b.equals(rb8Var.b);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String string = this.b.a.toString();
        StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + string.length() + 1);
        sb.append('[');
        sb.append(strValueOf);
        sb.append('/');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
