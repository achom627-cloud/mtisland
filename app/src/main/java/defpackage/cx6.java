package defpackage;

import android.R;
import android.os.Build;
import android.os.HandlerThread;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx6 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ cx6(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        WindowInsetsController windowInsetsController;
        View viewFindViewById;
        View viewFindFocus;
        int i = this.U;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        int i2 = 0;
        Object obj = this.V;
        switch (i) {
            case 0:
                View view = (View) obj;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 1:
                pk2 pk2Var = (pk2) ((uu4) obj).X;
                if (pk2Var != null) {
                    Iterator it = pk2Var.values().iterator();
                    while (it.hasNext()) {
                        ((g57) it.next()).b();
                    }
                }
                break;
            case 2:
                ((ca2) obj).a();
                break;
            case 3:
                ((x77) obj).c();
                break;
            case 4:
                ic7 ic7Var = (ic7) obj;
                ic1 ic1Var = ic7Var.b;
                ic7Var.n = null;
                ty4 ty4Var = ic7Var.m;
                View view2 = ic7Var.a;
                if (view2.isFocused() || (viewFindFocus = view2.getRootView().findFocus()) == null || !viewFindFocus.onCheckIsTextEditor()) {
                    Object[] objArr = ty4Var.U;
                    int i3 = ty4Var.W;
                    Boolean bool = null;
                    Boolean boolValueOf = null;
                    for (int i4 = 0; i4 < i3; i4++) {
                        hc7 hc7Var = (hc7) objArr[i4];
                        int iOrdinal = hc7Var.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool = Boolean.FALSE;
                            } else if (iOrdinal != 2 && iOrdinal != 3) {
                                ev2.m();
                                break;
                            } else if (!oz3.d(bool, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(hc7Var == hc7.W);
                            }
                        } else {
                            bool = Boolean.TRUE;
                        }
                        boolValueOf = bool;
                    }
                    ty4Var.j();
                    if (oz3.d(bool, Boolean.TRUE)) {
                        ((InputMethodManager) ((m74) ic1Var.W).getValue()).restartInput((View) ic1Var.V);
                    }
                    if (boolValueOf != null) {
                        if (boolValueOf.booleanValue()) {
                            e26 e26Var = (e26) ((zm4) ic1Var.X).U;
                            View view3 = (View) e26Var.W;
                            if (view3 != null && Build.VERSION.SDK_INT < 33) {
                                ((InputMethodManager) view3.getContext().getSystemService("input_method")).isActive();
                            }
                            windowInsetsController = view3 != null ? view3.getWindowInsetsController() : null;
                            if (windowInsetsController != null) {
                                windowInsetsController.show(WindowInsets.Type.ime());
                            }
                            View view4 = (View) e26Var.V;
                            if (view4 != null) {
                                if (view4.isInEditMode() || view4.onCheckIsTextEditor()) {
                                    view4.requestFocus();
                                    viewFindViewById = view4;
                                } else {
                                    viewFindViewById = view4.getRootView().findFocus();
                                }
                                if (viewFindViewById == null) {
                                    viewFindViewById = view4.getRootView().findViewById(R.id.content);
                                }
                                if (viewFindViewById != null && viewFindViewById.hasWindowFocus()) {
                                    viewFindViewById.post(new cx6(i2, viewFindViewById));
                                }
                            }
                        } else {
                            e26 e26Var2 = (e26) ((zm4) ic1Var.X).U;
                            View view5 = (View) e26Var2.W;
                            windowInsetsController = view5 != null ? view5.getWindowInsetsController() : null;
                            if (windowInsetsController != null) {
                                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: dx6
                                    @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                                    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i5) {
                                        atomicBoolean.set((i5 & 8) != 0);
                                    }
                                };
                                windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
                                if (!atomicBoolean.get() && view5 != null) {
                                    ((InputMethodManager) view5.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view5.getWindowToken(), 0);
                                }
                                windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
                                windowInsetsController.hide(WindowInsets.Type.ime());
                            } else {
                                View view6 = (View) e26Var2.V;
                                if (view6 != null) {
                                    ((InputMethodManager) view6.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view6.getWindowToken(), 0);
                                }
                            }
                        }
                    }
                    if (oz3.d(bool, Boolean.FALSE)) {
                        ((InputMethodManager) ((m74) ic1Var.W).getValue()).restartInput((View) ic1Var.V);
                    }
                } else {
                    ty4Var.j();
                }
                break;
            case 5:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((ExecutorService) obj2).shutdownNow();
                }
                int size2 = arrayList.size();
                while (i2 < size2) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ((ExecutorService) obj3).awaitTermination(1L, timeUnit);
                }
                break;
            case 6:
                HandlerThread handlerThread = (HandlerThread) obj;
                handlerThread.quit();
                handlerThread.join(1000L);
                break;
            case 7:
                ExecutorService executorService = (ExecutorService) obj;
                executorService.shutdownNow();
                executorService.awaitTermination(1L, timeUnit);
                break;
            default:
                gh5 gh5Var = (gh5) obj;
                ((r96) gh5Var.Y).y(new tq1(15, gh5Var));
                break;
        }
    }
}
