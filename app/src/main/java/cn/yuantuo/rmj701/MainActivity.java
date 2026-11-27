package cn.yuantuo.rmj701;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.hardware.ConsumerIrManager;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

public final class MainActivity extends Activity {
    private static final int INK=0xff161c21, WHITE=0xffeeeef0, MUTE=0xffb2b7bb;
    private static final int GOLD=0xffe8d5a3, RED=0xffb23440, GREEN=0xffa3d4af;
    private final ExecutorService sender = Executors.newSingleThreadExecutor();
    private ConsumerIrManager ir;
    private TextView status;
    private boolean ready, busy;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(INK);
        getWindow().setNavigationBarColor(INK);
        getWindow().getDecorView().setSystemUiVisibility(0);

        String failure = initIr();
        LinearLayout screen = column(); screen.setBackgroundColor(INK);
        screen.setPadding(dp(15),0,dp(15),0);
        LinearLayout bar = column();
        bar.setPadding(dp(4),dp(10),dp(4),dp(9)); screen.addView(bar,-1,-2);
        FrameLayout heading=new FrameLayout(this); bar.addView(heading,-1,-2);
        TextView h=label("卡座遥控",29,WHITE,true); h.setLetterSpacing(.09f);
        h.setGravity(Gravity.CENTER); heading.addView(h,-1,dp(48));
        Button question=smallButton("?",20);
        question.setContentDescription("帮助：打开卡座操作指南");
        FrameLayout.LayoutParams helpPos=new FrameLayout.LayoutParams(dp(48),dp(48),Gravity.END|Gravity.CENTER_VERTICAL);
        heading.addView(question,helpPos);
        question.setOnClickListener(v -> showGuide());
        TextView model=label("TC-K700S  /  RM-J701",12,MUTE,true);
        model.setLetterSpacing(.09f); model.setGravity(Gravity.CENTER); bar.addView(model,-1,-2);
        status=label(ready ? "●  红外就绪" : failure,12,ready?GREEN:GOLD,true);
        status.setGravity(Gravity.CENTER); status.setPadding(0,dp(2),0,0);
        LinearLayout.LayoutParams statusLp=new LinearLayout.LayoutParams(-2,-2);
        statusLp.gravity=Gravity.CENTER_HORIZONTAL; statusLp.topMargin=dp(6);
        status.setBackground(gradient(0xff273a31,0xff273a31,12,0xff486555));
        status.setPadding(dp(10),dp(4),dp(10),dp(4)); bar.addView(status,statusLp);
        ScrollView sv=new ScrollView(this); sv.setFillViewport(false);
        screen.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout body=column(); body.setGravity(Gravity.CENTER_HORIZONTAL);
        body.setPadding(0,dp(2),0,dp(10)); sv.addView(body);
        LinearLayout shell=column();
        int maxWidth=dp(356);
        int width=Math.min(maxWidth,getResources().getDisplayMetrics().widthPixels-dp(32));
        body.addView(shell,new LinearLayout.LayoutParams(width,-2));
        shell.setPadding(dp(11),dp(9),dp(11),dp(12));
        shell.setBackground(gradient(0xff45494e,0xff23262a,18,0xff565b60));

        LinearLayout upper=panel(shell,0xff2b2e32);
        row(upper,false,k("⏏","开关仓",14,22),null,k("DISPLAY","显示",14,75));
        row(upper,false,k("RESET","计数清零",14,15),k("MEMORY","计数记忆",14,14),legend("COUNTER","计数器"));
        row(upper,false,k("MONITOR","监听切换",14,23),null,null);
        LinearLayout tape=panel(shell,0xffc4c8cb);
        stripe(tape,"TAPE  /  磁带控制",0xff313a40,0xffc4c8cb,11);
        row(tape,true,k("|◀◀","上一曲",14,48),k("▶▶|","下一曲",14,49),k("●","录音",14,30));
        row(tape,true,k("◀◀","快退",14,27),k("▶▶","快进",14,28),k("○","录音静音",14,31));
        row(tape,true,k("■","停止",14,24),k("▶","播放",14,26),k("Ⅱ","暂停",14,25));

