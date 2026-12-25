package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oz2 implements j17 {
    public static final LinkedHashSet c = new LinkedHashSet();
    public static final Object d = new Object();
    public final z83 a = new sd2(19);
    public final fa5 b;

    public oz2(fa5 fa5Var) {
        this.b = fa5Var;
    }

    @Override // defpackage.j17
    public final k17 a() throws IOException {
        File canonicalFile = ((File) this.b.c()).getCanonicalFile();
        synchronized (d) {
            String absolutePath = canonicalFile.getAbsolutePath();
            LinkedHashSet linkedHashSet = c;
            if (linkedHashSet.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            absolutePath.getClass();
            linkedHashSet.add(absolutePath);
        }
        return new rz2(canonicalFile, (ys6) this.a.n(canonicalFile), new nz2(0, canonicalFile));
    }
}
