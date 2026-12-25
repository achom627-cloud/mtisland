package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 te1[], still in use, count: 1, list:
  (r0v1 te1[]) from 0x0026: CONSTRUCTOR (r0v1 te1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class te1 {
    W("CUTOUT"),
    X("DOT"),
    Y("NONE");

    public static final ro3 V = new ro3(13);
    public static final /* synthetic */ ft2 a0;
    public final int U;

    static {
        a0 = new ft2(new te1[]{r0, r1, r2});
    }

    public te1(String str) {
        super(str, i);
        this.U = i;
    }

    public static te1 valueOf(String str) {
        return (te1) Enum.valueOf(te1.class, str);
    }

    public static te1[] values() {
        return (te1[]) Z.clone();
    }
}
