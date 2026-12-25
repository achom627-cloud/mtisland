package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gp5[], still in use, count: 1, list:
  (r0v1 gp5[]) from 0x005f: CONSTRUCTOR (r0v1 gp5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:96) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gp5 {
    V(false),
    W(false),
    X(false),
    Y(false),
    Z(false),
    a0(true),
    b0(true),
    c0(true);

    public static final /* synthetic */ ft2 e0;
    public final boolean U;

    static {
        e0 = new ft2(gp5VarArr);
    }

    public gp5(boolean z) {
        super(str, i);
        this.U = z;
    }

    public static gp5 valueOf(String str) {
        return (gp5) Enum.valueOf(gp5.class, str);
    }

    public static gp5[] values() {
        return (gp5[]) d0.clone();
    }
}
