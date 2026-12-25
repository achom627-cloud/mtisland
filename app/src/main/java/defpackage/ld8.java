package defpackage;

import android.os.Parcelable;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ld8 {
    public final ig8 a;
    public final Object b;
    public volatile byte[] c;

    public ld8(ig8 ig8Var, Object obj) {
        this.a = ig8Var;
        this.b = obj;
    }

    public final byte[] a() {
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        ig8 ig8Var = this.a;
                        qg8 qg8Var = new qg8(ig8Var.a, (Parcelable) this.b);
                        Logger logger = od8.c;
                        try {
                            this.c = ez8.a(qg8Var);
                        } catch (IOException e) {
                            throw new RuntimeException("failure reading serialized stream", e);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }
}
