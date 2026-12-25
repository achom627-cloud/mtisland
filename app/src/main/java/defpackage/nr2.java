package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nr2 implements bi5 {
    public static final nr2 c = new nr2();

    @Override // defpackage.o27
    public final Set a() {
        return qr2.U;
    }

    @Override // defpackage.o27
    public final List b(String str) {
        str.getClass();
        return null;
    }

    @Override // defpackage.o27
    public final boolean c() {
        return true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bi5) && ((bi5) obj).isEmpty();
    }

    @Override // defpackage.o27
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.o27
    public final Set names() {
        return qr2.U;
    }

    public final String toString() {
        return "Parameters " + qr2.U;
    }
}
