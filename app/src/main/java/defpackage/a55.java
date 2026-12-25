package defpackage;

import com.pryshedko.mtisland.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 a55[], still in use, count: 1, list:
  (r0v1 a55[]) from 0x0039: CONSTRUCTOR (r0v1 a55[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:58) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class a55 {
    WRITE(0, R.drawable.ic_note_write, R.string.capsule_notes_action_write),
    VOICE(1, R.drawable.ic_note_action_voice, R.string.capsule_notes_action_voice),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_ALL(2, R.drawable.ic_note_list, R.string.capsule_notes_action_open);

    public static final k6a X = new k6a(19);
    public static final /* synthetic */ ft2 b0;
    public final int U;
    public final int V;
    public final int W;

    static {
        b0 = new ft2(new a55[]{r0, r1, new a55(2, R.drawable.ic_note_list, R.string.capsule_notes_action_open)});
    }

    public a55(int i, int i2, int i3) {
        super(str, i);
        this.U = i;
        this.V = i2;
        this.W = i3;
    }

    public static a55 valueOf(String str) {
        return (a55) Enum.valueOf(a55.class, str);
    }

    public static a55[] values() {
        return (a55[]) a0.clone();
    }
}