        LinearLayout cd=panel(shell,0xff303338);
        stripe(cd,"CD  /  CD 机控制",GREEN,0xff303338,11);
        row(cd,false,k("Ⅱ","CD 暂停",17,57),k("|◀◀","CD 上一曲",17,48),k("▶▶|","CD 下一曲",17,49));
        stripe(cd,"CD SYNCHRO  /  同步录音",MUTE,0xff303338,11);
        row(cd,false,k("STOP","卡座停止",14,24),k("START","暂停／继续",14,25),k("STANDBY","CD 同步待机",17,50));
        TextView help=label("先手动打开卡座电源\n将手机红外发射口对准卡座接收窗\n独立开发 · 非索尼官方应用",12,MUTE,false);
        help.setGravity(Gravity.CENTER); help.setLineSpacing(dp(4),1f);
        help.setPadding(dp(2),dp(10),dp(2),dp(2)); body.addView(help,new LinearLayout.LayoutParams(width,-2));
        setContentView(screen);
    }

    private Button smallButton(String name,int size) {
        Button b=new Button(this); b.setText(name); b.setAllCaps(false);
        b.setTextSize(size); b.setTextColor(WHITE); b.setMinWidth(0); b.setMinimumWidth(0);
        b.setMinimumHeight(0); b.setMinHeight(0); b.setPadding(dp(2),0,dp(2),0);
        b.setBackground(gradient(0xff303840,0xff29333a,12,0xff566b64)); return b;
    }

    private void showGuide() {
        final Dialog guide=new Dialog(this);
        guide.requestWindowFeature(Window.FEATURE_NO_TITLE);
        LinearLayout sheet=column(); sheet.setPadding(dp(10),dp(8),dp(10),dp(6));
        sheet.setBackground(gradient(0xff20262c,0xff20262c,18,0xff414c54));
        TextView model=label("TC-K700S",11,GREEN,true); model.setGravity(Gravity.CENTER);
        model.setLetterSpacing(.14f); sheet.addView(model,-1,dp(25));
        FrameLayout head=new FrameLayout(this); sheet.addView(head,-1,dp(48));
        TextView title=label("卡座操作指南",23,WHITE,true); title.setGravity(Gravity.CENTER); head.addView(title,-1,-1);
        Button close=smallButton("×",20); close.setContentDescription("关闭帮助");
        FrameLayout.LayoutParams clp=new FrameLayout.LayoutParams(dp(44),dp(44),Gravity.END|Gravity.CENTER_VERTICAL);
        head.addView(close,clp); close.setOnClickListener(v -> guide.dismiss());
        LinearLayout tabs=new LinearLayout(this); sheet.addView(tabs,-1,-2);
        final WebView web=new WebView(this);
        web.setBackgroundColor(0xff20262c);
        web.getSettings().setJavaScriptEnabled(false);
        web.getSettings().setAllowFileAccess(false);
        web.getSettings().setAllowContentAccess(false);
        web.getSettings().setBlockNetworkLoads(true);
        final String[] names={"快速录音","参数与校准","常用功能","故障排查"};
        final Button[] buttons=new Button[names.length];
        for(int i=0;i<names.length;i++){
            final int selected=i;
            Button b=smallButton(names[i],12); buttons[i]=b;
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(44),1);
            lp.setMargins(dp(2),dp(3),dp(2),dp(4)); tabs.addView(b,lp);
            b.setOnClickListener(v -> loadGuide(web,buttons,selected));
        }
        sheet.addView(web,new LinearLayout.LayoutParams(-1,0,1));
        TextView foot=label("非官方中文指南 · 上下滑动查看",11,MUTE,false);
        foot.setGravity(Gravity.CENTER); sheet.addView(foot,-1,dp(26));
        guide.setContentView(sheet);
        guide.setOnDismissListener(d -> {sheet.removeView(web); web.destroy();});
        guide.show();
        Window win=guide.getWindow();
        if(win!=null){
            win.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            win.setGravity(Gravity.BOTTOM); win.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            win.setDimAmount(.55f);
            win.setLayout(Math.min(dp(540),getResources().getDisplayMetrics().widthPixels-dp(16)),
                Math.round(getWindow().getDecorView().getHeight()*.91f));
        }
        loadGuide(web,buttons,0);
    }

    private void loadGuide(WebView web,Button[] buttons,int selected) {
        for(int i=0;i<buttons.length;i++){
            int bg=i==selected?0xff365346:0xff2b3239;
            buttons[i].setBackground(gradient(bg,bg,8,0));
            buttons[i].setSelected(i==selected);
        }
        try(java.io.InputStream in=getAssets().open("help"+selected+".html");
            java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream()){
            byte[] b=new byte[4096]; int n;
            while((n=in.read(b))!=-1)out.write(b,0,n);
            web.loadDataWithBaseURL(null,out.toString("UTF-8"),"text/html","UTF-8",null);
        } catch(java.io.IOException e){
            web.loadDataWithBaseURL(null,"<meta charset='UTF-8'><p>无法打开此章节。</p>","text/html","UTF-8",null);
        }
        web.scrollTo(0,0);
    }

    private String initIr() {
        try {
            ir=(ConsumerIrManager)getSystemService(Context.CONSUMER_IR_SERVICE);
            if (ir==null || !ir.hasIrEmitter()) return "未检测到手机红外 · 可预览面板";
            ConsumerIrManager.CarrierFrequencyRange[] bands=ir.getCarrierFrequencies();
            if(bands!=null && bands.length>0) {
                boolean compatible=false;
                for(ConsumerIrManager.CarrierFrequencyRange b:bands)
                    if(b.getMinFrequency()<=Sirc.CARRIER && b.getMaxFrequency()>=Sirc.CARRIER) compatible=true;
                if(!compatible) return "手机未报告支持 40 kHz 红外 · 未发射";
            }
            ready=true; return "";
        } catch(RuntimeException e){ return "无法访问系统红外 · 可预览面板"; }
    }

    private void send(Key k) {
        if(!ready){ status.setText("未发射：手机红外不可用或不支持 40 kHz"); return; }
        if(busy) return;
        if(k.address==14 && k.command==30){
            new android.app.AlertDialog.Builder(this).setTitle("发送录音指令？")
                .setMessage("如果磁带可以录音，录音可能覆盖原有内容。")
                .setNegativeButton("取消",null).setPositiveButton("确认",(d,w)->transmit(k)).show();
        } else transmit(k);
    }
    private void transmit(Key k) {
        if(busy || !ready || isFinishing()) return;
        busy=true;
        status.setText("正在发送："+k.cn);
        try { sender.execute(() -> {
            String msg;
            try {
                ir.transmit(Sirc.CARRIER,Sirc.encode(k.address,k.command));
                msg="已发送："+k.cn+" · 请看设备是否响应";
            } catch(RuntimeException e){ msg="发射失败："+k.cn+" · 系统红外未完成"; }
            final String report=msg;
            runOnUiThread(() -> { busy=false; if(!isDestroyed()) status.setText(report); });
        }); } catch(RejectedExecutionException e) { busy=false; }
    }
    @Override protected void onDestroy(){ sender.shutdownNow(); super.onDestroy(); }

    private static final class Key {
        final String top, cn; final int address,command;
        Key(String top,String cn,int a,int c){this.top=top;this.cn=cn;address=a;command=c;}
    }
    private static Key k(String t,String n,int a,int c){return new Key(t,n,a,c);}
    private static Key legend(String t,String n){return new Key(t,n,0,-2);}
    private int dp(float x){return Math.round(x*getResources().getDisplayMetrics().density);}
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);return l;}
    private TextView label(String text,int sp,int color,boolean strong){
        TextView t=new TextView(this); t.setText(text); t.setTextColor(color); t.setTextSize(sp);
        if(strong)t.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL)); return t;
    }
    private GradientDrawable gradient(int top,int bottom,int radius,int border){
        GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{top,bottom});
        d.setCornerRadius(dp(radius)); if(border!=0)d.setStroke(dp(1),border); return d;
    }
    private LinearLayout panel(LinearLayout root,int color){
        LinearLayout p=column(); p.setPadding(dp(4),dp(2),dp(4),dp(2));
        p.setBackground(gradient(color,color,6,0));
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(4);root.addView(p,lp);return p;
    }
    private void stripe(LinearLayout root,String text,int color,int bg,int sp){
        TextView v=label(text,sp,color,true);v.setGravity(Gravity.CENTER);
        v.setPadding(dp(4),dp(4),dp(4),dp(4));
        v.setBackground(gradient(bg,bg,5,0));
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(3);root.addView(v,lp);
    }
    private void row(LinearLayout panel,boolean bright,Key... keys){
        LinearLayout r=new LinearLayout(this);r.setBaselineAligned(false); panel.addView(r,-1,-2);
        for(Key k:keys){
            LinearLayout cell=column(); cell.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);
            lp.setMargins(dp(3),dp(2),dp(3),dp(2));r.addView(cell,lp);
            if(k==null)continue;
            if(k.command==-2){TextView legend=label(k.top,11,MUTE,true);legend.setGravity(Gravity.CENTER);cell.addView(legend,-1,dp(48));continue;}
            Button b=new Button(this);
            b.setAllCaps(false); b.setPadding(dp(3),dp(1),dp(3),dp(1));
            b.setMinWidth(0);b.setMinimumWidth(0); b.setMinHeight(dp(48));b.setMinimumHeight(dp(48));
            b.setGravity(Gravity.CENTER);
            b.setText(k.top+"\n"+k.cn);
            b.setTextSize(k.top.length()>3?11:13);
            b.setTextColor(k.command<0?MUTE:("●".equals(k.top)?0xffff9b97:WHITE));
            b.setContentDescription(k.top+"，"+k.cn+(k.command<0?"，未配置编码":""));
            StateListDrawable sd=new StateListDrawable();
            sd.addState(new int[]{-android.R.attr.state_enabled},gradient(0xff35383c,0xff2d3034,5,0xff454a4f));
            sd.addState(new int[]{android.R.attr.state_pressed},gradient(0xff595e62,0xff363a3d,5,GOLD));
            if(k.address==14 && k.command==26) sd.addState(new int[]{},gradient(0xff3d4b43,0xff26332d,5,0xff638675));
            else sd.addState(new int[]{},gradient(0xff42464a,0xff1a1c1e,5,bright?0xff74797d:0xff5b6065));
            b.setBackground(sd);
            b.setEnabled(k.command>=0);
            if(k.command>=0)b.setOnClickListener(v->send(k));
            cell.addView(b,-1,-2);
        }
    }
}
