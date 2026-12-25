package defpackage;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zq2 extends gq2 implements Runnable {
    public final WeakReference U;

    public zq2(EditText editText) {
        this.U = new WeakReference(editText);
    }

    @Override // defpackage.gq2
    public final void b() {
        Handler handler;
        EditText editText = (EditText) this.U.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ar2.a((EditText) this.U.get(), 1);
    }
}
