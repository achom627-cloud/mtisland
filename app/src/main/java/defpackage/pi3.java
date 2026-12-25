package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 pi3[], still in use, count: 1, list:
  (r0v1 pi3[]) from 0x0044: CONSTRUCTOR (r0v1 pi3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class pi3 {
    OFF(0, 0.0f, 0L),
    LIGHT(1, 1.0f, 0),
    MEDIUM(2, 2.2f, 1L),
    STRONG(3, 4.0f, 2L);

    public static final lo8 X;
    public static final pi3 Y;
    public static final /* synthetic */ ft2 e0;
    public final int U;
    public final float V;
    public final long W;

    static {
        pi3 pi3Var = LIGHT;
        e0 = new ft2(pi3VarArr);
        X = new lo8(16);
        Y = pi3Var;
    }

    public pi3(int i, float f, long j) {
        super(str, i);
        this.U = i;
        this.V = f;
        this.W = j;
    }

    public static pi3 valueOf(String str) {
        return (pi3) Enum.valueOf(pi3.class, str);
    }

    public static pi3[] values() {
        return (pi3[]) d0.clone();
    }
}
