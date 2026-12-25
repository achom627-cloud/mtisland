package defpackage;

import com.pryshedko.mtisland.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lq[], still in use, count: 1, list:
  (r0v1 lq[]) from 0x00b4: CONSTRUCTOR (r0v1 lq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:181) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lq {
    MAIN("main", R.drawable.ic_round_help, R.string.hint_main, false),
    EVENTS("events", R.drawable.ic_charging_2, R.string.hint_events, false),
    DYNAMIC_CARDS("dynamic_cards", R.drawable.ic_player, R.string.hint_dynamic_cards, false),
    GESTURES("gestures", R.drawable.ic_tap_gesture, R.string.hint_gestures, false),
    NOTIFICATIONS("notifications", R.drawable.ic_notification, R.string.hint_notifications, false),
    MINI_CAPSULE_SIDES("mini_capsule_sides", R.drawable.ic_mode_0, R.string.hint_mini_capsule_sides, false),
    BARCODE("barcode", R.drawable.ic_qr_code, R.string.hint_barcode, false),
    CARD_HAPTICS("card_haptics", R.drawable.ic_vibration, R.string.haptic_cards_tip_text, true),
    NOTES_GESTURES("notes_gestures", R.drawable.ic_tap_gesture, R.string.hint_notes_gestures, true);

    public static final /* synthetic */ ft2 i0;
    public final String U;
    public final int V;
    public final int W;
    public final boolean X;

    static {
        i0 = new ft2(lqVarArr);
    }

    public lq(String str, int i, int i2, boolean z) {
        super(str, i);
        this.U = str;
        this.V = i;
        this.W = i2;
        this.X = z;
    }

    public static lq valueOf(String str) {
        return (lq) Enum.valueOf(lq.class, str);
    }

    public static lq[] values() {
        return (lq[]) h0.clone();
    }
}
