package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mj extends p00 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj(int i, List list) {
        super(list);
        this.c = i;
    }

    @Override // defpackage.uj
    public final z00 e() {
        switch (this.c) {
            case 0:
                return new lf1(0, (List) this.b);
            case 1:
                return new jf3(0, (List) this.b);
            case 2:
                return new lf1(1, (List) this.b);
            case 3:
                return new jf3(1, (List) this.b);
            case 4:
                return new jf3(2, (List) this.b);
            case 5:
                return new cp6((List) this.b);
            default:
                return new lf1(2, (List) this.b);
        }
    }
}
