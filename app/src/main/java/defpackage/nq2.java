package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nq2 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile nq2 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new sx6(cls, charSequence) : super.newEditable(charSequence);
    }
}
