package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ej1 implements jx5 {
    public static final ej1 b = new ej1(0);
    public static final ej1 c = new ej1(1);
    public final /* synthetic */ int a;

    public /* synthetic */ ej1(int i) {
        this.a = i;
    }

    @Override // defpackage.jx5
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            default:
                return null;
        }
    }
}
