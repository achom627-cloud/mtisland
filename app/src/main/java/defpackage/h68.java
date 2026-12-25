package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h68 {
    protected transient int zza;

    public final byte[] a() {
        try {
            int iB = ((f78) this).b(null);
            if (iB == 0) {
                return i78.a;
            }
            byte[] bArr = new byte[iB];
            vp vpVar = new vp(bArr, 0, iB);
            ((f78) this).g(vpVar);
            vpVar.q();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            hi0.w(sb, "Serializing ", name, " to a ", "byte array");
            sb.append(" threw an IOException (should never happen).");
            e83.p(sb.toString(), e);
            return null;
        }
    }

    public abstract int b(z78 z78Var);
}
