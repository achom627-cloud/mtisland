package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ez[], still in use, count: 1, list:
  (r0v1 ez[]) from 0x0050: CONSTRUCTOR (r0v1 ez[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:81) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ez {
    V("profiles"),
    W("events"),
    X("dynamic_cards"),
    Y("gestures"),
    Z("notifications"),
    a0("appearance");

    public static final /* synthetic */ ft2 c0;
    public final String U;

    static {
        c0 = new ft2(ezVarArr);
    }

    public ez(String str) {
        super(str, i);
        this.U = str;
    }

    public static ez valueOf(String str) {
        return (ez) Enum.valueOf(ez.class, str);
    }

    public static ez[] values() {
        return (ez[]) b0.clone();
    }
}
