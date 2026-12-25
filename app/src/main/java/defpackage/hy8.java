package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hy8 {
    protected transient int zza;

    public abstract void a(vp vpVar);

    public final byte[] b() {
        try {
            int iD = d();
            byte[] bArr = new byte[iD];
            vp vpVar = new vp(iD, bArr);
            a(vpVar);
            vpVar.q();
            return bArr;
        } catch (IOException e) {
            e83.p(kq5.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public abstract int c(e79 e79Var);

    public abstract int d();
}
