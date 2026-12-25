package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lo8 implements ec2, pw6, p76, wq1, sd8, zi1 {
    public static final /* synthetic */ lo8 V = new lo8(1);
    public static final va0 W = new va0(null);
    public static final lo8 X = new lo8(2);
    public static final x16 Y = new x16(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final lo8 Z = new lo8(4);
    public static final lo8 a0 = new lo8(5);
    public static final lo8 b0 = new lo8(6);
    public static final lo8 c0 = new lo8(7);
    public static final lo8 d0 = new lo8(8);
    public static final lo8 e0 = new lo8(9);
    public static final /* synthetic */ lo8 f0 = new lo8(29);
    public final /* synthetic */ int U;

    public lo8(vg vgVar) {
        this.U = 22;
    }

    public static uz4 b(xr xrVar, j05 j05Var, Bundle bundle, sb4 sb4Var, c05 c05Var) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        j05Var.getClass();
        sb4Var.getClass();
        return new uz4(xrVar, j05Var, bundle, sb4Var, c05Var, string, null);
    }

    public static cx5 e(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return cx5.W;
        }
        if (str.equals("http/1.1")) {
            return cx5.X;
        }
        if (str.equals("h2_prior_knowledge")) {
            return cx5.a0;
        }
        if (str.equals("h2")) {
            return cx5.Z;
        }
        if (str.equals("spdy/3.1")) {
            return cx5.Y;
        }
        if (str.equals("quic")) {
            return cx5.b0;
        }
        if (y27.t(str, "h3", false)) {
            return cx5.c0;
        }
        e83.i("Unexpected protocol: ".concat(str));
        return null;
    }

    public static dq7 f(to7 to7Var) {
        to7Var.getClass();
        if (to7Var instanceof zs5) {
            return dq7.PREVIEW;
        }
        if (to7Var instanceof es3) {
            return dq7.IMAGE_CAPTURE;
        }
        if (to7Var instanceof rr3) {
            return dq7.IMAGE_ANALYSIS;
        }
        if (bg8.d(to7Var)) {
            return dq7.VIDEO_CAPTURE;
        }
        return to7Var instanceof y17 ? dq7.STREAM_SHARING : dq7.UNDEFINED;
    }

    public void a(wr2 wr2Var) {
        wr2Var.b(gw9.class, og9.a);
        wr2Var.b(b4a.class, qq9.a);
        wr2Var.b(hw9.class, rg9.a);
        wr2Var.b(mw9.class, yg9.a);
        wr2Var.b(iw9.class, vg9.a);
        wr2Var.b(kw9.class, ah9.a);
        wr2Var.b(et9.class, fc9.a);
        wr2Var.b(ct9.class, cc9.a);
        wr2Var.b(bv9.class, cf9.a);
        wr2Var.b(v2a.class, cp9.a);
        wr2Var.b(at9.class, yb9.a);
        wr2Var.b(ys9.class, vb9.a);
        wr2Var.b(lz9.class, jl9.a);
        wr2Var.b(x5a.class, de9.a);
        wr2Var.b(ru9.class, oe9.a);
        wr2Var.b(ju9.class, ae9.a);
        wr2Var.b(nz9.class, ll9.a);
        wr2Var.b(p2a.class, wo9.a);
        wr2Var.b(r2a.class, yo9.a);
        wr2Var.b(n2a.class, uo9.a);
        wr2Var.b(ax9.class, ci9.a);
        wr2Var.b(t5a.class, q99.a);
        wr2Var.b(ex9.class, fi9.a);
        wr2Var.b(g0a.class, em9.a);
        wr2Var.b(m0a.class, lm9.a);
        wr2Var.b(k0a.class, im9.a);
        wr2Var.b(i0a.class, gm9.a);
        wr2Var.b(e1a.class, mn9.a);
        wr2Var.b(g1a.class, on9.a);
        wr2Var.b(k1a.class, sn9.a);
        wr2Var.b(i1a.class, qn9.a);
        wr2Var.b(sw9.class, yh9.a);
        wr2Var.b(m1a.class, un9.a);
        wr2Var.b(o1a.class, wn9.a);
        wr2Var.b(q1a.class, yn9.a);
        wr2Var.b(s1a.class, ao9.a);
        wr2Var.b(c2a.class, go9.a);
        wr2Var.b(ol6.class, io9.a);
        wr2Var.b(c1a.class, xm9.a);
        wr2Var.b(jv9.class, tf9.a);
        wr2Var.b(y0a.class, in9.a);
        wr2Var.b(w0a.class, zm9.a);
        wr2Var.b(a1a.class, kn9.a);
        wr2Var.b(t2a.class, ap9.a);
        wr2Var.b(o4a.class, cr9.a);
        wr2Var.b(cs9.class, ka9.a);
        wr2Var.b(yr9.class, y99.a);
        wr2Var.b(wr9.class, v99.a);
        wr2Var.b(as9.class, ha9.a);
        wr2Var.b(gs9.class, sa9.a);
        wr2Var.b(es9.class, oa9.a);
        wr2Var.b(is9.class, va9.a);
        wr2Var.b(ks9.class, ya9.a);
        wr2Var.b(ms9.class, bb9.a);
        wr2Var.b(os9.class, eb9.a);
        wr2Var.b(qs9.class, hb9.a);
        wr2Var.b(e49.class, b99.a);
        wr2Var.b(k49.class, i99.a);
        wr2Var.b(j49.class, e99.a);
        wr2Var.b(fv9.class, lf9.a);
        wr2Var.b(gt9.class, jc9.a);
        wr2Var.b(nz8.class, o49.a);
        wr2Var.b(iz8.class, r49.a);
        wr2Var.b(fu9.class, td9.a);
        wr2Var.b(qz8.class, t49.a);
        wr2Var.b(oz8.class, w49.a);
        wr2Var.b(n19.class, z59.a);
        wr2Var.b(k19.class, d69.a);
        wr2Var.b(j09.class, z49.a);
        wr2Var.b(f09.class, a59.a);
        wr2Var.b(z19.class, y69.a);
        wr2Var.b(x19.class, c79.a);
        wr2Var.b(l29.class, n79.a);
        wr2Var.b(i29.class, q79.a);
        wr2Var.b(b49.class, v89.a);
        wr2Var.b(x39.class, y89.a);
        wr2Var.b(t29.class, t79.a);
        wr2Var.b(r29.class, w79.a);
        wr2Var.b(x29.class, y79.a);
        wr2Var.b(u29.class, b89.a);
        wr2Var.b(e5a.class, qp9.a);
        wr2Var.b(q4a.class, nc9.a);
        wr2Var.b(y4a.class, uh9.a);
        wr2Var.b(w4a.class, rh9.a);
        wr2Var.b(s4a.class, he9.a);
        wr2Var.b(c5a.class, gp9.a);
        wr2Var.b(a5a.class, ep9.a);
        wr2Var.b(h5a.class, sp9.a);
        wr2Var.b(u4a.class, ff9.a);
        wr2Var.b(n5a.class, gr9.a);
        wr2Var.b(l5a.class, ir9.a);
        wr2Var.b(j5a.class, er9.a);
        wr2Var.b(y2a.class, wp9.a);
        wr2Var.b(dv9.class, if9.a);
        wr2Var.b(lv9.class, wf9.a);
        wr2Var.b(nr9.class, s99.a);
        wr2Var.b(tu9.class, se9.a);
        wr2Var.b(hv9.class, pf9.a);
        wr2Var.b(hu9.class, xd9.a);
        wr2Var.b(kt9.class, tc9.a);
        wr2Var.b(mt9.class, wc9.a);
        wr2Var.b(it9.class, qc9.a);
        wr2Var.b(ot9.class, ad9.a);
        wr2Var.b(qw9.class, oh9.a);
        wr2Var.b(ow9.class, kh9.a);
        wr2Var.b(fz8.class, l49.a);
        wr2Var.b(i4a.class, wq9.a);
        wr2Var.b(m4a.class, ar9.a);
        wr2Var.b(k4a.class, yq9.a);
        wr2Var.b(lr9.class, m99.a);
        wr2Var.b(ws9.class, rb9.a);
        wr2Var.b(us9.class, ob9.a);
        wr2Var.b(ss9.class, kb9.a);
        wr2Var.b(fz9.class, cl9.a);
        wr2Var.b(jz9.class, hl9.a);
        wr2Var.b(hz9.class, el9.a);
        wr2Var.b(h19.class, s59.a);
        wr2Var.b(g19.class, v59.a);
        wr2Var.b(pz9.class, nl9.a);
        wr2Var.b(zz9.class, ul9.a);
        wr2Var.b(rz9.class, ql9.a);
        wr2Var.b(tz9.class, sl9.a);
        wr2Var.b(r19.class, h69.a);
        wr2Var.b(o19.class, k69.a);
        wr2Var.b(m3a.class, gq9.a);
        wr2Var.b(k3a.class, eq9.a);
        wr2Var.b(d4a.class, sq9.a);
        wr2Var.b(g4a.class, uq9.a);
        wr2Var.b(o0a.class, nm9.a);
        wr2Var.b(u0a.class, vm9.a);
        wr2Var.b(q0a.class, pm9.a);
        wr2Var.b(s0a.class, sm9.a);
        wr2Var.b(xu9.class, ye9.a);
        wr2Var.b(h29.class, g79.a);
        wr2Var.b(d29.class, k79.a);
        wr2Var.b(vu9.class, ve9.a);
        wr2Var.b(lu9.class, le9.a);
        wr2Var.b(b0a.class, xl9.a);
        wr2Var.b(e0a.class, bm9.a);
        wr2Var.b(d0a.class, zl9.a);
        wr2Var.b(v19.class, n69.a);
        wr2Var.b(u19.class, r69.a);
        wr2Var.b(ly9.class, zj9.a);
        wr2Var.b(ny9.class, ck9.a);
        wr2Var.b(py9.class, fk9.a);
        wr2Var.b(s09.class, j59.a);
        wr2Var.b(p09.class, k59.a);
        wr2Var.b(fy9.class, qj9.a);
        wr2Var.b(hy9.class, tj9.a);
        wr2Var.b(jy9.class, wj9.a);
        wr2Var.b(hw4.class, c59.a);
        wr2Var.b(n09.class, h59.a);
        wr2Var.b(ry9.class, hk9.a);
        wr2Var.b(ty9.class, kk9.a);
        wr2Var.b(vy9.class, mk9.a);
        wr2Var.b(xy9.class, sk9.a);
        wr2Var.b(d19.class, n59.a);
        wr2Var.b(b19.class, p59.a);
        wr2Var.b(g3a.class, yp9.a);
        wr2Var.b(d3a.class, aq9.a);
        wr2Var.b(nv9.class, zf9.a);
        wr2Var.b(rv9.class, gg9.a);
        wr2Var.b(pv9.class, dg9.a);
        wr2Var.b(tv9.class, kg9.a);
        wr2Var.b(e2a.class, ko9.a);
        wr2Var.b(wm6.class, mo9.a);
        wr2Var.b(k39.class, k89.a);
        wr2Var.b(h39.class, n89.a);
        wr2Var.b(o3a.class, iq9.a);
        wr2Var.b(u1a.class, co9.a);
        wr2Var.b(w1a.class, eo9.a);
        wr2Var.b(e39.class, e89.a);
        wr2Var.b(d39.class, h89.a);
        wr2Var.b(i3a.class, cq9.a);
        wr2Var.b(dy9.class, mi9.a);
        wr2Var.b(by9.class, nj9.a);
        wr2Var.b(vx9.class, dj9.a);
        wr2Var.b(ox9.class, aj9.a);
        wr2Var.b(xx9.class, hj9.a);
        wr2Var.b(zx9.class, kj9.a);
        wr2Var.b(mx9.class, wi9.a);
        wr2Var.b(gx9.class, ji9.a);
        wr2Var.b(kx9.class, si9.a);
        wr2Var.b(ix9.class, pi9.a);
        wr2Var.b(bz9.class, xk9.a);
        wr2Var.b(ut9.class, kd9.a);
        wr2Var.b(zy9.class, vk9.a);
        wr2Var.b(dz9.class, al9.a);
        wr2Var.b(st9.class, gd9.a);
        wr2Var.b(bu9.class, nd9.a);
        wr2Var.b(r28.class, up9.a);
        wr2Var.b(h2a.class, oo9.a);
        wr2Var.b(x3a.class, oq9.a);
        wr2Var.b(l2a.class, so9.a);
        wr2Var.b(j2a.class, qo9.a);
        wr2Var.b(q3a.class, kq9.a);
        wr2Var.b(q39.class, p89.a);
        wr2Var.b(n39.class, s89.a);
        wr2Var.b(s3a.class, mq9.a);
        wr2Var.b(qt9.class, dd9.a);
    }

    @Override // defpackage.pw6
    public boolean c(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.zi1
    public /* synthetic */ Object j(d66 d66Var) {
        return new hq6((Context) d66Var.b(Context.class));
    }

    public String toString() {
        switch (this.U) {
            case 4:
                return "NeverEqualPolicy";
            case 13:
                return "Empty";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ lo8(int i) {
        this.U = i;
    }
}
