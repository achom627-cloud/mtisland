package defpackage;

import android.R;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Range;
import android.view.ActionMode;
import android.view.Choreographer;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.lang.ref.SoftReference;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class fw3 implements gj2, rc1, a18, bq, j87, m96 {
    public static final int[] X = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final fw3 Y;
    public final /* synthetic */ int U;
    public Object V;
    public Object W;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Y = new fw3(2, new dh5(fValueOf2, fValueOf2), new dh5(fValueOf, fValueOf));
    }

    public fw3(int i) {
        this.U = i;
        kr2 kr2Var = kr2.U;
        switch (i) {
            case 21:
                this.V = new x26();
                this.W = f4a.c(kr2Var);
                break;
            case 22:
                ti0 ti0Var = new ti0();
                ti0Var.a = f4a.c(kr2Var);
                this.V = ti0Var;
                this.W = new fw3(21);
                break;
            case 23:
                this.V = qr2.U;
                this.W = lr2.U;
                break;
            default:
                this.V = Choreographer.getInstance();
                this.W = Looper.myLooper();
                break;
        }
    }

    public Drawable A(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.W) == null) {
                this.W = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = A(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // defpackage.gj2
    public Object a(hf hfVar, mi2 mi2Var) {
        Object objA = ((fb) this.W).a(vy4.V, new db(this, hfVar, (rp1) null), mi2Var);
        return objA == hr1.U ? objA : mm7.a;
    }

    @Override // defpackage.a18
    public float c() {
        Object upper = ((Range) this.W).getUpper();
        upper.getClass();
        return ((Number) upper).floatValue();
    }

    @Override // defpackage.m96
    public l96 d(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        kz2 kz2Var = (kz2) this.W;
        if (!str.equals(":memory:")) {
            str = ((e82) kz2Var.d).a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        jw2 jw2Var = new jw2(str, (kz2Var.b || kz2Var.c || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = jw2Var.a;
        reentrantLock.lock();
        ds1 ds1Var = jw2Var.b;
        if (ds1Var != null) {
            try {
                ds1Var.P();
            } catch (Throwable th) {
                th = th;
                z = false;
            }
        }
        try {
            try {
                if (kz2Var.c) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                l96 l96VarD = ((m96) this.V).d(str);
                if (kz2Var.b) {
                    kz2.b(l96VarD);
                    if (((e82) kz2Var.d).g == b86.V) {
                        dz9.b(l96VarD, "PRAGMA synchronous = NORMAL");
                    } else {
                        dz9.b(l96VarD, "PRAGMA synchronous = FULL");
                    }
                    ((fq2) kz2Var.e).d(l96VarD);
                } else {
                    try {
                        kz2Var.c = true;
                        kz2.a(kz2Var, l96VarD);
                        kz2Var.c = false;
                    } catch (Throwable th2) {
                        kz2Var.c = false;
                        throw th2;
                    }
                }
                if (ds1Var != null && (fileChannel2 = (FileChannel) ds1Var.W) != null) {
                    try {
                        fileChannel2.close();
                        ds1Var.W = null;
                    } catch (Throwable th3) {
                        ds1Var.W = null;
                        throw th3;
                    }
                }
                reentrantLock.unlock();
                return l96VarD;
            } catch (Throwable th4) {
                if (ds1Var != null && (fileChannel = (FileChannel) ds1Var.W) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        ds1Var.W = null;
                    }
                }
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        th = th5;
        try {
            if (z) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    public j30 e() {
        Object objM;
        ArrayList arrayList = (ArrayList) this.V;
        if (arrayList == null || arrayList.isEmpty()) {
            ev2.o("Details of the products must be provided.");
            return null;
        }
        ArrayList arrayList2 = (ArrayList) this.V;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (((i30) obj) == null) {
                    ev2.o("ProductDetailsParams cannot be null.");
                    return null;
                }
            }
        }
        j30 j30Var = new j30(0);
        j30Var.b = !((i30) ((ArrayList) this.V).get(0)).a.b.optString("packageName").isEmpty();
        ((g68) this.W).getClass();
        boolean z = (TextUtils.isEmpty(null) && TextUtils.isEmpty(null)) ? false : true;
        boolean zIsEmpty = TextUtils.isEmpty(null);
        if (z && !zIsEmpty) {
            ev2.o("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
            return null;
        }
        j30Var.c = new lo8(11);
        j30Var.e = new ArrayList();
        ArrayList arrayList3 = (ArrayList) this.V;
        if (arrayList3 != null) {
            objM = wq8.m(arrayList3);
        } else {
            kq8 kq8Var = wq8.V;
            objM = sr8.Y;
        }
        j30Var.d = objM;
        return j30Var;
    }

    public boolean f(gp1 gp1Var) {
        gp1Var.getClass();
        if (gp1Var.a((gp1) this.W)) {
            return true;
        }
        String str = (String) ((g77) this.V).getValue();
        if (str == null) {
            return false;
        }
        return y27.m(gp1Var.d, str, true);
    }

    public p34 g(pb1 pb1Var) {
        Object objPutIfAbsent;
        switch (this.U) {
            case 24:
                Object obj = ((rb1) this.W).get(a7a.b(pb1Var));
                obj.getClass();
                ny4 ny4Var = (ny4) obj;
                Object pc0Var = ny4Var.a.get();
                if (pc0Var == null) {
                    synchronized (ny4Var) {
                        pc0Var = ny4Var.a.get();
                        if (pc0Var == null) {
                            pc0Var = new pc0((p34) ((z83) this.V).n(pb1Var));
                            ny4Var.a = new SoftReference(pc0Var);
                        }
                    }
                }
                return ((pc0) pc0Var).a;
            default:
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.W;
                Class clsB = a7a.b(pb1Var);
                Object pc0Var2 = concurrentHashMap.get(clsB);
                if (pc0Var2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsB, (pc0Var2 = new pc0((p34) ((z83) this.V).n(pb1Var))))) != null) {
                    pc0Var2 = objPutIfAbsent;
                }
                return ((pc0) pc0Var2).a;
        }
    }

    public Object h(pb1 pb1Var, ArrayList arrayList) {
        Object g66Var;
        Object g66Var2;
        Object objPutIfAbsent;
        int i = 0;
        switch (this.U) {
            case 25:
                Object obj = ((rb1) this.W).get(a7a.b(pb1Var));
                obj.getClass();
                ny4 ny4Var = (ny4) obj;
                Object ei5Var = ny4Var.a.get();
                if (ei5Var == null) {
                    synchronized (ny4Var) {
                        ei5Var = ny4Var.a.get();
                        if (ei5Var == null) {
                            ei5Var = new ei5();
                            ny4Var.a = new SoftReference(ei5Var);
                        }
                    }
                }
                ei5 ei5Var2 = (ei5) ei5Var;
                ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(new t34((q34) obj2));
                }
                ConcurrentHashMap concurrentHashMap = ei5Var2.a;
                Object obj3 = concurrentHashMap.get(arrayList2);
                if (obj3 == null) {
                    try {
                        g66Var = (p34) ((n93) this.V).k(pb1Var, arrayList);
                    } catch (Throwable th) {
                        g66Var = new g66(th);
                    }
                    j66 j66Var = new j66(g66Var);
                    Object objPutIfAbsent2 = concurrentHashMap.putIfAbsent(arrayList2, j66Var);
                    obj3 = objPutIfAbsent2 == null ? j66Var : objPutIfAbsent2;
                    break;
                }
                return ((j66) obj3).U;
            default:
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) this.W;
                Class clsB = a7a.b(pb1Var);
                Object ei5Var3 = concurrentHashMap2.get(clsB);
                if (ei5Var3 == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(clsB, (ei5Var3 = new ei5()))) != null) {
                    ei5Var3 = objPutIfAbsent;
                }
                ei5 ei5Var4 = (ei5) ei5Var3;
                ArrayList arrayList3 = new ArrayList(ye1.r(arrayList, 10));
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    arrayList3.add(new t34((q34) obj4));
                }
                ConcurrentHashMap concurrentHashMap3 = ei5Var4.a;
                Object obj5 = concurrentHashMap3.get(arrayList3);
                if (obj5 == null) {
                    try {
                        g66Var2 = (p34) ((n93) this.V).k(pb1Var, arrayList);
                    } catch (Throwable th2) {
                        g66Var2 = new g66(th2);
                    }
                    j66 j66Var2 = new j66(g66Var2);
                    Object objPutIfAbsent3 = concurrentHashMap3.putIfAbsent(arrayList3, j66Var2);
                    obj5 = objPutIfAbsent3 == null ? j66Var2 : objPutIfAbsent3;
                    break;
                }
                return ((j66) obj5).U;
        }
    }

    @Override // defpackage.a18
    public float i() {
        Object lower = ((Range) this.W).getLower();
        lower.getClass();
        return ((Number) lower).floatValue();
    }

    @Override // defpackage.a18
    public eb2 j(bp7 bp7Var) {
        bp7Var.getClass();
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        key.getClass();
        ArrayList arrayListM = qz8.m(key);
        if (Build.VERSION.SDK_INT >= 34) {
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_SETTINGS_OVERRIDE;
            key2.getClass();
            arrayListM.add(key2);
        }
        return bp7Var.a(arrayListM);
    }

    @Override // defpackage.a18
    public eb2 k(bp7 bp7Var) {
        bp7Var.getClass();
        float fI = i();
        if (1.0f > c() || fI > 1.0f) {
            ev2.o("Failed requirement.");
            return null;
        }
        ch5[] ch5VarArr = {new ch5(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(1.0f))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(xl4.d(1));
        xl4.g(linkedHashMap, ch5VarArr);
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ui0 ui0Var = vi0.f;
            vi0 vi0Var = ((bj0) this.V).b;
            ui0Var.getClass();
            vi0Var.getClass();
            if (i >= 34) {
                CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES;
                key.getClass();
                int[] iArr = (int[]) ((if0) vi0Var).c(key);
                if (iArr != null && bt.e(iArr, 1)) {
                    linkedHashMap.put(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
                }
            }
        }
        return bp7Var.d(linkedHashMap, zo7.b);
    }

    public ClipboardManager l() {
        ClipboardManager clipboardManager = (ClipboardManager) this.W;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = ((Context) this.V).getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.W = clipboardManager2;
        return clipboardManager2;
    }

    public InputMethodManager m() {
        return (InputMethodManager) ((m74) this.W).getValue();
    }

    public KeyListener n(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((ds1) ((i86) this.W).V).getClass();
        if (keyListener instanceof sq2) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new sq2(keyListener);
    }

    public void o(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.U) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.V;
                uu4 uu4VarS = uu4.S(absSeekBar.getContext(), attributeSet, X, i);
                Drawable drawableD = uu4VarS.D(0);
                if (drawableD != null) {
                    if (drawableD instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableD;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableA = A(animationDrawable.getFrame(i2), true);
                            drawableA.setLevel(10000);
                            animationDrawable2.addFrame(drawableA, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableD = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableD);
                }
                Drawable drawableD2 = uu4VarS.D(1);
                if (drawableD2 != null) {
                    absSeekBar.setProgressDrawable(A(drawableD2, false));
                }
                uu4VarS.T();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.V).getContext().obtainStyledAttributes(attributeSet, iz5.i, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    z(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    @Override // defpackage.j87
    public void onStart(lr3 lr3Var) {
        zg5 zg5VarM;
        ct3 ct3Var = (ct3) this.V;
        zt ztVar = (zt) this.W;
        zg5 zg5VarA = lr3Var != null ? f5a.a(lr3Var, ct3Var.a, ztVar.i0) : null;
        if (zg5VarA == null && ((Boolean) gx9.b(ct3Var, f99.a)).booleanValue() && (zg5VarM = ztVar.m()) != null) {
            zg5VarA = zg5VarM;
        }
        zt.l(ztVar, new wt(zg5VarA));
    }

    public AutofillId p(long j) {
        return ((ContentCaptureSession) this.W).newAutofillId(((View) this.V).getAutofillId(), j);
    }

    public void q(String str) {
        str.getClass();
        Iterator it = ((List) ((ou) this.W).a).iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession.StateCallback) it.next()).onClosed((x26) this.V);
        }
    }

    public void r(String str) {
        str.getClass();
        Iterator it = ((List) ((ou) this.W).a).iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed((x26) this.V);
        }
    }

    @Override // defpackage.m96
    public boolean s() {
        return ((m96) this.V).s();
    }

    public void t(String str) {
        str.getClass();
        Iterator it = ((List) ((ou) this.W).a).iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession.StateCallback) it.next()).onConfigured((x26) this.V);
        }
    }

    public pq2 u(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        i86 i86Var = (i86) this.W;
        if (inputConnection == null) {
            i86Var.getClass();
            inputConnection2 = null;
        } else {
            ds1 ds1Var = (ds1) i86Var.V;
            ds1Var.getClass();
            if (!(inputConnection instanceof pq2)) {
                inputConnection = new pq2(editorInfo, inputConnection, (EditText) ds1Var.V);
            }
            inputConnection2 = inputConnection;
        }
        return (pq2) inputConnection2;
    }

    public void v(n3 n3Var) {
        gh5 gh5Var = (gh5) this.V;
        ((ActionMode.Callback) gh5Var.V).onDestroyActionMode(gh5Var.w(n3Var));
        vo voVar = (vo) this.W;
        if (voVar.p0 != null) {
            voVar.f0.getDecorView().removeCallbacks(voVar.q0);
        }
        if (voVar.o0 != null) {
            mu7 mu7Var = voVar.r0;
            if (mu7Var != null) {
                mu7Var.b();
            }
            mu7 mu7VarA = vt7.a(voVar.o0);
            mu7VarA.a(0.0f);
            voVar.r0 = mu7VarA;
            mu7VarA.d(new mo(2, this));
        }
        voVar.n0 = null;
        ViewGroup viewGroup = voVar.t0;
        WeakHashMap weakHashMap = vt7.a;
        viewGroup.requestApplyInsets();
        voVar.M();
    }

    public boolean w(n3 n3Var, Menu menu) {
        ViewGroup viewGroup = ((vo) this.W).t0;
        WeakHashMap weakHashMap = vt7.a;
        viewGroup.requestApplyInsets();
        gh5 gh5Var = (gh5) this.V;
        ActionMode.Callback callback = (ActionMode.Callback) gh5Var.V;
        z37 z37VarW = gh5Var.w(n3Var);
        rs6 rs6Var = (rs6) gh5Var.Y;
        Menu pq4Var = (Menu) rs6Var.get(menu);
        if (pq4Var == null) {
            pq4Var = new pq4((Context) gh5Var.W, (wp4) menu);
            rs6Var.put(menu, pq4Var);
        }
        return callback.onPrepareActionMode(z37VarW, pq4Var);
    }

    public void x(a63 a63Var) {
        w46 w46Var = (w46) this.W;
        zm4 zm4Var = (zm4) this.V;
        int i = a63Var.b;
        if (i != 0) {
            w46Var.execute(new me0(zm4Var, i, 0));
        } else {
            w46Var.execute(new ju8(1, zm4Var, a63Var.a));
        }
    }

    public void y(String str, CameraDevice.StateCallback stateCallback) {
        CameraManager cameraManager = (CameraManager) ((ix5) this.V).get();
        try {
            Trace.beginSection(((Object) ii0.b(str)) + "#openCamera");
            cameraManager.getClass();
            Executor executor = (Executor) ((he7) this.W).h.getValue();
            executor.getClass();
            cameraManager.openCamera(str, executor, stateCallback);
        } finally {
            Trace.endSection();
        }
    }

    public void z(boolean z) {
        ar2 ar2Var = (ar2) ((ds1) ((i86) this.W).V).W;
        if (ar2Var.W != z) {
            if (ar2Var.V != null) {
                iq2 iq2VarA = iq2.a();
                zq2 zq2Var = ar2Var.V;
                iq2VarA.getClass();
                bj9.e(zq2Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = iq2VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    iq2VarA.b.remove(zq2Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            ar2Var.W = z;
            if (z) {
                ar2.a(ar2Var.U, iq2.a().c());
            }
        }
    }

    public /* synthetic */ fw3(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    public /* synthetic */ fw3(int i, boolean z) {
        this.U = i;
    }

    public /* synthetic */ fw3(Object obj, Object obj2, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
    }

    public fw3(String str, r28 r28Var, sv4 sv4Var) {
        this.U = 9;
        this.W = str;
        this.V = r28Var;
    }

    public fw3(int i, z83 z83Var) {
        this.U = i;
        switch (i) {
            case 26:
                this.V = z83Var;
                this.W = new ConcurrentHashMap();
                break;
            default:
                this.V = z83Var;
                this.W = new rb1();
                break;
        }
    }

    public fw3(EditText editText) {
        this.U = 11;
        this.V = editText;
        this.W = new i86(editText);
    }

    public fw3(View view) {
        this.U = 0;
        this.V = view;
        this.W = u8a.d(ya4.V, new nz2(11, this));
    }

    public fw3(kz2 kz2Var, m96 m96Var) {
        this.U = 14;
        m96Var.getClass();
        this.W = kz2Var;
        this.V = m96Var;
    }

    public fw3(uh0 uh0Var, ai0 ai0Var) {
        this.U = 20;
        uh0Var.getClass();
        this.V = uh0Var;
        this.W = ai0Var;
    }

    public fw3(ix5 ix5Var, he7 he7Var) {
        this.U = 19;
        ix5Var.getClass();
        he7Var.getClass();
        this.V = ix5Var;
        this.W = he7Var;
    }

    public fw3(int i, n93 n93Var) {
        this.U = i;
        switch (i) {
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                this.V = n93Var;
                this.W = new ConcurrentHashMap();
                break;
            default:
                this.V = n93Var;
                this.W = new rb1();
                break;
        }
    }

    public /* synthetic */ fw3(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    public fw3(gp1 gp1Var) {
        this.U = 29;
        this.W = gp1Var;
        this.V = new g77(new o8(24, gp1Var));
    }

    public fw3(tl tlVar) {
        this.U = 7;
        this.W = tlVar;
    }

    public fw3(fb fbVar) {
        this.U = 3;
        this.W = fbVar;
        this.V = new eb(0, fbVar);
    }

    public fw3(dq dqVar) {
        this.U = 12;
        this.W = dqVar;
        this.V = dqVar;
    }

    @Override // defpackage.j87
    public void onError(lr3 lr3Var) {
    }

    @Override // defpackage.j87
    public void onSuccess(lr3 lr3Var) {
    }

    public void b(int i, float f) {
    }
}
