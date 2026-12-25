package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 is4[], still in use, count: 1, list:
  (r0v1 is4[]) from 0x002b: CONSTRUCTOR (r0v1 is4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:44) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class is4 {
    NONE(1, 0.0f),
    MODERATE(0, 0.5f),
    EQUAL(2, 1.0f);

    public static final wd1 W = new wd1(19);
    public static final /* synthetic */ ft2 b0;
    public final int U;
    public final float V;

    static {
        b0 = new ft2(new is4[]{r0, r1, r2});
    }

    public is4(int i, float f) {
        super(str, i);
        this.U = i;
        this.V = f;
    }

    public static is4 valueOf(String str) {
        return (is4) Enum.valueOf(is4.class, str);
    }

    public static is4[] values() {
        return (is4[]) a0.clone();
    }
}
