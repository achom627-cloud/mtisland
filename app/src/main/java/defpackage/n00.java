package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class n00 {
    public static final l00 c = new l00(-1, false, false);
    public final boolean a;
    public final boolean b;

    static {
        new n00(-1, true, false);
        new n00(76, false, true);
        new n00(64, false, true);
    }

    public n00(int i, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        if (z && z2) {
            ev2.o("Failed requirement.");
            throw null;
        }
    }
}
