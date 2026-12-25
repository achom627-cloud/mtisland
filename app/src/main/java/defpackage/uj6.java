package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uj6[], still in use, count: 1, list:
  (r0v1 uj6[]) from 0x002d: CONSTRUCTOR (r0v1 uj6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:46) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uj6 {
    V("LIST"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CAROUSEL"),
    W("GRID");

    public static final /* synthetic */ ft2 Y;
    public final int U;

    static {
        Y = new ft2(uj6VarArr);
    }

    public uj6(String str) {
        super(str, i);
        this.U = i;
    }

    public static uj6 valueOf(String str) {
        return (uj6) Enum.valueOf(uj6.class, str);
    }

    public static uj6[] values() {
        return (uj6[]) X.clone();
    }

    public final uj6 a() {
        int iOrdinal = ordinal() + 1;
        ft2 ft2Var = Y;
        return (uj6) ft2Var.get(iOrdinal % ft2Var.b());
    }
}
