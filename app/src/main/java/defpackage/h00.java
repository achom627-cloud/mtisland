package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 h00[], still in use, count: 1, list:
  (r0v1 h00[]) from 0x0090: CONSTRUCTOR (r0v1 h00[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:145) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class h00 {
    W(uz.V, "CODEBAR"),
    X(uz.W, "CODE_39"),
    Y(uz.X, "CODE_93"),
    Z(uz.Y, "CODE_128"),
    a0(uz.a0, "CODE_EAN_8"),
    b0(uz.b0, "CODE_EAN_13"),
    c0(uz.c0, "CODE_ITF"),
    d0(uz.f0, "CODE_UPCA"),
    e0(uz.g0, "CODE_UPCE");

    public static final /* synthetic */ ft2 g0;
    public final uz U;
    public final int V;

    static {
        g0 = new ft2(h00VarArr);
    }

    public h00(uz uzVar, String str) {
        super(str, i);
        this.U = uzVar;
        this.V = i;
    }

    public static h00 valueOf(String str) {
        return (h00) Enum.valueOf(h00.class, str);
    }

    public static h00[] values() {
        return (h00[]) f0.clone();
    }
}
