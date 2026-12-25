package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.pryshedko.mtisland.R;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xo {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xo(int i) {
        switch (i) {
            case 1:
                this.a = new AtomicBoolean(false);
                this.b = new CountDownLatch(1);
                this.f = "PublicSuffixDatabase.list";
                break;
            default:
                this.a = new int[]{2131165314, 2131165312, 2131165238};
                this.b = new int[]{2131165262, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.c = new int[]{2131165311, 2131165313, 2131165255, R.drawable.abc_text_cursor_material, 2131165308, 2131165309, 2131165310};
                this.d = new int[]{2131165287, R.drawable.abc_cab_background_internal_bg, 2131165286};
                this.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public static final void a(xo xoVar, Throwable th) {
        rs rsVar = (rs) xoVar.f;
        o90 o90Var = (o90) xoVar.e;
        if (o90Var.j(th, false)) {
            for (Object objQ = o90Var.q(); !(objQ instanceof b91); objQ = o90Var.q()) {
                c91.c(objQ);
                rsVar.addLast(objQ);
            }
            if (rsVar.isEmpty()) {
                return;
            }
            ((z83) xoVar.b).n(new ArrayList(rsVar));
            rsVar.clear();
        }
    }

    public static boolean c(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList e(Context context, int i) {
        int iC = rd7.c(context, R.attr.colorControlHighlight);
        int iB = rd7.b(context, R.attr.colorButtonNormal);
        int[] iArr = rd7.b;
        int[] iArr2 = rd7.d;
        int iG = ng1.g(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, rd7.c, rd7.f}, new int[]{iB, iG, ng1.g(iC, i), i});
    }

    public static LayerDrawable f(p56 p56Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = p56Var.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = p56Var.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void i(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterF;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = yo.b;
        }
        PorterDuff.Mode mode2 = yo.b;
        synchronized (yo.class) {
            porterDuffColorFilterF = p56.f(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterF);
    }

    public void b(String str, String str2) {
        HashMap map = (HashMap) this.f;
        if (map != null) {
            map.put(str, str2);
        } else {
            ev2.r("Property \"autoMetadata\" has not been set");
        }
    }

    public ow d() {
        String strConcat = ((String) this.a) == null ? " transportName" : "";
        if (((sr2) this.c) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.e) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.f) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new ow((String) this.a, (Integer) this.b, (sr2) this.c, ((Long) this.d).longValue(), ((Long) this.e).longValue(), (HashMap) this.f);
        }
        ev2.r("Missing required properties:".concat(strConcat));
        return null;
    }

    public ColorStateList g(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return a3a.c(context, R.color.abc_tint_edittext);
        }
        if (i == 2131165304) {
            return a3a.c(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return e(context, rd7.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return e(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return e(context, rd7.c(context, R.attr.colorAccent));
            }
            if (i == 2131165299 || i == R.drawable.abc_spinner_textfield_background_material) {
                return a3a.c(context, R.color.abc_tint_spinner);
            }
            if (c((int[]) this.b, i)) {
                return rd7.d(context, R.attr.colorControlNormal);
            }
            if (c((int[]) this.e, i)) {
                return a3a.c(context, R.color.abc_tint_default);
            }
            if (c((int[]) this.f, i)) {
                return a3a.c(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return a3a.c(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = rd7.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = rd7.b;
            iArr2[0] = rd7.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = rd7.e;
            iArr2[1] = rd7.c(context, R.attr.colorControlActivated);
            iArr[2] = rd7.f;
            iArr2[2] = rd7.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = rd7.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = rd7.e;
            iArr2[1] = rd7.c(context, R.attr.colorControlActivated);
            iArr[2] = rd7.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void h() {
        try {
            kb kbVar = xl5.a;
            kb kbVar2 = xl5.a;
            mw3 mw3VarK = null;
            if (kbVar2 == null) {
                kbVar2 = null;
            }
            Context context = kbVar2 != null ? kbVar2.b : null;
            AssetManager assets = context != null ? context.getAssets() : null;
            if (assets != null) {
                InputStream inputStreamOpen = assets.open((String) this.f);
                inputStreamOpen.getClass();
                mw3VarK = f79.k(inputStreamOpen);
            } else if (Build.FINGERPRINT == null) {
                e83.i("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            } else {
                e83.i("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
            }
            k06 k06Var = new k06(mw3VarK);
            try {
                ic0 ic0VarU = k06Var.u(k06Var.readInt());
                ic0 ic0VarU2 = k06Var.u(k06Var.readInt());
                k06Var.close();
                synchronized (this) {
                    ic0VarU.getClass();
                    this.c = ic0VarU;
                    ic0VarU2.getClass();
                    this.d = ic0VarU2;
                }
                ((CountDownLatch) this.b).countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ip8.a(k06Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ((CountDownLatch) this.b).countDown();
            throw th3;
        }
    }

    public xo(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.c = str;
        this.d = str2;
        this.e = qs6.b;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.b = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw uq1.h(it);
    }
}
