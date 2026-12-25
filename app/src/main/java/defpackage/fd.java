package defpackage;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fd {
    public static final fd a = new fd();

    public final void a(View view, iq5 iq5Var) {
        Context context = view.getContext();
        PointerIcon systemIcon = iq5Var instanceof fg ? PointerIcon.getSystemIcon(context, ((fg) iq5Var).b) : PointerIcon.getSystemIcon(context, 1000);
        if (oz3.d(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
