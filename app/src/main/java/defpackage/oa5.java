package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oa5 implements j17 {
    public static final LinkedHashSet f = new LinkedHashSet();
    public static final z09 g = new z09(24);
    public final tz2 a;
    public final zm4 b;
    public final n93 c;
    public final up0 d;
    public final g77 e;

    public oa5(tz2 tz2Var, zm4 zm4Var, up0 up0Var) {
        r05 r05Var = new r05(4);
        tz2Var.getClass();
        this.a = tz2Var;
        this.b = zm4Var;
        this.c = r05Var;
        this.d = up0Var;
        this.e = new g77(new na5(this, 1));
    }

    @Override // defpackage.j17
    public final k17 a() {
        String strS = ((aj5) this.e.getValue()).U.s();
        synchronized (g) {
            LinkedHashSet linkedHashSet = f;
            if (linkedHashSet.contains(strS)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strS + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            linkedHashSet.add(strS);
        }
        return new ra5(this.a, (aj5) this.e.getValue(), this.b, (ys6) this.c.k((aj5) this.e.getValue(), this.a), new na5(this, 0));
    }
}
