package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nk4[], still in use, count: 1, list:
  (r0v1 nk4[]) from 0x003a: CONSTRUCTOR (r1v2 ft2) = (r0v1 nk4[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:59) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class nk4 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("events"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("dynamic_cards"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("gestures"),
    /* JADX INFO: Fake field, exist only in values array */
    EF37("notifications"),
    /* JADX INFO: Fake field, exist only in values array */
    EF47("notes");

    public static final g68 V;
    public static final List W;
    public static final /* synthetic */ ft2 Y;
    public final String U;

    static {
        ft2 ft2Var = new ft2(nk4VarArr);
        Y = ft2Var;
        V = new g68(18);
        W = df1.m0(ft2Var);
    }

    public nk4(String str) {
        super(str, i);
        this.U = str;
    }

    public static nk4 valueOf(String str) {
        return (nk4) Enum.valueOf(nk4.class, str);
    }

    public static nk4[] values() {
        return (nk4[]) X.clone();
    }
}
