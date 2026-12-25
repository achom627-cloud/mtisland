package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 pq[], still in use, count: 1, list:
  (r0v1 pq[]) from 0x002c: CONSTRUCTOR (r0v1 pq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pq {
    W("com.pryshedko.mtisland.MainAppActivity", true),
    X("com.pryshedko.mtisland.IconClassic", false),
    Y("com.pryshedko.mtisland.IconNewYear", false);

    public static final /* synthetic */ ft2 a0;
    public final String U;
    public final boolean V;

    static {
        a0 = new ft2(pqVarArr);
    }

    public pq(String str, boolean z) {
        super(str, i);
        this.U = str;
        this.V = z;
    }

    public static pq valueOf(String str) {
        return (pq) Enum.valueOf(pq.class, str);
    }

    public static pq[] values() {
        return (pq[]) Z.clone();
    }
}
