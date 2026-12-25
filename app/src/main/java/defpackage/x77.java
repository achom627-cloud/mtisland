package defpackage;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x77 implements v63 {
    public gh5 V;
    public final ArrayList W;
    public final ArrayDeque U = new ArrayDeque();
    public boolean X = false;

    public x77(hu4 hu4Var) {
        saa.a();
        this.W = new ArrayList();
    }

    @Override // defpackage.v63
    public final void a(w63 w63Var) {
        faa.g().execute(new cx6(3, this));
    }

    public final void b() {
        saa.a();
        new gs3(3, "Camera is closed.", null);
        ArrayDeque arrayDeque = this.U;
        Iterator it = arrayDeque.iterator();
        if (it.hasNext()) {
            throw uq1.h(it);
        }
        arrayDeque.clear();
        ArrayList arrayList = new ArrayList(this.W);
        if (arrayList.size() <= 0) {
            return;
        }
        kq5.z(arrayList.get(0));
        throw null;
    }

    public final void c() {
        int iM;
        saa.a();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (this.X) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        gh5 gh5Var = this.V;
        gh5Var.getClass();
        saa.a();
        ic1 ic1Var = (ic1) gh5Var.W;
        ic1Var.getClass();
        saa.a();
        bj9.f("The ImageReader is not initialized.", ((a16) ic1Var.V) != null);
        a16 a16Var = (a16) ic1Var.V;
        synchronized (a16Var.X) {
            iM = ((xs3) a16Var.Y).m() - a16Var.W;
        }
        if (iM == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
        } else if (this.U.poll() == null) {
            Log.d("TakePictureManagerImpl", "No new request.");
        } else {
            e83.s();
        }
    }
}
