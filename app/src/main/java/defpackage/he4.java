package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he4 implements View.OnTouchListener {
    public final /* synthetic */ ie4 U;

    public he4(ie4 ie4Var) {
        this.U = ie4Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ie4 ie4Var = this.U;
        ee4 ee4Var = ie4Var.l0;
        Handler handler = ie4Var.p0;
        fp fpVar = ie4Var.t0;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && fpVar != null && fpVar.isShowing() && x >= 0 && x < fpVar.getWidth() && y >= 0 && y < fpVar.getHeight()) {
            handler.postDelayed(ee4Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(ee4Var);
        return false;
    }
}
