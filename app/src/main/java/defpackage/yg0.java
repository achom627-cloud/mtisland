package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface yg0 extends vn7, AutoCloseable {
    Integer A(ArrayList arrayList, nf0 nf0Var);

    boolean B(List list);

    boolean C();

    boolean e0();

    Surface getInputSurface();

    Integer j0(CaptureRequest captureRequest, nf0 nf0Var);

    Integer o(CaptureRequest captureRequest, nf0 nf0Var);

    Integer q(ArrayList arrayList, nf0 nf0Var);

    nh0 q0();
}
