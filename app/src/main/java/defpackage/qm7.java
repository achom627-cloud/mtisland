package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qm7 extends pm7 {
    public final x83 c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm7(x83 x83Var, boolean z) {
        super(R.string.multiple_cards_swipe_switch_title, R.string.multiple_cards_swipe_switch_description);
        x83Var.getClass();
        this.c = x83Var;
        this.d = z;
    }

    @Override // defpackage.pm7
    public final boolean a() {
        return this.d;
    }
}
