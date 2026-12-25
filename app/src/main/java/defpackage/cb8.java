package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cb8 {
    public static cb8 b;
    public final List a = Collections.EMPTY_LIST;

    public static synchronized cb8 a() {
        try {
            if (b == null) {
                b = new cb8();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}
