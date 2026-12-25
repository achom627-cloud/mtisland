package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wc4 {
    public static final List b = qz8.l(new wc4(1), new wc4(2), new wc4(4));
    public final int a;

    public /* synthetic */ wc4(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wc4) {
            return this.a == ((wc4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (i == 1) {
            return "CR";
        }
        if (i == 2) {
            return "LF";
        }
        if (i == 4) {
            return "CRLF";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : b) {
            if ((((wc4) obj).a | i) == i) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }
}
