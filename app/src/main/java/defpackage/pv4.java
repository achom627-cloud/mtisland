package defpackage;

import com.pryshedko.mtisland.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 pv4[], still in use, count: 1, list:
  (r0v1 pv4[]) from 0x0056: CONSTRUCTOR (r0v1 pv4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:87) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class pv4 {
    Z(R.drawable.ic_on_off_multiple, R.string.gesture_multiple_cards_circles, R.drawable.ic_on_off_multiple_selected, "TOGGLE_CIRCLES"),
    a0(R.drawable.ic_switch_next_multiple, R.string.gesture_multiple_cards_next, R.drawable.ic_switch_next_multiple_selected, "SWITCH_NEXT"),
    b0(R.drawable.ic_switch_prev_multiple, R.string.gesture_multiple_cards_prev, R.drawable.ic_switch_prev_multiple_selected, "SWITCH_PREV"),
    /* JADX INFO: Fake field, exist only in values array */
    EF75(R.drawable.ic_compact_multiple, R.string.gesture_multiple_cards_compact, R.drawable.ic_compact_multiple_selected, "COMPACT");

    public static final ro3 Y = new ro3(19);
    public static final /* synthetic */ ft2 d0;
    public final int U;
    public final int V;
    public final int W;
    public final int X;

    static {
        d0 = new ft2(new pv4[]{r0, r1, r2, new pv4(R.drawable.ic_compact_multiple, R.string.gesture_multiple_cards_compact, R.drawable.ic_compact_multiple_selected, "COMPACT")});
    }

    public pv4(int i, int i2, int i3, String str) {
        super(str, i);
        this.U = i;
        this.V = i;
        this.W = i2;
        this.X = i3;
    }

    public static pv4 valueOf(String str) {
        return (pv4) Enum.valueOf(pv4.class, str);
    }

    public static pv4[] values() {
        return (pv4[]) c0.clone();
    }
}
